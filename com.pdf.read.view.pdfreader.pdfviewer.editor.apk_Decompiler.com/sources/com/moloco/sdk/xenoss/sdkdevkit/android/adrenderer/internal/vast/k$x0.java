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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseVideoClicksTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {946, 947, 949}, m = "invokeSuspend")
public final class k$x0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6672b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ List f;
    public final /* synthetic */ List g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$x0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, List list, List list2) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = list;
        this.g = list2;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$x0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$x0 k_x0 = new k$x0(this.d, eyd3oxazgv, this.e, this.f, this.g);
        k_x0.c = obj;
        return k_x0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007e, code lost:
        r10 = r9.d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x013f  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f6672b
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r4) goto L_0x0025
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            int r1 = r9.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00d5
        L_0x0016:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001e:
            int r1 = r9.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00b3
        L_0x0025:
            int r1 = r9.a
            java.lang.Object r5 = r9.c
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00f7
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.c
            oOOO0O0O.oO0oOoO0.OooOo0 r10 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r10
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r10)
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r10)
            if (r10 == 0) goto L_0x0047
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            r10.nextTag()
        L_0x0047:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r10)
            if (r10 == 0) goto L_0x0052
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x0052:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r10)
            if (r10 == 0) goto L_0x0142
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            int r10 = r10.getDepth()
            r1 = r10
        L_0x0061:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            int r10 = r10.getDepth()
            if (r10 < r1) goto L_0x013f
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            int r10 = r10.getDepth()
            int r10 = r10 - r1
            if (r10 == 0) goto L_0x00fa
            if (r10 == r4) goto L_0x0076
            goto L_0x0138
        L_0x0076:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r10)
            if (r10 == 0) goto L_0x0138
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            java.lang.String r5 = r10.getName()
            if (r5 == 0) goto L_0x0138
            int r6 = r5.hashCode()
            r7 = -617879491(0xffffffffdb2be83d, float:-4.838757E16)
            if (r6 == r7) goto L_0x00df
            r7 = -135761801(0xfffffffff7e87077, float:-9.428859E33)
            r8 = 0
            if (r6 == r7) goto L_0x00be
            r7 = 2107600959(0x7d9f703f, float:2.6491258E37)
            if (r6 == r7) goto L_0x009c
            goto L_0x0138
        L_0x009c:
            java.lang.String r6 = "ClickTracking"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00a6
            goto L_0x0138
        L_0x00a6:
            r9.c = r8
            r9.a = r1
            r9.f6672b = r3
            java.lang.Object r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo(r10, r9)
            if (r10 != r0) goto L_0x00b3
            return r0
        L_0x00b3:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo) r10
            if (r10 == 0) goto L_0x0138
            java.util.List r5 = r9.f
            r5.add(r10)
            goto L_0x0138
        L_0x00be:
            java.lang.String r6 = "CustomClick"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00c8
            goto L_0x0138
        L_0x00c8:
            r9.c = r8
            r9.a = r1
            r9.f6672b = r2
            java.lang.Object r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo(r10, r9)
            if (r10 != r0) goto L_0x00d5
            return r0
        L_0x00d5:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo) r10
            if (r10 == 0) goto L_0x0138
            java.util.List r5 = r9.g
            r5.add(r10)
            goto L_0x0138
        L_0x00df:
            java.lang.String r6 = "ClickThrough"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x00e8
            goto L_0x0138
        L_0x00e8:
            kotlin.jvm.internal.Ref$ObjectRef r5 = r9.e
            r9.c = r5
            r9.a = r1
            r9.f6672b = r4
            java.lang.Object r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo(r10, r9)
            if (r10 != r0) goto L_0x00f7
            return r0
        L_0x00f7:
            r5.element = r10
            goto L_0x0138
        L_0x00fa:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r10)
            if (r10 == 0) goto L_0x0103
            goto L_0x0138
        L_0x0103:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r10)
            if (r10 == 0) goto L_0x012d
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            java.lang.String r10 = r10.getText()
            if (r10 == 0) goto L_0x012d
            boolean r10 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r10)
            if (r10 == 0) goto L_0x011a
            goto L_0x012d
        L_0x011a:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            java.lang.String r10 = r10.getText()
            java.lang.String r5 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r5)
            java.lang.CharSequence r10 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r10)
            r10.toString()
            goto L_0x0138
        L_0x012d:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            boolean r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r10)
            if (r10 == 0) goto L_0x0138
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x0138:
            org.xmlpull.v1.XmlPullParser r10 = r9.d
            r10.next()
            goto L_0x0061
        L_0x013f:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x0142:
            org.xmlpull.v1.XmlPullParserException r10 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
