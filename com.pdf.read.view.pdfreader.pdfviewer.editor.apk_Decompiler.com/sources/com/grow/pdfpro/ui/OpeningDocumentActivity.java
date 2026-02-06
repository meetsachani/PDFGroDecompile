package com.grow.pdfpro.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.grow.pdfpro.listener.OpeningDocumentListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOoO.C6393DxDJysLV5r;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OpeningDocumentActivity extends AppCompatActivity {
    /* access modifiers changed from: private */
    @Nullable
    public static OpeningDocumentListener callback;
    public static final /* synthetic */ int o0000OO = 0;
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());
    @Nullable
    private C6393DxDJysLV5r mBinding;
    @Nullable
    private Runnable runnable;

    public static void OooO0Oo(OpeningDocumentActivity openingDocumentActivity) {
        OpeningDocumentListener openingDocumentListener = callback;
        if (openingDocumentListener != null) {
            openingDocumentListener.onIntroduceCompleted();
        }
        openingDocumentActivity.finish();
    }

    public final void onCreate(Bundle bundle) {
        LottieAnimationView lottieAnimationView;
        super.onCreate(bundle);
        boolean z = false;
        View inflate = getLayoutInflater().inflate(R.layout.activity_opening_document, (ViewGroup) null, false);
        int i = R.id.lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.lottieAnimationView, inflate);
        if (lottieAnimationView2 != null) {
            i = R.id.textContent;
            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.textContent, inflate)) != null) {
                C6393DxDJysLV5r dxDJysLV5r = new C6393DxDJysLV5r((ConstraintLayout) inflate, lottieAnimationView2);
                this.mBinding = dxDJysLV5r;
                setContentView((View) dxDJysLV5r.HISPj7KHQ7());
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_opening_document, this);
                C6393DxDJysLV5r dxDJysLV5r2 = this.mBinding;
                if (!(dxDJysLV5r2 == null || (lottieAnimationView = dxDJysLV5r2.HISPj7KHQ7) == null)) {
                    C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this, "document", R.drawable.img_document, true);
                }
                String string = getResources().getString(R.string.screen_opening_document);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                Intent intent = getIntent();
                if (intent != null) {
                    z = intent.getBooleanExtra("PRELOAD_GEN_INT", false);
                }
                eyd3OXAZgV.OyIbF7L6XB(this, string, "gen", z, 16);
                C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new oOOO0O0O.o.HISPj7KHQ7(23), 3);
                if (this.runnable == null) {
                    C4299cWbN6pumKk cwbn6pumkk = new C4299cWbN6pumKk(this, 25);
                    this.runnable = cwbn6pumkk;
                    this.handler.postDelayed(cwbn6pumkk, 1500);
                    return;
                }
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        Runnable runnable2 = this.runnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
        this.runnable = null;
        callback = null;
        this.mBinding = null;
    }
}
