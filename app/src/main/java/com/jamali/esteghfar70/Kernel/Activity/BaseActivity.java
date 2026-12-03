package com.jamali.esteghfar70.Kernel.Activity;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.bumptech.glide.Glide;
import com.jamali.esteghfar70.Kernel.Controller.Controller;
import com.jamali.esteghfar70.Kernel.Controller.Module.SnakBar.SnakBar;
import com.jamali.esteghfar70.Kernel.Helper.ExceptionHandler;
import com.jamali.esteghfar70.Kernel.Helper.ListBuilder;
import com.jamali.esteghfar70.R;

import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseActivity extends AppCompatActivity {

    public static final String TAG = "moh3n";

    {
        Thread.setDefaultUncaughtExceptionHandler(new ExceptionHandler(this));
    }

    public static String getCurrentTimeStamp(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd_HH:mm:ss").format(date);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_base);
    }

    @Override
    public void onContentChanged() {
        super.onContentChanged();
        applySystemBarInsets(this);
    }

    public static void applySystemBarInsets(AppCompatActivity activity) {
        View contentView = activity.findViewById(android.R.id.content);
        if (contentView == null) {
            return;
        }

        contentView.setBackgroundColor(Color.BLACK);

        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(activity.getWindow(), activity.getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);

        ViewCompat.setOnApplyWindowInsetsListener(contentView, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
            );
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(contentView);
    }

    public MaterialDialog alertWaiting(Context context) {

        MaterialDialog waiting_dialog = new MaterialDialog(context, MaterialDialog.getDEFAULT_BEHAVIOR())
                .noAutoDismiss();
        DialogCustomViewExtKt.customView(waiting_dialog, R.layout.alert_waiting, null, false, false, false, false);
        waiting_dialog.getDialogBehavior().setBackgroundColor(
                waiting_dialog.getView(),
                Color.parseColor("#01000000"),
                0f
        );

        ImageView loading_circle = (ImageView) waiting_dialog.findViewById(R.id.loading_circle_alert);

        Glide.with(context)
                .load(R.mipmap.loading)
                .into(loading_circle);
        return waiting_dialog;
    }

    protected <T extends BaseActivity> T getActivity() {
        return (T) this;
    }

    public void SnakBar(String str) {
        SnakBar snakBar = new SnakBar();
        snakBar.snakShow(BaseActivity.this, str);
    }

    public Controller controller() {

        return new Controller(BaseActivity.this);
    }


    public ListBuilder listBuilder() {
        return new ListBuilder(BaseActivity.this);
    }
}
