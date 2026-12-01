package com.mr_don.aimlock;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private native void startTouchOptimization();
    private native void stopTouchOptimization();

    static {
        System.loadLibrary("aimlock");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Switch switchAimLock = findViewById(R.id.switchAimLock);
        switchAimLock.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                startTouchOptimization();
                Toast.makeText(this, "Đã bật Tối ưu Touch", Toast.LENGTH_SHORT).show();
            } else {
                stopTouchOptimization();
                Toast.makeText(this, "Đã tắt Tối ưu Touch", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
