package com.stnuisv.nuke_bomb_mod_for_mcpe;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMonthlySaving, editTextWeeks;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textSavingsPerWResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMonthlySaving = findViewById(R.id.editTextMonthlySaving);
        editTextWeeks = findViewById(R.id.editTextWeeks);
        btnCalculate = findViewById(R.id.btnCalculateSavingsPerW);
        btnCopy = findViewById(R.id.btnCopySavingsPerW);
        btnShare = findViewById(R.id.btnShareSavingsPerW);
        btnReset = findViewById(R.id.btnResetSavingsPerW);
        resultCard = findViewById(R.id.resultCardSavingsPerW);
        textSavingsPerWResult = findViewById(R.id.textSavingsPerWResult);

        resultCard.setVisibility(View.VISIBLE);
        textSavingsPerWResult.setText("Weekly saving will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSavingsPerW();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateSavingsPerW() {
        String monthlyStr = editTextMonthlySaving.getText().toString().trim();
        String weeksStr = editTextWeeks.getText().toString().trim();

        if (monthlyStr.isEmpty() || weeksStr.isEmpty()) {
            Toast.makeText(this, "Enter monthly saving and weeks.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double monthly = Double.parseDouble(monthlyStr);
            int weeks = Integer.parseInt(weeksStr);

            if (monthly < 0 || weeks <= 0) {
                resultText = "Savings must be ≥ 0 and weeks > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double weekly = monthly / weeks;
                resultText = "Weekly Saving: " + String.format("%.2f", weekly);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textSavingsPerWResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textSavingsPerWResult.setText("Weekly saving will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("SavingsPerW Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextMonthlySaving.setText("");
        editTextWeeks.setText("");
        resultText = "";
        textSavingsPerWResult.setText("Weekly saving will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}