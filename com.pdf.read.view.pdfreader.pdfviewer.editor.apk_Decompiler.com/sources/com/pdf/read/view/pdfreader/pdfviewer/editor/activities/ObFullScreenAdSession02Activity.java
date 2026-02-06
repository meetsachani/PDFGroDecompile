package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.imageview.ShapeableImageView;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7054OooOOOo;
import oOOO0O0O.o0oooooo.C7169OooOOoo;
import oOOO0O0O.oO000Ooo.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class ObFullScreenAdSession02Activity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private OooO0O0 mBinding;

    public final void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        super.onCreate(bundle);
        OooO0O0 eyd3OXAZgV = OooO0O0.eyd3OXAZgV(getLayoutInflater());
        this.mBinding = eyd3OXAZgV;
        setContentView((View) eyd3OXAZgV.HISPj7KHQ7());
        HISPj7KHQ7.OooO0Oo(R.string.screen_ob_full_screen_02_ad, this);
        int color = Wja3o2vx62.getColor(this, R.color.color_app_white);
        getWindow().setStatusBarColor(color);
        if (C8275HISPj7KHQ7.OooOooO(color) == -13421773) {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8192);
        } else {
            getWindow().getDecorView().setSystemUiVisibility((getWindow().getDecorView().getSystemUiVisibility() | 8192) - 8192);
        }
        OooO0O0 oooO0O0 = this.mBinding;
        if (!(oooO0O0 == null || (constraintLayout = oooO0O0.HISPj7KHQ7) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
        }
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7054OooOOOo(this, 0), 3);
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        String string = getResources().getString(R.string.screen_ob_full_screen_02_ad);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        boolean fullScreenNativeEnabledSession02 = HISPj7KHQ7.getControl().getOnBoarding().getFullScreenNativeEnabledSession02();
        ObFullScreenAdSession02Activity$loadAds$1$1 obFullScreenAdSession02Activity$loadAds$1$1 = new ObFullScreenAdSession02Activity$loadAds$1$1(this);
        View inflate = getLayoutInflater().inflate(R.layout.gnt_full_screen_native_template_view_session_02, (ViewGroup) null, false);
        int i = R.id.adDescriptionShimmer;
        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adDescriptionShimmer, inflate);
        if (OooOO0o != null) {
            i = R.id.ad_icon;
            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ad_icon, inflate)) != null) {
                i = R.id.adImageShimmer;
                View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adImageShimmer, inflate);
                if (OooOO0o2 != null) {
                    i = R.id.adLayout;
                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLayout, inflate)) != null) {
                        i = R.id.adLayoutShimmer;
                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLayoutShimmer, inflate)) != null) {
                            i = R.id.adLib_gnt_id_fl_media;
                            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_fl_media, inflate);
                            if (frameLayout != null) {
                                i = R.id.adLib_gnt_id_img_icon;
                                if (((ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_icon, inflate)) != null) {
                                    i = R.id.adLib_gnt_id_txt_cta;
                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                                        i = R.id.adLib_gnt_id_txt_description;
                                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate)) != null) {
                                            i = R.id.adLib_gnt_id_txt_primary;
                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate)) != null) {
                                                i = R.id.adTitleShimmer;
                                                View OooOO0o3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adTitleShimmer, inflate);
                                                if (OooOO0o3 != null) {
                                                    i = R.id.appLogo;
                                                    AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appLogo, inflate);
                                                    if (appCompatImageView != null) {
                                                        i = R.id.appLogoShimmer;
                                                        View OooOO0o4 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appLogoShimmer, inflate);
                                                        if (OooOO0o4 != null) {
                                                            i = R.id.appSubtitle;
                                                            AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appSubtitle, inflate);
                                                            if (appCompatTextView != null) {
                                                                i = R.id.appSubtitleShimmer;
                                                                View OooOO0o5 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appSubtitleShimmer, inflate);
                                                                if (OooOO0o5 != null) {
                                                                    i = R.id.appTitle;
                                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appTitle, inflate);
                                                                    if (appCompatTextView2 != null) {
                                                                        i = R.id.appTitleShimmer;
                                                                        View OooOO0o6 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appTitleShimmer, inflate);
                                                                        if (OooOO0o6 != null) {
                                                                            i = R.id.constAdTitle;
                                                                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.constAdTitle, inflate)) != null) {
                                                                                i = R.id.constAppInfo;
                                                                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.constAppInfo, inflate)) != null) {
                                                                                    i = R.id.constNativeAdShimmer;
                                                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.constNativeAdShimmer, inflate)) != null) {
                                                                                        i = R.id.continueLayout;
                                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.continueLayout, inflate);
                                                                                        if (constraintLayout2 != null) {
                                                                                            i = R.id.continueLayoutShimmer;
                                                                                            View OooOO0o7 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.continueLayoutShimmer, inflate);
                                                                                            if (OooOO0o7 != null) {
                                                                                                i = R.id.continueText;
                                                                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.continueText, inflate);
                                                                                                if (appCompatTextView3 != null) {
                                                                                                    i = R.id.imgAdShimmer;
                                                                                                    View OooOO0o8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgAdShimmer, inflate);
                                                                                                    if (OooOO0o8 != null) {
                                                                                                        i = R.id.imgContinue;
                                                                                                        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgContinue, inflate)) != null) {
                                                                                                            i = R.id.openButtonShimmer;
                                                                                                            View OooOO0o9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.openButtonShimmer, inflate);
                                                                                                            if (OooOO0o9 != null) {
                                                                                                                i = R.id.shimmerLayout;
                                                                                                                if (((ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shimmerLayout, inflate)) != null) {
                                                                                                                    C7169OooOOoo oooOOoo = new C7169OooOOoo((ConstraintLayout) inflate, OooOO0o, OooOO0o2, frameLayout, OooOO0o3, appCompatImageView, OooOO0o4, appCompatTextView, OooOO0o5, appCompatTextView2, OooOO0o6, constraintLayout2, OooOO0o7, appCompatTextView3, OooOO0o8, OooOO0o9);
                                                                                                                    obFullScreenAdSession02Activity$loadAds$1$1.invoke(oooOOoo);
                                                                                                                    ConstraintLayout HISPj7KHQ72 = oooOOoo.HISPj7KHQ7();
                                                                                                                    C8255OooO0o0.OooOO0o(HISPj7KHQ72, "getRoot(...)");
                                                                                                                    OooO0O0 oooO0O02 = this.mBinding;
                                                                                                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0oO(this, string, "big_native", fullScreenNativeEnabledSession02, HISPj7KHQ72, oooO0O02 != null ? oooO0O02.Wja3o2vx62 : null, true, EventKeys.onboarding_session_02, "", (Function0) null, (Function0) null, (C7053OooOOOO) null, new Oooo000(this, 9), 491536);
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

    public final void onDestroy() {
        this.mBinding = null;
        super.onDestroy();
    }
}
