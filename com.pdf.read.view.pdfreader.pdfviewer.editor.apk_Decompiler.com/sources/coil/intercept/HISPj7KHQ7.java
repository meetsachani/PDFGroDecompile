package coil.intercept;

import oOOO0O0O.o00oOo00.C3126R7N8DF4OVS;
import oOOO0O0O.o00oOo0O.OooO0o;
import oOOO0O0O.o00oOoOO.C3163OooO0OO;
import oOOO0O0O.o0oOOo.cWbN6pumKk;

public final class HISPj7KHQ7 {
    private static final String TAG = "EngineInterceptor";
    private final cWbN6pumKk imageLoader;
    private final C3163OooO0OO logger;
    /* access modifiers changed from: private */
    public final C3126R7N8DF4OVS memoryCacheService;
    private final OooO0o requestService;

    public HISPj7KHQ7(cWbN6pumKk cwbn6pumkk, OooO0o oooO0o) {
        this.imageLoader = cwbn6pumkk;
        this.requestService = oooO0o;
        this.memoryCacheService = new C3126R7N8DF4OVS(cwbn6pumkk, oooO0o);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(coil.intercept.HISPj7KHQ7 r8, oOOO0O0O.o00oOOOO.C3106OooO0o0 r9, oOOO0O0O.o0oOOo.eyd3OXAZgV r10, oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r11, java.lang.Object r12, oOOO0O0O.o00oOo0O.OooO0OO r13, oOOO0O0O.o0oOOo.R7N8DF4OVS r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r8.getClass()
            boolean r0 = r15 instanceof coil.intercept.EngineInterceptor$decode$1
            if (r0 == 0) goto L_0x0016
            r0 = r15
            coil.intercept.EngineInterceptor$decode$1 r0 = (coil.intercept.EngineInterceptor$decode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            coil.intercept.EngineInterceptor$decode$1 r0 = new coil.intercept.EngineInterceptor$decode$1
            r0.<init>(r8, r15)
        L_0x001b:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x005f
            if (r2 != r3) goto L_0x0057
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$7
            coil.decode.HISPj7KHQ7 r9 = (coil.decode.HISPj7KHQ7) r9
            java.lang.Object r9 = r0.L$6
            oOOO0O0O.o0oOOo.R7N8DF4OVS r9 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r9
            java.lang.Object r10 = r0.L$5
            oOOO0O0O.o00oOo0O.OooO0OO r10 = (oOOO0O0O.o00oOo0O.OooO0OO) r10
            java.lang.Object r11 = r0.L$4
            java.lang.Object r12 = r0.L$3
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r12 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r12
            java.lang.Object r13 = r0.L$2
            oOOO0O0O.o0oOOo.eyd3OXAZgV r13 = (oOOO0O0O.o0oOOo.eyd3OXAZgV) r13
            java.lang.Object r14 = r0.L$1
            oOOO0O0O.o00oOOOO.OooO0o0 r14 = (oOOO0O0O.o00oOOOO.C3106OooO0o0) r14
            java.lang.Object r2 = r0.L$0
            coil.intercept.HISPj7KHQ7 r2 = (coil.intercept.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            r4 = r0
            r0 = r8
            r8 = r2
            r2 = r4
            r5 = r14
            r14 = r9
            r9 = r5
            r6 = r13
            r13 = r10
            r10 = r6
            r7 = r12
            r12 = r11
            r11 = r7
            goto L_0x009e
        L_0x0057:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x005f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            r15 = 0
        L_0x0063:
            oOOO0O0O.o0oOOo.cWbN6pumKk r2 = r8.imageLoader
            kotlin.Pair r15 = r10.SJowARcXwM(r9, r13, r2, r15)
            if (r15 == 0) goto L_0x00cd
            java.lang.Object r2 = r15.getFirst()
            coil.decode.HISPj7KHQ7 r2 = (coil.decode.HISPj7KHQ7) r2
            java.lang.Object r15 = r15.getSecond()
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            int r15 = r15 + r3
            r14.getClass()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r12
            r0.L$5 = r13
            r0.L$6 = r14
            r0.L$7 = r2
            r0.I$0 = r15
            r0.label = r3
            java.lang.Object r2 = r2.Wja3o2vx62(r0)
            if (r2 != r1) goto L_0x009a
            goto L_0x00c9
        L_0x009a:
            r4 = r0
            r0 = r15
            r15 = r2
            r2 = r4
        L_0x009e:
            oOOO0O0O.o00oOO.BsUTWEAMAI r15 = (oOOO0O0O.o00oOO.C3072BsUTWEAMAI) r15
            r14.getClass()
            if (r15 == 0) goto L_0x00ca
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r1 = new oOOO0O0O.o00oOOOo.HISPj7KHQ7
            android.graphics.drawable.Drawable r8 = r15.HISPj7KHQ7()
            boolean r10 = r15.Wja3o2vx62()
            coil.decode.DataSource r11 = r9.HISPj7KHQ7()
            oOOO0O0O.o00oOO.OooO0o r9 = r9.Wja3o2vx62()
            boolean r12 = r9 instanceof oOOO0O0O.o00oOO.C3078OooO0Oo
            r13 = 0
            if (r12 == 0) goto L_0x00bf
            oOOO0O0O.o00oOO.OooO0Oo r9 = (oOOO0O0O.o00oOO.C3078OooO0Oo) r9
            goto L_0x00c0
        L_0x00bf:
            r9 = r13
        L_0x00c0:
            if (r9 == 0) goto L_0x00c6
            java.lang.String r13 = r9.DxDJysLV5r()
        L_0x00c6:
            r1.<init>(r8, r10, r11, r13)
        L_0x00c9:
            return r1
        L_0x00ca:
            r15 = r0
            r0 = r2
            goto L_0x0063
        L_0x00cd:
            java.lang.String r8 = "Unable to create a decoder that supports: "
            java.lang.String r8 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r12, r8)
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.HISPj7KHQ7.HISPj7KHQ7(coil.intercept.HISPj7KHQ7, oOOO0O0O.o00oOOOO.OooO0o0, oOOO0O0O.o0oOOo.eyd3OXAZgV, oOOO0O0O.o00oOo0O.OyIbF7L6XB, java.lang.Object, oOOO0O0O.o00oOo0O.OooO0OO, oOOO0O0O.o0oOOo.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: oOOO0O0O.o00oOOOO.OooO0o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: kotlin.jvm.internal.Ref$ObjectRef} */
    /* JADX WARNING: type inference failed for: r12v0 */
    /* JADX WARNING: type inference failed for: r12v4, types: [android.graphics.drawable.BitmapDrawable] */
    /* JADX WARNING: type inference failed for: r12v7 */
    /* JADX WARNING: type inference failed for: r12v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0203, code lost:
        if (r1 == r9) goto L_0x021f;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0140 A[Catch:{ all -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0180 A[Catch:{ all -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01e0  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(coil.intercept.HISPj7KHQ7 r25, oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r26, java.lang.Object r27, oOOO0O0O.o00oOo0O.OooO0OO r28, oOOO0O0O.o0oOOo.R7N8DF4OVS r29, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r30) {
        /*
            r0 = r25
            r1 = r30
            r25.getClass()
            boolean r2 = r1 instanceof coil.intercept.EngineInterceptor$execute$1
            if (r2 == 0) goto L_0x001b
            r2 = r1
            coil.intercept.EngineInterceptor$execute$1 r2 = (coil.intercept.EngineInterceptor$execute$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001b
            int r3 = r3 - r4
            r2.label = r3
        L_0x0019:
            r8 = r2
            goto L_0x0021
        L_0x001b:
            coil.intercept.EngineInterceptor$execute$1 r2 = new coil.intercept.EngineInterceptor$execute$1
            r2.<init>(r0, r1)
            goto L_0x0019
        L_0x0021:
            java.lang.Object r1 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r10 = 3
            r11 = 2
            r3 = 1
            r12 = 0
            if (r2 == 0) goto L_0x0084
            if (r2 == r3) goto L_0x005d
            if (r2 == r11) goto L_0x0040
            if (r2 != r10) goto L_0x0038
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x0206
        L_0x0038:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0040:
            java.lang.Object r0 = r8.L$4
            r2 = r0
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r0 = r8.L$3
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            java.lang.Object r3 = r8.L$2
            oOOO0O0O.o0oOOo.R7N8DF4OVS r3 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r3
            java.lang.Object r4 = r8.L$1
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r4 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r4
            java.lang.Object r5 = r8.L$0
            coil.intercept.HISPj7KHQ7 r5 = (coil.intercept.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)     // Catch:{ all -> 0x005a }
            goto L_0x0175
        L_0x005a:
            r0 = move-exception
            goto L_0x0226
        L_0x005d:
            java.lang.Object r0 = r8.L$7
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            java.lang.Object r2 = r8.L$6
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r3 = r8.L$5
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref$ObjectRef) r3
            java.lang.Object r4 = r8.L$4
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
            java.lang.Object r5 = r8.L$3
            oOOO0O0O.o0oOOo.R7N8DF4OVS r5 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r5
            java.lang.Object r6 = r8.L$2
            java.lang.Object r7 = r8.L$1
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r7 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r7
            java.lang.Object r13 = r8.L$0
            coil.intercept.HISPj7KHQ7 r13 = (coil.intercept.HISPj7KHQ7) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)     // Catch:{ all -> 0x005a }
            r19 = r3
            r21 = r6
            goto L_0x0135
        L_0x0084:
            kotlin.jvm.internal.Ref$ObjectRef r13 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r1)
            r1 = r28
            r13.element = r1
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
            r14.<init>()
            oOOO0O0O.o0oOOo.cWbN6pumKk r1 = r0.imageLoader
            coil.Wja3o2vx62 r1 = (coil.Wja3o2vx62) r1
            oOOO0O0O.o0oOOo.eyd3OXAZgV r1 = r1.DxDJysLV5r()
            r14.element = r1
            kotlin.jvm.internal.Ref$ObjectRef r15 = new kotlin.jvm.internal.Ref$ObjectRef
            r15.<init>()
            oOOO0O0O.o00oOo0O.OooO0o r1 = r0.requestService     // Catch:{ all -> 0x00b9 }
            T r2 = r13.element     // Catch:{ all -> 0x00b9 }
            oOOO0O0O.o00oOo0O.OooO0OO r2 = (oOOO0O0O.o00oOo0O.OooO0OO) r2     // Catch:{ all -> 0x00b9 }
            boolean r1 = r1.HISPj7KHQ7(r2)     // Catch:{ all -> 0x00b9 }
            if (r1 != 0) goto L_0x00bd
            T r1 = r13.element     // Catch:{ all -> 0x00b9 }
            oOOO0O0O.o00oOo0O.OooO0OO r1 = (oOOO0O0O.o00oOo0O.OooO0OO) r1     // Catch:{ all -> 0x00b9 }
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ all -> 0x00b9 }
            oOOO0O0O.o00oOo0O.OooO0OO r1 = oOOO0O0O.o00oOo0O.OooO0OO.HISPj7KHQ7(r1, r2)     // Catch:{ all -> 0x00b9 }
            r13.element = r1     // Catch:{ all -> 0x00b9 }
            goto L_0x00bd
        L_0x00b9:
            r0 = move-exception
            r2 = r15
            goto L_0x0226
        L_0x00bd:
            kotlin.Pair r1 = r26.OooOOO()     // Catch:{ all -> 0x00b9 }
            if (r1 != 0) goto L_0x00c9
            oOOO0O0O.o00oOO.cWbN6pumKk r1 = r26.OooO0o()     // Catch:{ all -> 0x00b9 }
            if (r1 == 0) goto L_0x00f6
        L_0x00c9:
            T r1 = r14.element     // Catch:{ all -> 0x00b9 }
            oOOO0O0O.o0oOOo.eyd3OXAZgV r1 = (oOOO0O0O.o0oOOo.eyd3OXAZgV) r1     // Catch:{ all -> 0x00b9 }
            r1.getClass()     // Catch:{ all -> 0x00b9 }
            oOOO0O0O.o0oOOo.Wja3o2vx62 r2 = new oOOO0O0O.o0oOOo.Wja3o2vx62     // Catch:{ all -> 0x00b9 }
            r2.<init>(r1)     // Catch:{ all -> 0x00b9 }
            kotlin.Pair r1 = r26.OooOOO()     // Catch:{ all -> 0x00b9 }
            r4 = 0
            if (r1 == 0) goto L_0x00e3
            java.util.List r5 = r2.cWbN6pumKk()     // Catch:{ all -> 0x00b9 }
            r5.add(r4, r1)     // Catch:{ all -> 0x00b9 }
        L_0x00e3:
            oOOO0O0O.o00oOO.cWbN6pumKk r1 = r26.OooO0o()     // Catch:{ all -> 0x00b9 }
            if (r1 == 0) goto L_0x00f0
            java.util.List r5 = r2.R7N8DF4OVS()     // Catch:{ all -> 0x00b9 }
            r5.add(r4, r1)     // Catch:{ all -> 0x00b9 }
        L_0x00f0:
            oOOO0O0O.o0oOOo.eyd3OXAZgV r1 = r2.BsUTWEAMAI()     // Catch:{ all -> 0x00b9 }
            r14.element = r1     // Catch:{ all -> 0x00b9 }
        L_0x00f6:
            T r1 = r14.element     // Catch:{ all -> 0x00b9 }
            r2 = r1
            oOOO0O0O.o0oOOo.eyd3OXAZgV r2 = (oOOO0O0O.o0oOOo.eyd3OXAZgV) r2     // Catch:{ all -> 0x00b9 }
            T r1 = r13.element     // Catch:{ all -> 0x00b9 }
            r5 = r1
            oOOO0O0O.o00oOo0O.OooO0OO r5 = (oOOO0O0O.o00oOo0O.OooO0OO) r5     // Catch:{ all -> 0x00b9 }
            r8.L$0 = r0     // Catch:{ all -> 0x00b9 }
            r7 = r26
            r8.L$1 = r7     // Catch:{ all -> 0x00b9 }
            r6 = r27
            r8.L$2 = r6     // Catch:{ all -> 0x00b9 }
            r4 = r29
            r8.L$3 = r4     // Catch:{ all -> 0x00b9 }
            r8.L$4 = r13     // Catch:{ all -> 0x00b9 }
            r8.L$5 = r14     // Catch:{ all -> 0x00b9 }
            r8.L$6 = r15     // Catch:{ all -> 0x00b9 }
            r8.L$7 = r15     // Catch:{ all -> 0x00b9 }
            r8.label = r3     // Catch:{ all -> 0x00b9 }
            r1 = r25
            r3 = r26
            r4 = r27
            r6 = r29
            r7 = r8
            java.lang.Object r1 = r1.DxDJysLV5r(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x00b9 }
            if (r1 != r9) goto L_0x0129
            goto L_0x021f
        L_0x0129:
            r7 = r26
            r21 = r27
            r5 = r29
            r4 = r13
            r19 = r14
            r2 = r15
            r13 = r0
            r0 = r2
        L_0x0135:
            r0.element = r1     // Catch:{ all -> 0x005a }
            T r0 = r2.element     // Catch:{ all -> 0x005a }
            r1 = r0
            oOOO0O0O.o00oOOOO.SJowARcXwM r1 = (oOOO0O0O.o00oOOOO.C3109SJowARcXwM) r1     // Catch:{ all -> 0x005a }
            boolean r3 = r1 instanceof oOOO0O0O.o00oOOOO.C3106OooO0o0     // Catch:{ all -> 0x005a }
            if (r3 == 0) goto L_0x0180
            kotlinx.coroutines.eyd3OXAZgV r0 = r7.OooO0o0()     // Catch:{ all -> 0x005a }
            coil.intercept.EngineInterceptor$execute$executeResult$1 r1 = new coil.intercept.EngineInterceptor$execute$executeResult$1     // Catch:{ all -> 0x005a }
            r24 = 0
            r16 = r1
            r17 = r13
            r18 = r2
            r20 = r7
            r22 = r4
            r23 = r5
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x005a }
            r8.L$0 = r13     // Catch:{ all -> 0x005a }
            r8.L$1 = r7     // Catch:{ all -> 0x005a }
            r8.L$2 = r5     // Catch:{ all -> 0x005a }
            r8.L$3 = r4     // Catch:{ all -> 0x005a }
            r8.L$4 = r2     // Catch:{ all -> 0x005a }
            r8.L$5 = r12     // Catch:{ all -> 0x005a }
            r8.L$6 = r12     // Catch:{ all -> 0x005a }
            r8.L$7 = r12     // Catch:{ all -> 0x005a }
            r8.label = r11     // Catch:{ all -> 0x005a }
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r1, r8)     // Catch:{ all -> 0x005a }
            if (r1 != r9) goto L_0x0171
            goto L_0x021f
        L_0x0171:
            r0 = r4
            r3 = r5
            r4 = r7
            r5 = r13
        L_0x0175:
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r1 = (oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7) r1     // Catch:{ all -> 0x005a }
            r16 = r1
            r19 = r3
            r20 = r4
            r15 = r5
            r4 = r0
            goto L_0x01a6
        L_0x0180:
            boolean r1 = r1 instanceof oOOO0O0O.o00oOOOO.C3111cWbN6pumKk     // Catch:{ all -> 0x005a }
            if (r1 == 0) goto L_0x0220
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r1 = new oOOO0O0O.o00oOOOo.HISPj7KHQ7     // Catch:{ all -> 0x005a }
            oOOO0O0O.o00oOOOO.cWbN6pumKk r0 = (oOOO0O0O.o00oOOOO.C3111cWbN6pumKk) r0     // Catch:{ all -> 0x005a }
            android.graphics.drawable.Drawable r0 = r0.Wja3o2vx62()     // Catch:{ all -> 0x005a }
            T r3 = r2.element     // Catch:{ all -> 0x005a }
            oOOO0O0O.o00oOOOO.cWbN6pumKk r3 = (oOOO0O0O.o00oOOOO.C3111cWbN6pumKk) r3     // Catch:{ all -> 0x005a }
            boolean r3 = r3.eyd3OXAZgV()     // Catch:{ all -> 0x005a }
            T r6 = r2.element     // Catch:{ all -> 0x005a }
            oOOO0O0O.o00oOOOO.cWbN6pumKk r6 = (oOOO0O0O.o00oOOOO.C3111cWbN6pumKk) r6     // Catch:{ all -> 0x005a }
            coil.decode.DataSource r6 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x005a }
            r1.<init>(r0, r3, r6, r12)     // Catch:{ all -> 0x005a }
            r16 = r1
            r19 = r5
            r20 = r7
            r15 = r13
        L_0x01a6:
            T r0 = r2.element
            boolean r1 = r0 instanceof oOOO0O0O.o00oOOOO.C3106OooO0o0
            if (r1 == 0) goto L_0x01af
            oOOO0O0O.o00oOOOO.OooO0o0 r0 = (oOOO0O0O.o00oOOOO.C3106OooO0o0) r0
            goto L_0x01b0
        L_0x01af:
            r0 = r12
        L_0x01b0:
            if (r0 == 0) goto L_0x01bb
            oOOO0O0O.o00oOO.OooO0o r0 = r0.Wja3o2vx62()
            if (r0 == 0) goto L_0x01bb
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r0)
        L_0x01bb:
            T r0 = r4.element
            r17 = r0
            oOOO0O0O.o00oOo0O.OooO0OO r17 = (oOOO0O0O.o00oOo0O.OooO0OO) r17
            r8.L$0 = r12
            r8.L$1 = r12
            r8.L$2 = r12
            r8.L$3 = r12
            r8.L$4 = r12
            r8.L$5 = r12
            r8.L$6 = r12
            r8.L$7 = r12
            r8.label = r10
            r15.getClass()
            java.util.List r18 = r20.Oooo000()
            boolean r0 = r18.isEmpty()
            if (r0 == 0) goto L_0x01e3
        L_0x01e0:
            r1 = r16
            goto L_0x0203
        L_0x01e3:
            android.graphics.drawable.Drawable r0 = r16.DxDJysLV5r()
            boolean r0 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 != 0) goto L_0x01f2
            boolean r0 = r20.cWbN6pumKk()
            if (r0 != 0) goto L_0x01f2
            goto L_0x01e0
        L_0x01f2:
            kotlinx.coroutines.eyd3OXAZgV r0 = r20.OooOooo()
            coil.intercept.EngineInterceptor$transform$3 r1 = new coil.intercept.EngineInterceptor$transform$3
            r21 = 0
            r14 = r1
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r1, r8)
            r1 = r0
        L_0x0203:
            if (r1 != r9) goto L_0x0206
            goto L_0x021f
        L_0x0206:
            r9 = r1
            oOOO0O0O.o00oOOOo.HISPj7KHQ7 r9 = (oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7) r9
            android.graphics.drawable.Drawable r0 = r9.DxDJysLV5r()
            boolean r1 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r1 == 0) goto L_0x0214
            r12 = r0
            android.graphics.drawable.BitmapDrawable r12 = (android.graphics.drawable.BitmapDrawable) r12
        L_0x0214:
            if (r12 == 0) goto L_0x021f
            android.graphics.Bitmap r0 = r12.getBitmap()
            if (r0 == 0) goto L_0x021f
            r0.prepareToDraw()
        L_0x021f:
            return r9
        L_0x0220:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch:{ all -> 0x005a }
            r0.<init>()     // Catch:{ all -> 0x005a }
            throw r0     // Catch:{ all -> 0x005a }
        L_0x0226:
            T r1 = r2.element
            boolean r2 = r1 instanceof oOOO0O0O.o00oOOOO.C3106OooO0o0
            if (r2 == 0) goto L_0x022f
            r12 = r1
            oOOO0O0O.o00oOOOO.OooO0o0 r12 = (oOOO0O0O.o00oOOOO.C3106OooO0o0) r12
        L_0x022f:
            if (r12 == 0) goto L_0x023a
            oOOO0O0O.o00oOO.OooO0o r1 = r12.Wja3o2vx62()
            if (r1 == 0) goto L_0x023a
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r1)
        L_0x023a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.HISPj7KHQ7.Wja3o2vx62(coil.intercept.HISPj7KHQ7, oOOO0O0O.o00oOo0O.OyIbF7L6XB, java.lang.Object, oOOO0O0O.o00oOo0O.OooO0OO, oOOO0O0O.o0oOOo.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(coil.intercept.Wja3o2vx62 r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof coil.intercept.EngineInterceptor$intercept$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            coil.intercept.EngineInterceptor$intercept$1 r0 = (coil.intercept.EngineInterceptor$intercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.intercept.EngineInterceptor$intercept$1 r0 = new coil.intercept.EngineInterceptor$intercept$1
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r14 = r0.L$1
            oOOO0O0O.o00oOOOo.Wja3o2vx62 r14 = (oOOO0O0O.o00oOOOo.C3114Wja3o2vx62) r14
            java.lang.Object r0 = r0.L$0
            coil.intercept.HISPj7KHQ7 r0 = (coil.intercept.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ all -> 0x0030 }
            goto L_0x00a2
        L_0x0030:
            r15 = move-exception
            goto L_0x00a3
        L_0x0033:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r6 = r14.eyd3OXAZgV()     // Catch:{ all -> 0x0078 }
            java.lang.Object r15 = r6.OooO0Oo()     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo0o.cWbN6pumKk r2 = r14.DxDJysLV5r()     // Catch:{ all -> 0x0078 }
            int r4 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o0oOOo.R7N8DF4OVS r9 = r14.Wja3o2vx62()     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo0O.OooO0o r4 = r13.requestService     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo0O.OooO0OO r8 = r4.Wja3o2vx62(r6, r2)     // Catch:{ all -> 0x0078 }
            coil.size.Scale r4 = r8.OooO0OO()     // Catch:{ all -> 0x0078 }
            r9.getClass()     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o0oOOo.cWbN6pumKk r5 = r13.imageLoader     // Catch:{ all -> 0x0078 }
            coil.Wja3o2vx62 r5 = (coil.Wja3o2vx62) r5     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o0oOOo.eyd3OXAZgV r5 = r5.DxDJysLV5r()     // Catch:{ all -> 0x0078 }
            java.lang.Object r7 = r5.cWbN6pumKk(r15, r8)     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo00.R7N8DF4OVS r15 = r13.memoryCacheService     // Catch:{ all -> 0x0078 }
            coil.memory.MemoryCache$Key r10 = r15.Wja3o2vx62(r6, r7, r8, r9)     // Catch:{ all -> 0x0078 }
            if (r10 == 0) goto L_0x007b
            oOOO0O0O.o00oOo00.R7N8DF4OVS r15 = r13.memoryCacheService     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo00.DxDJysLV5r r15 = r15.HISPj7KHQ7(r6, r10, r2, r4)     // Catch:{ all -> 0x0078 }
            goto L_0x007c
        L_0x0078:
            r15 = move-exception
            r0 = r13
            goto L_0x00a3
        L_0x007b:
            r15 = 0
        L_0x007c:
            if (r15 == 0) goto L_0x0088
            oOOO0O0O.o00oOo00.R7N8DF4OVS r0 = r13.memoryCacheService     // Catch:{ all -> 0x0078 }
            r0.getClass()     // Catch:{ all -> 0x0078 }
            oOOO0O0O.o00oOo0O.OooO0oO r14 = oOOO0O0O.o00oOo00.C3126R7N8DF4OVS.eyd3OXAZgV(r14, r6, r10, r15)     // Catch:{ all -> 0x0078 }
            return r14
        L_0x0088:
            kotlinx.coroutines.eyd3OXAZgV r15 = r6.OooOOO0()     // Catch:{ all -> 0x0078 }
            coil.intercept.EngineInterceptor$intercept$2 r2 = new coil.intercept.EngineInterceptor$intercept$2     // Catch:{ all -> 0x0078 }
            r12 = 0
            r4 = r2
            r5 = r13
            r11 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0078 }
            r0.L$0 = r13     // Catch:{ all -> 0x0078 }
            r0.L$1 = r14     // Catch:{ all -> 0x0078 }
            r0.label = r3     // Catch:{ all -> 0x0078 }
            java.lang.Object r15 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r15, r2, r0)     // Catch:{ all -> 0x0078 }
            if (r15 != r1) goto L_0x00a2
            return r1
        L_0x00a2:
            return r15
        L_0x00a3:
            boolean r1 = r15 instanceof java.util.concurrent.CancellationException
            if (r1 != 0) goto L_0x00cb
            oOOO0O0O.o00oOo0O.OooO0o r0 = r0.requestService
            coil.intercept.Wja3o2vx62 r14 = (coil.intercept.Wja3o2vx62) r14
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r14 = r14.eyd3OXAZgV()
            r0.getClass()
            oOOO0O0O.o00oOo0O.DxDJysLV5r r0 = new oOOO0O0O.o00oOo0O.DxDJysLV5r
            boolean r1 = r15 instanceof coil.request.NullRequestDataException
            if (r1 == 0) goto L_0x00c3
            android.graphics.drawable.Drawable r1 = r14.OooOO0o()
            if (r1 != 0) goto L_0x00c7
            android.graphics.drawable.Drawable r1 = r14.OooOO0O()
            goto L_0x00c7
        L_0x00c3:
            android.graphics.drawable.Drawable r1 = r14.OooOO0O()
        L_0x00c7:
            r0.<init>(r1, r14, r15)
            return r0
        L_0x00cb:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.HISPj7KHQ7.BsUTWEAMAI(coil.intercept.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r(oOOO0O0O.o0oOOo.eyd3OXAZgV r9, oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r10, java.lang.Object r11, oOOO0O0O.o00oOo0O.OooO0OO r12, oOOO0O0O.o0oOOo.R7N8DF4OVS r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof coil.intercept.EngineInterceptor$fetch$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            coil.intercept.EngineInterceptor$fetch$1 r0 = (coil.intercept.EngineInterceptor$fetch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.intercept.EngineInterceptor$fetch$1 r0 = new coil.intercept.EngineInterceptor$fetch$1
            r0.<init>(r8, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0055
            if (r2 != r3) goto L_0x004d
            int r9 = r0.I$0
            java.lang.Object r10 = r0.L$6
            oOOO0O0O.o00oOOOO.OooO00o r10 = (oOOO0O0O.o00oOOOO.C3102OooO00o) r10
            java.lang.Object r10 = r0.L$5
            oOOO0O0O.o0oOOo.R7N8DF4OVS r10 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r10
            java.lang.Object r11 = r0.L$4
            oOOO0O0O.o00oOo0O.OooO0OO r11 = (oOOO0O0O.o00oOo0O.OooO0OO) r11
            java.lang.Object r12 = r0.L$3
            java.lang.Object r13 = r0.L$2
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r13 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r13
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.o0oOOo.eyd3OXAZgV r2 = (oOOO0O0O.o0oOOo.eyd3OXAZgV) r2
            java.lang.Object r4 = r0.L$0
            coil.intercept.HISPj7KHQ7 r4 = (coil.intercept.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r5 = r0
            r0 = r9
            r9 = r2
            r2 = r5
            r6 = r13
            r13 = r10
            r10 = r6
            r7 = r12
            r12 = r11
            r11 = r7
            goto L_0x0093
        L_0x004d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0055:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r14 = 0
            r4 = r8
        L_0x005a:
            oOOO0O0O.o0oOOo.cWbN6pumKk r2 = r4.imageLoader
            kotlin.Pair r14 = r9.OyIbF7L6XB(r11, r12, r2, r14)
            if (r14 == 0) goto L_0x00b3
            java.lang.Object r2 = r14.getFirst()
            oOOO0O0O.o00oOOOO.OooO00o r2 = (oOOO0O0O.o00oOOOO.C3102OooO00o) r2
            java.lang.Object r14 = r14.getSecond()
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            int r14 = r14 + r3
            r13.getClass()
            r0.L$0 = r4
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r12
            r0.L$5 = r13
            r0.L$6 = r2
            r0.I$0 = r14
            r0.label = r3
            java.lang.Object r2 = r2.HISPj7KHQ7(r0)
            if (r2 != r1) goto L_0x008f
            return r1
        L_0x008f:
            r5 = r0
            r0 = r14
            r14 = r2
            r2 = r5
        L_0x0093:
            oOOO0O0O.o00oOOOO.SJowARcXwM r14 = (oOOO0O0O.o00oOOOO.C3109SJowARcXwM) r14
            r13.getClass()     // Catch:{ all -> 0x009e }
            if (r14 == 0) goto L_0x009b
            return r14
        L_0x009b:
            r14 = r0
            r0 = r2
            goto L_0x005a
        L_0x009e:
            r9 = move-exception
            boolean r10 = r14 instanceof oOOO0O0O.o00oOOOO.C3106OooO0o0
            if (r10 == 0) goto L_0x00a6
            oOOO0O0O.o00oOOOO.OooO0o0 r14 = (oOOO0O0O.o00oOOOO.C3106OooO0o0) r14
            goto L_0x00a7
        L_0x00a6:
            r14 = 0
        L_0x00a7:
            if (r14 == 0) goto L_0x00b2
            oOOO0O0O.o00oOO.OooO0o r10 = r14.Wja3o2vx62()
            if (r10 == 0) goto L_0x00b2
            oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7(r10)
        L_0x00b2:
            throw r9
        L_0x00b3:
            java.lang.String r9 = "Unable to create a fetcher that supports: "
            java.lang.String r9 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r11, r9)
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.HISPj7KHQ7.DxDJysLV5r(oOOO0O0O.o0oOOo.eyd3OXAZgV, oOOO0O0O.o00oOo0O.OyIbF7L6XB, java.lang.Object, oOOO0O0O.o00oOo0O.OooO0OO, oOOO0O0O.o0oOOo.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
