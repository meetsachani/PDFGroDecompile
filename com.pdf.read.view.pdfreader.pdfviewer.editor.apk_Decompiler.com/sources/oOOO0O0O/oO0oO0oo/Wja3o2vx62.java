package oOOO0O0O.oO0OO0OO;

import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oooOoO.C7063OooOoO0;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO000Ooo.OooOOO0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Wja3o2vx62 extends C7134Wja3o2vx62 {
    @NotNull
    private final String actName;
    /* access modifiers changed from: private */
    @NotNull
    public final AppCompatActivity activity;
    @Nullable
    private AnimatorSet animatorSet;
    private final boolean isFromSettings = true;
    @NotNull
    private final Function1<Boolean, Unit> onClickSuccess;
    @NotNull
    private final Function0<Unit> onDismiss;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(AppCompatActivity appCompatActivity, String str, Function1 function1, Function0 function0) {
        super(appCompatActivity);
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        C8255OooO0o0.OooOOO0(function0, "onDismiss");
        this.activity = appCompatActivity;
        this.actName = str;
        this.onClickSuccess = function1;
        this.onDismiss = function0;
    }

    public static void OooO(OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62) {
        ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
        if (constraintLayout.getWidth() > 0) {
            ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
            if (constraintLayout2.getWidth() > 0) {
                AppCompatActivity appCompatActivity = wja3o2vx62.activity;
                C8255OooO0o0.OooOO0o(constraintLayout, "conSlideEffect");
                wja3o2vx62.animatorSet = oOOO0O0O.oO0000O.Wja3o2vx62.OooO00o(appCompatActivity, constraintLayout, constraintLayout2);
                return;
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new HISPj7KHQ7(oooOOO0, wja3o2vx62, 1), 100);
    }

    public static void OooO0oo(OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62) {
        ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
        if (constraintLayout.getWidth() > 0) {
            ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
            if (constraintLayout2.getWidth() > 0) {
                AppCompatActivity appCompatActivity = wja3o2vx62.activity;
                C8255OooO0o0.OooOO0o(constraintLayout, "conSlideEffect");
                wja3o2vx62.animatorSet = oOOO0O0O.oO0000O.Wja3o2vx62.OooO00o(appCompatActivity, constraintLayout, constraintLayout2);
            }
        }
    }

    public static Unit OooOO0(Wja3o2vx62 wja3o2vx62, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        AppCompatActivity appCompatActivity = wja3o2vx62.activity;
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_caller_pd_, appCompatActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_setup_now, appCompatActivity)));
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        wja3o2vx62.dismiss();
        wja3o2vx62.onClickSuccess.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static void OooOO0O(Wja3o2vx62 wja3o2vx62) {
        AnimatorSet animatorSet2 = wja3o2vx62.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        wja3o2vx62.animatorSet = null;
        OooOOO0 oooOOO0 = (OooOOO0) wja3o2vx62.OooO0o();
        if (oooOOO0 != null) {
            ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
            constraintLayout.setClickable(false);
            constraintLayout.setFocusable(false);
            oooOOO0.DxDJysLV5r.setClickable(false);
            if (constraintLayout.getVisibility() == 0) {
                ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(constraintLayout2, "conAllowPermission");
                if (constraintLayout2.getVisibility() == 0) {
                    constraintLayout.post(new HISPj7KHQ7(oooOOO0, wja3o2vx62, 0));
                }
            }
        }
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        return OooOOO0.eyd3OXAZgV(getLayoutInflater());
    }

    public final void onBackPressed() {
        super.onBackPressed();
        this.onDismiss.invoke();
        if (this.isFromSettings) {
            dismiss();
        }
    }

    public final void onCreate(Bundle bundle) {
        ConstraintLayout HISPj7KHQ7;
        ConstraintLayout HISPj7KHQ72;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setDimAmount(0.5f);
        }
        OooOOO0 oooOOO0 = (OooOOO0) OooO0o();
        if (!(oooOOO0 == null || (HISPj7KHQ72 = oooOOO0.HISPj7KHQ7()) == null)) {
            Window window2 = getWindow();
            if (window2 != null) {
                C8064SJowARcXwM.DxDJysLV5r(HISPj7KHQ72, window2);
            }
            View findViewById = findViewById(R.id.design_bottom_sheet);
            if (findViewById != null) {
                BottomSheetBehavior Oooo0 = BottomSheetBehavior.Oooo0(findViewById);
                C8255OooO0o0.OooOO0o(Oooo0, "from(...)");
                Oooo0.OoooO(3);
                Oooo0.OoooO0O();
                Oooo0.Oooo();
                Oooo0.OoooO0(0);
            }
        }
        OooOOO0 oooOOO02 = (OooOOO0) OooO0o();
        if (oooOOO02 != null) {
            LottieAnimationView lottieAnimationView = oooOOO02.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(lottieAnimationView, "handLottie");
            lottieAnimationView.setVisibility(0);
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this.activity, "permission_hand_animation", R.drawable.ic_permission_lottie_btn, true);
        }
        OooOOO0 oooOOO03 = (OooOOO0) OooO0o();
        if (oooOOO03 != null) {
            oooOOO03.BsUTWEAMAI.getViewTreeObserver().addOnGlobalLayoutListener(new C7063OooOoO0(oooOOO03, this, 2));
        }
        OooOOO0 oooOOO04 = (OooOOO0) OooO0o();
        if (oooOOO04 != null) {
            AppCompatTextView appCompatTextView = oooOOO04.cWbN6pumKk;
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvPaywallContinue");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new eyd3OXAZgV(this, 27));
        }
        OooOOO0 oooOOO05 = (OooOOO0) OooO0o();
        if (oooOOO05 != null && (HISPj7KHQ7 = oooOOO05.HISPj7KHQ7()) != null) {
            HISPj7KHQ7.post(new C6600OooOo00((Object) this, 20));
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.onDismiss.invoke();
    }
}
