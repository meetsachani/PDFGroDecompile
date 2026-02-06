package oOOO0O0O.oO000Ooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

public final class OooOOO0 implements C2695HISPj7KHQ7 {
    public final AppCompatTextView BsUTWEAMAI;
    public final AppCompatImageView DxDJysLV5r;
    public final ConstraintLayout HISPj7KHQ7;
    public final View OyIbF7L6XB;
    public final AppCompatTextView R7N8DF4OVS;
    public final View SJowARcXwM;
    public final ConstraintLayout Wja3o2vx62;
    public final AppCompatTextView cWbN6pumKk;
    public final LottieAnimationView eyd3OXAZgV;
    @NonNull
    private final ConstraintLayout rootView;

    public OooOOO0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LottieAnimationView lottieAnimationView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, View view, View view2) {
        this.rootView = constraintLayout;
        this.HISPj7KHQ7 = constraintLayout2;
        this.Wja3o2vx62 = constraintLayout3;
        this.eyd3OXAZgV = lottieAnimationView;
        this.DxDJysLV5r = appCompatImageView;
        this.BsUTWEAMAI = appCompatTextView;
        this.R7N8DF4OVS = appCompatTextView2;
        this.cWbN6pumKk = appCompatTextView3;
        this.SJowARcXwM = view;
        this.OyIbF7L6XB = view2;
    }

    public static OooOOO0 eyd3OXAZgV(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.dialog_install_uninstall_monitoring_permission, (ViewGroup) null, false);
        int i = R.id.conAllowAccess;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conAllowAccess, inflate)) != null) {
            i = R.id.conAllowPermission;
            ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conAllowPermission, inflate);
            if (constraintLayout != null) {
                i = R.id.conPermissionCard;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conPermissionCard, inflate)) != null) {
                    i = R.id.conSlideEffect;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conSlideEffect, inflate);
                    if (constraintLayout2 != null) {
                        i = R.id.hand_lottie;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.hand_lottie, inflate);
                        if (lottieAnimationView != null) {
                            i = R.id.imgPermissionCard;
                            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgPermissionCard, inflate)) != null) {
                                i = R.id.ivSlideEffect;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivSlideEffect, inflate);
                                if (appCompatImageView != null) {
                                    i = R.id.llBenefits;
                                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.llBenefits, inflate)) != null) {
                                        i = R.id.tvAllowPermissionSwitch;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvAllowPermissionSwitch, inflate);
                                        if (appCompatTextView != null) {
                                            i = R.id.tvNeverMissTitle;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvNeverMissTitle, inflate);
                                            if (appCompatTextView2 != null) {
                                                i = R.id.tvPaywallContinue;
                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvPaywallContinue, inflate);
                                                if (appCompatTextView3 != null) {
                                                    i = R.id.viewDot;
                                                    View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.viewDot, inflate);
                                                    if (OooOO0o != null) {
                                                        i = R.id.viewDot2;
                                                        View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.viewDot2, inflate);
                                                        if (OooOO0o2 != null) {
                                                            return new OooOOO0((ConstraintLayout) inflate, constraintLayout, constraintLayout2, lottieAnimationView, appCompatImageView, appCompatTextView, appCompatTextView2, appCompatTextView3, OooOO0o, OooOO0o2);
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final ConstraintLayout HISPj7KHQ7() {
        return this.rootView;
    }

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
