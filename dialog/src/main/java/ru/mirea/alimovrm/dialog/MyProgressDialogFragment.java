package ru.mirea.alimovrm.dialog;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class MyProgressDialogFragment extends DialogFragment {

    private ProgressDialog progressDialog;
    private Handler handler;
    private int progress = 0;

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Загрузка");
        progressDialog.setMessage("Пожалуйста, подождите...");
        progressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        progressDialog.setMax(100);
        progressDialog.setCanceledOnTouchOutside(false);

        handler = new Handler(Looper.getMainLooper());
        simulateProgress();

        return progressDialog;
    }

    private void simulateProgress() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                progress += 10;
                progressDialog.setProgress(progress);

                if (progress < 100) {
                    handler.postDelayed(this, 500);
                } else {
                    handler.postDelayed(() -> {
                        ((MainActivity)getActivity()).onProgressComplete();
                        dismiss();
                    }, 500);
                }
            }
        }, 500);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}