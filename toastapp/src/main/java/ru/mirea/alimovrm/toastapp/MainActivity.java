package ru.mirea.alimovrm.toastapp;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextStudent;
    private EditText editTextGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextStudent = findViewById(R.id.editTextStudent);
        editTextGroup = findViewById(R.id.editTextGroup);
    }

    public void onClickShowToast(View view) {
        String studentName = editTextStudent.getText().toString();
        String group = editTextGroup.getText().toString();
        int charCount = studentName.length();

        String message = String.format("СТУДЕНТ № %s ГРУППА %s Количество символов - %d",
                studentName, group, charCount);

        Toast toast = Toast.makeText(getApplicationContext(),
                message,
                Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.CENTER, 0, 0);

        toast.show();
    }
}