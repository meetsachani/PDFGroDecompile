package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseTrackingEventsTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {946}, m = "invokeSuspend")
public final class k$o0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6654b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ List e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$o0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, List list) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = list;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$o0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$o0 k_o0 = new k$o0(this.d, eyd3oxazgv, this.e);
        k_o0.c = obj;
        return k_o0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00cc  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.f6654b
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            int r1 = r5.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x007d
        L_0x000f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0017:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r5.c
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r6
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r6)
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r6)
            if (r6 == 0) goto L_0x002e
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            r6.nextTag()
        L_0x002e:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r6)
            if (r6 == 0) goto L_0x0039
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0039:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r6)
            if (r6 == 0) goto L_0x00cf
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            int r6 = r6.getDepth()
            r1 = r6
        L_0x0048:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            int r6 = r6.getDepth()
            if (r6 < r1) goto L_0x00cc
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            int r6 = r6.getDepth()
            int r6 = r6 - r1
            if (r6 == 0) goto L_0x0087
            if (r6 == r2) goto L_0x005c
            goto L_0x00c5
        L_0x005c:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r6)
            if (r6 == 0) goto L_0x00c5
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            java.lang.String r3 = r6.getName()
            java.lang.String r4 = "Tracking"
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x00c5
            r5.a = r1
            r5.f6654b = r2
            java.lang.Object r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo0O(r6, r5)
            if (r6 != r0) goto L_0x007d
            return r0
        L_0x007d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo) r6
            if (r6 == 0) goto L_0x00c5
            java.util.List r3 = r5.e
            r3.add(r6)
            goto L_0x00c5
        L_0x0087:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r6)
            if (r6 == 0) goto L_0x0090
            goto L_0x00c5
        L_0x0090:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r6)
            if (r6 == 0) goto L_0x00ba
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            java.lang.String r6 = r6.getText()
            if (r6 == 0) goto L_0x00ba
            boolean r6 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r6)
            if (r6 == 0) goto L_0x00a7
            goto L_0x00ba
        L_0x00a7:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            java.lang.String r6 = r6.getText()
            java.lang.String r3 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r3)
            java.lang.CharSequence r6 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r6)
            r6.toString()
            goto L_0x00c5
        L_0x00ba:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r6)
            if (r6 == 0) goto L_0x00c5
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x00c5:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            r6.next()
            goto L_0x0048
        L_0x00cc:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x00cf:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
