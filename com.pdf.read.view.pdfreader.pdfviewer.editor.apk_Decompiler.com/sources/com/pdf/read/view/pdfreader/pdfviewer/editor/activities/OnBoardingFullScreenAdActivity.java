package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.eyd3OXAZgV;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.imageview.ShapeableImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout;
import kotlin.Unit;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7055OooOOo;
import oOOO0O0O.o0oooOoO.C7057OooOOoo;
import oOOO0O0O.o0oooooo.C7167OooOOo;
import oOOO0O0O.oO000Ooo.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class OnBoardingFullScreenAdActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private CountDownTimer countDownTimer;
    /* access modifiers changed from: private */
    @Nullable
    public OooO0O0 mBinding;

    public static Unit OooO0Oo(OnBoardingFullScreenAdActivity onBoardingFullScreenAdActivity, OooOo00 oooOo00) {
        AppCompatImageView appCompatImageView;
        C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
        OooO0O0 oooO0O0 = onBoardingFullScreenAdActivity.mBinding;
        if (!(oooO0O0 == null || (appCompatImageView = oooO0O0.eyd3OXAZgV) == null || appCompatImageView.getVisibility() != 0)) {
            HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_full_s_ad_back, onBoardingFullScreenAdActivity));
            Intent intent = new Intent(onBoardingFullScreenAdActivity, OnBoardingTwoActivity.class);
            Unit unit = Unit.INSTANCE;
            onBoardingFullScreenAdActivity.startActivity(intent, (Bundle) null);
            onBoardingFullScreenAdActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(OnBoardingFullScreenAdActivity onBoardingFullScreenAdActivity, View view) {
        AppCompatImageView appCompatImageView;
        C8255OooO0o0.OooOOO0(view, "it");
        OooO0O0 oooO0O0 = onBoardingFullScreenAdActivity.mBinding;
        if (!(oooO0O0 == null || (appCompatImageView = oooO0O0.eyd3OXAZgV) == null || appCompatImageView.getVisibility() != 0)) {
            HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_ob_full_s_ad_skip, onBoardingFullScreenAdActivity));
            Intent intent = new Intent(onBoardingFullScreenAdActivity, OnBoardingTwoActivity.class);
            Unit unit = Unit.INSTANCE;
            onBoardingFullScreenAdActivity.startActivity(intent, (Bundle) null);
            onBoardingFullScreenAdActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public final void OooO0oO() {
        OooO0O0 oooO0O0 = this.mBinding;
        if (oooO0O0 != null) {
            AppCompatTextView appCompatTextView = oooO0O0.DxDJysLV5r;
            appCompatTextView.setText("Skip 0");
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvTimer");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView);
            AppCompatImageView appCompatImageView = oooO0O0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatImageView, "ivClose");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
        }
    }

    public final void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        super.onCreate(bundle);
        eyd3OXAZgV.HISPj7KHQ7(this);
        OooO0O0 eyd3OXAZgV = OooO0O0.eyd3OXAZgV(getLayoutInflater());
        this.mBinding = eyd3OXAZgV;
        setContentView((View) eyd3OXAZgV.HISPj7KHQ7());
        View findViewById = findViewById(R.id.main);
        C7044OooO0o oooO0o = new C7044OooO0o(2);
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1545OoooO00.OooO0Oo(findViewById, oooO0o);
        RCCommonDetailsModel eyd3OXAZgV2 = oOOO0O0O.o.eyd3OXAZgV.eyd3OXAZgV();
        int obFullAdAutoSkipTimer = eyd3OXAZgV2 != null ? eyd3OXAZgV2.getObFullAdAutoSkipTimer() : 0;
        if (obFullAdAutoSkipTimer > 0) {
            OooO0O0 oooO0O0 = this.mBinding;
            if (!(oooO0O0 == null || (appCompatTextView = oooO0O0.DxDJysLV5r) == null)) {
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView);
            }
            OooO0O0 oooO0O02 = this.mBinding;
            if (!(oooO0O02 == null || (appCompatImageView = oooO0O02.eyd3OXAZgV) == null)) {
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView);
            }
            this.countDownTimer = new C7057OooOOoo(this, ((long) obFullAdAutoSkipTimer) * 1000).start();
        } else {
            OooO0oO();
        }
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7055OooOOo(this, 0), 3);
        OooO0O0 oooO0O03 = this.mBinding;
        if (!(oooO0O03 == null || (constraintLayout2 = oooO0O03.HISPj7KHQ7) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout2);
        }
        OooO0O0 oooO0O04 = this.mBinding;
        if (!(oooO0O04 == null || (constraintLayout = oooO0O04.HISPj7KHQ7) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C7055OooOOo(this, 1));
        }
        AdsControlModel HISPj7KHQ7 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_ob_full_screen_ad, this);
        boolean fullScreenNativeEnabled = HISPj7KHQ7.getControl().getOnBoarding().getFullScreenNativeEnabled();
        View inflate = getLayoutInflater().inflate(R.layout.gnt_full_screen_native_template_view, (ViewGroup) null, false);
        int i2 = R.id.ad_icon;
        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ad_icon, inflate)) != null) {
            i2 = R.id.adLib_gnt_id_fl_media;
            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_fl_media, inflate);
            if (frameLayout != null) {
                i2 = R.id.adLib_gnt_id_img_blur_media;
                if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_blur_media, inflate)) != null) {
                    i2 = R.id.adLib_gnt_id_txt_cta;
                    if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                        i2 = R.id.adLib_gnt_id_txt_description;
                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate)) != null) {
                            i2 = R.id.adLib_gnt_id_txt_primary;
                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate)) != null) {
                                i2 = R.id.adLib_gnt_id_vg_adView_main;
                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_adView_main, inflate)) != null) {
                                    i2 = R.id.adLib_gnt_id_vg_shimmer_main;
                                    if (((ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_shimmer_main, inflate)) != null) {
                                        i2 = R.id.cl_media;
                                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cl_media, inflate)) != null) {
                                            i2 = R.id.shimmer_all_ad_data;
                                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmer_all_ad_data, inflate)) != null) {
                                                i2 = R.id.shimmer_body;
                                                View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmer_body, inflate);
                                                if (OooOO0o != null) {
                                                    i2 = R.id.shimmer_cta;
                                                    View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmer_cta, inflate);
                                                    if (OooOO0o2 != null) {
                                                        i2 = R.id.shimmer_icon;
                                                        if (((ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmer_icon, inflate)) != null) {
                                                            i2 = R.id.shimmer_primary;
                                                            View OooOO0o3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmer_primary, inflate);
                                                            if (OooOO0o3 != null) {
                                                                C7167OooOOo oooOOo = new C7167OooOOo((ConstraintLayout) inflate, frameLayout, OooOO0o, OooOO0o2, OooOO0o3);
                                                                Unit unit = Unit.INSTANCE;
                                                                ConstraintLayout HISPj7KHQ72 = oooOOo.HISPj7KHQ7();
                                                                C8255OooO0o0.OooOO0o(HISPj7KHQ72, "getRoot(...)");
                                                                OooO0O0 oooO0O05 = this.mBinding;
                                                                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(this, OooOo0o, "big_native", fullScreenNativeEnabled, HISPj7KHQ72, oooO0O05 != null ? oooO0O05.Wja3o2vx62 : null, false, EventKeys.ob_full_screen, "", new C7053OooOOOO(5), new C7053OooOOOO(6), new C7053OooOOOO(7), (Oooo000) null, 557264);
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

    public final void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer2 = this.countDownTimer;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        this.mBinding = null;
    }

    public final void onPause() {
        AppCompatImageView appCompatImageView;
        super.onPause();
        OooO0O0 oooO0O0 = this.mBinding;
        if (oooO0O0 != null && (appCompatImageView = oooO0O0.eyd3OXAZgV) != null && appCompatImageView.getVisibility() == 0) {
            OooO0oO();
        }
    }
}
