package com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.login.widget.ToolTipPopup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import oOOO0O0O.o00ooOO.C3380OooO0OO;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0000oo.C7194HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuideActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private Handler dialogDismissHandler;
    @NotNull
    private Runnable dialogDismissRunnable = new C6600OooOo00((Object) this, 14);
    @Nullable
    private C7194HISPj7KHQ7 guideAnimeDialog;

    public static void OooO0o0(GuideActivity guideActivity) {
        C7194HISPj7KHQ7 hISPj7KHQ7;
        C7194HISPj7KHQ7 hISPj7KHQ72;
        if (!guideActivity.isFinishing() && (hISPj7KHQ7 = guideActivity.guideAnimeDialog) != null && hISPj7KHQ7.isShowing() && (hISPj7KHQ72 = guideActivity.guideAnimeDialog) != null) {
            hISPj7KHQ72.dismiss();
        }
    }

    public final void onCreate(Bundle bundle) {
        C7194HISPj7KHQ7 hISPj7KHQ7;
        super.onCreate(bundle);
        setContentView((int) R.layout.activity_guide);
        getWindow().setFlags(1024, 1024);
        C7194HISPj7KHQ7 hISPj7KHQ72 = new C7194HISPj7KHQ7(this, getIntent().getIntExtra("guide_type", 0));
        this.guideAnimeDialog = hISPj7KHQ72;
        hISPj7KHQ72.setCanceledOnTouchOutside(true);
        C7194HISPj7KHQ7 hISPj7KHQ73 = this.guideAnimeDialog;
        if (hISPj7KHQ73 != null) {
            hISPj7KHQ73.setCancelable(true);
        }
        C7194HISPj7KHQ7 hISPj7KHQ74 = this.guideAnimeDialog;
        if (hISPj7KHQ74 != null) {
            hISPj7KHQ74.setOnDismissListener(new C3380OooO0OO(this, 3));
        }
        if (!isFinishing() && (hISPj7KHQ7 = this.guideAnimeDialog) != null) {
            hISPj7KHQ7.show();
        }
        this.dialogDismissHandler = new Handler(Looper.getMainLooper());
        if (getIntent().getIntExtra("guide_type", 0) == 0) {
            Handler handler = this.dialogDismissHandler;
            if (handler != null) {
                handler.postDelayed(this.dialogDismissRunnable, 3000);
                return;
            }
            return;
        }
        Handler handler2 = this.dialogDismissHandler;
        if (handler2 != null) {
            handler2.postDelayed(this.dialogDismissRunnable, ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
        }
    }

    public final void onStop() {
        C7194HISPj7KHQ7 hISPj7KHQ7;
        C7194HISPj7KHQ7 hISPj7KHQ72;
        super.onStop();
        if (!isFinishing() && (hISPj7KHQ7 = this.guideAnimeDialog) != null && hISPj7KHQ7.isShowing() && (hISPj7KHQ72 = this.guideAnimeDialog) != null) {
            hISPj7KHQ72.dismiss();
        }
        Handler handler = this.dialogDismissHandler;
        if (handler != null) {
            handler.removeCallbacks(this.dialogDismissRunnable);
        }
        this.dialogDismissHandler = null;
    }
}
