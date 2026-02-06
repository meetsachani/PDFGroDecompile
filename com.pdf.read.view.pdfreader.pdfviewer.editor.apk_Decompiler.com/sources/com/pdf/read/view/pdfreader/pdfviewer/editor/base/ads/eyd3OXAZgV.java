package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.artifex.mupdf.fitz.PDFWidget;
import com.grow.common.utilities.ads.AdModuleController;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdInListDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00O0O.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0o0OOOO.C6290eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooo.C7081DxDJysLV5r;
import oOOO0O0O.o0oooo.C7082HISPj7KHQ7;
import oOOO0O0O.o0oooo.C7083OooO;
import oOOO0O0O.o0oooo.C7084OooO00o;
import oOOO0O0O.o0oooo.C7087OooO0Oo;
import oOOO0O0O.o0oooo.C7088OooO0o;
import oOOO0O0O.o0oooo.C7090OooO0oO;
import oOOO0O0O.o0oooo.C7091OooO0oo;
import oOOO0O0O.o0oooo.C7092OooOO0o;
import oOOO0O0O.o0oooo.C7095OyIbF7L6XB;
import oOOO0O0O.o0oooo.C7097SJowARcXwM;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0oooo.C7099cWbN6pumKk;
import oOOO0O0O.o0oooo.C7100eyd3OXAZgV;
import oOOO0O0O.o0oooo.OooOOO;
import oOOO0O0O.o0oooo.OooOOO0;
import oOOO0O0O.oO00000o.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV {
    public static final eyd3OXAZgV HISPj7KHQ7 = new Object();
    @NotNull
    private static final oOOO0O0O.oO000.eyd3OXAZgV hltvUserController = new Object();
    private static long timeForCappingAdVisible;

    public static void BsUTWEAMAI(Context context, String str, boolean z, AdInListDataModel adInListDataModel, int i, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context2, "context");
        C7087OooO0Oo oooO0Oo = new C7087OooO0Oo(hISPj7KHQ7, 0);
        C7087OooO0Oo oooO0Oo2 = new C7087OooO0Oo(hISPj7KHQ72, 1);
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) OooOO0.o0000(new AdsCacheController().getAdmobBackUpIDForBanner("adaptive_banner"));
        AdDataModel adDataModel = null;
        if (rCBackupAdAdIdDataModel != null) {
            AdModuleController.Companion companion = AdModuleController.Companion;
            AdDataModel bannerAdLoadedItem = companion.with().getBannerAdLoadedItem(rCBackupAdAdIdDataModel.getKeyFrom(), "adaptive_banner");
            if (bannerAdLoadedItem != null) {
                companion.with().setDataInListItem(adInListDataModel != null ? adInListDataModel.getAdDataModel() : null, bannerAdLoadedItem);
            }
        }
        if (rCBackupAdAdIdDataModel != null) {
            AdModuleController.loadInlineBannerAdsInList$default(AdModuleController.Companion.with(), context, str, rCBackupAdAdIdDataModel.getKeyFrom(), z, PreferenceHolder.INSTANCE.isSubscribed(context2), rCBackupAdAdIdDataModel.getAdid(), (BannerAdListener) null, adInListDataModel != null ? adInListDataModel.getAdDataModel() : null, i, (String) null, 100, new C7083OooO(oooO0Oo2, oooO0Oo, context, str, z, adInListDataModel, hISPj7KHQ7, hISPj7KHQ72), 576, (Object) null);
            return;
        }
        if (adInListDataModel != null) {
            adDataModel = adInListDataModel.getAdDataModel();
        }
        oooO0Oo.invoke(adDataModel, Integer.valueOf(i));
    }

    public static void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv, Activity activity, ArrayList arrayList, String str, String str2, boolean z, int i) {
        eyd3oxazgv.getClass();
        Activity activity2 = activity;
        AdModuleController.Companion.with().loadAppOpenInOnPause(activity, str2, str, z, PreferenceHolder.INSTANCE.isSubscribed(activity), i, new AdsCacheController().allTogetherRequested(), arrayList, new C6668Wja3o2vx62(17));
    }

    public static Unit HISPj7KHQ7(long j) {
        hltvUserController.HISPj7KHQ7(j, new C6290eyd3OXAZgV(1));
        return Unit.INSTANCE;
    }

    public static void OooO(Activity activity, String str, String str2, boolean z, ViewGroup viewGroup, FrameLayout frameLayout, boolean z2, Function0 function0, Function0 function02, int i) {
        Activity activity2 = activity;
        HISPj7KHQ7.OooO0oo(activity, str, str2, z, PreferenceHolder.INSTANCE.isSubscribed(activity), viewGroup, frameLayout, true, true, (i & 1024) != 0 ? false : z2, function0, function02);
    }

    public static /* synthetic */ void OooO0O0(Context context, String str, String str2, boolean z, boolean z2, boolean z3, int i) {
        eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
        if ((i & 32) != 0) {
            z3 = true;
        }
        eyd3oxazgv.OooO00o(context, str, str2, z, z2, z3, new C7098Wja3o2vx62(0));
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Triple OooO0Oo(android.app.Activity r60, java.lang.String r61, java.lang.String r62, boolean r63, boolean r64, boolean r65, boolean r66, boolean r67, android.view.ViewGroup r68, android.widget.FrameLayout r69, boolean r70, boolean r71, java.lang.String r72, java.lang.String r73, boolean r74, boolean r75, kotlin.jvm.functions.Function0 r76, kotlin.jvm.functions.Function0 r77, kotlin.jvm.functions.Function0 r78, kotlin.jvm.functions.Function0 r79) {
        /*
            r15 = r62
            r14 = r73
            java.lang.String r0 = "activity"
            r13 = r60
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "actName"
            r12 = r61
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "adType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "nativeAdFrom"
            r6 = r72
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "bannerAdFrom"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "loadCallback"
            r11 = r76
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "failedCallback"
            r10 = r77
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            r0 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.String r8 = ""
            if (r69 != 0) goto L_0x0040
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r8, r8, r7)
            return r0
        L_0x0040:
            java.lang.String r9 = "native"
            boolean r0 = r15.equals(r9)
            java.lang.String r5 = "banner"
            if (r0 == 0) goto L_0x004e
            java.lang.String r0 = "small_native"
        L_0x004c:
            r4 = r0
            goto L_0x0058
        L_0x004e:
            boolean r0 = r15.equals(r5)
            if (r0 == 0) goto L_0x0057
            java.lang.String r0 = "adaptive_banner"
            goto L_0x004c
        L_0x0057:
            r4 = r15
        L_0x0058:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController r3 = new com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.AdsCacheController
            r37 = r3
            r3.<init>()
            oOOO0O0O.o0oooo.DxDJysLV5r r57 = new oOOO0O0O.o0oooo.DxDJysLV5r
            r53 = r57
            r16 = r57
            r17 = r60
            r18 = r68
            r19 = r69
            r20 = r4
            r21 = r61
            r22 = r72
            r23 = r73
            r24 = r78
            r25 = r79
            r26 = r77
            r27 = r76
            r28 = r63
            r29 = r64
            r30 = r65
            r31 = r66
            r32 = r70
            r33 = r71
            r34 = r74
            r35 = r75
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            oOOO0O0O.o0oooo.BsUTWEAMAI r2 = new oOOO0O0O.o0oooo.BsUTWEAMAI
            r41 = r2
            r0 = r2
            r1 = r60
            r6 = r2
            r2 = r61
            r10 = r3
            r3 = r62
            r15 = r4
            r4 = r63
            r11 = r5
            r5 = r64
            r0.<init>(r1, r2, r3, r4, r5)
            oOOO0O0O.o0oooo.R7N8DF4OVS r0 = new oOOO0O0O.o0oooo.R7N8DF4OVS
            r36 = r0
            r38 = r72
            r39 = r65
            r40 = r70
            r42 = r71
            r43 = r68
            r44 = r60
            r45 = r61
            r46 = r63
            r47 = r64
            r48 = r69
            r49 = r74
            r50 = r77
            r51 = r76
            r52 = r67
            r54 = r66
            r55 = r78
            r56 = r79
            r36.<init>(r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
            r1 = 0
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r15, r11, r1)
            if (r2 != 0) goto L_0x00f3
            java.lang.String r2 = "collapsive"
            boolean r2 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r15, r2, r1)
            if (r2 == 0) goto L_0x00dd
            goto L_0x00f3
        L_0x00dd:
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r15, r9, r1)
            if (r1 == 0) goto L_0x00ed
            java.lang.Object r0 = r0.invoke()
            kotlin.Pair r0 = (kotlin.Pair) r0
        L_0x00e9:
            r66 = r15
            goto L_0x0176
        L_0x00ed:
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r8, r7)
            goto L_0x00e9
        L_0x00f3:
            java.lang.String r0 = "square_banner"
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x00fe
            java.lang.String r0 = "ca-app-pub-2613001078711441/4736784291"
            goto L_0x010b
        L_0x00fe:
            java.lang.String r0 = "large_banner"
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x0109
            java.lang.String r0 = "ca-app-pub-2613001078711441/8017553752"
            goto L_0x010b
        L_0x0109:
            java.lang.String r0 = "ca-app-pub-2613001078711441/8983539736"
        L_0x010b:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.RCBackupAdAdIdDataModel r32 = r10.getAdMobMainIDForBanner(r14, r15, r0)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r9 = r32.getKeyFrom()
            if (r71 == 0) goto L_0x011c
            java.lang.String r0 = "bkup"
            r6.invoke(r0)
        L_0x011c:
            oOOO0O0O.o0oooo.OooO0o0 r0 = new oOOO0O0O.o0oooo.OooO0o0
            r33 = r0
            r1 = r10
            r2 = r15
            r3 = r69
            r4 = r77
            r5 = r60
            r6 = r61
            r7 = r63
            r8 = r65
            r10 = r9
            r9 = r74
            r58 = r10
            r10 = r75
            r59 = r11
            r11 = r76
            r12 = r67
            r13 = r57
            r14 = r62
            r66 = r15
            r15 = r73
            r16 = r64
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r17 = r60
            r18 = r61
            r19 = r66
            r20 = r63
            r21 = r65
            r22 = r69
            r23 = r74
            r24 = r75
            r25 = r76
            r26 = r67
            r27 = r57
            r28 = r62
            r29 = r73
            r30 = r64
            r31 = r77
            int r0 = OooO0o(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r58
            r1 = r59
            r1.<init>(r2, r0)
            r0 = r1
        L_0x0176:
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r2 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r15 = r66
            r1.<init>(r15, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO0Oo(android.app.Activity, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, boolean, android.view.ViewGroup, android.widget.FrameLayout, boolean, boolean, java.lang.String, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):kotlin.Triple");
    }

    public static final int OooO0o(Activity activity, String str, String str2, boolean z, boolean z2, FrameLayout frameLayout, boolean z3, boolean z4, Function0 function0, boolean z5, C7081DxDJysLV5r dxDJysLV5r, String str3, String str4, boolean z6, Function0 function02, RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel, Function0 function03) {
        Activity activity2 = activity;
        String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
        String adid = rCBackupAdAdIdDataModel.getAdid();
        oOOO0O0O.o0oooo.OooOO0 oooOO0 = new oOOO0O0O.o0oooo.OooOO0(function0, rCBackupAdAdIdDataModel, function03, z5, dxDJysLV5r, str3, activity, str, str4, z6, frameLayout, function02);
        if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(keyFrom, EventKeys.backUpID, false)) {
            Log.e("AdController", "showBannerAds: This is the main adUnitId required OnLoad Banner Ad");
            AdModuleController.Companion.with().runtimeLoadBannerAdsWithLegacyClass(activity, str, str2, z4, z, PreferenceHolder.INSTANCE.isSubscribed(activity2), frameLayout, keyFrom, new Pair(adid, ""), z3, false, oooOO0);
            return -1;
        }
        return AdModuleController.Companion.with().showBannerAds(activity, str, keyFrom, str2, adid, z, PreferenceHolder.INSTANCE.isSubscribed(activity2), frameLayout, z3, z2, 50, oooOO0);
    }

    public static void OooO0o0(eyd3OXAZgV eyd3oxazgv, Activity activity, String str, String str2, boolean z, boolean z2, boolean z3, ViewGroup viewGroup, FrameLayout frameLayout, boolean z4, boolean z5, String str3, String str4, boolean z6, boolean z7, Function0 function0, Function0 function02, int i) {
        boolean z8;
        int i2 = i;
        if ((i2 & 16) != 0) {
            eyd3oxazgv.getClass();
            z8 = PreferenceHolder.INSTANCE.isSubscribed(activity);
        } else {
            Activity activity2 = activity;
            z8 = z2;
        }
        boolean z9 = (i2 & 1024) != 0 ? true : z4;
        boolean z10 = (i2 & 2048) != 0 ? true : z5;
        eyd3oxazgv.getClass();
        OooO0Oo(activity, str, str2, z, z8, z3, false, false, viewGroup, frameLayout, z9, z10, str3, str4, z6, z7, function0, function02, (Function0) null, (Function0) null);
    }

    public static void OooO0oO(Activity activity, String str, String str2, boolean z, ViewGroup viewGroup, FrameLayout frameLayout, boolean z2, String str3, String str4, Function0 function0, Function0 function02, C7053OooOOOO oooOOOO, Oooo000 oooo000, int i) {
        Activity activity2 = activity;
        boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(activity2);
        C7053OooOOOO oooOOOO2 = (i & 65536) != 0 ? new C7053OooOOOO(25) : function0;
        C7053OooOOOO oooOOOO3 = (i & 131072) != 0 ? new C7053OooOOOO(26) : function02;
        C7053OooOOOO oooOOOO4 = (i & 262144) != 0 ? null : oooOOOO;
        Oooo000 oooo0002 = (i & PDFWidget.PDF_CH_FIELD_IS_SORT) != 0 ? null : oooo000;
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str2, "adType");
        C8255OooO0o0.OooOOO0(oooOOOO2, "loadCallback");
        C8255OooO0o0.OooOOO0(oooOOOO3, "failedCallback");
        C7100eyd3OXAZgV eyd3oxazgv = r0;
        AdModuleController with = AdModuleController.Companion.with();
        C7100eyd3OXAZgV eyd3oxazgv2 = new C7100eyd3OXAZgV(activity, viewGroup, frameLayout, str, str2, str3, str4, oooOOOO2, oooOOOO3, oooOOOO4, oooo0002, z, isSubscribed, true, false, false, z2, true, false);
        with.initNativeAdLoadingCallback(str3, eyd3oxazgv);
    }

    public static void OooOO0(eyd3OXAZgV eyd3oxazgv, Activity activity, String str, String str2, String str3, boolean z, int i, Function1 function1) {
        eyd3oxazgv.getClass();
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(function1, 2);
        Activity activity2 = activity;
        AdModuleController.Companion.with().loadCachedInterstitialAd(activity, str, str3, str2, z, PreferenceHolder.INSTANCE.isSubscribed(activity), i, new AdsCacheController().allTogetherRequested(), wja3o2vx62);
    }

    public static void OooOO0O(Context context, String str, boolean z, AdInListDataModel adInListDataModel, int i, C7091OooO0oo oooO0oo, C6355eyd3OXAZgV eyd3oxazgv) {
        String str2;
        T t;
        String str3;
        C8255OooO0o0.OooOOO0(context, "context");
        int i2 = i;
        C7099cWbN6pumKk cwbn6pumkk = new C7099cWbN6pumKk(context, str, z, adInListDataModel, i2, oooO0oo, eyd3oxazgv);
        C7095OyIbF7L6XB oyIbF7L6XB = new C7095OyIbF7L6XB(str, adInListDataModel, new C7097SJowARcXwM(context, str, z), eyd3oxazgv, i2);
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("native", EventKeys.homeList, "ca-app-pub-2613001078711441/4001245171");
        AdDataModel nativeAdLoadedItem = AdModuleController.Companion.with().getNativeAdLoadedItem(adMobMainID.getKeyFrom());
        if (nativeAdLoadedItem != null) {
            nativeAdLoadedItem.setCallback(new C7084OooO00o(cwbn6pumkk, nativeAdLoadedItem, adMobMainID, 0));
            oyIbF7L6XB.invoke(nativeAdLoadedItem, adMobMainID.getKeyFrom());
            return;
        }
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID("native").iterator();
        while (true) {
            str2 = null;
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isNativeAdLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        AdModuleController with = AdModuleController.Companion.with();
        if (rCBackupAdAdIdDataModel == null || (str3 = rCBackupAdAdIdDataModel.getKeyFrom()) == null) {
            str3 = "";
        }
        AdDataModel nativeAdLoadedItem2 = with.getNativeAdLoadedItem(str3);
        if (nativeAdLoadedItem2 != null) {
            nativeAdLoadedItem2.setCallback(new C7084OooO00o(cwbn6pumkk, nativeAdLoadedItem2, adMobMainID, 1));
            if (rCBackupAdAdIdDataModel != null) {
                str2 = rCBackupAdAdIdDataModel.getKeyFrom();
            }
            oyIbF7L6XB.invoke(nativeAdLoadedItem2, str2);
            return;
        }
        oooO0oo.invoke(adInListDataModel, Integer.valueOf(i));
    }

    public static void OooOO0o(Context context, String str, String str2, String str3, boolean z, boolean z2, Function0 function0, Function0 function02) {
        String str4;
        T t;
        String str5 = str3;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        AdsCacheController adsCacheController = new AdsCacheController();
        int hashCode = str3.hashCode();
        String str6 = "ca-app-pub-2613001078711441/8983539736";
        if (hashCode == 1333499157) {
            boolean equals = str5.equals("adaptive_banner");
        } else if (hashCode != 1675802800) {
            if (hashCode == 1998919822 && str5.equals("square_banner")) {
                str6 = "ca-app-pub-2613001078711441/4736784291";
            }
        } else if (str5.equals("large_banner")) {
            str6 = "ca-app-pub-2613001078711441/8017553752";
        }
        String str7 = str2;
        RCBackupAdAdIdDataModel adMobMainIDForBanner = adsCacheController.getAdMobMainIDForBanner(str2, str5, str6);
        Iterator<T> it2 = adsCacheController.getAdmobBackUpIDForBanner(str5).iterator();
        while (true) {
            str4 = null;
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (((RCBackupAdAdIdDataModel) t).getAdid().length() > 0) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        String adID = adsCacheController.getAdID("banner", adMobMainIDForBanner.getAdid());
        if (rCBackupAdAdIdDataModel != null) {
            str4 = rCBackupAdAdIdDataModel.getAdid();
        }
        if (str4 == null) {
            str4 = "";
        }
        AdModuleController.Companion.with().loadBannerAdsWithoutCaching(context, str, str2, str3, false, z2, z, true, false, (FrameLayout) null, new Pair(adID, adsCacheController.getAdID("banner", str4)), new C7092OooOO0o(function0, function02, 0));
    }

    public static void OooOOO0(int i, Context context, eyd3OXAZgV eyd3oxazgv, String str, String str2, String str3, Function1 function1, boolean z, boolean z2, boolean z3) {
        eyd3oxazgv.getClass();
        OooOOO oooOOO = new OooOOO(function1, context, str, str3, z, z2);
        AdModuleController.Companion.with().preLoadCachedNative(context, str, str3, z, z2, str2, z3, i, new AdsCacheController().allTogetherRequested(), oooOOO);
    }

    public static void OooOOOO(Activity activity, String str, String str2, String str3, boolean z, boolean z2, int i) {
        eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
        if ((i & 16) != 0) {
            z = true;
        }
        eyd3oxazgv.OooOOO(activity, str, str2, str3, z, z2, PreferenceHolder.INSTANCE.isSubscribed(activity), new oOOO0O0O.o.HISPj7KHQ7(29));
    }

    public static void OooOOOo(eyd3OXAZgV eyd3oxazgv, Activity activity, String str, String str2, String str3, boolean z, int i) {
        eyd3oxazgv.getClass();
        C6668Wja3o2vx62 wja3o2vx62 = new C6668Wja3o2vx62(18);
        Activity activity2 = activity;
        AdModuleController.Companion.with().loadCachedRewardAd(activity, str, str3, str2, z, PreferenceHolder.INSTANCE.isSubscribed(activity), i, new AdsCacheController().allTogetherRequested(), wja3o2vx62);
    }

    public static void OooOOo(Activity activity, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1) {
        T t;
        String str3 = str2;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str4 = str;
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str3, "adFrom");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("int", str3, "ca-app-pub-2613001078711441/2944744990");
        C7091OooO0oo oooO0oo = new C7091OooO0oo(adsCacheController, activity, str, z, function1, 0);
        eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
        if (z3) {
            eyd3oxazgv.SJowARcXwM(activity, str, "gen", z, new C7098Wja3o2vx62(1));
            Unit unit = Unit.INSTANCE;
        } else if (z4) {
            eyd3oxazgv.SJowARcXwM(activity, str, EventKeys.backUpID, z, new C7098Wja3o2vx62(1));
            Unit unit2 = Unit.INSTANCE;
        }
        if (AdModuleController.Companion.with().isIntAdLoadingStatus(adMobMainID.getKeyFrom()) == 1) {
            oooO0oo.invoke(adMobMainID, Boolean.valueOf(z2));
            return;
        }
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID("int").iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isIntAdLoadingStatus(((RCBackupAdAdIdDataModel) t).getKeyFrom()) == 1) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        if (rCBackupAdAdIdDataModel != null) {
            oooO0oo.invoke(rCBackupAdAdIdDataModel, Boolean.TRUE);
        } else {
            function1.invoke(0);
        }
    }

    public static void OooOOo0(Activity activity, String str, boolean z, ArrayList arrayList, Function1 function1) {
        T t;
        C8255OooO0o0.OooOOO0(activity, "activity");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("appOpen", str, "ca-app-pub-2613001078711441/7940490180");
        C7088OooO0o oooO0o = new C7088OooO0o(adsCacheController, activity, z, true, arrayList, function1);
        if (AdModuleController.Companion.with().isAppOpenLoaded(str)) {
            oooO0o.invoke(adMobMainID);
            return;
        }
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID("appOpen").iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isAppOpenLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        if (rCBackupAdAdIdDataModel != null) {
            oooO0o.invoke(rCBackupAdAdIdDataModel);
        } else {
            function1.invoke(2);
        }
    }

    public static /* synthetic */ void OooOOoo(Activity activity, String str, String str2, boolean z, boolean z2, Function1 function1, int i) {
        if ((i & 4) != 0) {
            str2 = activity.getResources().getString(R.string.ADLIB_CONST_APP);
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z2 = true;
        }
        OooOOo(activity, str, str3, z, z2, true, true, function1);
    }

    public static void OooOo0(Activity activity, String str, String str2, FrameLayout frameLayout, String str3, boolean z, boolean z2, Function0 function0, Function0 function02) {
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        AdModuleController.Companion.with().showBannerAdsWithoutCaching(activity, str, str2, str3, frameLayout, true, true, z2, z, new C7092OooOO0o(function0, function02, 1));
    }

    public static void OooOo00(Activity activity, String str, Function1 function1, boolean z) {
        T t;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID(s.j, "gen", "ca-app-pub-2613001078711441/2197897895");
        C7082HISPj7KHQ7 hISPj7KHQ7 = new C7082HISPj7KHQ7(activity, str, adsCacheController, z, function1);
        if (AdModuleController.Companion.with().isAdRewardLoaded(adMobMainID.getKeyFrom())) {
            hISPj7KHQ7.invoke(adMobMainID);
            return;
        }
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID(s.j).iterator();
        while (true) {
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isAdRewardLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        if (rCBackupAdAdIdDataModel != null) {
            hISPj7KHQ7.invoke(rCBackupAdAdIdDataModel);
        } else {
            function1.invoke(0);
        }
    }

    public static void OooOo0O(Context context, String str, boolean z, FrameLayout frameLayout, ConstraintLayout constraintLayout, Function0 function0, Function0 function02) {
        String str2;
        T t;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(frameLayout, "nativeAdFrameLayout");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("native", EventKeys.call_end, "ca-app-pub-2613001078711441/4001245171");
        Iterator<T> it2 = adsCacheController.getAdmobBackUpID("native").iterator();
        while (true) {
            str2 = null;
            if (!it2.hasNext()) {
                t = null;
                break;
            }
            t = it2.next();
            if (AdModuleController.Companion.with().isNativeAdLoaded(((RCBackupAdAdIdDataModel) t).getKeyFrom())) {
                break;
            }
        }
        RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel = (RCBackupAdAdIdDataModel) t;
        String adID = adsCacheController.getAdID("native", adMobMainID.getAdid());
        if (rCBackupAdAdIdDataModel != null) {
            str2 = rCBackupAdAdIdDataModel.getAdid();
        }
        if (str2 == null) {
            str2 = "";
        }
        AdModuleController.Companion.with().showSingleNativeAllAd(context, str, true, z, false, true, true, true, frameLayout, constraintLayout, (Pair<Integer, Integer>) null, EventKeys.call_end, new Pair(adID, adsCacheController.getAdID("native", str2)), true, new C7092OooOO0o(function0, function02, 2));
    }

    public static /* synthetic */ void OyIbF7L6XB(Activity activity, String str, String str2, boolean z, int i) {
        eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
        if ((i & 4) != 0) {
            str2 = activity.getResources().getString(R.string.ADLIB_CONST_APP);
        }
        eyd3oxazgv.SJowARcXwM(activity, str, str2, z, new C7098Wja3o2vx62(2));
    }

    public static void cWbN6pumKk(int i, Context context, eyd3OXAZgV eyd3oxazgv, String str, String str2, String str3, Function1 function1, boolean z, boolean z2, boolean z3) {
        int i2 = i;
        Context context2 = context;
        String str4 = str3;
        boolean z4 = (i2 & 64) != 0 ? true : z3;
        C7098Wja3o2vx62 wja3o2vx62 = (i2 & 256) != 0 ? new C7098Wja3o2vx62(4) : function1;
        eyd3oxazgv.getClass();
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        C8255OooO0o0.OooOOO0(str4, "bannerAdControl");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "callback");
        AdsCacheController adsCacheController = new AdsCacheController();
        for (RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel : adsCacheController.getAdmobBackUpIDForBanner(str4)) {
            String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
            AdModuleController.preLoadCachedBanner$default(AdModuleController.Companion.with(), context, str, keyFrom, adsCacheController.getAdID("banner", rCBackupAdAdIdDataModel.getAdid()), z, PreferenceHolder.INSTANCE.isSubscribed(context2), rCBackupAdAdIdDataModel.getVolume(), new AdsCacheController().allTogetherRequested(), new OooOOO0(wja3o2vx62, keyFrom, z4, context, str, str3, z, z2), str3, 0, 1024, (Object) null);
            String str5 = str;
            adsCacheController = adsCacheController;
            wja3o2vx62 = wja3o2vx62;
        }
    }

    public static void eyd3OXAZgV(Context context, Function1 function1) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new AdController$loadAdsData$1(AdModuleController.Companion.with().setEvents(new HISPj7KHQ7(context)).setEventsBundle(new Wja3o2vx62(context)).setOpenAdEventCallback(new C7090OooO0oO(function1, context)).setHltvEventCallback(new C7098Wja3o2vx62(5)).setFacebookEventCallback(new C4056HISPj7KHQ7(context, 8)).setIsProductionMode(true).setWantToShowLogOfOpenAd(false), (C9872eyd3OXAZgV<? super AdController$loadAdsData$1>) null), 3);
    }

    public final void OooO00o(Context context, String str, String str2, boolean z, boolean z2, boolean z3, Function1 function1) {
        String str3 = str2;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str3, "adFrom");
        C8255OooO0o0.OooOOO0(function1, "callback");
        AdsCacheController adsCacheController = new AdsCacheController();
        if (!oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str3, EventKeys.backUpID, false)) {
            RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("native", str3, "ca-app-pub-2613001078711441/4001245171");
            OooOOO0(adMobMainID.getVolume(), context, this, str, adsCacheController.getAdID("native", adMobMainID.getAdid()), adMobMainID.getKeyFrom(), function1, z, z2, z3);
        }
        for (RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel : adsCacheController.getAdmobBackUpID("native")) {
            eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
            String keyFrom = rCBackupAdAdIdDataModel.getKeyFrom();
            OooOOO0(rCBackupAdAdIdDataModel.getVolume(), context, eyd3oxazgv, str, adsCacheController.getAdID("native", rCBackupAdAdIdDataModel.getAdid()), keyFrom, function1, z, z2, true);
        }
    }

    public final void OooO0OO(Activity activity, String str, String str2, boolean z) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID(s.j, str2, "ca-app-pub-2613001078711441/2197897895");
        Activity activity2 = activity;
        String str3 = str;
        OooOOOo(this, activity2, str3, adsCacheController.getAdID(s.j, adMobMainID.getAdid()), adMobMainID.getKeyFrom(), z, adMobMainID.getVolume());
        for (RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel : adsCacheController.getAdmobBackUpID(s.j)) {
            Activity activity3 = activity;
            String str4 = str;
            OooOOOo(HISPj7KHQ7, activity3, str4, adsCacheController.getAdID(s.j, rCBackupAdAdIdDataModel.getAdid()), rCBackupAdAdIdDataModel.getKeyFrom(), z, rCBackupAdAdIdDataModel.getVolume());
        }
    }

    public final void OooO0oo(Activity activity, String str, String str2, boolean z, boolean z2, ViewGroup viewGroup, FrameLayout frameLayout, boolean z3, boolean z4, boolean z5, Function0 function0, Function0 function02) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adType");
        C8255OooO0o0.OooOOO0(function0, "loadCallback");
        C8255OooO0o0.OooOOO0(function02, "failedCallback");
        if (frameLayout != null) {
            OooO0o0(this, activity, str, str2, z, z2, true, viewGroup, frameLayout, z3, z4, "gen", "gen", true, z5, function0, function02, 786624);
        }
    }

    public final void OooOOO(Activity activity, String str, String str2, String str3, boolean z, boolean z2, boolean z3, Function1 function1) {
        String str4 = str3;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        String str5 = str;
        C8255OooO0o0.OooOOO0(str, "actName");
        String str6 = str2;
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        C8255OooO0o0.OooOOO0(str3, "adType");
        C8255OooO0o0.OooOOO0(function1, "callback");
        if (!z2) {
            return;
        }
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str3, "native", true)) {
            OooO00o(activity, str, str2, true, z3, z, function1);
        } else {
            cWbN6pumKk(128, activity, this, str, str2, str3, function1, true, z3, z);
        }
    }

    public final void R7N8DF4OVS(Activity activity, String str, boolean z, List list) {
        String str2 = str;
        List list2 = list;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "adFrom");
        C8255OooO0o0.OooOOO0(list2, "activities");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("appOpen", str, "ca-app-pub-2613001078711441/7940490180");
        String keyFrom = adMobMainID.getKeyFrom();
        String adID = adsCacheController.getAdID("appOpen", adMobMainID.getAdid());
        Iterable<Class> iterable = list2;
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
        for (Class add : iterable) {
            arrayList.add(add);
        }
        DxDJysLV5r(this, activity, OooOO0.o0000ooO(arrayList), keyFrom, adID, z, adMobMainID.getVolume());
        for (RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel : adsCacheController.getAdmobBackUpID("appOpen")) {
            eyd3OXAZgV eyd3oxazgv = HISPj7KHQ7;
            String keyFrom2 = rCBackupAdAdIdDataModel.getKeyFrom();
            String adID2 = adsCacheController.getAdID("appOpen", rCBackupAdAdIdDataModel.getAdid());
            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (Class add2 : iterable) {
                arrayList2.add(add2);
            }
            DxDJysLV5r(eyd3oxazgv, activity, OooOO0.o0000ooO(arrayList2), keyFrom2, adID2, z, rCBackupAdAdIdDataModel.getVolume());
        }
    }

    public final void SJowARcXwM(Activity activity, String str, String str2, boolean z, Function1 function1) {
        String str3 = str2;
        Activity activity2 = activity;
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str3, "adFrom");
        C8255OooO0o0.OooOOO0(function1, "adCallback");
        AdsCacheController adsCacheController = new AdsCacheController();
        RCBackupAdAdIdDataModel adMobMainID = adsCacheController.getAdMobMainID("int", str3, "ca-app-pub-2613001078711441/2944744990");
        OooOO0(this, activity, str, adsCacheController.getAdID("int", adMobMainID.getAdid()), adMobMainID.getKeyFrom(), z, adMobMainID.getVolume(), function1);
        for (RCBackupAdAdIdDataModel rCBackupAdAdIdDataModel : adsCacheController.getAdmobBackUpID("int")) {
            OooOO0(HISPj7KHQ7, activity, str, adsCacheController.getAdID("int", rCBackupAdAdIdDataModel.getAdid()), rCBackupAdAdIdDataModel.getKeyFrom(), z, rCBackupAdAdIdDataModel.getVolume(), function1);
        }
    }

    public final boolean Wja3o2vx62(String str, boolean z) {
        boolean z2 = false;
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(str, EventKeys.backUpID, false)) {
            return AdModuleController.Companion.with().isIntAdLoadingStatus(str) == 1;
        }
        if (AdModuleController.Companion.with().isIntAdLoadingStatus(str) == 1) {
            z2 = true;
        }
        return (z2 || !z) ? z2 : Wja3o2vx62(EventKeys.backUpID, true);
    }
}
