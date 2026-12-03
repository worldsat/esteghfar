package com.jamali.esteghfar70.Kernel.Helper;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;

import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.bumptech.glide.Glide;
import com.jamali.esteghfar70.R;


public class alertWaiting {

    private Context context;

    public alertWaiting(Context context) {
        this.context = context;
    }

    public MaterialDialog Waiting() {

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
}
