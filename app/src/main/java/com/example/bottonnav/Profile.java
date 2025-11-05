package com.example.bottonnav;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import cz.msebera.android.httpclient.Header;

public class Profile extends AppCompatActivity {
    TextView name, email, phone, location;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        name = findViewById(R.id.textName);
        email = findViewById(R.id.textEmail);
        phone = findViewById(R.id.textPhone);
        location = findViewById(R.id.textLocation);

        String url = "http://192.168.137.1/form/profile.php";

        AsyncHttpClient client = new AsyncHttpClient();
        client.get(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String data = new String(responseBody);
                String[] parts = data.split("\\|");
                name.setText("Name: " + parts[0]);
                phone.setText("Phone: " + parts[1]);
                email.setText("Email: " + parts[3]);
                location.setText("Location: " + parts[3]);
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                name.setText("Failed to load data");
            }
        });
    }
}
