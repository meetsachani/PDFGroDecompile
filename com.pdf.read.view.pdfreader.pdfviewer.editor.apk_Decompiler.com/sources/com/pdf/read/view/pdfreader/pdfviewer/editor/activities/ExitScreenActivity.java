package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO000Ooo.DxDJysLV5r;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class ExitScreenActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private DxDJysLV5r binding;

    public static final void OooO0o0(ExitScreenActivity exitScreenActivity) {
        exitScreenActivity.getClass();
        if (HISPj7KHQ7.eyd3OXAZgV(exitScreenActivity)) {
            DxDJysLV5r dxDJysLV5r = exitScreenActivity.binding;
            if (dxDJysLV5r != null) {
                LottieAnimationView lottieAnimationView = dxDJysLV5r.Wja3o2vx62;
                C8255OooO0o0.OooOO0o(lottieAnimationView, "llLottieView");
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.OyIbF7L6XB();
                ConstraintLayout constraintLayout = dxDJysLV5r.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(constraintLayout, "conThankYou");
                constraintLayout.setVisibility(0);
                Wja3o2vx62.HISPj7KHQ7(new Oooo000(exitScreenActivity, 7));
                return;
            }
            return;
        }
        exitScreenActivity.finishAffinity();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_exit, this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_exit_screen, (ViewGroup) null, false);
        int i = R.id.conThankYou;
        ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conThankYou, inflate);
        if (constraintLayout != null) {
            i = R.id.ivThankYou;
            if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivThankYou, inflate)) != null) {
                i = R.id.llLottieView;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llLottieView, inflate);
                if (lottieAnimationView != null) {
                    i = R.id.llProgressView;
                    ProgressBar progressBar = (ProgressBar) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llProgressView, inflate);
                    if (progressBar != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvThankYou, inflate)) != null) {
                            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(constraintLayout2, constraintLayout, lottieAnimationView, progressBar);
                            this.binding = dxDJysLV5r;
                            setContentView((View) dxDJysLV5r.HISPj7KHQ7());
                            DxDJysLV5r dxDJysLV5r2 = this.binding;
                            if (dxDJysLV5r2 != null) {
                                int i2 = DeviceExtKt.HISPj7KHQ7;
                                ProgressBar progressBar2 = dxDJysLV5r2.eyd3OXAZgV;
                                C8255OooO0o0.OooOO0o(progressBar2, "llProgressView");
                                progressBar2.setVisibility(8);
                                LottieAnimationView lottieAnimationView2 = dxDJysLV5r2.Wja3o2vx62;
                                C8255OooO0o0.OooOO0o(lottieAnimationView2, "llLottieView");
                                lottieAnimationView2.setVisibility(0);
                                C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView2, this, "gif_exit_screen_loading", 0, true);
                                ConstraintLayout constraintLayout3 = dxDJysLV5r2.HISPj7KHQ7;
                                C8255OooO0o0.OooOO0o(constraintLayout3, "conThankYou");
                                constraintLayout3.setVisibility(8);
                            }
                            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7), (C9869SJowARcXwM) null, (CoroutineStart) null, new ExitScreenActivity$onCreate$2(this, (C9872eyd3OXAZgV<? super ExitScreenActivity$onCreate$2>) null), 3);
                            return;
                        }
                        i = R.id.tvThankYou;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
