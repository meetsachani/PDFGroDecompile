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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseWrapperTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {949, 950, 951, 952, 953}, m = "invokeSuspend")
public final class k$z0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6676b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ List h;
    public final /* synthetic */ List i;
    public final /* synthetic */ List j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$z0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, List list, List list2, List list3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = list;
        this.i = list2;
        this.j = list3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$z0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$z0 k_z0 = new k$z0(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j);
        k_z0.c = obj;
        return k_z0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0097, code lost:
        r11 = r10.d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0196  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.f6676b
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x0048
            if (r1 == r6) goto L_0x003d
            if (r1 == r5) goto L_0x0032
            if (r1 == r4) goto L_0x002b
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            int r1 = r10.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x013d
        L_0x001c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0024:
            int r1 = r10.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00e1
        L_0x002b:
            int r1 = r10.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00bf
        L_0x0032:
            int r1 = r10.a
            java.lang.Object r7 = r10.c
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0122
        L_0x003d:
            int r1 = r10.a
            java.lang.Object r7 = r10.c
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0105
        L_0x0048:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.c
            oOOO0O0O.oO0oOoO0.OooOo0 r11 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r11
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r11)
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r11)
            if (r11 == 0) goto L_0x005f
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            r11.nextTag()
        L_0x005f:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r11)
            if (r11 == 0) goto L_0x006a
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x006a:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r11)
            if (r11 == 0) goto L_0x01a3
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            int r11 = r11.getDepth()
            r1 = r11
        L_0x0079:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            int r11 = r11.getDepth()
            if (r11 < r1) goto L_0x01a0
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            int r11 = r11.getDepth()
            int r11 = r11 - r1
            r7 = 0
            if (r11 == 0) goto L_0x0145
            if (r11 == r6) goto L_0x008f
            goto L_0x0199
        L_0x008f:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r11)
            if (r11 == 0) goto L_0x0199
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            java.lang.String r8 = r11.getName()
            if (r8 == 0) goto L_0x0199
            int r9 = r8.hashCode()
            switch(r9) {
                case -1692490108: goto L_0x0126;
                case -1633884078: goto L_0x0109;
                case -587420703: goto L_0x00ec;
                case 67232232: goto L_0x00ca;
                case 2114088489: goto L_0x00a8;
                default: goto L_0x00a6;
            }
        L_0x00a6:
            goto L_0x0199
        L_0x00a8:
            java.lang.String r9 = "Impression"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x00b2
            goto L_0x0199
        L_0x00b2:
            r10.c = r7
            r10.a = r1
            r10.f6676b = r4
            java.lang.Object r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOOO(r11, r10)
            if (r11 != r0) goto L_0x00bf
            return r0
        L_0x00bf:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO) r11
            if (r11 == 0) goto L_0x0199
            java.util.List r7 = r10.h
            r7.add(r11)
            goto L_0x0199
        L_0x00ca:
            java.lang.String r9 = "Error"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x00d4
            goto L_0x0199
        L_0x00d4:
            r10.c = r7
            r10.a = r1
            r10.f6676b = r3
            java.lang.Object r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r11, r10)
            if (r11 != r0) goto L_0x00e1
            return r0
        L_0x00e1:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L_0x0199
            java.util.List r7 = r10.i
            r7.add(r11)
            goto L_0x0199
        L_0x00ec:
            java.lang.String r7 = "VASTAdTagURI"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x00f6
            goto L_0x0199
        L_0x00f6:
            kotlin.jvm.internal.Ref$ObjectRef r7 = r10.f
            r10.c = r7
            r10.a = r1
            r10.f6676b = r6
            java.lang.Object r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r11, r10)
            if (r11 != r0) goto L_0x0105
            return r0
        L_0x0105:
            r7.element = r11
            goto L_0x0199
        L_0x0109:
            java.lang.String r7 = "AdSystem"
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L_0x0113
            goto L_0x0199
        L_0x0113:
            kotlin.jvm.internal.Ref$ObjectRef r7 = r10.g
            r10.c = r7
            r10.a = r1
            r10.f6676b = r5
            java.lang.Object r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.BsUTWEAMAI(r11, r10)
            if (r11 != r0) goto L_0x0122
            return r0
        L_0x0122:
            r7.element = r11
            goto L_0x0199
        L_0x0126:
            java.lang.String r9 = "Creatives"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x012f
            goto L_0x0199
        L_0x012f:
            r10.c = r7
            r10.a = r1
            r10.f6676b = r2
            r7 = 0
            java.lang.Object r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.R7N8DF4OVS(r11, r7, r10)
            if (r11 != r0) goto L_0x013d
            return r0
        L_0x013d:
            java.util.List r11 = (java.util.List) r11
            java.util.List r7 = r10.j
            r7.addAll(r11)
            goto L_0x0199
        L_0x0145:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r11)
            if (r11 == 0) goto L_0x0164
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            kotlin.jvm.internal.Ref$ObjectRef r8 = r10.e
            java.lang.String r9 = "followAdditionalWrappers"
            java.lang.String r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r11, r9)
            if (r11 == 0) goto L_0x0161
            boolean r11 = java.lang.Boolean.parseBoolean(r11)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r11)
        L_0x0161:
            r8.element = r7
            goto L_0x0199
        L_0x0164:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r11)
            if (r11 == 0) goto L_0x018e
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            java.lang.String r11 = r11.getText()
            if (r11 == 0) goto L_0x018e
            boolean r11 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r11)
            if (r11 == 0) goto L_0x017b
            goto L_0x018e
        L_0x017b:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            java.lang.String r11 = r11.getText()
            java.lang.String r7 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r7)
            java.lang.CharSequence r11 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r11)
            r11.toString()
            goto L_0x0199
        L_0x018e:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            boolean r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r11)
            if (r11 == 0) goto L_0x0199
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x0199:
            org.xmlpull.v1.XmlPullParser r11 = r10.d
            r11.next()
            goto L_0x0079
        L_0x01a0:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x01a3:
            org.xmlpull.v1.XmlPullParserException r11 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r11.<init>(r0)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$z0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
