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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseTrackingTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {}, m = "invokeSuspend")
public final class k$q0 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6658b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$q0(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$q0) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$q0 k_q0 = new k$q0(this.d, eyd3oxazgv, this.e, this.f, this.g);
        k_q0.c = obj;
        return k_q0;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r5.f6658b
            if (r0 != 0) goto L_0x0185
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r5.c
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r6
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r6)
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r6)
            if (r6 == 0) goto L_0x001d
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            r6.nextTag()
        L_0x001d:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r6)
            if (r6 == 0) goto L_0x0028
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0028:
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            boolean r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r6)
            if (r6 == 0) goto L_0x017d
            org.xmlpull.v1.XmlPullParser r6 = r5.d
            int r6 = r6.getDepth()
        L_0x0036:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            int r0 = r0.getDepth()
            if (r0 < r6) goto L_0x017a
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            int r0 = r0.getDepth()
            int r0 = r0 - r6
            if (r0 == 0) goto L_0x0053
            r1 = 1
            if (r0 == r1) goto L_0x004c
            goto L_0x0173
        L_0x004c:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r0)
            goto L_0x0173
        L_0x0053:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            boolean r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r0)
            if (r0 == 0) goto L_0x0139
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            kotlin.jvm.internal.Ref$ObjectRef r1 = r5.e
            java.lang.String r2 = "event"
            java.lang.String r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r0, r2)
            r3 = 0
            if (r2 == 0) goto L_0x0125
            int r4 = r2.hashCode()
            switch(r4) {
                case -1638835128: goto L_0x0119;
                case -1337830390: goto L_0x010d;
                case -1001078227: goto L_0x0101;
                case -934426579: goto L_0x00f5;
                case -934318917: goto L_0x00e9;
                case -840405966: goto L_0x00dd;
                case -599445191: goto L_0x00d1;
                case -37683395: goto L_0x00c5;
                case 3363353: goto L_0x00b7;
                case 3532159: goto L_0x00a9;
                case 106440182: goto L_0x009b;
                case 109757538: goto L_0x008d;
                case 560220243: goto L_0x007f;
                case 1778167540: goto L_0x0071;
                default: goto L_0x006f;
            }
        L_0x006f:
            goto L_0x0121
        L_0x0071:
            java.lang.String r4 = "creativeView"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x007b
            goto L_0x0121
        L_0x007b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.CreativeView
            goto L_0x0126
        L_0x007f:
            java.lang.String r4 = "firstQuartile"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0089
            goto L_0x0121
        L_0x0089:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.FirstQuartile
            goto L_0x0126
        L_0x008d:
            java.lang.String r4 = "start"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0097
            goto L_0x0121
        L_0x0097:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Start
            goto L_0x0126
        L_0x009b:
            java.lang.String r4 = "pause"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00a5
            goto L_0x0121
        L_0x00a5:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Pause
            goto L_0x0126
        L_0x00a9:
            java.lang.String r4 = "skip"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00b3
            goto L_0x0121
        L_0x00b3:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Skip
            goto L_0x0126
        L_0x00b7:
            java.lang.String r4 = "mute"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00c1
            goto L_0x0121
        L_0x00c1:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Mute
            goto L_0x0126
        L_0x00c5:
            java.lang.String r4 = "closeLinear"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00ce
            goto L_0x0121
        L_0x00ce:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.CloseLinear
            goto L_0x0126
        L_0x00d1:
            java.lang.String r4 = "complete"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00da
            goto L_0x0121
        L_0x00da:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Complete
            goto L_0x0126
        L_0x00dd:
            java.lang.String r4 = "unmute"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00e6
            goto L_0x0121
        L_0x00e6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.UnMute
            goto L_0x0126
        L_0x00e9:
            java.lang.String r4 = "rewind"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00f2
            goto L_0x0121
        L_0x00f2:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Rewind
            goto L_0x0126
        L_0x00f5:
            java.lang.String r4 = "resume"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x00fe
            goto L_0x0121
        L_0x00fe:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Resume
            goto L_0x0126
        L_0x0101:
            java.lang.String r4 = "progress"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x010a
            goto L_0x0121
        L_0x010a:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Progress
            goto L_0x0126
        L_0x010d:
            java.lang.String r4 = "thirdQuartile"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0116
            goto L_0x0121
        L_0x0116:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.ThirdQuartile
            goto L_0x0126
        L_0x0119:
            java.lang.String r4 = "midpoint"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0122
        L_0x0121:
            goto L_0x0125
        L_0x0122:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.Midpoint
            goto L_0x0126
        L_0x0125:
            r2 = r3
        L_0x0126:
            r1.element = r2
            kotlin.jvm.internal.Ref$ObjectRef r1 = r5.f
            java.lang.String r2 = "offset"
            java.lang.String r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r0, r2)
            if (r0 == 0) goto L_0x0136
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO(r0)
        L_0x0136:
            r1.element = r3
            goto L_0x0173
        L_0x0139:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            boolean r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r0)
            if (r0 == 0) goto L_0x0168
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            java.lang.String r0 = r0.getText()
            if (r0 == 0) goto L_0x0168
            boolean r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r0)
            if (r0 == 0) goto L_0x0150
            goto L_0x0168
        L_0x0150:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            java.lang.String r0 = r0.getText()
            java.lang.String r1 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.CharSequence r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r0)
            java.lang.String r0 = r0.toString()
            kotlin.jvm.internal.Ref$ObjectRef r1 = r5.g
            r1.element = r0
            goto L_0x0173
        L_0x0168:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            boolean r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r0)
            if (r0 == 0) goto L_0x0173
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0173:
            org.xmlpull.v1.XmlPullParser r0 = r5.d
            r0.next()
            goto L_0x0036
        L_0x017a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x017d:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r6.<init>(r0)
            throw r6
        L_0x0185:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
