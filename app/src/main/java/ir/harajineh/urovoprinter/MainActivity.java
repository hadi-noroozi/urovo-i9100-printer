package ir.harajineh.urovoprinter;

import android.app.Activity;
import android.device.PrinterManager;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private PrinterManager printer;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("UROVO i9100 - Printer Test");
        title.setTextSize(22);
        layout.addView(title);

        Button test = new Button(this);
        test.setText("چاپ عدد ۱");
        layout.addView(test);

        status = new TextView(this);
        status.setText("آماده");
        layout.addView(status);
        setContentView(layout);

        test.setOnClickListener(v -> printOne());
    }

    private void printOne() {
        try {
            if (printer == null) {
                printer = new PrinterManager();
                printer.open();
            }
            int result = printer.getStatus();
            if (result != 0) {
                status.setText("وضعیت پرینتر: " + result);
                return;
            }
            printer.setupPage(384, -1);
            printer.drawText("1", 0, 0, "simsun", 32, false, false, 0);
            result = printer.printPage(0);
            printer.paperFeed(16);
            status.setText(result == 0 ? "دستور چاپ ارسال شد؛ خروجی را بررسی کن." : "خطای چاپ: " + result);
        } catch (Throwable e) {
            status.setText("خطا: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    @Override protected void onDestroy() {
        if (printer != null) {
            try { printer.close(); } catch (Throwable ignored) {}
        }
        super.onDestroy();
    }
}
