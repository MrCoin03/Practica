package ru.mirea.alimovrm.dialog;

import android.os.Bundle;import android.view.View;import android.widget.TextView;import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;import androidx.fragment.app.DialogFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickShowDialog(View view) {
        DialogFragment dialogFragment = new MyDialogFragment();
        dialogFragment.show(getSupportFragmentManager(), "mirea_dialog");
    }
    public void onOkClicked() {
        Toast.makeText(getApplicationContext(),
                "Вы выбрали кнопку \"Иду дальше\"!",
                Toast.LENGTH_LONG).show();
    }
    public void onCancelClicked() {
        Toast.makeText(getApplicationContext(),
                "Вы выбрали кнопку \"Нет\"!",
                Toast.LENGTH_LONG).show();
    }
    public void onNeutralClicked() {
        Toast.makeText(getApplicationContext(),
                "Вы выбрали кнопку \"На паузе\"!",
                Toast.LENGTH_LONG).show();
    }
    public void onClickShowTime(View view) {
        DialogFragment timeDialog = new MyTimeDialogfragment();
        timeDialog.show(getSupportFragmentManager(), "time_picker");
    }
    public void onClickShowDate(View view) {
        DialogFragment dateDialog = new MyDateDialogFragment();
        dateDialog.show(getSupportFragmentManager(), "date_picker");
    }
    public void onClickShowProgress(View view) {
        DialogFragment progressDialog = new MyProgressDialogFragment();
        progressDialog.show(getSupportFragmentManager(), "progress_dialog");
    }
    public void onTimeSelected(String time) {
        TextView textViewResult = findViewById(R.id.textViewResult);
        textViewResult.setText("Выбрано время: " + time);

        Toast.makeText(this, "Время: " + time, Toast.LENGTH_SHORT).show();
    }

    public void onDateSelected(String date) {
        TextView textViewResult = findViewById(R.id.textViewResult);
        textViewResult.setText("Выбрана дата: " + date);

        Toast.makeText(this, "Дата: " + date, Toast.LENGTH_SHORT).show();
    }

    public void onProgressComplete() {
        TextView textViewResult = findViewById(R.id.textViewResult);
        textViewResult.setText("Загрузка завершена!");

        Toast.makeText(this, "Загрузка завершена!", Toast.LENGTH_SHORT).show();
    }
}