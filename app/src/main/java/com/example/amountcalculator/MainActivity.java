
package com.example.amountcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.text.InputType;
import java.text.DecimalFormat;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 48, 32, 32);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("Amount Calculator");
        title.setTextSize(26);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        EditText amountInput = new EditText(this);
        amountInput.setHint("Enter Amount (₹)");
        amountInput.setInputType(
            InputType.TYPE_CLASS_NUMBER |
            InputType.TYPE_NUMBER_FLAG_DECIMAL
        );
        layout.addView(amountInput);

        Button calculateButton = new Button(this);
        calculateButton.setText("Calculate");
        layout.addView(calculateButton);

        TextView result = new TextView(this);
        result.setTextSize(22);
        result.setGravity(Gravity.CENTER);
        result.setPadding(0, 30, 0, 0);
        layout.addView(result);

        calculateButton.setOnClickListener(v -> {
            String value = amountInput.getText().toString().trim();

            if (value.isEmpty()) {
                amountInput.setError("Please enter amount");
                return;
            }

            try {
                BigDecimal amount = new BigDecimal(value);
                BigDecimal extra = amount.multiply(
                    new BigDecimal("0.0155")
                );
                BigDecimal total = amount.add(extra)
                    .setScale(2, RoundingMode.HALF_UP);

                DecimalFormat format = new DecimalFormat("0.00");
                result.setText("Final Amount: ₹" + format.format(total));

            } catch (NumberFormatException e) {
                amountInput.setError("Invalid amount");
            }
        });

        setContentView(layout);
    }
}
