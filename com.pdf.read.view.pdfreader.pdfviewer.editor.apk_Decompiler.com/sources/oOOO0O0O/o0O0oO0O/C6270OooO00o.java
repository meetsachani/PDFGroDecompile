package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.all_ads.banner.BannerAdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OO0O.OooO00o  reason: case insensitive filesystem */
public abstract class C6270OooO00o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static Map<String, BannerAdDataModel> mBannersAdMap = new LinkedHashMap();

    public static void BsUTWEAMAI(Context context, String str, String str2, Pair pair, String str3, boolean z, FrameLayout frameLayout, boolean z2, boolean z3, boolean z4, BannerAdListener bannerAdListener) {
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        AdRequest build;
        Context context2 = context;
        String str12 = str2;
        BannerAdDataModel bannerAdDataModel = mBannersAdMap.get(str12);
        if (bannerAdDataModel != null) {
            Unit unit = null;
            if (bannerAdDataModel.isAdLoading() || bannerAdDataModel.getMBannerAdView() != null) {
                if (bannerAdDataModel.getMBannerAdView() != null) {
                    if (bannerAdListener != null) {
                        bannerAdListener.onAdLoad();
                        unit = Unit.INSTANCE;
                    }
                    if (unit != null) {
                        return;
                    }
                }
                if (bannerAdListener != null) {
                    bannerAdListener.onAdFailToLoad();
                    Unit unit2 = Unit.INSTANCE;
                    return;
                }
                return;
            }
            String OooO0o = (C8255OooO0o0.OooO0o(str12, context.getResources().getString(R.string.ADLIB_CONST_NONE)) || C8255OooO0o0.OooO0o(str12, context.getResources().getString(R.string.ADLIB_CONST_APP))) ? "ads_banner" : C0810OooO0o.OooO0o("ads_banner_", str12);
            bannerAdDataModel.setAdLoading(true);
            bannerAdDataModel.setAdStatus(0);
            bannerAdDataModel.setOldActName((String) null);
            bannerAdDataModel.setEventName(OooO0o + "_" + str12);
            if (z4) {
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
            String str13 = str5;
            String str14 = str6;
            String str15 = str7;
            String str16 = str8;
            String str17 = str9;
            String str18 = str10;
            String str19 = str11;
            String str20 = str4;
            if (str20 != null && str20.length() != 0) {
                C6287DxDJysLV5r.DxDJysLV5r().invoke(OooO0o, str13, str, str20, "", null, null);
                String str21 = OooO0o;
                AdAutoLogger.logAdLoadStart$default(AdAutoLogger.INSTANCE, context, "Banner", str20, str2, 0, 16, (Object) null);
                AdView adView = new AdView(context2);
                adView.setAdSize(C6272R7N8DF4OVS.HISPj7KHQ7(context2, Wja3o2vx62.OooOoO0(context2, str3), (Integer) null));
                adView.setAdUnitId(str20);
                if (z) {
                    Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("collapsible", "bottom");
                    adView.setBackgroundColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context2, R.color.ads_lib_white));
                    build = ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, DxDJysLV5r)).build();
                } else {
                    build = new AdRequest.Builder().build();
                }
                AdRequest adRequest = build;
                C8255OooO0o0.OooOO0(adRequest);
                C6271OyIbF7L6XB oyIbF7L6XB = r0;
                C6271OyIbF7L6XB oyIbF7L6XB2 = new C6271OyIbF7L6XB(frameLayout, str21, str15, str, adView, context, str2, bannerAdDataModel, bannerAdListener, str14, z2, z4, pair, str3, z, z3, str19, str18, str17, str16);
                AdView adView2 = adView;
                adView2.setAdListener(oyIbF7L6XB);
                adView2.loadAd(adRequest);
                Unit unit3 = Unit.INSTANCE;
            } else if (bannerAdListener != null) {
                bannerAdListener.onAdNoIDFound();
                Unit unit4 = Unit.INSTANCE;
            }
        } else if (bannerAdListener != null) {
            bannerAdListener.onAdFailToLoad();
        }
    }

    public static void DxDJysLV5r(Context context, String str, String str2, Pair pair, String str3, boolean z, FrameLayout frameLayout, boolean z2, boolean z3, BannerAdListener bannerAdListener) {
        String str4 = str2;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        String str5 = str;
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromBannerAdIdModelMap");
        Pair pair2 = pair;
        C8255OooO0o0.OooOOO0(pair, "adUnitIds");
        String str6 = str3;
        C8255OooO0o0.OooOOO0(str3, "bannerAdControl");
        BannerAdDataModel bannerAdDataModel = mBannersAdMap.get(str2);
        if (bannerAdDataModel == null) {
            HISPj7KHQ7(str2);
        } else if (!Wja3o2vx62.OooooO0(bannerAdDataModel.getLoadedTime())) {
            mBannersAdMap.remove(str2);
            HISPj7KHQ7(str2);
        }
        BsUTWEAMAI(context, str, str2, pair, str3, z, frameLayout, z3, z2, true, bannerAdListener);
    }

    public static Unit HISPj7KHQ7(String str) {
        if (mBannersAdMap.get(str) == null) {
            mBannersAdMap.put(str, new BannerAdDataModel((String) null, 1, (C8263OyIbF7L6XB) null));
        }
        return Unit.INSTANCE;
    }

    public static void R7N8DF4OVS(String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        if (mBannersAdMap.containsKey(str)) {
            BannerAdDataModel bannerAdDataModel = mBannersAdMap.get(str);
            if (bannerAdDataModel != null) {
                bannerAdDataModel.setMBannerAdView((AdView) null);
            }
            mBannersAdMap.remove(str);
        }
    }

    public static Unit Wja3o2vx62(String str) {
        if (mBannersAdMap.containsKey(str)) {
            BannerAdDataModel bannerAdDataModel = mBannersAdMap.get(str);
            if (bannerAdDataModel != null) {
                bannerAdDataModel.setMBannerAdView((AdView) null);
            }
            mBannersAdMap.remove(str);
        }
        return Unit.INSTANCE;
    }

    public static void cWbN6pumKk(Context context, String str, String str2, String str3, FrameLayout frameLayout, BannerAdListener bannerAdListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "bannerAdControl");
        C8255OooO0o0.OooOOO0(str3, "keyForAdIDFromBannerAdIdModelMap");
        BannerAdDataModel bannerAdDataModel = mBannersAdMap.get(str3);
        if (bannerAdDataModel != null) {
            AdView mBannerAdView = bannerAdDataModel.getMBannerAdView();
            if (frameLayout == null || mBannerAdView == null || bannerAdDataModel.isAdLoading() || bannerAdDataModel.isAdStatus() != 1) {
                if (bannerAdListener != null) {
                    bannerAdListener.onAdFailToLoad();
                }
                Wja3o2vx62(str3);
                return;
            }
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            if (frameLayout != null) {
                frameLayout.addView(mBannerAdView);
            }
            if (bannerAdListener != null) {
                bannerAdListener.onAdLoad();
            }
            Wja3o2vx62(str3);
            Unit unit = Unit.INSTANCE;
        } else if (bannerAdListener != null) {
            bannerAdListener.onAdFailToLoad();
        }
    }
}
