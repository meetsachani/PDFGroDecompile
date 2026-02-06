package oOOO0O0O.o0o0OO;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.NativeAdListener;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: oOOO0O0O.o0o0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C6262Wja3o2vx62 implements Function1 {
    public final /* synthetic */ NativeAdListener o0000OO;
    public final /* synthetic */ Function1 o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ FrameLayout o0000OOo;
    public final /* synthetic */ NativeAdView o0000Oo;
    public final /* synthetic */ Context o0000Oo0;
    public final /* synthetic */ Pair o0000OoO;
    public final /* synthetic */ boolean o0000o;
    public final /* synthetic */ String o0000o0;
    public final /* synthetic */ Ref$ObjectRef o0000o0O;
    public final /* synthetic */ String o0000o0o;
    public final /* synthetic */ boolean o0000oO0;
    public final /* synthetic */ ViewGroup o0000oOO;

    public /* synthetic */ C6262Wja3o2vx62(eyd3OXAZgV eyd3oxazgv, NativeAdListener nativeAdListener, String str, FrameLayout frameLayout, Context context, NativeAdView nativeAdView, Pair pair, String str2, Ref$ObjectRef ref$ObjectRef, String str3, boolean z, boolean z2, ViewGroup viewGroup) {
        this.o0000OO0 = eyd3oxazgv;
        this.o0000OO = nativeAdListener;
        this.o0000OOO = str;
        this.o0000OOo = frameLayout;
        this.o0000Oo0 = context;
        this.o0000Oo = nativeAdView;
        this.o0000OoO = pair;
        this.o0000o0 = str2;
        this.o0000o0O = ref$ObjectRef;
        this.o0000o0o = str3;
        this.o0000o = z;
        this.o0000oO0 = z2;
        this.o0000oOO = viewGroup;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008c A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r29) {
        /*
            r28 = this;
            r0 = r28
            r15 = r29
            com.grow.common.utilities.ads.model.AdDataModel r15 = (com.grow.common.utilities.ads.model.AdDataModel) r15
            r14 = 0
            if (r15 == 0) goto L_0x000e
            com.google.android.gms.ads.nativead.NativeAd r1 = r15.getMNativeAd()
            goto L_0x000f
        L_0x000e:
            r1 = r14
        L_0x000f:
            kotlin.jvm.functions.Function1 r13 = r0.o0000OO0
            com.grow.common.utilities.ads.NativeAdListener r12 = r0.o0000OO
            if (r1 != 0) goto L_0x0023
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r13.invoke(r1)
            if (r12 == 0) goto L_0x0129
            r12.onAdFailToLoad()
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            goto L_0x0129
        L_0x0023:
            java.util.Map r1 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r2 = "native"
            java.lang.Object r1 = r1.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r11 = r0.o0000o0
            r3 = -1
            if (r1 == 0) goto L_0x0060
            java.util.Iterator r1 = r1.iterator()
        L_0x0038:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0050
            java.lang.Object r4 = r1.next()
            r5 = r4
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r11)
            if (r5 == 0) goto L_0x0038
            goto L_0x0051
        L_0x0050:
            r4 = r14
        L_0x0051:
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            if (r4 == 0) goto L_0x0060
            java.util.ArrayList r1 = r4.getCachedAdList()
            if (r1 == 0) goto L_0x0060
            int r1 = r1.indexOf(r15)
            goto L_0x0061
        L_0x0060:
            r1 = r3
        L_0x0061:
            r4 = 1
            if (r1 == r3) goto L_0x00a2
            java.util.Map r3 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r2 = r3.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L_0x00a2
            java.util.Iterator r2 = r2.iterator()
        L_0x0074:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x008c
            java.lang.Object r3 = r2.next()
            r5 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r5 = (com.grow.common.utilities.ads.model.AdsCachedModel) r5
            java.lang.String r5 = r5.getKeyFrom()
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r11)
            if (r5 == 0) goto L_0x0074
            goto L_0x008d
        L_0x008c:
            r3 = r14
        L_0x008d:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            if (r3 == 0) goto L_0x00a2
            java.util.ArrayList r2 = r3.getCachedAdList()
            if (r2 == 0) goto L_0x00a2
            java.lang.Object r1 = r2.get(r1)
            com.grow.common.utilities.ads.model.AdDataModel r1 = (com.grow.common.utilities.ads.model.AdDataModel) r1
            if (r1 == 0) goto L_0x00a2
            r1.setBannerAndNativeInUse(r4)
        L_0x00a2:
            java.lang.String r6 = r0.o0000OOO
            r15.setCurrentActName(r6)
            r15.setBannerAndNativeInUse(r4)
            r15.setCallback(r14)
            oOOO0O0O.o0o0OO.R7N8DF4OVS r10 = new oOOO0O0O.o0o0OO.R7N8DF4OVS
            r16 = r13
            com.moloco.sdk.acm.db.eyd3OXAZgV r16 = (com.moloco.sdk.acm.db.eyd3OXAZgV) r16
            kotlin.jvm.internal.Ref$ObjectRef r3 = r0.o0000o0O
            com.google.android.gms.ads.nativead.NativeAdView r9 = r0.o0000Oo
            android.content.Context r8 = r0.o0000Oo0
            java.lang.String r7 = r0.o0000o0o
            boolean r5 = r0.o0000o
            boolean r4 = r0.o0000oO0
            android.widget.FrameLayout r2 = r0.o0000OOo
            android.view.ViewGroup r1 = r0.o0000oOO
            kotlin.Pair r14 = r0.o0000OoO
            r17 = r1
            r1 = r10
            r18 = r2
            r2 = r15
            r19 = r4
            r4 = r9
            r20 = r5
            r5 = r12
            r21 = r7
            r7 = r8
            r22 = r8
            r8 = r21
            r21 = r9
            r9 = r20
            r0 = r10
            r10 = r19
            r19 = r11
            r11 = r18
            r23 = r12
            r12 = r17
            r24 = r13
            r13 = r14
            r26 = r14
            r25 = 0
            r14 = r19
            r27 = r15
            r15 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r27
            r1.setCallback(r0)
            r0 = 0
            r2 = r18
            r2.setVisibility(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2 = r24
            r2.invoke(r0)
            com.google.android.gms.ads.nativead.NativeAd r18 = r1.getMNativeAd()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r18)
            java.lang.String r19 = r1.getMNativeAdId()
            java.lang.String r20 = r1.getMAdUnitName()
            r17 = r22
            r22 = r26
            com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.BsUTWEAMAI(r17, r18, r19, r20, r21, r22)
            if (r23 == 0) goto L_0x0127
            r23.onAdLoad()
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            goto L_0x0129
        L_0x0127:
            r14 = r25
        L_0x0129:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OO.C6262Wja3o2vx62.invoke(java.lang.Object):java.lang.Object");
    }
}
