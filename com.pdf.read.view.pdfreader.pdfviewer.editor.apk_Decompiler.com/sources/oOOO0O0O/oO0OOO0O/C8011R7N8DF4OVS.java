package oOOO0O0O.oO0Ooo0o;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.textview.MaterialTextView;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O0000O.C3577eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o0O.C6215R7N8DF4OVS;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oOoO.C6371eyd3OXAZgV;
import oOOO0O0O.o0oooo0.C7103HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7166OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.oO0Ooo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C8011R7N8DF4OVS implements Function3 {
    public final /* synthetic */ CustomViewReceiver o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C8011R7N8DF4OVS(CustomViewReceiver customViewReceiver, int i) {
        this.o0000OO0 = i;
        this.o0000OO = customViewReceiver;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AdsControlModel.Control.Caller callerScreen;
        AdsControlModel.Control.Caller callerScreen2;
        String callEndBottomAdType;
        AdsControlModel.Control.Caller callerScreen3;
        switch (this.o0000OO0) {
            case 0:
                Activity activity = (Activity) obj;
                FrameLayout frameLayout = (FrameLayout) obj2;
                Function1 function1 = (Function1) obj3;
                int i = CustomViewReceiver.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(activity, "activity");
                C8255OooO0o0.OooOOO0(function1, "bannerAdCallback");
                if (frameLayout != null) {
                    CustomViewReceiver customViewReceiver = this.o0000OO;
                    customViewReceiver.getClass();
                    AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
                    if (HISPj7KHQ7.getControl().getCallerScreen().isCallEndTopEnable()) {
                        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, activity);
                        boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(activity);
                        String string = activity.getResources().getString(R.string.ADLIB_CONST_ADAPTIVE_BANNER);
                        C8255OooO0o0.OooOO0o(string, "getString(...)");
                        FrameLayout frameLayout2 = frameLayout;
                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOo0(activity, OooOo0o, string, frameLayout2, EventKeys.call_end_top, isSubscribed, true, new C7103HISPj7KHQ7(function1, 1), new C6215R7N8DF4OVS(HISPj7KHQ7, activity, frameLayout2, function1, customViewReceiver));
                    } else {
                        function1.invoke(Boolean.FALSE);
                    }
                }
                return Unit.INSTANCE;
            default:
                Activity activity2 = (Activity) obj;
                FrameLayout frameLayout3 = (FrameLayout) obj2;
                Function1 function12 = (Function1) obj3;
                int i2 = CustomViewReceiver.HISPj7KHQ7;
                C8255OooO0o0.OooOOO0(activity2, "activity");
                C8255OooO0o0.OooOOO0(function12, "nativeAdCallback");
                if (frameLayout3 != null) {
                    this.o0000OO.getClass();
                    AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
                    if (control == null || (callerScreen = control.getCallerScreen()) == null || !callerScreen.isCallEndBottomEnable() || C6332eyd3OXAZgV.eyd3OXAZgV()) {
                        function12.invoke(Boolean.FALSE);
                    } else {
                        C6332eyd3OXAZgV.cWbN6pumKk(true);
                        frameLayout3.removeAllViews();
                        View inflate = LayoutInflater.from(activity2).inflate(R.layout.gnt_caller_medium_template_view, (ViewGroup) null, false);
                        int i3 = R.id.ad_icon;
                        MaterialTextView materialTextView = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.ad_icon, inflate);
                        if (materialTextView != null) {
                            i3 = R.id.adLib_gnt_id_fl_media;
                            FrameLayout frameLayout4 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_fl_media, inflate);
                            if (frameLayout4 != null) {
                                i3 = R.id.adLib_gnt_id_img_blur_media;
                                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_blur_media, inflate)) != null) {
                                    i3 = R.id.adLib_gnt_id_txt_cta;
                                    if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                                        i3 = R.id.adLib_gnt_id_txt_description;
                                        MaterialTextView materialTextView2 = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate);
                                        if (materialTextView2 != null) {
                                            i3 = R.id.adLib_gnt_id_txt_primary;
                                            MaterialTextView materialTextView3 = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate);
                                            if (materialTextView3 != null) {
                                                i3 = R.id.adLib_gnt_id_vg_adView_main;
                                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_adView_main, inflate)) != null) {
                                                    i3 = R.id.adLib_gnt_id_vg_shimmer_main;
                                                    if (((ShimmerFrameLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_shimmer_main, inflate)) != null) {
                                                        i3 = R.id.cl_all_ad_data;
                                                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_all_ad_data, inflate)) != null) {
                                                            i3 = R.id.cl_media;
                                                            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_media, inflate)) != null) {
                                                                i3 = R.id.guide_line;
                                                                if (((Guideline) HISPj7KHQ7.OooOO0o(R.id.guide_line, inflate)) != null) {
                                                                    i3 = R.id.shimmer_ad_icon;
                                                                    if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.shimmer_ad_icon, inflate)) != null) {
                                                                        i3 = R.id.shimmer_adView_cl_media;
                                                                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.shimmer_adView_cl_media, inflate)) != null) {
                                                                            i3 = R.id.shimmer_adView_main;
                                                                            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.shimmer_adView_main, inflate)) != null) {
                                                                                i3 = R.id.shimmer_all_ad_data;
                                                                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.shimmer_all_ad_data, inflate)) != null) {
                                                                                    i3 = R.id.shimmer_guide_line;
                                                                                    if (((Guideline) HISPj7KHQ7.OooOO0o(R.id.shimmer_guide_line, inflate)) != null) {
                                                                                        i3 = R.id.shimmer_txt_cta;
                                                                                        if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.shimmer_txt_cta, inflate)) != null) {
                                                                                            i3 = R.id.shimmer_txt_description;
                                                                                            if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.shimmer_txt_description, inflate)) != null) {
                                                                                                i3 = R.id.shimmer_txt_primary;
                                                                                                if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.shimmer_txt_primary, inflate)) != null) {
                                                                                                    i3 = R.id.temp_icon;
                                                                                                    if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.temp_icon, inflate)) != null) {
                                                                                                        C7166OooOOOo oooOOOo = new C7166OooOOOo((ConstraintLayout) inflate, materialTextView, frameLayout4, materialTextView2, materialTextView3);
                                                                                                        boolean z = !DeviceExtKt.OooO00o(activity2);
                                                                                                        materialTextView3.setTextColor(Wja3o2vx62.getColor(activity2, z ? R.color.caller_black : R.color.caller_white));
                                                                                                        materialTextView2.setTextColor(Wja3o2vx62.getColor(activity2, z ? R.color.caller_ad_subtitle_light : R.color.caller_ad_subtitle_dark));
                                                                                                        materialTextView.setBackground(Wja3o2vx62.getDrawable(activity2, z ? R.drawable.ad_caller_icon_bg_stroke_light : R.drawable.ad_caller_icon_bg_stroke_dark));
                                                                                                        frameLayout3.setVisibility(0);
                                                                                                        AdsControlModel.Control control2 = eyd3OXAZgV.HISPj7KHQ7().getControl();
                                                                                                        boolean z2 = (control2 == null || (callerScreen3 = control2.getCallerScreen()) == null || !callerScreen3.isCallEndBottomEnable()) ? false : true;
                                                                                                        AdsControlModel.Control control3 = eyd3OXAZgV.HISPj7KHQ7().getControl();
                                                                                                        boolean z3 = (control3 == null || (callerScreen2 = control3.getCallerScreen()) == null || (callEndBottomAdType = callerScreen2.getCallEndBottomAdType()) == null || !OooOO0.o0Oo0oo(callEndBottomAdType, "native", true)) ? false : true;
                                                                                                        C6371eyd3OXAZgV eyd3oxazgv = new C6371eyd3OXAZgV(activity2, frameLayout3, oooOOOo, function12, 2);
                                                                                                        C3577eyd3OXAZgV eyd3oxazgv2 = new C3577eyd3OXAZgV(activity2, frameLayout3, z2, 1);
                                                                                                        if (z3) {
                                                                                                            eyd3oxazgv.invoke(new C8008BsUTWEAMAI(eyd3oxazgv2, function12, 0));
                                                                                                        } else {
                                                                                                            eyd3oxazgv2.invoke(new C8008BsUTWEAMAI(eyd3oxazgv, function12, 1));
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
                        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i3)));
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
