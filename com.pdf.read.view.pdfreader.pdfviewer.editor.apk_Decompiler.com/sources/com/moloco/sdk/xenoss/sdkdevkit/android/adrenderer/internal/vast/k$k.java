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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastParserKt$parseCompanionTag$$inlined$iterateTag$1", f = "VastParser.kt", l = {951, 953, 956, 959, 960, 964, 969, 970}, m = "invokeSuspend")
public final class k$k extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6645b;
    public /* synthetic */ Object c;
    public final /* synthetic */ XmlPullParser d;
    public final /* synthetic */ Ref$ObjectRef e;
    public final /* synthetic */ Ref$ObjectRef f;
    public final /* synthetic */ Ref$ObjectRef g;
    public final /* synthetic */ Ref$ObjectRef h;
    public final /* synthetic */ Ref$ObjectRef i;
    public final /* synthetic */ Ref$ObjectRef j;
    public final /* synthetic */ List k;
    public final /* synthetic */ Ref$ObjectRef l;
    public final /* synthetic */ List m;
    public final /* synthetic */ List n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$k(XmlPullParser xmlPullParser, C9872eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3, Ref$ObjectRef ref$ObjectRef4, Ref$ObjectRef ref$ObjectRef5, Ref$ObjectRef ref$ObjectRef6, List list, Ref$ObjectRef ref$ObjectRef7, List list2, List list3) {
        super(2, eyd3oxazgv);
        this.d = xmlPullParser;
        this.e = ref$ObjectRef;
        this.f = ref$ObjectRef2;
        this.g = ref$ObjectRef3;
        this.h = ref$ObjectRef4;
        this.i = ref$ObjectRef5;
        this.j = ref$ObjectRef6;
        this.k = list;
        this.l = ref$ObjectRef7;
        this.m = list2;
        this.n = list3;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((k$k) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        k$k k_k = new k$k(this.d, eyd3oxazgv, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        k_k.c = obj;
        return k_k;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d0, code lost:
        r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6942OooO0o0) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d2, code lost:
        if (r8 == null) goto L_0x0264;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d4, code lost:
        r7.m.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f9, code lost:
        r8 = (java.lang.String) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00fb, code lost:
        if (r8 == null) goto L_0x0264;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00fd, code lost:
        r7.n.add(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011e, code lost:
        r2.element = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0139, code lost:
        r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6948OooOOo0) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x013b, code lost:
        if (r8 == null) goto L_0x0264;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x013d, code lost:
        r7.m.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6951OooOo0O(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0163, code lost:
        r3 = new java.util.ArrayList();
        r8 = ((java.lang.Iterable) r8).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0172, code lost:
        if (r8.hasNext() == false) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0174, code lost:
        r4 = r8.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x017f, code lost:
        if (((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo) r4).HISPj7KHQ7 != com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.CreativeView) goto L_0x016e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0181, code lost:
        r3.add(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0185, code lost:
        r2.addAll(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01a4, code lost:
        r2.element = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01c0, code lost:
        r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o) r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01c2, code lost:
        if (r8 == null) goto L_0x0264;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01c4, code lost:
        r7.m.add(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6950OooOo0(r8));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01ea, code lost:
        r2.element = r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0261  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0090  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull T r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.f6645b
            switch(r1) {
                case 0: goto L_0x0057;
                case 1: goto L_0x0050;
                case 2: goto L_0x0049;
                case 3: goto L_0x0042;
                case 4: goto L_0x0037;
                case 5: goto L_0x002c;
                case 6: goto L_0x0021;
                case 7: goto L_0x0016;
                case 8: goto L_0x000f;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x000f:
            int r1 = r7.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x00f9
        L_0x0016:
            int r1 = r7.a
            java.lang.Object r2 = r7.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x01a4
        L_0x0021:
            int r1 = r7.a
            java.lang.Object r2 = r7.c
            java.util.List r2 = (java.util.List) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0163
        L_0x002c:
            int r1 = r7.a
            java.lang.Object r2 = r7.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x01ea
        L_0x0037:
            int r1 = r7.a
            java.lang.Object r2 = r7.c
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x011e
        L_0x0042:
            int r1 = r7.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x01c0
        L_0x0049:
            int r1 = r7.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x00d0
        L_0x0050:
            int r1 = r7.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0139
        L_0x0057:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.c
            oOOO0O0O.oO0oOoO0.OooOo0 r8 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r8
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo(r8)
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0O0(r8)
            if (r8 == 0) goto L_0x006e
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            r8.nextTag()
        L_0x006e:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.DxDJysLV5r(r8)
            if (r8 == 0) goto L_0x0079
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0079:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r8)
            if (r8 == 0) goto L_0x026e
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            int r8 = r8.getDepth()
            r1 = r8
        L_0x0088:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            int r8 = r8.getDepth()
            if (r8 < r1) goto L_0x026b
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            int r8 = r8.getDepth()
            int r8 = r8 - r1
            r2 = 0
            if (r8 == 0) goto L_0x01ee
            r3 = 1
            if (r8 == r3) goto L_0x009f
            goto L_0x0264
        L_0x009f:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r8)
            if (r8 == 0) goto L_0x0264
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            java.lang.String r4 = r8.getName()
            if (r4 == 0) goto L_0x0264
            int r5 = r4.hashCode()
            switch(r5) {
                case -1348833651: goto L_0x01d0;
                case -375340334: goto L_0x01a8;
                case -348198615: goto L_0x018a;
                case 611554000: goto L_0x0149;
                case 676623548: goto L_0x0122;
                case 759877206: goto L_0x0104;
                case 1877773523: goto L_0x00e0;
                case 1928285401: goto L_0x00b8;
                default: goto L_0x00b6;
            }
        L_0x00b6:
            goto L_0x0264
        L_0x00b8:
            java.lang.String r3 = "HTMLResource"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x00c2
            goto L_0x0264
        L_0x00c2:
            r7.c = r2
            r7.a = r1
            r2 = 2
            r7.f6645b = r2
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOO0(r8, r7)
            if (r8 != r0) goto L_0x00d0
            return r0
        L_0x00d0:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o0 r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6942OooO0o0) r8
            if (r8 == 0) goto L_0x0264
            java.util.List r2 = r7.m
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00 r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00
            r3.<init>(r8)
            r2.add(r3)
            goto L_0x0264
        L_0x00e0:
            java.lang.String r3 = "CompanionClickTracking"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x00ea
            goto L_0x0264
        L_0x00ea:
            r7.c = r2
            r7.a = r1
            r2 = 8
            r7.f6645b = r2
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r8, r7)
            if (r8 != r0) goto L_0x00f9
            return r0
        L_0x00f9:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x0264
            java.util.List r2 = r7.n
            r2.add(r8)
            goto L_0x0264
        L_0x0104:
            java.lang.String r2 = "AltText"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x010e
            goto L_0x0264
        L_0x010e:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r7.i
            r7.c = r2
            r7.a = r1
            r3 = 4
            r7.f6645b = r3
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r8, r7)
            if (r8 != r0) goto L_0x011e
            return r0
        L_0x011e:
            r2.element = r8
            goto L_0x0264
        L_0x0122:
            java.lang.String r5 = "StaticResource"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x012c
            goto L_0x0264
        L_0x012c:
            r7.c = r2
            r7.a = r1
            r7.f6645b = r3
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo00(r8, r7)
            if (r8 != r0) goto L_0x0139
            return r0
        L_0x0139:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo0 r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6948OooOOo0) r8
            if (r8 == 0) goto L_0x0264
            java.util.List r2 = r7.m
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0O r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0O
            r3.<init>(r8)
            r2.add(r3)
            goto L_0x0264
        L_0x0149:
            java.lang.String r2 = "TrackingEvents"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0153
            goto L_0x0264
        L_0x0153:
            java.util.List r2 = r7.k
            r7.c = r2
            r7.a = r1
            r3 = 6
            r7.f6645b = r3
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOo0(r8, r7)
            if (r8 != r0) goto L_0x0163
            return r0
        L_0x0163:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x016e:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L_0x0185
            java.lang.Object r4 = r8.next()
            r5 = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOo r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo) r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r5 = r5.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v.CreativeView
            if (r5 != r6) goto L_0x016e
            r3.add(r4)
            goto L_0x016e
        L_0x0185:
            r2.addAll(r3)
            goto L_0x0264
        L_0x018a:
            java.lang.String r2 = "CompanionClickThrough"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0194
            goto L_0x0264
        L_0x0194:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r7.l
            r7.c = r2
            r7.a = r1
            r3 = 7
            r7.f6645b = r3
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.HISPj7KHQ7(r8, r7)
            if (r8 != r0) goto L_0x01a4
            return r0
        L_0x01a4:
            r2.element = r8
            goto L_0x0264
        L_0x01a8:
            java.lang.String r3 = "IFrameResource"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L_0x01b2
            goto L_0x0264
        L_0x01b2:
            r7.c = r2
            r7.a = r1
            r2 = 3
            r7.f6645b = r2
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooOO0O(r8, r7)
            if (r8 != r0) goto L_0x01c0
            return r0
        L_0x01c0:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o r8 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0o) r8
            if (r8 == 0) goto L_0x0264
            java.util.List r2 = r7.m
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0 r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo0
            r3.<init>(r8)
            r2.add(r3)
            goto L_0x0264
        L_0x01d0:
            java.lang.String r2 = "AdParameters"
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x01da
            goto L_0x0264
        L_0x01da:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r7.j
            r7.c = r2
            r7.a = r1
            r3 = 5
            r7.f6645b = r3
            java.lang.Object r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.Wja3o2vx62(r8, r7)
            if (r8 != r0) goto L_0x01ea
            return r0
        L_0x01ea:
            r2.element = r8
            goto L_0x0264
        L_0x01ee:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0o0(r8)
            if (r8 == 0) goto L_0x022f
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            kotlin.jvm.internal.Ref$ObjectRef r3 = r7.e
            java.lang.String r4 = "id"
            java.lang.String r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r8, r4)
            r3.element = r4
            kotlin.jvm.internal.Ref$ObjectRef r3 = r7.f
            java.lang.String r4 = "width"
            java.lang.String r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r8, r4)
            if (r4 == 0) goto L_0x0211
            java.lang.Integer r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r4)
            goto L_0x0212
        L_0x0211:
            r4 = r2
        L_0x0212:
            r3.element = r4
            kotlin.jvm.internal.Ref$ObjectRef r3 = r7.g
            java.lang.String r4 = "height"
            java.lang.String r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r8, r4)
            if (r4 == 0) goto L_0x0222
            java.lang.Integer r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r4)
        L_0x0222:
            r3.element = r2
            kotlin.jvm.internal.Ref$ObjectRef r2 = r7.h
            java.lang.String r3 = "apiFramework"
            java.lang.String r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.cWbN6pumKk(r8, r3)
            r2.element = r8
            goto L_0x0264
        L_0x022f:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.OooO0oO(r8)
            if (r8 == 0) goto L_0x0259
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            java.lang.String r8 = r8.getText()
            if (r8 == 0) goto L_0x0259
            boolean r8 = oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(r8)
            if (r8 == 0) goto L_0x0246
            goto L_0x0259
        L_0x0246:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            java.lang.String r8 = r8.getText()
            java.lang.String r2 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r2)
            java.lang.CharSequence r8 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r8)
            r8.toString()
            goto L_0x0264
        L_0x0259:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            boolean r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6939OooO0oO.SJowARcXwM(r8)
            if (r8 == 0) goto L_0x0264
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0264:
            org.xmlpull.v1.XmlPullParser r8 = r7.d
            r8.next()
            goto L_0x0088
        L_0x026b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x026e:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r0 = "iterateCurrentTagEvents call is allowed only for START_TAG event"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k$k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
