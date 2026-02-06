package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.eyd3OXAZgV;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.artifex.sonui.editor.BaseActivity;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.enums.PackageActions;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.o0oooOoO.C7038HISPj7KHQ7;
import oOOO0O0O.o0oooOoO.C7079eyd3OXAZgV;
import oOOO0O0O.oO000Ooo.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppScanningActivity extends BaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    /* access modifiers changed from: private */
    public int currentProgress;
    /* access modifiers changed from: private */
    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());
    private boolean isOptimizationCompleted;
    /* access modifiers changed from: private */
    @Nullable
    public Wja3o2vx62 mBinding;
    @NotNull
    private final C7079eyd3OXAZgV mRunnable = new C7079eyd3OXAZgV(this);
    /* access modifiers changed from: private */
    public final long progressUpdateInterval = 50;

    public static Unit OooO0o0(AppScanningActivity appScanningActivity, OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
        if (appScanningActivity.isOptimizationCompleted) {
            String string = appScanningActivity.getResources().getString(R.string.event_key_back);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            appScanningActivity.OooOOO0(string);
            appScanningActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void OooOO0(AppScanningActivity appScanningActivity) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        appScanningActivity.isOptimizationCompleted = true;
        Wja3o2vx62 wja3o2vx62 = appScanningActivity.mBinding;
        if (wja3o2vx62 != null) {
            AppCompatImageView appCompatImageView = wja3o2vx62.R7N8DF4OVS;
            appCompatImageView.setAlpha(0.0f);
            if (appScanningActivity.OooOO0o()) {
                C8252OooO0OO.OooOoO0(R.drawable.ic_security_scan_install, appCompatImageView);
            } else {
                C8252OooO0OO.OooOoO0(R.drawable.ic_security_scan_install, appCompatImageView);
            }
            appCompatImageView.animate().alpha(1.0f).setDuration(1000);
            boolean OooOO0o = appScanningActivity.OooOO0o();
            AppCompatTextView appCompatTextView3 = wja3o2vx62.OooO0O0;
            AppCompatTextView appCompatTextView4 = wja3o2vx62.OooO0OO;
            AppCompatTextView appCompatTextView5 = wja3o2vx62.OooO0Oo;
            if (OooOO0o) {
                appCompatTextView5.setText(C3607eyd3OXAZgV.OooOo0o(R.string.app_installed_everything_is_ready, appScanningActivity));
                Wja3o2vx62 wja3o2vx622 = appScanningActivity.mBinding;
                if (!(wja3o2vx622 == null || (appCompatTextView2 = wja3o2vx622.Wja3o2vx62) == null)) {
                    appCompatTextView2.setText(appScanningActivity.getResources().getString(R.string.open));
                }
                appCompatTextView4.setText(C3607eyd3OXAZgV.OooOo0o(R.string.install_complete, appScanningActivity));
                appCompatTextView3.setText(C3607eyd3OXAZgV.OooOo0o(R.string.you_can_start_using_the_app_now, appScanningActivity));
            } else {
                Wja3o2vx62 wja3o2vx623 = appScanningActivity.mBinding;
                if (!(wja3o2vx623 == null || (appCompatTextView = wja3o2vx623.Wja3o2vx62) == null)) {
                    appCompatTextView.setText(appScanningActivity.getResources().getString(R.string.done));
                }
                appCompatTextView5.setText(C3607eyd3OXAZgV.OooOo0o(R.string.app_removed_successfully, appScanningActivity));
                appCompatTextView4.setText(C3607eyd3OXAZgV.OooOo0o(R.string.removal_complete, appScanningActivity));
                appCompatTextView3.setText(C3607eyd3OXAZgV.OooOo0o(R.string.you_can_install_the_app_again_anytime, appScanningActivity));
            }
            LinearProgressIndicator linearProgressIndicator = wja3o2vx62.OooO00o;
            C8255OooO0o0.OooOO0o(linearProgressIndicator, "pbIndicator");
            HISPj7KHQ7.HISPj7KHQ7(linearProgressIndicator);
            AppCompatTextView appCompatTextView6 = wja3o2vx62.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatTextView6, "buttonDoneOpen");
            HISPj7KHQ7.DxDJysLV5r(appCompatTextView6);
            ProgressBar progressBar = wja3o2vx62.OyIbF7L6XB;
            C8255OooO0o0.OooOO0o(progressBar, "loader");
            HISPj7KHQ7.HISPj7KHQ7(progressBar);
            AppCompatImageView appCompatImageView2 = wja3o2vx62.cWbN6pumKk;
            C8255OooO0o0.OooOO0o(appCompatImageView2, "ivScanningCleanUp");
            HISPj7KHQ7.DxDJysLV5r(appCompatImageView2);
        }
    }

    public final boolean OooOO0o() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("custom_action") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        return PackageActions.valueOf(stringExtra) == PackageActions.ACTION_ADDED;
    }

    public final void OooOOO0(String str) {
        String str2 = OooOO0o() ? "install" : "uninstall";
        Bundle bundle = new Bundle();
        bundle.putString(getResources().getString(R.string.event_key_click), str);
        bundle.putString(getResources().getString(R.string.event_key_action), str2);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o0(this, R.string.event_key_app_scanning, bundle);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eyd3OXAZgV.HISPj7KHQ7(this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_app_scanning, (ViewGroup) null, false);
        int i = R.id.adContainer;
        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adContainer, inflate)) != null) {
            i = R.id.adLib_gnt_id_fl_media;
            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_fl_media, inflate);
            if (frameLayout != null) {
                i = R.id.adLib_gnt_id_img_blur_media;
                if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_blur_media, inflate)) != null) {
                    i = R.id.adLib_gnt_id_txt_cta;
                    if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                        i = R.id.adLib_gnt_id_txt_description;
                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate)) != null) {
                            i = R.id.adLib_gnt_id_txt_primary;
                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate)) != null) {
                                i = R.id.adLib_gnt_id_vg_adView_main;
                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_adView_main, inflate)) != null) {
                                    i = R.id.bottom_container;
                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.bottom_container, inflate)) != null) {
                                        i = R.id.button_done_open;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.button_done_open, inflate);
                                        if (appCompatTextView != null) {
                                            i = R.id.cl_all_ad_data;
                                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cl_all_ad_data, inflate)) != null) {
                                                i = R.id.clCleanUp;
                                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.clCleanUp, inflate)) != null) {
                                                    i = R.id.cl_media;
                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cl_media, inflate)) != null) {
                                                        i = R.id.clProgress;
                                                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.clProgress, inflate)) != null) {
                                                            i = R.id.custom_card_view;
                                                            CardView cardView = (CardView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.custom_card_view, inflate);
                                                            if (cardView != null) {
                                                                i = R.id.fl_ad_container;
                                                                FrameLayout frameLayout2 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_ad_container, inflate);
                                                                if (frameLayout2 != null) {
                                                                    i = R.id.fl_ad_containerTop;
                                                                    FrameLayout frameLayout3 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fl_ad_containerTop, inflate);
                                                                    if (frameLayout3 != null) {
                                                                        i = R.id.guide_line;
                                                                        if (((Guideline) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.guide_line, inflate)) != null) {
                                                                            i = R.id.image_process_shadow;
                                                                            AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.image_process_shadow, inflate);
                                                                            if (appCompatImageView != null) {
                                                                                i = R.id.ivScanningCleanUp;
                                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivScanningCleanUp, inflate);
                                                                                if (appCompatImageView2 != null) {
                                                                                    i = R.id.ivSetting;
                                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivSetting, inflate);
                                                                                    if (appCompatImageView3 != null) {
                                                                                        i = R.id.loader;
                                                                                        ProgressBar progressBar = (ProgressBar) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.loader, inflate);
                                                                                        if (progressBar != null) {
                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                                                                            i = R.id.nsContainer;
                                                                                            if (((NestedScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.nsContainer, inflate)) != null) {
                                                                                                i = R.id.pb_indicator;
                                                                                                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.pb_indicator, inflate);
                                                                                                if (linearProgressIndicator != null) {
                                                                                                    i = R.id.relScanningCleanUp;
                                                                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.relScanningCleanUp, inflate)) != null) {
                                                                                                        i = R.id.scrollContent;
                                                                                                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.scrollContent, inflate)) != null) {
                                                                                                            i = R.id.shader_container;
                                                                                                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.shader_container, inflate)) != null) {
                                                                                                                i = R.id.tvCleanUpDesc;
                                                                                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvCleanUpDesc, inflate);
                                                                                                                if (appCompatTextView2 != null) {
                                                                                                                    i = R.id.tvCleanUpTitle;
                                                                                                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvCleanUpTitle, inflate);
                                                                                                                    if (appCompatTextView3 != null) {
                                                                                                                        i = R.id.tvScanning;
                                                                                                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvScanning, inflate);
                                                                                                                        if (appCompatTextView4 != null) {
                                                                                                                            Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(constraintLayout, frameLayout, appCompatTextView, cardView, frameLayout2, frameLayout3, appCompatImageView, appCompatImageView2, appCompatImageView3, progressBar, linearProgressIndicator, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                                                                                                                            this.mBinding = wja3o2vx62;
                                                                                                                            setContentView((View) wja3o2vx62.HISPj7KHQ7());
                                                                                                                            View findViewById = findViewById(R.id.main);
                                                                                                                            C4776OooO00o oooO00o = new C4776OooO00o(29);
                                                                                                                            int i2 = C1550OoooOo0.HISPj7KHQ7;
                                                                                                                            C1545OoooO00.OooO0Oo(findViewById, oooO00o);
                                                                                                                            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_app_scanning, this);
                                                                                                                            C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7038HISPj7KHQ7(this, 0), 3);
                                                                                                                            Wja3o2vx62 wja3o2vx622 = this.mBinding;
                                                                                                                            if (wja3o2vx622 != null) {
                                                                                                                                LinearProgressIndicator linearProgressIndicator2 = wja3o2vx622.OooO00o;
                                                                                                                                C8255OooO0o0.OooOO0o(linearProgressIndicator2, "pbIndicator");
                                                                                                                                HISPj7KHQ7.DxDJysLV5r(linearProgressIndicator2);
                                                                                                                                AppCompatTextView appCompatTextView5 = wja3o2vx622.Wja3o2vx62;
                                                                                                                                C8255OooO0o0.OooOO0o(appCompatTextView5, "buttonDoneOpen");
                                                                                                                                HISPj7KHQ7.HISPj7KHQ7(appCompatTextView5);
                                                                                                                                boolean OooOO0o = OooOO0o();
                                                                                                                                AppCompatTextView appCompatTextView6 = wja3o2vx622.OooO0O0;
                                                                                                                                AppCompatTextView appCompatTextView7 = wja3o2vx622.OooO0OO;
                                                                                                                                AppCompatTextView appCompatTextView8 = wja3o2vx622.OooO0Oo;
                                                                                                                                if (OooOO0o) {
                                                                                                                                    appCompatTextView8.setText(C3607eyd3OXAZgV.OooOo0o(R.string.installing, this));
                                                                                                                                    appCompatTextView7.setText(C3607eyd3OXAZgV.OooOo0o(R.string.finalizing_setup, this));
                                                                                                                                    appCompatTextView6.setText(C3607eyd3OXAZgV.OooOo0o(R.string.almost_ready_to_go, this));
                                                                                                                                } else {
                                                                                                                                    appCompatTextView8.setText(C3607eyd3OXAZgV.OooOo0o(R.string.uninstalling, this));
                                                                                                                                    appCompatTextView7.setText(C3607eyd3OXAZgV.OooOo0o(R.string.finalizing_removal, this));
                                                                                                                                    appCompatTextView6.setText(C3607eyd3OXAZgV.OooOo0o(R.string.removing_the_app_from_your_device, this));
                                                                                                                                }
                                                                                                                                ProgressBar progressBar2 = wja3o2vx622.OyIbF7L6XB;
                                                                                                                                C8255OooO0o0.OooOO0o(progressBar2, "loader");
                                                                                                                                HISPj7KHQ7.DxDJysLV5r(progressBar2);
                                                                                                                                AppCompatImageView appCompatImageView4 = wja3o2vx622.cWbN6pumKk;
                                                                                                                                C8255OooO0o0.OooOO0o(appCompatImageView4, "ivScanningCleanUp");
                                                                                                                                HISPj7KHQ7.HISPj7KHQ7(appCompatImageView4);
                                                                                                                                AppCompatImageView appCompatImageView5 = wja3o2vx622.R7N8DF4OVS;
                                                                                                                                C8255OooO0o0.OooOO0o(appCompatImageView5, "imageProcessShadow");
                                                                                                                                C8252OooO0OO.OooOoO0(R.drawable.ic_security_scan_gray, appCompatImageView5);
                                                                                                                                HISPj7KHQ7.eyd3OXAZgV(appCompatTextView5, new C7038HISPj7KHQ7(this, 1));
                                                                                                                                AppCompatImageView appCompatImageView6 = wja3o2vx622.SJowARcXwM;
                                                                                                                                C8255OooO0o0.OooOO0o(appCompatImageView6, "ivSetting");
                                                                                                                                HISPj7KHQ7.eyd3OXAZgV(appCompatImageView6, new C7038HISPj7KHQ7(this, 2));
                                                                                                                            }
                                                                                                                            Wja3o2vx62 wja3o2vx623 = this.mBinding;
                                                                                                                            if ((wja3o2vx623 != null ? wja3o2vx623.DxDJysLV5r : null) != null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
                                                                                                                                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppScanningActivity$loadAdmobTopNative$1(this, this, EventKeys.iu_screen, (C9872eyd3OXAZgV<? super AppScanningActivity$loadAdmobTopNative$1>) null), 3);
                                                                                                                            }
                                                                                                                            Wja3o2vx62 wja3o2vx624 = this.mBinding;
                                                                                                                            if ((wja3o2vx624 != null ? wja3o2vx624.DxDJysLV5r : null) != null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
                                                                                                                                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppScanningActivity$loadAdmobBottomNative$1(this, this, EventKeys.iu_screen_two, (C9872eyd3OXAZgV<? super AppScanningActivity$loadAdmobBottomNative$1>) null), 3);
                                                                                                                            }
                                                                                                                            Intent intent = getIntent();
                                                                                                                            String stringExtra = intent != null ? intent.getStringExtra("package_name") : null;
                                                                                                                            if (stringExtra == null) {
                                                                                                                                stringExtra = "";
                                                                                                                            }
                                                                                                                            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62.Wja3o2vx62(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AppScanningActivity$loadApplicationInfoFromPackageName$1(this, stringExtra, this, new oOOO0O0O.o.HISPj7KHQ7(24), (C9872eyd3OXAZgV<? super AppScanningActivity$loadApplicationInfoFromPackageName$1>) null), 3);
                                                                                                                            this.handler.postDelayed(this.mRunnable, this.progressUpdateInterval);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        this.mBinding = null;
    }
}
