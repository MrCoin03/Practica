package ru.mirea.alimovrm.intentfilter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "IntentFilterMain";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.i(TAG, "onCreate()");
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
    public void onClickOpenWeb(View view) {
        Uri address = Uri.parse("https://www.mirea.ru/");
        Intent openLinkIntent = new Intent(Intent.ACTION_VIEW, address);
        if (openLinkIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(openLinkIntent);
        } else {
            Log.e(TAG, "Нет приложения для открытия ссылки");
        }
    }
    public void onClickShare(View view) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Мирэа");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "Алимов Руслан Матартович, группа БСБО-53-24");
        startActivity(Intent.createChooser(shareIntent, "Выберите приложение для отправки"));
    }
}