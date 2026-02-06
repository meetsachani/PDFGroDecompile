package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.ImageView;
import com.artifex.sonui.AppNUIActivity;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class ViewOfficeActivity extends AppNUIActivity {
    public static final /* synthetic */ int o0000OOO = 0;

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = getResources().getConfiguration().orientation;
        if (i == 1) {
            getWindow().setSoftInputMode(16);
        } else if (i == 2) {
            getWindow().setSoftInputMode(48);
        }
    }

    public final void onCreate(Bundle bundle) {
        StatusbarColorUpdate(getColor(R.color.color_app_white));
        try {
            super.onCreate(bundle);
            HISPj7KHQ7.OooO0Oo(R.string.screen_view_office, this);
            ImageView imageView = (ImageView) findViewById(R.id.img_back);
            if (imageView != null) {
                hideKeyboard(this);
                imageView.setOnClickListener(new cWbN6pumKk(this, 28));
            }
            Intent intent = getIntent();
            if (intent != null && intent.hasExtra("ID")) {
                intent.getLongExtra("ID", 0);
            }
            if (intent != null && intent.getData() != null && intent.getData().getPath() != null && !intent.getData().getPath().isEmpty()) {
                String stringExtra = intent.getStringExtra("KEY_SELECTED_FILE_URI");
                if (stringExtra != null) {
                    stringExtra.substring(stringExtra.lastIndexOf("."));
                }
                getWindow().setStatusBarColor(Wja3o2vx62.getColor(getApplicationContext(), R.color.document_view_toolbar_color));
            }
        } catch (Exception e) {
            C8255OooO0o0.OooOOO0(e.getMessage(), "msg");
        }
    }
}
