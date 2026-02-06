package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0oOo0OO.C6354cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.o0oooOoO.C7062OooOoO;
import oOOO0O0O.o0oooOoO.C7064OooOoOO;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.C7215OooO0Oo;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PermissionActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @NotNull
    private String allPDFReaderLabel = "";
    @NotNull
    private String fullPerDescription = "";
    @Nullable
    private C7215OooO0Oo mBinding;
    @Nullable
    private DxDJysLV5r paywallLauncher;
    @NotNull
    private cWbN6pumKk permissionManager = new Object();

    public static final void OooO0o0(PermissionActivity permissionActivity) {
        permissionActivity.getClass();
        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
        if (preferenceHolder.isSubscribed(permissionActivity) || !permissionActivity.getIntent().getBooleanExtra(C3607eyd3OXAZgV.OooOo0o(R.string.key_need_to_show_paywall, permissionActivity), false) || !eyd3OXAZgV.BsUTWEAMAI().OooO(Integer.valueOf((int) preferenceHolder.getSessionCount(permissionActivity)))) {
            SplashAdController.showSplashInterstitialAd$default(SplashAdController.INSTANCE, permissionActivity, true, (String) null, new C7064OooOoOO(permissionActivity, 0), 4, (Object) null);
            return;
        }
        DxDJysLV5r dxDJysLV5r = permissionActivity.paywallLauncher;
        if (HISPj7KHQ7.eyd3OXAZgV(permissionActivity)) {
            Intent intent = new Intent(permissionActivity, PaywallActivity.class);
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            } else {
                permissionActivity.startActivity(intent);
            }
        }
    }

    public final void OooO0o(int i) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(i, this));
        this.permissionManager.OooO0OO(this, new C3471R7N8DF4OVS(this, 5), false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006b, code lost:
        if (oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1 != null ? r1.getAction() : null, "android.intent.action.VIEW") != false) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO() {
        /*
            r7 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity> r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity.class
            r0.<init>(r7, r1)
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x0044
            android.content.Intent r1 = r7.getIntent()
            r2 = 2131952561(0x7f1303b1, float:1.9541568E38)
            java.lang.String r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r7)
            java.lang.String r1 = r1.getStringExtra(r3)
            android.content.Intent r3 = r7.getIntent()
            r4 = 2131952560(0x7f1303b0, float:1.9541566E38)
            java.lang.String r5 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r4, r7)
            java.lang.String r3 = r3.getStringExtra(r5)
            r5 = 0
            java.lang.String r6 = "true"
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r1, r6, r5)
            if (r1 == 0) goto L_0x0044
            if (r3 == 0) goto L_0x0044
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r2, r7)
            r0.putExtra(r1, r6)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r4, r7)
            r0.putExtra(r1, r3)
        L_0x0044:
            android.content.Intent r1 = r7.getIntent()
            r2 = 0
            if (r1 == 0) goto L_0x0050
            java.lang.String r1 = r1.getAction()
            goto L_0x0051
        L_0x0050:
            r1 = r2
        L_0x0051:
            java.lang.String r3 = "android.intent.action.CREATE_SHORTCUT"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 != 0) goto L_0x006d
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x0064
            java.lang.String r1 = r1.getAction()
            goto L_0x0065
        L_0x0064:
            r1 = r2
        L_0x0065:
            java.lang.String r3 = "android.intent.action.VIEW"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a3
        L_0x006d:
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x0078
            java.lang.String r1 = r1.getAction()
            goto L_0x0079
        L_0x0078:
            r1 = r2
        L_0x0079:
            r0.setAction(r1)
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x0086
            android.net.Uri r2 = r1.getData()
        L_0x0086:
            r0.setData(r2)
            android.content.Intent r1 = r7.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_URI"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
            android.content.Intent r1 = r7.getIntent()
            java.lang.String r2 = "KEY_SELECTED_FILE_NAME"
            java.lang.String r1 = r1.getStringExtra(r2)
            r0.putExtra(r2, r1)
        L_0x00a3:
            r7.startActivity(r0)
            r7.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity.OooO0oO():void");
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        super.onCreate(bundle);
        androidx.activity.eyd3OXAZgV.HISPj7KHQ7(this);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_permission, this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_permission, (ViewGroup) null, false);
        int i = R.id.btnContinue;
        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnContinue, inflate);
        if (appCompatTextView != null) {
            i = R.id.conAllowAccess;
            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conAllowAccess, inflate)) != null) {
                i = R.id.conPermissionCard;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conPermissionCard, inflate);
                if (constraintLayout2 != null) {
                    i = R.id.fl_native;
                    FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_native, inflate);
                    if (frameLayout != null) {
                        i = R.id.hand_lottie;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.hand_lottie, inflate);
                        if (lottieAnimationView != null) {
                            i = R.id.imgPermissionCard;
                            if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgPermissionCard, inflate)) != null) {
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate;
                                i = R.id.tvPermissionDesc;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPermissionDesc, inflate);
                                if (appCompatTextView2 != null) {
                                    i = R.id.tvPermissionTitle;
                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPermissionTitle, inflate)) != null) {
                                        C7215OooO0Oo oooO0Oo = new C7215OooO0Oo(constraintLayout3, appCompatTextView, constraintLayout2, frameLayout, lottieAnimationView, constraintLayout3, appCompatTextView2);
                                        this.mBinding = oooO0Oo;
                                        setContentView((View) oooO0Oo.HISPj7KHQ7());
                                        C7215OooO0Oo oooO0Oo2 = this.mBinding;
                                        if (!(oooO0Oo2 == null || (constraintLayout = oooO0Oo2.BsUTWEAMAI) == null)) {
                                            C7044OooO0o oooO0o = new C7044OooO0o(3);
                                            int i2 = C1550OoooOo0.HISPj7KHQ7;
                                            C1545OoooO00.OooO0Oo(constraintLayout, oooO0o);
                                        }
                                        this.permissionManager.cWbN6pumKk(this);
                                        this.paywallLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C4762BsUTWEAMAI(this, 19));
                                        C7215OooO0Oo oooO0Oo3 = this.mBinding;
                                        if (oooO0Oo3 != null) {
                                            LottieAnimationView lottieAnimationView2 = oooO0Oo3.DxDJysLV5r;
                                            C8255OooO0o0.OooOO0o(lottieAnimationView2, "handLottie");
                                            lottieAnimationView2.setVisibility(0);
                                            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView2, this, "permission_hand_animation", R.drawable.ic_permission_lottie_btn, true);
                                        }
                                        String string = getString(R.string.app_name_label);
                                        this.allPDFReaderLabel = string;
                                        this.fullPerDescription = getString(R.string.permission_description, new Object[]{string});
                                        SpannableString spannableString = new SpannableString(this.fullPerDescription);
                                        int o00000Oo = OooOO0.o00000Oo(this.fullPerDescription, this.allPDFReaderLabel, 0, false, 6);
                                        int length = this.allPDFReaderLabel.length() + o00000Oo;
                                        spannableString.setSpan(new ForegroundColorSpan(Wja3o2vx62.getColor(this, R.color.onboard_sub_title_color)), 0, this.fullPerDescription.length(), 33);
                                        spannableString.setSpan(new ForegroundColorSpan(Wja3o2vx62.getColor(this, R.color.app_color)), o00000Oo, length, 33);
                                        spannableString.setSpan(new C6354cWbN6pumKk(this, 2), o00000Oo, length, 33);
                                        C7215OooO0Oo oooO0Oo4 = this.mBinding;
                                        if (oooO0Oo4 != null) {
                                            AppCompatTextView appCompatTextView3 = oooO0Oo4.R7N8DF4OVS;
                                            appCompatTextView3.setText(spannableString);
                                            appCompatTextView3.setMovementMethod(LinkMovementMethod.getInstance());
                                            appCompatTextView3.setHighlightColor(0);
                                        }
                                        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new oOOO0O0O.o.HISPj7KHQ7(27), 3);
                                        C7215OooO0Oo oooO0Oo5 = this.mBinding;
                                        if (oooO0Oo5 != null) {
                                            AppCompatTextView appCompatTextView4 = oooO0Oo5.HISPj7KHQ7;
                                            C8255OooO0o0.OooOO0o(appCompatTextView4, "btnContinue");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView4, new C7062OooOoO(this, 0));
                                            ConstraintLayout constraintLayout4 = oooO0Oo5.Wja3o2vx62;
                                            C8255OooO0o0.OooOO0o(constraintLayout4, "conPermissionCard");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C7062OooOoO(this, 1));
                                        }
                                        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
                                        PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                                        if (!preferenceHolder.isSubscribed(this) && preferenceHolder.getAppOpenDayCount(this) == 1 && preferenceHolder.getSessionCount(this) == 1) {
                                            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.R7N8DF4OVS(this, "gen", HISPj7KHQ7.getControl().getHomeScreen().getShowOpenAdAfterPermission(), new ArrayList());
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.paywallLauncher = null;
    }
}
