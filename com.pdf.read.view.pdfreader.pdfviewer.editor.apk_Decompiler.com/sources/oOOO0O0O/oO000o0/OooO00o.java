package oOOO0O0O.oO000o0;

import android.animation.AnimatorSet;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7063OooOoO0;
import oOOO0O0O.o0oooOoO.C7065OooOoo;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO0000O.Wja3o2vx62;
import oOOO0O0O.oO000Ooo.OooOOO0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO00o extends C7134Wja3o2vx62 {
    @NotNull
    private final String actName;
    /* access modifiers changed from: private */
    @NotNull
    public final AppCompatActivity activity;
    @Nullable
    private AnimatorSet animatorSet;
    @NotNull
    private final Function1<Boolean, Unit> onClickSuccess;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO00o(AppCompatActivity appCompatActivity, String str, C7065OooOoo oooOoo) {
        super(appCompatActivity);
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        this.activity = appCompatActivity;
        this.actName = str;
        this.onClickSuccess = oooOoo;
    }

    public static void OooO(OooOOO0 oooOOO0, OooO00o oooO00o) {
        ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
        if (constraintLayout.getWidth() > 0) {
            ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
            if (constraintLayout2.getWidth() > 0) {
                AppCompatActivity appCompatActivity = oooO00o.activity;
                C8255OooO0o0.OooOO0o(constraintLayout, "conSlideEffect");
                oooO00o.animatorSet = Wja3o2vx62.OooO00o(appCompatActivity, constraintLayout, constraintLayout2);
                return;
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new OyIbF7L6XB(oooOOO0, oooO00o, 2), 100);
    }

    public static void OooO0oo(OooOOO0 oooOOO0, OooO00o oooO00o) {
        ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
        if (constraintLayout.getWidth() > 0) {
            ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
            if (constraintLayout2.getWidth() > 0) {
                AppCompatActivity appCompatActivity = oooO00o.activity;
                C8255OooO0o0.OooOO0o(constraintLayout, "conSlideEffect");
                oooO00o.animatorSet = Wja3o2vx62.OooO00o(appCompatActivity, constraintLayout, constraintLayout2);
            }
        }
    }

    public static Unit OooOO0(OooO00o oooO00o, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        AppCompatActivity appCompatActivity = oooO00o.activity;
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_install_uninstall_monit, appCompatActivity);
        String OooOo0o2 = C3607eyd3OXAZgV.OooOo0o(R.string.event_key_setup_now, appCompatActivity);
        HISPj7KHQ7.OooO0o((Bundle) null, OooOo0o + "_" + OooOo0o2);
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        oooO00o.dismiss();
        oooO00o.onClickSuccess.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static void OooOO0o(Window window) {
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(80);
        window.setDimAmount(0.5f);
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        return OooOOO0.eyd3OXAZgV(getLayoutInflater());
    }

    public final void OooOOO() {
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

    public final void OooOOO0() {
        OooOOO0 oooOOO0 = (OooOOO0) OooO0o();
        if (oooOOO0 != null) {
            LottieAnimationView lottieAnimationView = oooOOO0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(lottieAnimationView, "handLottie");
            lottieAnimationView.setVisibility(0);
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this.activity, "permission_hand_animation", R.drawable.ic_permission_lottie_btn, true);
        }
    }

    public final void OooOOOO() {
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        OooOOO0 oooOOO0 = (OooOOO0) OooO0o();
        if (oooOOO0 != null) {
            ConstraintLayout constraintLayout = oooOOO0.Wja3o2vx62;
            constraintLayout.setClickable(false);
            constraintLayout.setFocusable(false);
            oooOOO0.DxDJysLV5r.setClickable(false);
            if (constraintLayout.getVisibility() == 0) {
                ConstraintLayout constraintLayout2 = oooOOO0.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(constraintLayout2, "conAllowPermission");
                if (constraintLayout2.getVisibility() == 0) {
                    constraintLayout.post(new OyIbF7L6XB(oooOOO0, this, 1));
                }
            }
        }
    }

    public final void dismiss() {
        AnimatorSet animatorSet2 = this.animatorSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animatorSet = null;
        super.dismiss();
        OooO0oO((C2695HISPj7KHQ7) null);
        this.onClickSuccess.invoke(Boolean.FALSE);
    }

    public final void onBackPressed() {
        super.onBackPressed();
        dismiss();
        this.onClickSuccess.invoke(Boolean.FALSE);
    }

    public final void onCreate(Bundle bundle) {
        ConstraintLayout HISPj7KHQ7;
        ConstraintLayout HISPj7KHQ72;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            OooOO0o(window);
        }
        OooOOO0 oooOOO0 = (OooOOO0) OooO0o();
        if (!(oooOOO0 == null || (HISPj7KHQ72 = oooOOO0.HISPj7KHQ7()) == null)) {
            Window window2 = getWindow();
            if (window2 != null) {
                C8064SJowARcXwM.DxDJysLV5r(HISPj7KHQ72, window2);
            }
            OooOOO();
        }
        OooOOO0();
        OooOOO0 oooOOO02 = (OooOOO0) OooO0o();
        if (oooOOO02 != null) {
            ConstraintLayout constraintLayout = oooOOO02.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout, "conAllowPermission");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new eyd3OXAZgV(this, 26));
        }
        OooOOO0 oooOOO03 = (OooOOO0) OooO0o();
        if (oooOOO03 != null) {
            oooOOO03.BsUTWEAMAI.getViewTreeObserver().addOnGlobalLayoutListener(new C7063OooOoO0(oooOOO03, this, 1));
        }
        OooOOO0 oooOOO04 = (OooOOO0) OooO0o();
        if (oooOOO04 != null && (HISPj7KHQ7 = oooOOO04.HISPj7KHQ7()) != null) {
            HISPj7KHQ7.post(new SJowARcXwM(this, 0));
        }
    }

    public final void show() {
        OooOOO0 eyd3OXAZgV = OooOOO0.eyd3OXAZgV(getLayoutInflater());
        OooO0oO(eyd3OXAZgV);
        setContentView((View) eyd3OXAZgV.HISPj7KHQ7());
        Window window = getWindow();
        if (window != null) {
            OooOO0o(window);
        }
        eyd3OXAZgV.HISPj7KHQ7().post(new OyIbF7L6XB(eyd3OXAZgV, this));
        OooOOO0();
        OooOOO0 oooOOO0 = (OooOOO0) OooO0o();
        if (oooOOO0 != null) {
            ConstraintLayout constraintLayout = oooOOO0.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout, "conAllowPermission");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new eyd3OXAZgV(this, 26));
        }
        OooOOO0 oooOOO02 = (OooOOO0) OooO0o();
        if (oooOOO02 != null) {
            oooOOO02.BsUTWEAMAI.getViewTreeObserver().addOnGlobalLayoutListener(new C7063OooOoO0(oooOOO02, this, 1));
        }
        super.show();
        eyd3OXAZgV.HISPj7KHQ7().post(new SJowARcXwM(this, 1));
    }
}
