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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseLinearTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {947, 948, 949, 950, 951, 952}, m = "invokeSuspend")
public final class k$c0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6630b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ List h;
    public final /* synthetic */ List i;
    public final /* synthetic */ Ref$ObjectRef j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ List l;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$c0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, List list, List list2, Ref$ObjectRef ref$ObjectRef4, boolean z, List list3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = list;
        this.i = list2;
        this.j = ref$ObjectRef4;
        this.k = z;
        this.l = list3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$c0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$c0 k_c0 = new k$c0(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        k_c0.c = obj;
        return k_c0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00cc, code lost:
        r3.addAll((java.util.Collection) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ed, code lost:
        r3.addAll((java.util.Collection) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x010e, code lost:
        r3.addAll((java.util.Collection) r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x012f, code lost:
        r3.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014d, code lost:
        r7 = (java.lang.String) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014f, code lost:
        if (r7 == null) goto L_0x0156;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0151, code lost:
        r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oo(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0156, code lost:
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0157, code lost:
        r3.element = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0176, code lost:
        r3.element = r7;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01d2  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f6630b
            r2 = 0
            switch(r1) {
                case 0: goto L_0x0052;
                case 1: goto L_0x0047;
                case 2: goto L_0x003c;
                case 3: goto L_0x0031;
                case 4: goto L_0x0026;
                case 5: goto L_0x001b;
                case 6: goto L_0x0010;
                default: goto L_0x0008;
            }
        L_0x0008:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0010:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            java.util.List r3 = (java.util.List) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x00ed
        L_0x001b:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref$ObjectRef) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0176
        L_0x0026:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            java.util.List r3 = (java.util.List) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x00cc
        L_0x0031:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            java.util.List r3 = (java.util.List) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x010e
        L_0x003c:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref$ObjectRef) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x014d
        L_0x0047:
            int r1 = r6.a
            java.lang.Object r3 = r6.c
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref$ObjectRef) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x012f
        L_0x0052:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.c
            oOOO0O0O.oO0oOoO0.OooOo0 r7 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r7
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r7)
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r7)
            if (r7 == 0) goto L_0x0069
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.nextTag()
        L_0x0069:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r7)
            if (r7 == 0) goto L_0x0074
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0074:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x01d5
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            r1 = r7
        L_0x0083:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            if (r7 < r1) goto L_0x01d2
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            int r7 = r7.getDepth()
            int r7 = r7 - r1
            if (r7 == 0) goto L_0x0179
            r3 = 1
            if (r7 == r3) goto L_0x0099
            goto L_0x01cb
        L_0x0099:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x01cb
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r4 = r7.getName()
            if (r4 == 0) goto L_0x01cb
            int r5 = r4.hashCode()
            switch(r5) {
                case -2049897434: goto L_0x015b;
                case -1927368268: goto L_0x0133;
                case -1348833651: goto L_0x0115;
                case -385055469: goto L_0x00f4;
                case 70476538: goto L_0x00d3;
                case 611554000: goto L_0x00b2;
                default: goto L_0x00b0;
            }
        L_0x00b0:
            goto L_0x01cb
        L_0x00b2:
            java.lang.String r3 = "TrackingEvents"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x00bc
            goto L_0x01cb
        L_0x00bc:
            java.util.List r3 = r6.i
            r6.c = r3
            r6.a = r1
            r4 = 4
            r6.f6630b = r4
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo0(r7, r6)
            if (r7 != r0) goto L_0x00cc
            return r0
        L_0x00cc:
            java.util.Collection r7 = (java.util.Collection) r7
            r3.addAll(r7)
            goto L_0x01cb
        L_0x00d3:
            java.lang.String r3 = "Icons"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x00dd
            goto L_0x01cb
        L_0x00dd:
            java.util.List r3 = r6.l
            r6.c = r3
            r6.a = r1
            r4 = 6
            r6.f6630b = r4
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOO(r7, r6)
            if (r7 != r0) goto L_0x00ed
            return r0
        L_0x00ed:
            java.util.Collection r7 = (java.util.Collection) r7
            r3.addAll(r7)
            goto L_0x01cb
        L_0x00f4:
            java.lang.String r3 = "MediaFiles"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x00fe
            goto L_0x01cb
        L_0x00fe:
            java.util.List r3 = r6.h
            r6.c = r3
            r6.a = r1
            r4 = 3
            r6.f6630b = r4
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOOo(r7, r6)
            if (r7 != r0) goto L_0x010e
            return r0
        L_0x010e:
            java.util.Collection r7 = (java.util.Collection) r7
            r3.addAll(r7)
            goto L_0x01cb
        L_0x0115:
            java.lang.String r5 = "AdParameters"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x011f
            goto L_0x01cb
        L_0x011f:
            kotlin.jvm.internal.Ref$ObjectRef r4 = r6.f
            r6.c = r4
            r6.a = r1
            r6.f6630b = r3
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.Wja3o2vx62(r7, r6)
            if (r7 != r0) goto L_0x012e
            return r0
        L_0x012e:
            r3 = r4
        L_0x012f:
            r3.element = r7
            goto L_0x01cb
        L_0x0133:
            java.lang.String r3 = "Duration"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x013d
            goto L_0x01cb
        L_0x013d:
            kotlin.jvm.internal.Ref$ObjectRef r3 = r6.g
            r6.c = r3
            r6.a = r1
            r4 = 2
            r6.f6630b = r4
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r7, r6)
            if (r7 != r0) goto L_0x014d
            return r0
        L_0x014d:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L_0x0156
            java.lang.Long r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oo(r7)
            goto L_0x0157
        L_0x0156:
            r7 = r2
        L_0x0157:
            r3.element = r7
            goto L_0x01cb
        L_0x015b:
            java.lang.String r3 = "VideoClicks"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x0164
            goto L_0x01cb
        L_0x0164:
            kotlin.jvm.internal.Ref$ObjectRef r3 = r6.j
            boolean r4 = r6.k
            r6.c = r3
            r6.a = r1
            r5 = 5
            r6.f6630b = r5
            java.lang.Object r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0Oo(r7, r4, r6)
            if (r7 != r0) goto L_0x0176
            return r0
        L_0x0176:
            r3.element = r7
            goto L_0x01cb
        L_0x0179:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r7)
            if (r7 == 0) goto L_0x0196
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            kotlin.jvm.internal.Ref$ObjectRef r3 = r6.e
            java.lang.String r4 = "skipoffset"
            java.lang.String r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r7, r4)
            if (r7 == 0) goto L_0x0192
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO(r7)
            goto L_0x0193
        L_0x0192:
            r7 = r2
        L_0x0193:
            r3.element = r7
            goto L_0x01cb
        L_0x0196:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r7)
            if (r7 == 0) goto L_0x01c0
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            if (r7 == 0) goto L_0x01c0
            boolean r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r7)
            if (r7 == 0) goto L_0x01ad
            goto L_0x01c0
        L_0x01ad:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            java.lang.String r7 = r7.getText()
            java.lang.String r3 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r3)
            java.lang.CharSequence r7 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r7)
            r7.toString()
            goto L_0x01cb
        L_0x01c0:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            boolean r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r7)
            if (r7 == 0) goto L_0x01cb
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x01cb:
            org.xmlpull.v1.XmlPullParser r7 = r6.d
            r7.next()
            goto L_0x0083
        L_0x01d2:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x01d5:
            org.xmlpull.v1.XmlPullParserException r7 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
