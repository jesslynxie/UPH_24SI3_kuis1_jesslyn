package com.mobile.uph24si3;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "UPH24SI3_LOG";
    private TextView tvLog;
    private TextView tvGreeting;
    private Button btnKlik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLog = findViewById(R.id.tvLog);
        tvGreeting = findViewById(R.id.tvGreeting);
        btnKlik = findViewById(R.id.btnKlik);

        btnKlik.setOnClickListener(v -> appendLog("Tombol diklik!"));

        Log.d(TAG, "onCreate: Activity diciptakan");
        appendLog("onCreate() dipanggil");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Activity mulai terlihat");
        appendLog("onStart() dipanggil");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Activity siap berinteraksi (foreground)");
        appendLog("onResume() dipanggil");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Activity dijeda sementara");
        appendLog("onPause() dipanggil");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Activity tidak lagi terlihat (background)");
        appendLog("onStop() dipanggil");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity dihancurkan");
    }

    private void appendLog(String msg) {
        String currentText = tvLog.getText().toString();
        if (currentText.isEmpty()) {
            tvLog.setText(msg);
        } else {
            tvLog.setText(currentText + "\n" + msg);
        }
    }
}
