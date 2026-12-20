package ir.harajineh.urovoprinter;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.pos.sdk.printer.POIPrinterManager;
import com.pos.sdk.printer.models.PrintLine;
import com.pos.sdk.printer.models.TextPrintLine;

public class MainActivity extends Activity {
    private TextView status;
    private POIPrinterManager printerManager;
    private boolean printing = false;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("KOZEN P3 - Printer Test");
        title.setTextSize(22);
        layout.addView(title);

        Button test = new Button(this);
        test.setText("چاپ عدد ۱");
        layout.addView(test);

        status = new TextView(this);
        status.setText("آماده برای تست پرینتر Kozen");
        status.setTextSize(16);
        layout.addView(status);
        setContentView(layout);

        test.setOnClickListener(v -> printOne());
    }

    private void printOne() {
        if (printing) return;
        printing = true;
        status.setText("در حال اتصال به پرینتر...");

        try {
            printerManager = new POIPrinterManager(getApplicationContext());
            printerManager.open();

            int printerState = printerManager.getPrinterState();
            status.setText("وضعیت پرینتر: " + printerState);

            // State 4 is treated as an unavailable/error state in the Kozen P3 sample.
            if (printerState == 4) {
                printerManager.close();
                printing = false;
                status.setText("پرینتر آماده نیست (state=4). کاغذ و وضعیت دستگاه را بررسی کن.");
                return;
            }

            printerManager.addPrintLine(new TextPrintLine("1", PrintLine.CENTER));

            printerManager.beginPrint(new POIPrinterManager.IPrinterListener() {
                @Override
                public void onStart() {
                    runOnUiThread(() -> status.setText("فرمان چاپ ارسال شد..."));
                }

                @Override
                public void onFinish() {
                    runOnUiThread(() -> {
                        status.setText("چاپ تمام شد. لطفاً رسید را بررسی کن.");
                        closePrinter();
                        printing = false;
                    });
                }

                @Override
                public void onError(int code, String message) {
                    runOnUiThread(() -> {
                        status.setText("خطای پرینتر: " + code + " - " + message);
                        closePrinter();
                        printing = false;
                    });
                }
            });
        } catch (Throwable error) {
            status.setText("خطا: " + error.getClass().getSimpleName() + ": " + error.getMessage());
            closePrinter();
            printing = false;
        }
    }

    private void closePrinter() {
        if (printerManager != null) {
            try { printerManager.close(); } catch (Throwable ignored) {}
            printerManager = null;
        }
    }

    @Override
    protected void onDestroy() {
        closePrinter();
        super.onDestroy();
    }
}
