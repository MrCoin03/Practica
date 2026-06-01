package ru.mirea.alimovrm.activitylifecycle;

import android.os.Bundle;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = MainActivity.class.getSimpleName();
    private EditText editTextInput;
    private TextView textViewStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextInput = findViewById(R.id.editTextInput);;

        Log.i(TAG, "onCreate()");
        updateStatus("onCreate()");
        if (savedInstanceState == null) {
            Log.d(TAG, "Приложение запущено впервые");
        } else {
            Log.d(TAG, "Приложение восстановлено из памяти");
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(TAG, "onStart()");
        updateStatus("onStart()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i(TAG, "onRestart()");
        updateStatus("onRestart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(TAG, "onResume()");
        updateStatus("onResume() - Activity активна");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(TAG, "onPause()");
        updateStatus("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(TAG, "onStop()");
        updateStatus("onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        updateStatus("onDestroy()");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("edit_text_value", editTextInput.getText().toString());
        Log.i(TAG, "onSaveInstanceState()");
        updateStatus("onSaveInstanceState()");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            String savedText = savedInstanceState.getString("edit_text_value");
            if (savedText != null) {
                editTextInput.setText(savedText);
            }
        }
        Log.i(TAG, "onRestoreInstanceState()");
        updateStatus("onRestoreInstanceState()");
    }
    private void updateStatus(String status) {
        if (textViewStatus != null) {
            textViewStatus.setText("Статус: " + status);
        }
    }
}