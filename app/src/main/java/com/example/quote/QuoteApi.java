package com.example.quote;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Random;

public class QuoteApi {

    public interface QuoteCallback {
        void onSuccess(String quote);
        void onError();
    }

    public static void getRandomQuote(QuoteCallback callback) {

        new Thread(() -> {
            try {

                URL url = new URL(
                        "https://raw.githubusercontent.com/HMHuwu/quotes/main/Quotes.json"
                );

                HttpURLConnection conn =
                        (HttpURLConnection) url.openConnection();

                conn.setRequestMethod("GET");

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        conn.getInputStream()
                                )
                        );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                JSONArray array = new JSONArray(response.toString());

                Random random = new Random();
                int index = random.nextInt(array.length());

                JSONObject obj = array.getJSONObject(index);

                String idiom = obj.getString("idiom");
                String meaning = obj.getString("meaning");

                callback.onSuccess(
                        idiom + "\n\nNghĩa: " + meaning
                );

            } catch (Exception e) {
                e.printStackTrace();
                callback.onError();
            }

        }).start();
    }
}