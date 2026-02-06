package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.example.basemodule.utils.shimmer.AutoZoomRippleButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7063OooOoO0;
import oOOO0O0O.o0oooOoO.OooOo;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.OooO0OO;
import oOOO0O0O.oO0OOoo0.C7890Wja3o2vx62;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OverlayPermissionActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @NotNull
    private final C7890Wja3o2vx62 callSettingPermissionHelper = new C7890Wja3o2vx62(this, new Oooo000(this, 12), new C7053OooOOOO(14));
    @Nullable
    private OooO0OO mBinding;
    @Nullable
    private cWbN6pumKk permissionManager;

    public static final void OooO0o0(OverlayPermissionActivity overlayPermissionActivity) {
        overlayPermissionActivity.callSettingPermissionHelper.cWbN6pumKk();
    }

    public final void OooO0o(int i) {
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(i, this));
        this.callSettingPermissionHelper.OyIbF7L6XB(R.string.screen_overlay_permissions);
        cWbN6pumKk cwbn6pumkk = this.permissionManager;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooO0O0(this, new C3471R7N8DF4OVS(this, 4));
        }
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r15v14, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        View decorView;
        super.onCreate(bundle);
        StatusbarColorUpdate(R.color.white);
        Window window = getWindow();
        if (!(window == null || (decorView = window.getDecorView()) == null)) {
            decorView.setSystemUiVisibility(1280);
        }
        getWindow().setStatusBarColor(0);
        getWindow().setFlags(512, 256);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            WindowInsetsController OooO00o = getWindow().getInsetsController();
            if (OooO00o != null) {
                OooO00o.hide(WindowInsets.Type.navigationBars());
                OooO00o.setSystemBarsBehavior(2);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(4866);
        }
        if (i >= 30) {
            WindowInsetsController OooO00o2 = getWindow().getInsetsController();
            if (OooO00o2 != null) {
                if ((getResources().getConfiguration().uiMode & 48) == 32) {
                    OooO00o2.setSystemBarsAppearance(0, 8);
                } else {
                    OooO00o2.setSystemBarsAppearance(8, 8);
                }
            }
        } else {
            View decorView2 = getWindow().getDecorView();
            C8255OooO0o0.OooOO0o(decorView2, "getDecorView(...)");
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
        HISPj7KHQ7.OooO0Oo(R.string.screen_overlay_permission, this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_overlay_permission, (ViewGroup) null, false);
        int i2 = R.id.appCompatImageView2;
        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appCompatImageView2, inflate)) != null) {
            i2 = R.id.btnContinue;
            AutoZoomRippleButton autoZoomRippleButton = (AutoZoomRippleButton) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnContinue, inflate);
            if (autoZoomRippleButton != null) {
                i2 = R.id.btnLater;
                AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnLater, inflate);
                if (appCompatImageView != null) {
                    i2 = R.id.conAllowAccess;
                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conAllowAccess, inflate)) != null) {
                        i2 = R.id.conPermissionCard;
                        ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conPermissionCard, inflate);
                        if (constraintLayout != null) {
                            i2 = R.id.hand_lottie;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.hand_lottie, inflate);
                            if (lottieAnimationView != null) {
                                i2 = R.id.imgPermissionCard;
                                if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgPermissionCard, inflate)) != null) {
                                    i2 = R.id.llBenefits;
                                    if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.llBenefits, inflate)) != null) {
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate;
                                        i2 = R.id.tvAllowPermissionSwitch;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAllowPermissionSwitch, inflate);
                                        if (appCompatTextView != null) {
                                            i2 = R.id.tvInstruction;
                                            if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvInstruction, inflate)) != null) {
                                                i2 = R.id.tvPermissionTitle;
                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPermissionTitle, inflate)) != null) {
                                                    i2 = R.id.view;
                                                    View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.view, inflate);
                                                    if (OooOO0o != null) {
                                                        i2 = R.id.viewDot;
                                                        View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.viewDot, inflate);
                                                        if (OooOO0o2 != null) {
                                                            i2 = R.id.viewDot2;
                                                            View OooOO0o3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.viewDot2, inflate);
                                                            if (OooOO0o3 != null) {
                                                                OooO0OO oooO0OO = new OooO0OO(constraintLayout2, autoZoomRippleButton, appCompatImageView, constraintLayout, lottieAnimationView, appCompatTextView, OooOO0o, OooOO0o2, OooOO0o3);
                                                                this.mBinding = oooO0OO;
                                                                setContentView((View) oooO0OO.HISPj7KHQ7());
                                                                ? obj = new Object();
                                                                this.permissionManager = obj;
                                                                obj.cWbN6pumKk(this);
                                                                OooO0OO oooO0OO2 = this.mBinding;
                                                                if (oooO0OO2 != null) {
                                                                    oooO0OO2.BsUTWEAMAI.getViewTreeObserver().addOnGlobalLayoutListener(new C7063OooOoO0(oooO0OO2, this, 0));
                                                                }
                                                                OooO0OO oooO0OO3 = this.mBinding;
                                                                if (oooO0OO3 != null) {
                                                                    LottieAnimationView lottieAnimationView2 = oooO0OO3.DxDJysLV5r;
                                                                    C8255OooO0o0.OooOO0o(lottieAnimationView2, "handLottie");
                                                                    lottieAnimationView2.setVisibility(0);
                                                                    C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView2, this, "permission_hand_animation", R.drawable.ic_permission_lottie_btn, true);
                                                                }
                                                                OooO0OO oooO0OO4 = this.mBinding;
                                                                if (oooO0OO4 != null) {
                                                                    C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new OooOo(this, 0), 3);
                                                                    AutoZoomRippleButton autoZoomRippleButton2 = oooO0OO4.HISPj7KHQ7;
                                                                    C8255OooO0o0.OooOO0o(autoZoomRippleButton2, "btnContinue");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(autoZoomRippleButton2, new OooOo(this, 1));
                                                                    if (!C8337OooOOo0.o00Oo0(Build.MANUFACTURER, "samsung", true)) {
                                                                        ConstraintLayout constraintLayout3 = oooO0OO4.eyd3OXAZgV;
                                                                        C8255OooO0o0.OooOO0o(constraintLayout3, "conPermissionCard");
                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout3, new OooOo(this, 2));
                                                                    }
                                                                    AppCompatImageView appCompatImageView2 = oooO0OO4.Wja3o2vx62;
                                                                    C8255OooO0o0.OooOO0o(appCompatImageView2, "btnLater");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new OooOo(this, 3));
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
