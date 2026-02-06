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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseIconTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {953, 955, 956, 962, 963}, m = "invokeSuspend")
public final class k$u extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6665b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ Ref$ObjectRef h;
    public final /* synthetic */ Ref$ObjectRef i;
    public final /* synthetic */ Ref$ObjectRef j;
    public final /* synthetic */ Ref$ObjectRef k;
    public final /* synthetic */ Ref$ObjectRef l;
    public final /* synthetic */ List m;
    public Object n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$u(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, Ref$ObjectRef ref$ObjectRef6, Ref$ObjectRef ref$ObjectRef7, Ref$ObjectRef ref$ObjectRef8, List list) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = ref$ObjectRef4;
        this.i = ref$ObjectRef5;
        this.j = ref$ObjectRef6;
        this.k = ref$ObjectRef7;
        this.l = ref$ObjectRef8;
        this.m = list;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$u) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$u k_u = new k$u(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        k_u.c = obj;
        return k_u;
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:0x0211  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0151 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0171  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.f6665b
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x005d
            if (r1 == r6) goto L_0x004e
            if (r1 == r5) goto L_0x003f
            if (r1 == r4) goto L_0x0030
            if (r1 == r3) goto L_0x0025
            if (r1 != r2) goto L_0x001d
            int r1 = r12.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x016d
        L_0x001d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0025:
            int r1 = r12.a
            java.lang.Object r8 = r12.c
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0152
        L_0x0030:
            int r1 = r12.a
            java.lang.Object r8 = r12.n
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r12.c
            org.xmlpull.v1.XmlPullParser r9 = (org.xmlpull.v1.XmlPullParser) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0128
        L_0x003f:
            int r1 = r12.a
            java.lang.Object r8 = r12.n
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r12.c
            org.xmlpull.v1.XmlPullParser r9 = (org.xmlpull.v1.XmlPullParser) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x00e5
        L_0x004e:
            int r1 = r12.a
            java.lang.Object r8 = r12.n
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r12.c
            org.xmlpull.v1.XmlPullParser r9 = (org.xmlpull.v1.XmlPullParser) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0106
        L_0x005d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.c
            oOOO0O0O.oO0oOoO0.OooOo0 r13 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r13
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r13)
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r13)
            if (r13 == 0) goto L_0x0074
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            r13.nextTag()
        L_0x0074:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r13)
            if (r13 == 0) goto L_0x007f
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x007f:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r13)
            if (r13 == 0) goto L_0x021e
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            int r13 = r13.getDepth()
            r1 = r13
        L_0x008e:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            int r13 = r13.getDepth()
            if (r13 < r1) goto L_0x021b
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            int r13 = r13.getDepth()
            int r13 = r13 - r1
            if (r13 == 0) goto L_0x0178
            if (r13 == r6) goto L_0x00a3
            goto L_0x0214
        L_0x00a3:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r13)
            if (r13 == 0) goto L_0x0214
            org.xmlpull.v1.XmlPullParser r9 = r12.d
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.k
            T r13 = r8.element
            if (r13 != 0) goto L_0x0135
            java.lang.String r13 = r9.getName()
            if (r13 == 0) goto L_0x0132
            int r10 = r13.hashCode()
            r11 = -375340334(0xffffffffe9a0c2d2, float:-2.4293518E25)
            if (r10 == r11) goto L_0x0110
            r11 = 676623548(0x285474bc, float:1.1793677E-14)
            if (r10 == r11) goto L_0x00ef
            r11 = 1928285401(0x72ef4cd9, float:9.479657E30)
            if (r10 == r11) goto L_0x00cd
            goto L_0x0132
        L_0x00cd:
            java.lang.String r10 = "HTMLResource"
            boolean r13 = r13.equals(r10)
            if (r13 != 0) goto L_0x00d6
            goto L_0x0132
        L_0x00d6:
            r12.c = r9
            r12.n = r8
            r12.a = r1
            r12.f6665b = r5
            java.lang.Object r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOO0(r9, r12)
            if (r13 != r0) goto L_0x00e5
            return r0
        L_0x00e5:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o0 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6942OooO0o0) r13
            if (r13 == 0) goto L_0x0132
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00 r10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00
            r10.<init>(r13)
            goto L_0x0133
        L_0x00ef:
            java.lang.String r10 = "StaticResource"
            boolean r13 = r13.equals(r10)
            if (r13 == 0) goto L_0x0132
            r12.c = r9
            r12.n = r8
            r12.a = r1
            r12.f6665b = r6
            java.lang.Object r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo00(r9, r12)
            if (r13 != r0) goto L_0x0106
            return r0
        L_0x0106:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo0 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6948OooOOo0) r13
            if (r13 == 0) goto L_0x0132
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0O r10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0O
            r10.<init>(r13)
            goto L_0x0133
        L_0x0110:
            java.lang.String r10 = "IFrameResource"
            boolean r13 = r13.equals(r10)
            if (r13 != 0) goto L_0x0119
            goto L_0x0132
        L_0x0119:
            r12.c = r9
            r12.n = r8
            r12.a = r1
            r12.f6665b = r4
            java.lang.Object r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOO0O(r9, r12)
            if (r13 != r0) goto L_0x0128
            return r0
        L_0x0128:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o) r13
            if (r13 == 0) goto L_0x0132
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0 r10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0
            r10.<init>(r13)
            goto L_0x0133
        L_0x0132:
            r10 = r7
        L_0x0133:
            r8.element = r10
        L_0x0135:
            java.lang.String r13 = r9.getName()
            java.lang.String r8 = "IconClicks"
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r8)
            if (r8 == 0) goto L_0x0156
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.l
            r12.c = r8
            r12.n = r7
            r12.a = r1
            r12.f6665b = r3
            java.lang.Object r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOO0o(r9, r12)
            if (r13 != r0) goto L_0x0152
            return r0
        L_0x0152:
            r8.element = r13
            goto L_0x0214
        L_0x0156:
            java.lang.String r8 = "IconViewTracking"
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r8)
            if (r13 == 0) goto L_0x0214
            r12.c = r7
            r12.n = r7
            r12.a = r1
            r12.f6665b = r2
            java.lang.Object r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r9, r12)
            if (r13 != r0) goto L_0x016d
            return r0
        L_0x016d:
            java.lang.String r13 = (java.lang.String) r13
            if (r13 == 0) goto L_0x0214
            java.util.List r8 = r12.m
            r8.add(r13)
            goto L_0x0214
        L_0x0178:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r13)
            if (r13 == 0) goto L_0x01df
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.e
            java.lang.String r9 = "program"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            r8.element = r9
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.f
            java.lang.String r9 = "width"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            if (r9 == 0) goto L_0x019b
            java.lang.Integer r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r9)
            goto L_0x019c
        L_0x019b:
            r9 = r7
        L_0x019c:
            r8.element = r9
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.g
            java.lang.String r9 = "height"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            if (r9 == 0) goto L_0x01ad
            java.lang.Integer r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r9)
            goto L_0x01ae
        L_0x01ad:
            r9 = r7
        L_0x01ae:
            r8.element = r9
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.h
            java.lang.String r9 = "apiFramework"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            r8.element = r9
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.i
            java.lang.String r9 = "offset"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            if (r9 == 0) goto L_0x01c9
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO(r9)
            goto L_0x01ca
        L_0x01c9:
            r9 = r7
        L_0x01ca:
            r8.element = r9
            kotlin.jvm.internal.Ref$ObjectRef r8 = r12.j
            java.lang.String r9 = "duration"
            java.lang.String r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r13, r9)
            if (r13 == 0) goto L_0x01db
            java.lang.Long r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oo(r13)
            goto L_0x01dc
        L_0x01db:
            r13 = r7
        L_0x01dc:
            r8.element = r13
            goto L_0x0214
        L_0x01df:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r13)
            if (r13 == 0) goto L_0x0209
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            java.lang.String r13 = r13.getText()
            if (r13 == 0) goto L_0x0209
            boolean r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r13)
            if (r13 == 0) goto L_0x01f6
            goto L_0x0209
        L_0x01f6:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            java.lang.String r13 = r13.getText()
            java.lang.String r8 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r8)
            java.lang.CharSequence r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r13)
            r13.toString()
            goto L_0x0214
        L_0x0209:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r13)
            if (r13 == 0) goto L_0x0214
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x0214:
            org.xmlpull.v1.XmlPullParser r13 = r12.d
            r13.next()
            goto L_0x008e
        L_0x021b:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x021e:
            org.xmlpull.v1.XmlPullParserException r13 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
