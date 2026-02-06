package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.window.layout.eyd3OXAZgV;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.ironsource.mediationsdk.l;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o00o0O0O.R7N8DF4OVS;
import oOOO0O0O.o00o0O0O.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0o0OO.C6264eyd3OXAZgV;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o0o0OO0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6272R7N8DF4OVS {
    public static void BsUTWEAMAI(Context context, String str, String str2, String str3, String str4, BannerAdListener bannerAdListener, AdDataModel adDataModel, int i, Integer num, Function0 function0, CommonAdModelListener commonAdModelListener) {
        AdRequest adRequest;
        String currentActName;
        Context context2 = context;
        String str5 = str2;
        String str6 = str4;
        AdDataModel adDataModel2 = adDataModel;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        if ((adDataModel2 != null ? adDataModel.getMBannerAdView() : null) == null) {
            String OooO0o = (C8255OooO0o0.OooO0o(str5, context.getResources().getString(R.string.ADLIB_CONST_NONE)) || C8255OooO0o0.OooO0o(str5, context.getResources().getString(R.string.ADLIB_CONST_APP))) ? "ads_banner" : C0810OooO0o.OooO0o("ads_banner_", str5);
            if (str3.length() > 0) {
                C6287DxDJysLV5r.DxDJysLV5r().invoke(OooO0o, "f_request", (adDataModel2 == null || (currentActName = adDataModel.getCurrentActName()) == null) ? str : currentActName, str3, "", null, null);
                AdView adView = new AdView(context2);
                adView.setAdSize(HISPj7KHQ7(context2, Wja3o2vx62.OooOoO0(context2, str6), num));
                adView.setAdUnitId(str3);
                String string = context.getResources().getString(R.string.ADLIB_CONST_COLLAPSIVE);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                if (OooOO0.o0Oo0oo(str6, string, false)) {
                    Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("collapsible", "bottom");
                    adView.setBackgroundColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context2, R.color.ads_lib_white));
                    adRequest = ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, DxDJysLV5r)).build();
                } else {
                    adRequest = new AdRequest.Builder().build();
                }
                C8255OooO0o0.OooOO0(adRequest);
                adView.loadAd(adRequest);
                adView.setAdListener(new C6267BsUTWEAMAI(adDataModel, adView, OooO0o, str, context, commonAdModelListener, i, bannerAdListener, function0, str2));
                return;
            }
            String str7 = "loadBannerAds: Ad id not found for " + str5;
            C8255OooO0o0.OooOOO0(str7, "message");
            if (C6287DxDJysLV5r.OooO00o()) {
                Log.e("AdLibrary_error", str7);
            }
            if (bannerAdListener != null) {
                bannerAdListener.onAdNoIDFound();
                return;
            }
            return;
        }
        if (commonAdModelListener2 != null) {
            commonAdModelListener2.onLoadData(adDataModel2, i);
        }
        if (bannerAdListener != null) {
            bannerAdListener.onAdLoad();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003e, code lost:
        if (r5 != null) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean DxDJysLV5r(java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "keyForAdIDFromNativeAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "bannerAdControl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "banner"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x0041
            java.util.Iterator r0 = r0.iterator()
        L_0x001d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0035
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            java.lang.String r3 = r3.getKeyFrom()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r5)
            if (r3 == 0) goto L_0x001d
            goto L_0x0036
        L_0x0035:
            r2 = r1
        L_0x0036:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x0041
            java.util.ArrayList r5 = r2.getCachedAdList()
            if (r5 == 0) goto L_0x0041
            goto L_0x0046
        L_0x0041:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L_0x0046:
            java.util.Iterator r5 = r5.iterator()
        L_0x004a:
            boolean r0 = r5.hasNext()
            r2 = 0
            if (r0 == 0) goto L_0x006f
            java.lang.Object r0 = r5.next()
            r3 = r0
            com.grow.common.utilities.ads.model.AdDataModel r3 = (com.grow.common.utilities.ads.model.AdDataModel) r3
            com.google.android.gms.ads.AdView r4 = r3.getMBannerAdView()
            if (r4 == 0) goto L_0x004a
            boolean r4 = r3.isBannerAndNativeInUse()
            if (r4 != 0) goto L_0x004a
            java.lang.String r3 = r3.getBannerAdType()
            boolean r3 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r3, r6, r2)
            if (r3 == 0) goto L_0x004a
            r1 = r0
        L_0x006f:
            com.grow.common.utilities.ads.model.AdDataModel r1 = (com.grow.common.utilities.ads.model.AdDataModel) r1
            if (r1 == 0) goto L_0x0082
            long r5 = r1.getLoadedTime()
            long r0 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.Wja3o2vx62()
            boolean r5 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(r5, r0)
            if (r5 == 0) goto L_0x0082
            r2 = 1
        L_0x0082:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS.DxDJysLV5r(java.lang.String, java.lang.String):boolean");
    }

    public static AdSize HISPj7KHQ7(Context context, int i, Integer num) {
        AdSize adSize;
        C8255OooO0o0.OooOOO0(context, "context");
        if (i == context.getResources().getInteger(R.integer.OPTION_AD_TYPE_BANNER)) {
            AdSize adSize2 = AdSize.BANNER;
            C8255OooO0o0.OooOO0o(adSize2, l.a);
            return adSize2;
        } else if (i == context.getResources().getInteger(R.integer.OPTION_AD_TYPE_ADAPTIVE_BANNER) || i == context.getResources().getInteger(R.integer.OPTION_AD_TYPE_COLLAPSIVE)) {
            AdSize currentOrientationAnchoredAdaptiveBannerAdSize = AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, Wja3o2vx62(context));
            C8255OooO0o0.OooOO0o(currentOrientationAnchoredAdaptiveBannerAdSize, "getCurrentOrientationAnc…AdaptiveBannerAdSize(...)");
            return currentOrientationAnchoredAdaptiveBannerAdSize;
        } else {
            if (i == context.getResources().getInteger(R.integer.OPTION_AD_TYPE_LARGE_BANNER)) {
                adSize = new AdSize(Wja3o2vx62(context), 100);
            } else if (i == context.getResources().getInteger(R.integer.OPTION_AD_TYPE_SQUARE_BANNER)) {
                adSize = new AdSize(Wja3o2vx62(context), 250);
            } else if (i != context.getResources().getInteger(R.integer.OPTION_AD_TYPE_INLINE_BANNER)) {
                AdSize currentOrientationAnchoredAdaptiveBannerAdSize2 = AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, Wja3o2vx62(context));
                C8255OooO0o0.OooOO0o(currentOrientationAnchoredAdaptiveBannerAdSize2, "getCurrentOrientationAnc…AdaptiveBannerAdSize(...)");
                return currentOrientationAnchoredAdaptiveBannerAdSize2;
            } else if (num != null) {
                AdSize inlineAdaptiveBannerAdSize = AdSize.getInlineAdaptiveBannerAdSize(Wja3o2vx62(context), num.intValue());
                C8255OooO0o0.OooOO0(inlineAdaptiveBannerAdSize);
                return inlineAdaptiveBannerAdSize;
            } else {
                AdSize currentOrientationInlineAdaptiveBannerAdSize = AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(context, Wja3o2vx62(context));
                C8255OooO0o0.OooOO0(currentOrientationInlineAdaptiveBannerAdSize);
                return currentOrientationInlineAdaptiveBannerAdSize;
            }
            return adSize;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void R7N8DF4OVS(android.content.Context r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, kotlin.jvm.functions.Function0 r27, com.grow.common.utilities.ads.BannerAdListener r28) {
        /*
            r4 = r24
            r2 = r25
            java.lang.String r0 = "context"
            r1 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "actName"
            r3 = r22
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "adIds"
            r5 = r23
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "bannerAdControl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "keyForAdIDFromBannerAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "cachedCallback"
            r9 = r27
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r6 = "banner"
            java.lang.Object r0 = r0.get(r6)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r7 = 0
            r8 = 0
            if (r0 == 0) goto L_0x0066
            java.util.Iterator r0 = r0.iterator()
        L_0x003e:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x0056
            java.lang.Object r10 = r0.next()
            r11 = r10
            com.grow.common.utilities.ads.model.AdsCachedModel r11 = (com.grow.common.utilities.ads.model.AdsCachedModel) r11
            java.lang.String r11 = r11.getKeyFrom()
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r2)
            if (r11 == 0) goto L_0x003e
            goto L_0x0057
        L_0x0056:
            r10 = r8
        L_0x0057:
            com.grow.common.utilities.ads.model.AdsCachedModel r10 = (com.grow.common.utilities.ads.model.AdsCachedModel) r10
            if (r10 == 0) goto L_0x0066
            java.util.ArrayList r0 = r10.getCachedAdList()
            if (r0 == 0) goto L_0x0066
            int r0 = r0.size()
            goto L_0x0067
        L_0x0066:
            r0 = r7
        L_0x0067:
            java.util.Map r10 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r10 = r10.get(r6)
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            if (r10 == 0) goto L_0x0098
            java.util.Iterator r10 = r10.iterator()
        L_0x0077:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x008f
            java.lang.Object r11 = r10.next()
            r12 = r11
            com.grow.common.utilities.ads.model.AdsCachedModel r12 = (com.grow.common.utilities.ads.model.AdsCachedModel) r12
            java.lang.String r12 = r12.getKeyFrom()
            boolean r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r12, r2)
            if (r12 == 0) goto L_0x0077
            goto L_0x0090
        L_0x008f:
            r11 = r8
        L_0x0090:
            com.grow.common.utilities.ads.model.AdsCachedModel r11 = (com.grow.common.utilities.ads.model.AdsCachedModel) r11
            if (r11 == 0) goto L_0x0098
            int r7 = r11.getAdListSize()
        L_0x0098:
            if (r0 >= r7) goto L_0x0103
            com.grow.common.utilities.ads.model.AdDataModel r7 = new com.grow.common.utilities.ads.model.AdDataModel
            r17 = 0
            r18 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 255(0xff, float:3.57E-43)
            r20 = 0
            r10 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r7.setAdActualPosition(r0)
            r7.setBannerAdType(r4)
            java.util.Map r10 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r6 = r10.get(r6)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            if (r6 == 0) goto L_0x00ea
            java.util.Iterator r6 = r6.iterator()
        L_0x00c5:
            boolean r10 = r6.hasNext()
            if (r10 == 0) goto L_0x00dd
            java.lang.Object r10 = r6.next()
            r11 = r10
            com.grow.common.utilities.ads.model.AdsCachedModel r11 = (com.grow.common.utilities.ads.model.AdsCachedModel) r11
            java.lang.String r11 = r11.getKeyFrom()
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r2)
            if (r11 == 0) goto L_0x00c5
            r8 = r10
        L_0x00dd:
            com.grow.common.utilities.ads.model.AdsCachedModel r8 = (com.grow.common.utilities.ads.model.AdsCachedModel) r8
            if (r8 == 0) goto L_0x00ea
            java.util.ArrayList r6 = r8.getCachedAdList()
            if (r6 == 0) goto L_0x00ea
            r6.add(r0, r7)
        L_0x00ea:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r26)
            r10 = 0
            r11 = -1
            r0 = r21
            r1 = r22
            r2 = r25
            r3 = r23
            r4 = r24
            r5 = r28
            r6 = r7
            r7 = r11
            r9 = r27
            BsUTWEAMAI(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x0103:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS.R7N8DF4OVS(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.BannerAdListener):void");
    }

    public static int SJowARcXwM(Context context, String str, String str2, String str3, String str4, FrameLayout frameLayout, boolean z, boolean z2, int i, AdDataModel adDataModel, BannerAdListener bannerAdListener) {
        FrameLayout frameLayout2 = frameLayout;
        boolean z3 = z;
        AdDataModel adDataModel2 = adDataModel;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (z3) {
            ref$ObjectRef.element = eyd3OXAZgV(context, str3, Integer.valueOf(i));
            frameLayout.removeAllViews();
            frameLayout2.addView((View) ref$ObjectRef.element);
            ((ShimmerFrameLayout) ref$ObjectRef.element).eyd3OXAZgV();
        } else {
            Context context2 = context;
            String str5 = str3;
        }
        C6269HISPj7KHQ7 hISPj7KHQ7 = new C6269HISPj7KHQ7(z3, ref$ObjectRef, frameLayout2);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = adDataModel2 != null ? Integer.valueOf(adDataModel.getAdActualPosition()) : null;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        AdDataModel adDataModel3 = adDataModel2 == null ? new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null) : adDataModel2;
        ref$ObjectRef3.element = adDataModel3;
        C6274Wja3o2vx62 wja3o2vx62 = r0;
        C6264eyd3OXAZgV eyd3oxazgv = new C6264eyd3OXAZgV(adDataModel2, str2, 2);
        AdDataModel adDataModel4 = adDataModel3;
        Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef3;
        String str6 = str3;
        Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef2;
        C6274Wja3o2vx62 wja3o2vx622 = new C6274Wja3o2vx62(str, frameLayout, z, ref$ObjectRef, ref$ObjectRef3, bannerAdListener, hISPj7KHQ7, ref$ObjectRef2, context, str2, str6, str4, z2, i);
        C6276eyd3OXAZgV eyd3oxazgv2 = new C6276eyd3OXAZgV(ref$ObjectRef4, context, str, str2, str4, str6, i, wja3o2vx62, bannerAdListener);
        if (!z2) {
            C6274Wja3o2vx62 wja3o2vx623 = wja3o2vx62;
            if (adDataModel4.getMBannerAdView() != null) {
                Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef4;
                if (Wja3o2vx62.Ooooo0o(((AdDataModel) ref$ObjectRef6.element).getLoadedTime(), C6287DxDJysLV5r.Wja3o2vx62())) {
                    wja3o2vx623.invoke(ref$ObjectRef6.element);
                } else {
                    eyd3oxazgv.invoke();
                    ref$ObjectRef6.element = new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
                    eyd3oxazgv2.invoke();
                }
            } else {
                eyd3oxazgv2.invoke();
            }
        } else if (adDataModel2 == null) {
            eyd3oxazgv2.invoke();
        } else if (Wja3o2vx62.Ooooo0o(adDataModel.getLoadedTime(), C6287DxDJysLV5r.Wja3o2vx62())) {
            wja3o2vx62.invoke(adDataModel2);
        } else {
            eyd3oxazgv.invoke();
            R7N8DF4OVS(context, str, str4, str3, str2, i, new C2490Oooo0o0(12), new BsUTWEAMAI(wja3o2vx62, str2, str3, bannerAdListener, 11));
            Unit unit = Unit.INSTANCE;
        }
        Integer num = (Integer) ref$ObjectRef5.element;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public static int Wja3o2vx62(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        R7N8DF4OVS.HISPj7KHQ7.getClass();
        return (int) (((float) ((cWbN6pumKk) eyd3OXAZgV.HISPj7KHQ7()).HISPj7KHQ7(context).HISPj7KHQ7().width()) / context.getResources().getDisplayMetrics().density);
    }

    public static void cWbN6pumKk(AdDataModel adDataModel, String str) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromBannerAdIdModelMap");
        ArrayList arrayList = (ArrayList) oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62().get("banner");
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (adsCachedModel != null) {
                arrayList2 = adsCachedModel.getCachedAdList();
            }
        }
        if (arrayList2 != null && oOOO0O0O.oO0oO0.OooOO0.o00000(arrayList2, adDataModel)) {
            C8259OooOO0O.OyIbF7L6XB(arrayList2).remove(adDataModel);
        }
    }

    public static ShimmerFrameLayout eyd3OXAZgV(Context context, String str, Integer num) {
        FrameLayout.LayoutParams layoutParams;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "bannerAdControl");
        ShimmerFrameLayout shimmerFrameLayout = new ShimmerFrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        shimmerFrameLayout.setLayoutParams(layoutParams2);
        View view = new View(context);
        if (str.equals(context.getResources().getString(R.string.ADLIB_CONST_INLINE_BANNER))) {
            layoutParams = new FrameLayout.LayoutParams(-1, (int) (((float) (num != null ? num.intValue() : 50)) * context.getResources().getDisplayMetrics().density));
        } else {
            AdSize HISPj7KHQ7 = HISPj7KHQ7(context, Wja3o2vx62.OooOoO0(context, str), (Integer) null);
            layoutParams = new FrameLayout.LayoutParams((int) (((float) HISPj7KHQ7.getWidth()) * context.getResources().getDisplayMetrics().density), (int) (((float) HISPj7KHQ7.getHeight()) * context.getResources().getDisplayMetrics().density));
        }
        layoutParams.gravity = 1;
        view.setBackgroundColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context, R.color.ads_lib_shimmer_placeholder));
        view.setLayoutParams(layoutParams);
        shimmerFrameLayout.addView(view);
        return shimmerFrameLayout;
    }
}
