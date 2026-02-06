package oOOO0O0O.o0o0O;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.CustomViewReceiver;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.o0oOoO.C6366BsUTWEAMAI;
import oOOO0O0O.o0oooo0.C7103HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7168OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o0o0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C6215R7N8DF4OVS implements Function0 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ C6215R7N8DF4OVS(AdsControlModel adsControlModel, Activity activity, FrameLayout frameLayout, Function1 function1, CustomViewReceiver customViewReceiver) {
        this.o0000OO0 = 2;
        this.o0000OOO = adsControlModel;
        this.o0000OO = activity;
        this.o0000OOo = frameLayout;
        this.o0000Oo0 = function1;
        this.o0000Oo = customViewReceiver;
    }

    public final Object invoke() {
        Object obj = this.o0000OOo;
        Object obj2 = this.o0000Oo;
        Object obj3 = this.o0000OO;
        Object obj4 = this.o0000Oo0;
        Object obj5 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                return AdModuleController.loadInterstitialAdExcludeCache$lambda$24((Activity) obj3, (String) obj5, (String) obj, (String) obj4, (FullScreenLoadListener) obj2);
            case 1:
                return C6366BsUTWEAMAI.DxDJysLV5r((Context) obj4, (List) obj5, (List) obj, (Function1) obj2, (C6366BsUTWEAMAI) obj3);
            default:
                int i = CustomViewReceiver.HISPj7KHQ7;
                boolean o0Oo0oo = OooOO0.o0Oo0oo(((AdsControlModel) obj5).getControl().getCallerScreen().getCallEndBottomAdType(), "native", true);
                Function1 function1 = (Function1) obj4;
                if (C6332eyd3OXAZgV.DxDJysLV5r() || o0Oo0oo || !AdModuleController.Companion.with().isSingleNativeAdLoaded(EventKeys.call_end)) {
                    function1.invoke(Boolean.FALSE);
                } else {
                    C6332eyd3OXAZgV.SJowARcXwM(true);
                    Activity activity = (Activity) obj3;
                    View inflate = LayoutInflater.from(activity).inflate(R.layout.gnt_caller_small_native_template_view, (ViewGroup) null, false);
                    int i2 = R.id.ad_icon;
                    MaterialTextView materialTextView = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.ad_icon, inflate);
                    if (materialTextView != null) {
                        i2 = R.id.adLib_gnt_id_img_icon;
                        if (((ShapeableImageView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_icon, inflate)) != null) {
                            i2 = R.id.adLib_gnt_id_txt_cta;
                            if (((MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                                i2 = R.id.adLib_gnt_id_txt_description;
                                MaterialTextView materialTextView2 = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate);
                                if (materialTextView2 != null) {
                                    i2 = R.id.adLib_gnt_id_txt_primary;
                                    MaterialTextView materialTextView3 = (MaterialTextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate);
                                    if (materialTextView3 != null) {
                                        i2 = R.id.adLib_gnt_id_vg_adView_main;
                                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_adView_main, inflate)) != null) {
                                            i2 = R.id.adLib_gnt_id_vg_shimmer_main;
                                            if (((ShimmerFrameLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_shimmer_main, inflate)) != null) {
                                                i2 = R.id.mtrl_card_view;
                                                MaterialCardView materialCardView = (MaterialCardView) HISPj7KHQ7.OooOO0o(R.id.mtrl_card_view, inflate);
                                                if (materialCardView != null) {
                                                    i2 = R.id.shimmer_cta;
                                                    if (((ShapeableImageView) HISPj7KHQ7.OooOO0o(R.id.shimmer_cta, inflate)) != null) {
                                                        i2 = R.id.shimmer_description_1;
                                                        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.shimmer_description_1, inflate);
                                                        if (OooOO0o != null) {
                                                            i2 = R.id.shimmer_description_2;
                                                            View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.shimmer_description_2, inflate);
                                                            if (OooOO0o2 != null) {
                                                                i2 = R.id.shimmer_icon;
                                                                if (((ShapeableImageView) HISPj7KHQ7.OooOO0o(R.id.shimmer_icon, inflate)) != null) {
                                                                    i2 = R.id.shimmer_title;
                                                                    View OooOO0o3 = HISPj7KHQ7.OooOO0o(R.id.shimmer_title, inflate);
                                                                    if (OooOO0o3 != null) {
                                                                        MaterialCardView materialCardView2 = materialCardView;
                                                                        MaterialTextView materialTextView4 = materialTextView3;
                                                                        MaterialTextView materialTextView5 = materialTextView2;
                                                                        C7168OooOOo0 oooOOo0 = new C7168OooOOo0((ConstraintLayout) inflate, materialTextView, materialTextView2, materialTextView3, materialCardView2, OooOO0o, OooOO0o2, OooOO0o3);
                                                                        boolean OooO00o = true ^ DeviceExtKt.OooO00o(activity);
                                                                        int i3 = OooO00o ? R.color.caller_black : R.color.caller_white;
                                                                        ((CustomViewReceiver) obj2).getClass();
                                                                        materialTextView4.setTextColor(Wja3o2vx62.getColor(activity, i3));
                                                                        materialTextView5.setTextColor(Wja3o2vx62.getColor(activity, OooO00o ? R.color.caller_ad_subtitle_light : R.color.caller_ad_subtitle_dark));
                                                                        materialTextView.setTextColor(Color.parseColor("#FFFFFF"));
                                                                        materialTextView.setBackground(Wja3o2vx62.getDrawable(activity, OooO00o ? R.drawable.ad_caller_icon_bg_stroke_light : R.drawable.ad_caller_icon_bg_stroke_dark));
                                                                        materialTextView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#878787")));
                                                                        materialCardView2.setCardBackgroundColor(Wja3o2vx62.getColor(activity, OooO00o ? R.color.caller_card_background_color_light : R.color.caller_card_background_color_dark));
                                                                        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_call_end, activity);
                                                                        boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(activity);
                                                                        ConstraintLayout HISPj7KHQ7 = oooOOo0.HISPj7KHQ7();
                                                                        C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                                                                        eyd3OXAZgV.OooOo0O(activity, OooOo0o, isSubscribed, (FrameLayout) obj, HISPj7KHQ7, new C7103HISPj7KHQ7(function1, 2), new C7103HISPj7KHQ7(function1, 3));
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
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C6215R7N8DF4OVS(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
        this.o0000Oo0 = obj4;
        this.o0000Oo = obj5;
    }
}
