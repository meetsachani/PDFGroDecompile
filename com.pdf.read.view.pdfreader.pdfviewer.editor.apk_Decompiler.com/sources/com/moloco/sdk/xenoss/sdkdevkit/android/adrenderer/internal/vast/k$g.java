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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseAdTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {949, 950}, m = "invokeSuspend")
public final class k$g extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6637b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$g(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$g) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$g k_g = new k$g(this.d, eyd3oxazgv, this.e, this.f, this.g);
        k_g.c = obj;
        return k_g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0134  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f6637b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x002a
            if (r1 == r4) goto L_0x0020
            if (r1 != r3) goto L_0x0018
            int r1 = r8.a
            java.lang.Object r5 = r8.c
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00b6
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
            goto L_0x0099
        L_0x002a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.c
            oOOO0O0O.oO0oOoO0.OooOo0 r9 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r9
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r9)
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r9)
            if (r9 == 0) goto L_0x0041
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.nextTag()
        L_0x0041:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r9)
            if (r9 == 0) goto L_0x004c
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x004c:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x0137
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            r1 = r9
        L_0x005b:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            if (r9 < r1) goto L_0x0134
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            int r9 = r9 - r1
            if (r9 == 0) goto L_0x00c4
            if (r9 == r4) goto L_0x0070
            goto L_0x012d
        L_0x0070:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x012d
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.g
            T r6 = r5.element
            if (r6 != 0) goto L_0x012d
            java.lang.String r6 = r9.getName()
            java.lang.String r7 = "InLine"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r7 == 0) goto L_0x00a1
            r8.c = r5
            r8.a = r1
            r8.f6637b = r4
            java.lang.Object r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOOo(r9, r8)
            if (r9 != r0) goto L_0x0099
            return r0
        L_0x0099:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0 r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0) r9
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.eyd3OXAZgV r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.eyd3OXAZgV
            r6.<init>(r9)
            goto L_0x00c1
        L_0x00a1:
            java.lang.String r7 = "Wrapper"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r6 == 0) goto L_0x00c0
            r8.c = r5
            r8.a = r1
            r8.f6637b = r3
            java.lang.Object r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOoO0(r9, r8)
            if (r9 != r0) goto L_0x00b6
            return r0
        L_0x00b6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.BsUTWEAMAI r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.BsUTWEAMAI) r9
            if (r9 == 0) goto L_0x00c0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.DxDJysLV5r r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.DxDJysLV5r
            r6.<init>(r9)
            goto L_0x00c1
        L_0x00c0:
            r6 = r2
        L_0x00c1:
            r5.element = r6
            goto L_0x012d
        L_0x00c4:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x00f8
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.e
            java.lang.String r6 = "id"
            java.lang.String r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            r5.element = r6
            kotlin.jvm.internal.Ref$ObjectRef r5 = r8.f
            java.lang.String r6 = "sequence"
            java.lang.String r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r9, r6)
            if (r9 == 0) goto L_0x00f4
            java.lang.Integer r9 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r9)
            if (r9 == 0) goto L_0x00ed
            int r9 = r9.intValue()
            goto L_0x00ef
        L_0x00ed:
            r9 = 999(0x3e7, float:1.4E-42)
        L_0x00ef:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x00f5
        L_0x00f4:
            r9 = r2
        L_0x00f5:
            r5.element = r9
            goto L_0x012d
        L_0x00f8:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r9)
            if (r9 == 0) goto L_0x0122
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            java.lang.String r9 = r9.getText()
            if (r9 == 0) goto L_0x0122
            boolean r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r9)
            if (r9 == 0) goto L_0x010f
            goto L_0x0122
        L_0x010f:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            java.lang.String r9 = r9.getText()
            java.lang.String r5 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r5)
            java.lang.CharSequence r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r9)
            r9.toString()
            goto L_0x012d
        L_0x0122:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r9)
            if (r9 == 0) goto L_0x012d
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x012d:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.next()
            goto L_0x005b
        L_0x0134:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0137:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
