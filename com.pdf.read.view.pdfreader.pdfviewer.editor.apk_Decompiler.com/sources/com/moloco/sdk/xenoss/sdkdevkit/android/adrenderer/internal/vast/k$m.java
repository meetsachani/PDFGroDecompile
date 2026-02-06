package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseCreativeTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {952, 956}, m = "invokeSuspend")
public final class k$m extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6649b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ Ref$ObjectRef h;
    public final /* synthetic */ Ref$ObjectRef i;
    public final /* synthetic */ boolean j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$m(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, boolean z) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = ref$ObjectRef4;
        this.i = ref$ObjectRef5;
        this.j = z;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$m) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$m k_m = new k$m(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j);
        k_m.c = obj;
        return k_m;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x015a  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f6649b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x002b
            if (r1 == r4) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            int r1 = r8.a
            java.lang.Object r5 = r8.c
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00bb
        L_0x0018:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0020:
            int r1 = r8.a
            java.lang.Object r5 = r8.c
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x009c
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.c
            oOOO0O0O.oO0oOoO0.OooOo0 r9 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r9
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r9)
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r9)
            if (r9 == 0) goto L_0x0042
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.nextTag()
        L_0x0042:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r9)
            if (r9 == 0) goto L_0x004d
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x004d:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x015d
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            r1 = r9
        L_0x005c:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            if (r9 < r1) goto L_0x015a
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            int r9 = r9 - r1
            if (r9 == 0) goto L_0x00d6
            if (r9 == r4) goto L_0x0071
            goto L_0x0153
        L_0x0071:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x0153
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.i
            T r6 = r5.element
            if (r6 != 0) goto L_0x0153
            java.lang.String r6 = r9.getName()
            java.lang.String r7 = "Linear"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r7 == 0) goto L_0x00a6
            boolean r6 = r8.j
            r8.c = r5
            r8.a = r1
            r8.f6649b = r4
            java.lang.Object r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO00o(r9, r6, r8)
            if (r9 != r0) goto L_0x009c
            return r0
        L_0x009c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0O r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0O) r9
            if (r9 == 0) goto L_0x00d1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0OO r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0OO
            r6.<init>(r9)
            goto L_0x00d2
        L_0x00a6:
            java.lang.String r7 = "CompanionAds"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r6 == 0) goto L_0x00d1
            r8.c = r5
            r8.a = r1
            r8.f6649b = r3
            java.lang.Object r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0OO(r9, r8)
            if (r9 != r0) goto L_0x00bb
            return r0
        L_0x00bb:
            r6 = r9
            java.util.List r6 = (java.util.List) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r4
            if (r6 == 0) goto L_0x00c6
            goto L_0x00c7
        L_0x00c6:
            r9 = r2
        L_0x00c7:
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L_0x00d1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0O0 r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0O0
            r6.<init>(r9)
            goto L_0x00d2
        L_0x00d1:
            r6 = r2
        L_0x00d2:
            r5.element = r6
            goto L_0x0153
        L_0x00d6:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x011e
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.e
            java.lang.String r6 = "id"
            java.lang.String r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            r5.element = r6
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.f
            java.lang.String r6 = "sequence"
            java.lang.String r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            if (r6 == 0) goto L_0x0106
            java.lang.Integer r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r6)
            if (r6 == 0) goto L_0x00ff
            int r6 = r6.intValue()
            goto L_0x0101
        L_0x00ff:
            r6 = 999(0x3e7, float:1.4E-42)
        L_0x0101:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L_0x0107
        L_0x0106:
            r6 = r2
        L_0x0107:
            r5.element = r6
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.g
            java.lang.String r6 = "adID"
            java.lang.String r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            r5.element = r6
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.h
            java.lang.String r6 = "apiFramework"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            r5.element = r9
            goto L_0x0153
        L_0x011e:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r9)
            if (r9 == 0) goto L_0x0148
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            java.lang.String r9 = r9.getText()
            if (r9 == 0) goto L_0x0148
            boolean r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r9)
            if (r9 == 0) goto L_0x0135
            goto L_0x0148
        L_0x0135:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            java.lang.String r9 = r9.getText()
            java.lang.String r5 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r5)
            java.lang.CharSequence r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r9)
            r9.toString()
            goto L_0x0153
        L_0x0148:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r9)
            if (r9 == 0) goto L_0x0153
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0153:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.next()
            goto L_0x005c
        L_0x015a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x015d:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
