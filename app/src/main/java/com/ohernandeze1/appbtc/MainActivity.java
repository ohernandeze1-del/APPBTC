package com.ohernandeze1.appbtc;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView message = new TextView(this);
        message.setText("BTC/USD Monitor");
        message.setTextSize(24);
        setContentView(message);
    }
}
