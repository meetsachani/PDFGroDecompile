package com.five_corp.ad;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.activity.eyd3OXAZgV;
import androidx.appcompat.app.AppCompatActivity;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o0OO0Ooo.R7N8DF4OVS;

public class AdReportDialogActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000OO = 0;

    public final void onCreate(Bundle bundle) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            eyd3OXAZgV.HISPj7KHQ7(this);
        }
        super.onCreate(bundle);
        if (i >= 34) {
            overrideActivityTransition(0, 0, 0);
            overrideActivityTransition(1, 0, 0);
        }
        if (getIntent().getBooleanExtra("is_fullscreen", true)) {
            Window window = getWindow();
            if (i >= 30) {
                window.getDecorView().getWindowInsetsController().hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                window.getInsetsController().setSystemBarsBehavior(2);
            } else {
                window.addFlags(1536);
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(2822);
                decorView.setOnSystemUiVisibilityChangeListener(new R7N8DF4OVS(window));
            }
        }
        if (SJowARcXwM.o0000OO0 == null) {
            SJowARcXwM.o0000OO0 = new Wja3o2vx62(23);
        }
        Wja3o2vx62 wja3o2vx62 = SJowARcXwM.o0000OO0;
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) wja3o2vx62.o0000OO;
        wja3o2vx62.o0000OO = null;
        wja3o2vx62.o0000OOO = null;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.a(this);
            return;
        }
        finish();
        if (i < 34) {
            overridePendingTransition(0, 0);
        }
    }

    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (SJowARcXwM.o0000OO0 == null) {
            SJowARcXwM.o0000OO0 = new Wja3o2vx62(23);
        }
        Wja3o2vx62 wja3o2vx62 = SJowARcXwM.o0000OO0;
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) wja3o2vx62.o0000OO;
        wja3o2vx62.o0000OO = null;
        wja3o2vx62.o0000OOO = null;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.a(this);
            return;
        }
        finish();
        if (Build.VERSION.SDK_INT < 34) {
            overridePendingTransition(0, 0);
        }
    }
}
