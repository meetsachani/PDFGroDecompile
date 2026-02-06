package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$iterateTag$2", f = "VastParser.kt", l = {102, 103, 111}, m = "invokeSuspend")
public final class k$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6627b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Function2<XmlPullParser, C9872eyd3OXAZgV<? super Unit>, Object> e;
    public final /* synthetic */ Function3<XmlPullParser, String, C9872eyd3OXAZgV<? super Unit>, Object> f;
    public final /* synthetic */ Function2<XmlPullParser, C9872eyd3OXAZgV<? super Unit>, Object> g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$b(XmlPullParser xmlPullParser, Function2<? super XmlPullParser, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, Function3<? super XmlPullParser, ? super String, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, Function2<? super XmlPullParser, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function22, C9872eyd3OXAZgV<? super k$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = function2;
        this.f = function3;
        this.g = function22;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$b k_b = new k$b(this.d, this.e, this.f, this.g, eyd3oxazgv);
        k_b.c = obj;
        return k_b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00db  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.f6627b
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 == r4) goto L_0x0018
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0018:
            int r1 = r8.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00d4
        L_0x001f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.c
            oOOO0O0O.oO0oOoO0.OooOo0 r9 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r9
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r9)
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r9)
            if (r9 == 0) goto L_0x0036
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.nextTag()
        L_0x0036:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r9)
            if (r9 == 0) goto L_0x0041
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0041:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x00de
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            r1 = r9
        L_0x0050:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            if (r9 < r1) goto L_0x00db
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            int r9 = r9.getDepth()
            int r9 = r9 - r1
            if (r9 == 0) goto L_0x007b
            if (r9 == r4) goto L_0x0064
            goto L_0x00d4
        L_0x0064:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x00d4
            kotlin.jvm.functions.Function2<org.xmlpull.v1.XmlPullParser, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r9 = r8.g
            org.xmlpull.v1.XmlPullParser r5 = r8.d
            r8.a = r1
            r8.f6627b = r2
            java.lang.Object r9 = r9.invoke(r5, r8)
            if (r9 != r0) goto L_0x00d4
            return r0
        L_0x007b:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r9)
            if (r9 == 0) goto L_0x0092
            kotlin.jvm.functions.Function2<org.xmlpull.v1.XmlPullParser, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r9 = r8.e
            org.xmlpull.v1.XmlPullParser r5 = r8.d
            r8.a = r1
            r8.f6627b = r4
            java.lang.Object r9 = r9.invoke(r5, r8)
            if (r9 != r0) goto L_0x00d4
            return r0
        L_0x0092:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r9)
            if (r9 == 0) goto L_0x00c9
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            java.lang.String r9 = r9.getText()
            if (r9 == 0) goto L_0x00c9
            boolean r9 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r9)
            if (r9 == 0) goto L_0x00a9
            goto L_0x00c9
        L_0x00a9:
            kotlin.jvm.functions.Function3<org.xmlpull.v1.XmlPullParser, java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r9 = r8.f
            org.xmlpull.v1.XmlPullParser r5 = r8.d
            java.lang.String r6 = r5.getText()
            java.lang.String r7 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
            java.lang.CharSequence r6 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r6)
            java.lang.String r6 = r6.toString()
            r8.a = r1
            r8.f6627b = r3
            java.lang.Object r9 = r9.invoke(r5, r6, r8)
            if (r9 != r0) goto L_0x00d4
            return r0
        L_0x00c9:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            boolean r9 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r9)
            if (r9 == 0) goto L_0x00d4
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x00d4:
            org.xmlpull.v1.XmlPullParser r9 = r8.d
            r9.next()
            goto L_0x0050
        L_0x00db:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x00de:
            org.xmlpull.v1.XmlPullParserException r9 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object a(@NotNull Object obj) {
        String text;
        C6887OooO0oo.OooOo((C8365OooOo0) this.c);
        if (C6939OooO0oO.OooO0O0(this.d)) {
            this.d.nextTag();
        }
        if (C6939OooO0oO.DxDJysLV5r(this.d)) {
            return Unit.INSTANCE;
        }
        if (C6939OooO0oO.OooO0o0(this.d)) {
            int depth = this.d.getDepth();
            while (this.d.getDepth() >= depth) {
                int depth2 = this.d.getDepth() - depth;
                if (depth2 != 0) {
                    if (depth2 == 1 && C6939OooO0oO.OooO0o0(this.d)) {
                        this.g.invoke(this.d, this);
                    }
                } else if (C6939OooO0oO.OooO0o0(this.d)) {
                    this.e.invoke(this.d, this);
                } else if (C6939OooO0oO.OooO0oO(this.d) && (text = this.d.getText()) != null && !OooOO0.o0000Ooo(text)) {
                    Function3<XmlPullParser, String, C9872eyd3OXAZgV<? super Unit>, Object> function3 = this.f;
                    XmlPullParser xmlPullParser = this.d;
                    String text2 = xmlPullParser.getText();
                    C8255OooO0o0.OooOO0o(text2, "text");
                    function3.invoke(xmlPullParser, OooOO0.o0000ooO(text2).toString(), this);
                } else if (C6939OooO0oO.SJowARcXwM(this.d)) {
                    return Unit.INSTANCE;
                }
                this.d.next();
            }
            return Unit.INSTANCE;
        }
        throw new XmlPullParserException("iterateCurrentTagEvents call is allowed only for START_TAG event");
    }
}
