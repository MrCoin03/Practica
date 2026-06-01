package ru.mirea.alimovrm.multyactivity;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import ru.mirea.alimovrm.multyactivity.databinding.ActivitySecondBinding;

public class SecondActivity extends AppCompatActivity {
    private static final String TAG = "SecondActivity";
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        textViewResult = findViewById(R.id.textViewResult);
        Log.i(TAG, "onCreate()");
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("student_info")) {
            String data = intent.getStringExtra("student_info");
            textViewResult.setText("Получено: " + data);
        }
    }

    @Override
    protected void onStart() { super.onStart(); Log.i(TAG, "onStart()"); }
    @Override
    protected void onResume() { super.onResume(); Log.i(TAG, "onResume()"); }
    @Override
    protected void onPause() { super.onPause(); Log.i(TAG, "onPause()"); }
    @Override
    protected void onStop() { super.onStop(); Log.i(TAG, "onStop()"); }
    @Override
    protected void onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy()"); }
    @Override
    protected void onRestart() { super.onRestart(); Log.i(TAG, "onRestart()"); }

    public void onClickBack(View view) {
        finish();
    }
}