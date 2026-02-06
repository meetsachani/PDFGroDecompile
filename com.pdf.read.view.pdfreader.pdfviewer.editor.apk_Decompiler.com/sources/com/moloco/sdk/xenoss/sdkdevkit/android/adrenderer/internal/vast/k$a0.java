package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseInLineTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {946, 947, 948, 949, 950, 951, 953, 954}, m = "invokeSuspend")
public final class k$a0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6625b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ Ref$ObjectRef h;
    public final /* synthetic */ Ref$ObjectRef i;
    public final /* synthetic */ List j;
    public final /* synthetic */ List k;
    public final /* synthetic */ List l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$a0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, List list, List list2, List list3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = ref$ObjectRef4;
        this.i = ref$ObjectRef5;
        this.j = list;
        this.k = list2;
        this.l = list3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$a0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$a0 k_a0 = new k$a0(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        k_a0.c = obj;
        return k_a0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00aa, code lost:
        r7 = r6.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d4, code lost:
        r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d6, code lost:
        if (r7 == null) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d8, code lost:
        r6.j.add(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f9, code lost:
        r2.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0117, code lost:
        r2.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0135, code lost:
        r2.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0151, code lost:
        r7 = (java.lang.String) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0153, code lost:
        if (r7 == null) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0155, code lost:
        r6.k.add(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0176, code lost:
        r2.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0194, code lost:
        r2.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01af, code lost:
        r6.l.addAll((java.util.List) r7);
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01f2  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f6625b
            switch(r1) {
                case 0: goto L_0x005b;
                case 1: goto L_0x0050;
                case 2: goto L_0x0045;
                case 3: goto L_0x003a;
                case 4: goto L_0x002f;
                case 5: goto L_0x0024;
                case 6: goto L_0x001d;
                case 7: goto L_0x0016;
                case 8: goto L_0x000f;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x000f:
            int r1 = r6.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x01af
        L_0x0016:
            int r1 = r6.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0151
        L_0x001d:
            int r1 = r6.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x00d4
        L_0x0024:
            int r1 = r6.a
            java.lang.Object r2 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0117
        L_0x002f:
            int r1 = r6.a
            java.lang.Object r2 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x00f9
        L_0x003a:
            int r1 = r6.a
            java.lang.Object r2 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0176
        L_0x0045:
            int r1 = r6.a
            java.lang.Object r2 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0135
        L_0x0050:
            int r1 = r6.a
            java.lang.Object r2 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0194
        L_0x005b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.c
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r7
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r7)
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r7)
            if (r7 == 0) goto L_0x0072
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.nextTag()
        L_0x0072:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r7)
            if (r7 == 0) goto L_0x007d
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x007d:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x01ff
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            r1 = r7
        L_0x008c:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            if (r7 < r1) goto L_0x01fc
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            int r7 = r7 - r1
            if (r7 == 0) goto L_0x01b7
            r2 = 1
            if (r7 == r2) goto L_0x00a2
            goto L_0x01f5
        L_0x00a2:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x01f5
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r3 = r7.getName()
            if (r3 == 0) goto L_0x01f5
            int r4 = r3.hashCode()
            r5 = 0
            switch(r4) {
                case -1692490108: goto L_0x0197;
                case -1633884078: goto L_0x017a;
                case -56677412: goto L_0x015c;
                case 67232232: goto L_0x0139;
                case 501930965: goto L_0x011b;
                case 1349597094: goto L_0x00fd;
                case 2065545547: goto L_0x00df;
                case 2114088489: goto L_0x00bc;
                default: goto L_0x00ba;
            }
        L_0x00ba:
            goto L_0x01f5
        L_0x00bc:
            java.lang.String r2 = "Impression"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x00c6
            goto L_0x01f5
        L_0x00c6:
            r6.c = r5
            r6.a = r1
            r2 = 6
            r6.f6625b = r2
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOOO(r7, r6)
            if (r7 != r0) goto L_0x00d4
            return r0
        L_0x00d4:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO) r7
            if (r7 == 0) goto L_0x01f5
            java.util.List r2 = r6.j
            r2.add(r7)
            goto L_0x01f5
        L_0x00df:
            java.lang.String r2 = "Advertiser"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x00e9
            goto L_0x01f5
        L_0x00e9:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r6.h
            r6.c = r2
            r6.a = r1
            r3 = 4
            r6.f6625b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x00f9
            return r0
        L_0x00f9:
            r2.element = r7
            goto L_0x01f5
        L_0x00fd:
            java.lang.String r2 = "Pricing"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0107
            goto L_0x01f5
        L_0x0107:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r6.i
            r6.c = r2
            r6.a = r1
            r3 = 5
            r6.f6625b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOoo(r7, r6)
            if (r7 != r0) goto L_0x0117
            return r0
        L_0x0117:
            r2.element = r7
            goto L_0x01f5
        L_0x011b:
            java.lang.String r2 = "AdTitle"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0125
            goto L_0x01f5
        L_0x0125:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r6.f
            r6.c = r2
            r6.a = r1
            r3 = 2
            r6.f6625b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x0135
            return r0
        L_0x0135:
            r2.element = r7
            goto L_0x01f5
        L_0x0139:
            java.lang.String r2 = "Error"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0143
            goto L_0x01f5
        L_0x0143:
            r6.c = r5
            r6.a = r1
            r2 = 7
            r6.f6625b = r2
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x0151
            return r0
        L_0x0151:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L_0x01f5
            java.util.List r2 = r6.k
            r2.add(r7)
            goto L_0x01f5
        L_0x015c:
            java.lang.String r2 = "Description"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0166
            goto L_0x01f5
        L_0x0166:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r6.g
            r6.c = r2
            r6.a = r1
            r3 = 3
            r6.f6625b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x0176
            return r0
        L_0x0176:
            r2.element = r7
            goto L_0x01f5
        L_0x017a:
            java.lang.String r4 = "AdSystem"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0184
            goto L_0x01f5
        L_0x0184:
            kotlin.jvm.internal.Ref$ObjectRef r3 = r6.e
            r6.c = r3
            r6.a = r1
            r6.f6625b = r2
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.BsUTWEAMAI(r7, r6)
            if (r7 != r0) goto L_0x0193
            return r0
        L_0x0193:
            r2 = r3
        L_0x0194:
            r2.element = r7
            goto L_0x01f5
        L_0x0197:
            java.lang.String r4 = "Creatives"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x01a0
            goto L_0x01f5
        L_0x01a0:
            r6.c = r5
            r6.a = r1
            r3 = 8
            r6.f6625b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.R7N8DF4OVS(r7, r2, r6)
            if (r7 != r0) goto L_0x01af
            return r0
        L_0x01af:
            java.util.List r7 = (java.util.List) r7
            java.util.List r2 = r6.l
            r2.addAll(r7)
            goto L_0x01f5
        L_0x01b7:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x01c0
            goto L_0x01f5
        L_0x01c0:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r7)
            if (r7 == 0) goto L_0x01ea
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            if (r7 == 0) goto L_0x01ea
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r7)
            if (r7 == 0) goto L_0x01d7
            goto L_0x01ea
        L_0x01d7:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            java.lang.String r2 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r2)
            java.lang.CharSequence r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r7)
            r7.toString()
            goto L_0x01f5
        L_0x01ea:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r7)
            if (r7 == 0) goto L_0x01f5
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x01f5:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.next()
            goto L_0x008c
        L_0x01fc:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x01ff:
            org.xmlpull.v1.XmlPullParserException r7 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
