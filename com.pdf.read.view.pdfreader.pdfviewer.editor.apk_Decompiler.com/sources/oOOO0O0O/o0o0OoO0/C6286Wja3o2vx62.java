package oOOO0O0O.o0o0OOO0;

import com.google.android.gms.ads.rewarded.RewardItem;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OOO0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6286Wja3o2vx62 {
    @NotNull
    private static String ADS_REWARD = "ads_reward";
    /* access modifiers changed from: private */
    @NotNull
    public static String CLICK = "f_click";
    /* access modifiers changed from: private */
    @NotNull
    public static String DISMISS = "f_dismiss";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_LOAD = "f_ftl";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_SHOW = "f_fts";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static String IMPRESSION = "f_impr";
    /* access modifiers changed from: private */
    @NotNull
    public static String LOAD = "f_load";
    @NotNull
    private static String REQUEST = "f_request";
    /* access modifiers changed from: private */
    @NotNull
    public static String SHOW = "f_show";
    private static String TAG = "Wja3o2vx62";
    /* access modifiers changed from: private */
    public static boolean wantToGiveRewardAfterFullAdViewed = true;

    public static void HISPj7KHQ7(RewardItem rewardItem) {
        C8255OooO0o0.OooOOO0(rewardItem, "it");
        wantToGiveRewardAfterFullAdViewed = false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooO0O0(android.app.Activity r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, kotlin.jvm.functions.Function0 r27, com.grow.common.utilities.ads.FullScreenLoadListener r28) {
        /*
            r10 = r23
            r8 = r25
            r11 = r26
            java.lang.String r0 = "activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "actName"
            r9 = r24
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "keyForAdIDFromAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "adID"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r1 = "reward"
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x0058
            java.util.Iterator r0 = r0.iterator()
        L_0x0030:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0048
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x0030
            goto L_0x0049
        L_0x0048:
            r4 = r3
        L_0x0049:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x0058
            java.util.ArrayList r0 = r4.getCachedAdList()
            if (r0 == 0) goto L_0x0058
            int r0 = r0.size()
            goto L_0x0059
        L_0x0058:
            r0 = r2
        L_0x0059:
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r4 = r4.get(r1)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x008b
            java.util.Iterator r4 = r4.iterator()
        L_0x0069:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0081
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.grow.common.utilities.ads.model.AdsCachedModel r6 = (com.grow.common.utilities.ads.model.AdsCachedModel) r6
            java.lang.String r6 = r6.getKeyFrom()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r8)
            if (r6 == 0) goto L_0x0069
            goto L_0x0082
        L_0x0081:
            r5 = r3
        L_0x0082:
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            if (r5 == 0) goto L_0x008b
            int r4 = r5.getAdListSize()
            goto L_0x008c
        L_0x008b:
            r4 = r2
        L_0x008c:
            if (r0 >= r4) goto L_0x0205
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r4 = r4.get(r1)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x00db
            java.util.Iterator r4 = r4.iterator()
        L_0x009e:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00b6
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.grow.common.utilities.ads.model.AdsCachedModel r6 = (com.grow.common.utilities.ads.model.AdsCachedModel) r6
            java.lang.String r6 = r6.getKeyFrom()
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r8)
            if (r6 == 0) goto L_0x009e
            goto L_0x00b7
        L_0x00b6:
            r5 = r3
        L_0x00b7:
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            if (r5 == 0) goto L_0x00db
            java.util.ArrayList r4 = r5.getCachedAdList()
            if (r4 == 0) goto L_0x00db
            com.grow.common.utilities.ads.model.AdDataModel r5 = new com.grow.common.utilities.ads.model.AdDataModel
            r19 = 0
            r20 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 255(0xff, float:3.57E-43)
            r22 = 0
            r12 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r4.add(r0, r5)
        L_0x00db:
            java.util.Map r4 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r1 = r4.get(r1)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L_0x0116
            java.util.Iterator r1 = r1.iterator()
        L_0x00eb:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0103
            java.lang.Object r4 = r1.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x00eb
            goto L_0x0104
        L_0x0103:
            r4 = r3
        L_0x0104:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x0116
            java.util.ArrayList r1 = r4.getCachedAdList()
            if (r1 == 0) goto L_0x0116
            java.lang.Object r0 = r1.get(r0)
            com.grow.common.utilities.ads.model.AdDataModel r0 = (com.grow.common.utilities.ads.model.AdDataModel) r0
            r12 = r0
            goto L_0x0117
        L_0x0116:
            r12 = r3
        L_0x0117:
            java.lang.String r0 = "message"
            java.lang.String r1 = "AdLibrary"
            if (r12 == 0) goto L_0x01de
            boolean r4 = r12.isAdLoading()
            if (r4 != 0) goto L_0x0205
            com.google.android.gms.ads.rewarded.RewardedAd r4 = r12.getMRewardedAd()
            if (r4 != 0) goto L_0x0205
            int r4 = r26.length()
            if (r4 <= 0) goto L_0x01b6
            long r13 = java.lang.System.currentTimeMillis()
            android.content.res.Resources r0 = r23.getResources()
            r1 = 2131951636(0x7f130014, float:1.9539692E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015f
            android.content.res.Resources r0 = r23.getResources()
            r1 = 2131951617(0x7f130001, float:1.9539654E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L_0x0156
            goto L_0x015f
        L_0x0156:
            java.lang.String r0 = ADS_REWARD
            java.lang.String r1 = "_"
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r0, r1, r8)
            goto L_0x0161
        L_0x015f:
            java.lang.String r0 = ADS_REWARD
        L_0x0161:
            r12.setEventName(r0)
            r0 = 1
            r12.setAdLoading(r0)
            r12.setAdStatus(r2)
            r12.setOldActName(r3)
            kotlin.jvm.functions.Function7 r0 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.DxDJysLV5r()
            java.lang.String r1 = r12.getEventName()
            if (r1 != 0) goto L_0x017a
            java.lang.String r1 = ""
        L_0x017a:
            java.lang.String r2 = REQUEST
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r24
            r4 = r26
            r0.invoke(r1, r2, r3, r4, r5, r6, r7)
            com.grow.common.utilities.debug.auto.AdAutoLogger r0 = com.grow.common.utilities.debug.auto.AdAutoLogger.INSTANCE
            r6 = 16
            java.lang.String r2 = "Rewarded"
            r5 = 0
            r1 = r23
            r3 = r26
            r4 = r25
            com.grow.common.utilities.debug.auto.AdAutoLogger.logAdLoadStart$default(r0, r1, r2, r3, r4, r5, r6, r7)
            com.google.android.gms.ads.AdRequest$Builder r0 = new com.google.android.gms.ads.AdRequest$Builder
            r0.<init>()
            com.google.android.gms.ads.AdRequest r15 = r0.build()
            oOOO0O0O.o0o0OOO0.HISPj7KHQ7 r7 = new oOOO0O0O.o0o0OOO0.HISPj7KHQ7
            r0 = r7
            r1 = r12
            r2 = r24
            r4 = r13
            r6 = r23
            r12 = r7
            r7 = r25
            r8 = r27
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9)
            com.google.android.gms.ads.rewarded.RewardedAd.load((android.content.Context) r10, (java.lang.String) r11, (com.google.android.gms.ads.AdRequest) r15, (com.google.android.gms.ads.rewarded.RewardedAdLoadCallback) r12)
            goto L_0x0205
        L_0x01b6:
            java.lang.String r2 = TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " loadRewardedAd: Ad id not found for "
            r3.append(r2)
            r3.append(r8)
            java.lang.String r2 = r3.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            boolean r0 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r0 == 0) goto L_0x01d8
            android.util.Log.w(r1, r2)
        L_0x01d8:
            if (r28 == 0) goto L_0x0205
            r28.onAdNoIDFound()
            goto L_0x0205
        L_0x01de:
            java.lang.String r2 = TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " loadRewardedAd: data is null for "
            r3.append(r2)
            r3.append(r8)
            java.lang.String r2 = r3.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            boolean r0 = oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r.OooO00o()
            if (r0 == 0) goto L_0x0200
            android.util.Log.w(r1, r2)
        L_0x0200:
            if (r28 == 0) goto L_0x0205
            r28.onAdNoIDFound()
        L_0x0205:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62.OooO0O0(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.FullScreenLoadListener):void");
    }
}
