package oOOO0O0O.o0o0OO0O;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Pair;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o0o0OO0O.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C6273SJowARcXwM {
    public static void HISPj7KHQ7(Activity activity, String str, String str2, boolean z, boolean z2, boolean z3, FrameLayout frameLayout, String str3, Pair pair, boolean z4, boolean z5, BannerAdListener bannerAdListener) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        AdRequest adRequest;
        Activity activity2 = activity;
        String str12 = str2;
        FrameLayout frameLayout2 = frameLayout;
        String str13 = str3;
        ShimmerFrameLayout eyd3OXAZgV = z4 ? C6272R7N8DF4OVS.eyd3OXAZgV(activity2, str12, 50) : null;
        if (eyd3OXAZgV != null) {
            frameLayout2.setVisibility(0);
            frameLayout.removeAllViews();
            frameLayout2.addView(eyd3OXAZgV);
            eyd3OXAZgV.eyd3OXAZgV();
        }
        String OooO0o = (C8255OooO0o0.OooO0o(str13, activity.getResources().getString(R.string.ADLIB_CONST_NONE)) || C8255OooO0o0.OooO0o(str13, activity.getResources().getString(R.string.ADLIB_CONST_APP))) ? "ads_banner" : C0810OooO0o.OooO0o("ads_banner_", str13);
        if (z5) {
            str4 = (String) pair.getFirst();
            str5 = "f_request";
            str6 = "f_ftl";
            str7 = "f_load";
            str8 = "f_open";
            str9 = "f_close";
            str10 = "f_impr";
            str11 = "f_click";
        } else {
            str4 = (String) pair.getSecond();
            str5 = "b_request";
            str6 = "b_ftl";
            str7 = "b_load";
            str8 = "b_open";
            str9 = "b_close";
            str10 = "b_impr";
            str11 = "b_click";
        }
        String str14 = str5;
        String str15 = str6;
        String str16 = str7;
        String str17 = str8;
        String str18 = str9;
        String str19 = str10;
        String str20 = str11;
        String str21 = str4;
        if (str21 == null || OooOO0.o0000Ooo(str21)) {
            if (z4) {
                if (eyd3OXAZgV != null) {
                    eyd3OXAZgV.HISPj7KHQ7();
                }
                if (eyd3OXAZgV != null) {
                    eyd3OXAZgV.setVisibility(8);
                }
            } else {
                frameLayout.removeAllViews();
                frameLayout2.setVisibility(8);
            }
            if (bannerAdListener != null) {
                bannerAdListener.onAdNoIDFound();
                return;
            }
            return;
        }
        C6287DxDJysLV5r.DxDJysLV5r().invoke(OooO0o, str14, str, str21, "", null, null);
        AdAutoLogger.logAdLoadStart$default(AdAutoLogger.INSTANCE, activity, "Banner", str21, str3, 0, 16, (Object) null);
        AdView adView = new AdView(activity2);
        adView.setAdSize(C6272R7N8DF4OVS.HISPj7KHQ7(activity2, Wja3o2vx62.OooOoO0(activity2, str12), (Integer) null));
        adView.setAdUnitId(str21);
        if (z) {
            Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("collapsible", "bottom");
            adView.setBackgroundColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(activity2, R.color.ads_lib_white));
            adRequest = ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, DxDJysLV5r)).build();
        } else {
            adRequest = new AdRequest.Builder().build();
        }
        C8255OooO0o0.OooOO0(adRequest);
        adView.loadAd(adRequest);
        C6275cWbN6pumKk cwbn6pumkk = r0;
        C6275cWbN6pumKk cwbn6pumkk2 = new C6275cWbN6pumKk(OooO0o, str16, str, adView, activity, str3, z4, eyd3OXAZgV, frameLayout, bannerAdListener, str15, z3, z5, str2, z, z2, pair, str20, str19, str18, str17);
        adView.setAdListener(cwbn6pumkk);
    }
}
