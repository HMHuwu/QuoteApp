package com.example.quote;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtQuote = findViewById(R.id.txtQuote);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadQuote();   // mỗi lần quay lại app sẽ đổi quote
    }

    private void loadQuote() {
        QuoteApi.getRandomQuote(new QuoteApi.QuoteCallback() {
            @Override
            public void onSuccess(String quote) {
                runOnUiThread(() -> txtQuote.setText(quote));
            }

            @Override
            public void onError() {
                runOnUiThread(() ->
                        txtQuote.setText("Failed to load quote")
                );
            }
        });
    }
}