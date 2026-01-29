package com.scrimatec.scrimblock2048;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFileSizeA, editTextFileSizeB;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFileSizeDiffResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFileSizeA = findViewById(R.id.editTextFileSizeA);
        editTextFileSizeB = findViewById(R.id.editTextFileSizeB);
        btnCalculate = findViewById(R.id.btnCalculateFileSizeDiff);
        btnCopy = findViewById(R.id.btnCopyFileSizeDiff);
        btnShare = findViewById(R.id.btnShareFileSizeDiff);
        btnReset = findViewById(R.id.btnResetFileSizeDiff);
        resultCard = findViewById(R.id.resultCardFileSizeDiff);
        textFileSizeDiffResult = findViewById(R.id.textFileSizeDiffResult);

        resultCard.setVisibility(View.VISIBLE);
        textFileSizeDiffResult.setText("Size difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFileSizeDiff();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateFileSizeDiff() {
        String aStr = editTextFileSizeA.getText().toString().trim();
        String bStr = editTextFileSizeB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both file sizes.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            if (a < 0 || b < 0) {
                resultText = "File sizes must be non-negative.";
            } else {
                double diff = Math.abs(a - b);
                resultText = "Size difference: " + String.format("%.2f", diff) +
                        "\nFile A: " + String.format("%.2f", a) +
                        "\nFile B: " + String.format("%.2f", b);
            }
            textFileSizeDiffResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FileSizeDiff Result", resultText);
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
        editTextFileSizeA.setText("");
        editTextFileSizeB.setText("");
        resultText = "";
        textFileSizeDiffResult.setText("Size difference will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}