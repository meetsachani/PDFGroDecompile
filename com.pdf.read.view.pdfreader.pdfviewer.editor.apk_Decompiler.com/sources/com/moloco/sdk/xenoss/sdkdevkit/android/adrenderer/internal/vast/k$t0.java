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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseVastTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {947, 948}, m = "invokeSuspend")
public final class k$t0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6664b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ List g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$t0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, List list) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = list;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$t0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$t0 k_t0 = new k$t0(this.d, eyd3oxazgv, this.e, this.f, this.g);
        k_t0.c = obj;
        return k_t0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0104  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f6664b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0025
            if (r1 == r3) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            int r1 = r6.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x00a9
        L_0x0013:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001b:
            int r1 = r6.a
            java.lang.Object r4 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0090
        L_0x0025:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.c
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r7
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r7)
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r7)
            if (r7 == 0) goto L_0x003c
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.nextTag()
        L_0x003c:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r7)
            if (r7 == 0) goto L_0x0047
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0047:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x0107
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            r1 = r7
        L_0x0056:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            if (r7 < r1) goto L_0x0104
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            int r7 = r7 - r1
            if (r7 == 0) goto L_0x00b3
            if (r7 == r3) goto L_0x006b
            goto L_0x00fd
        L_0x006b:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x00fd
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r4 = r7.getName()
            java.lang.String r5 = "Error"
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r5 == 0) goto L_0x0093
            kotlin.jvm.internal.Ref$ObjectRef r4 = r6.f
            r6.c = r4
            r6.a = r1
            r6.f6664b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x0090
            return r0
        L_0x0090:
            r4.element = r7
            goto L_0x00fd
        L_0x0093:
            java.lang.String r5 = "Ad"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x00fd
            r4 = 0
            r6.c = r4
            r6.a = r1
            r6.f6664b = r2
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OyIbF7L6XB(r7, r6)
            if (r7 != r0) goto L_0x00a9
            return r0
        L_0x00a9:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.Wja3o2vx62 r7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.Wja3o2vx62) r7
            if (r7 == 0) goto L_0x00fd
            java.util.List r4 = r6.g
            r4.add(r7)
            goto L_0x00fd
        L_0x00b3:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x00c8
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            kotlin.jvm.internal.Ref$ObjectRef r4 = r6.e
            java.lang.String r5 = "version"
            java.lang.String r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r7, r5)
            r4.element = r7
            goto L_0x00fd
        L_0x00c8:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r7)
            if (r7 == 0) goto L_0x00f2
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            if (r7 == 0) goto L_0x00f2
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r7)
            if (r7 == 0) goto L_0x00df
            goto L_0x00f2
        L_0x00df:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            java.lang.String r4 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r4)
            java.lang.CharSequence r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r7)
            r7.toString()
            goto L_0x00fd
        L_0x00f2:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r7)
            if (r7 == 0) goto L_0x00fd
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x00fd:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.next()
            goto L_0x0056
        L_0x0104:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0107:
            org.xmlpull.v1.XmlPullParserException r7 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
