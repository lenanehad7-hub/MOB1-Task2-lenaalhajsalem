package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText editTextBillAmount;
    private TextInputEditText editTextTipPercentage;
    private SwitchMaterial switchRoundUp;
    private TextView textViewTipAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextBillAmount = findViewById(R.id.edit_text_bill_amount);
        editTextTipPercentage = findViewById(R.id.edit_text_tip_percentage);
        switchRoundUp = findViewById(R.id.switch_round_up);
        textViewTipAmount = findViewById(R.id.text_view_tip_amount);

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        editTextBillAmount.addTextChangedListener(textWatcher);
        editTextTipPercentage.addTextChangedListener(textWatcher);

        switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        String billString = editTextBillAmount.getText() != null ? editTextBillAmount.getText().toString() : "";
        String tipPercentString = editTextTipPercentage.getText() != null ? editTextTipPercentage.getText().toString() : "";

        double billAmount = 0.0;
        double tipPercentage = 0.0;

        try {
            if (!billString.isEmpty()) {
                billAmount = Double.parseDouble(billString);
            }
        } catch (NumberFormatException ignored) {
        }

        try {
            if (!tipPercentString.isEmpty()) {
                tipPercentage = Double.parseDouble(tipPercentString);
            }
        } catch (NumberFormatException ignored) {
        }

        double tip = billAmount * (tipPercentage / 100.0);

        if (switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        String formattedTip = NumberFormat.getCurrencyInstance().format(tip);
        textViewTipAmount.setText(getString(R.string.tip_amount, formattedTip));
    }
}
