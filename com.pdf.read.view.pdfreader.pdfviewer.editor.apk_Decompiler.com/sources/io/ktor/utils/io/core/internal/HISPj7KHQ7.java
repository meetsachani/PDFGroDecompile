package io.ktor.utils.io.core.internal;

import oOOO0O0O.o000ooo0.OooOOO0;

public abstract class HISPj7KHQ7 {
    private static final int HighSurrogateMagic = 55232;
    private static final int MaxCodePoint = 1114111;
    private static final int MinHighSurrogate = 55296;
    private static final int MinLowSurrogate = 56320;
    private static final int MinSupplementary = 65536;

    /* JADX WARNING: type inference failed for: r14v12 */
    /* JADX WARNING: type inference failed for: r14v46 */
    /* JADX WARNING: type inference failed for: r14v57 */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0214, code lost:
        r15 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:?, code lost:
        r8.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0234, code lost:
        r3.eyd3OXAZgV(((r6 - r18) - r2.element) + r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:?, code lost:
        r8.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x02b7, code lost:
        r14 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:?, code lost:
        r8.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r8.element = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0152, code lost:
        r14 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0156, code lost:
        r14 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r14.eyd3OXAZgV(r6 - r18);
        r3 = r14;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x02c9 A[Catch:{ all -> 0x021e, all -> 0x01d3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x03e7  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x03f0  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x02b7 A[EDGE_INSN: B:252:0x02b7->B:153:0x02b7 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x02c4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(java.lang.StringBuilder r28, int r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function1 r31, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r32) {
        /*
            r0 = r32
            boolean r1 = r0 instanceof io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1 r1 = (io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1 r1 = new io.ktor.utils.io.core.internal.UTF8Kt$decodeUTF8LineLoopSuspend$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L_0x005d
            if (r3 != r4) goto L_0x0055
            int r3 = r1.I$0
            java.lang.Object r6 = r1.L$6
            kotlin.jvm.internal.Ref$BooleanRef r6 = (kotlin.jvm.internal.Ref$BooleanRef) r6
            java.lang.Object r7 = r1.L$5
            kotlin.jvm.internal.Ref$BooleanRef r7 = (kotlin.jvm.internal.Ref$BooleanRef) r7
            java.lang.Object r8 = r1.L$4
            kotlin.jvm.internal.Ref$IntRef r8 = (kotlin.jvm.internal.Ref$IntRef) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$IntRef r9 = (kotlin.jvm.internal.Ref$IntRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r12 = r1.L$0
            java.lang.Appendable r12 = (java.lang.Appendable) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r26 = r7
            r7 = r1
            r1 = r3
            r3 = r11
            r11 = r9
            r9 = r26
            r27 = r8
            r8 = r6
            r6 = r10
            r10 = r27
            goto L_0x00ae
        L_0x0055:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x005d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
            r0.<init>()
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            r3.element = r4
            kotlin.jvm.internal.Ref$BooleanRef r6 = new kotlin.jvm.internal.Ref$BooleanRef
            r6.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            r11 = r0
            r10 = r3
            r9 = r6
            r8 = r7
            r0 = r28
            r3 = r30
            r6 = r31
            r7 = r1
            r1 = r29
        L_0x0083:
            boolean r12 = r8.element
            if (r12 != 0) goto L_0x00b3
            int r12 = r10.element
            if (r12 == 0) goto L_0x00b3
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
            r7.L$0 = r0
            r7.L$1 = r3
            r7.L$2 = r6
            r7.L$3 = r11
            r7.L$4 = r10
            r7.L$5 = r9
            r7.L$6 = r8
            r7.I$0 = r1
            r7.label = r4
            java.lang.Object r12 = r3.invoke(r13, r7)
            if (r12 != r2) goto L_0x00a9
            return r2
        L_0x00a9:
            r26 = r12
            r12 = r0
            r0 = r26
        L_0x00ae:
            r13 = r0
            oOOO0O0O.oO0O0ooO.cWbN6pumKk r13 = (oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk) r13
            if (r13 != 0) goto L_0x00b6
        L_0x00b3:
            r13 = 0
            goto L_0x03eb
        L_0x00b6:
            long r14 = r13.Oooo0o()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = r13.o00ooo(r4)
            if (r0 != 0) goto L_0x00ce
            r17 = r2
            r29 = r3
            r31 = r6
            r30 = r7
            r2 = r13
            r19 = r14
            r13 = 0
            goto L_0x03b5
        L_0x00ce:
            r28 = r0
            r0 = r4
        L_0x00d1:
            int r16 = r28.OooO0O0()     // Catch:{ all -> 0x03e0 }
            int r17 = r28.OyIbF7L6XB()     // Catch:{ all -> 0x03e0 }
            int r5 = r16 - r17
            if (r5 < r0) goto L_0x0371
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0330 }
            r0.<init>()     // Catch:{ all -> 0x0330 }
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0330 }
            r5.<init>()     // Catch:{ all -> 0x0330 }
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0330 }
            r4.<init>()     // Catch:{ all -> 0x0330 }
            r17 = r2
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0330 }
            r2.<init>()     // Catch:{ all -> 0x0330 }
            r29 = r3
            java.nio.ByteBuffer r3 = r28.SJowARcXwM()     // Catch:{ all -> 0x0330 }
            int r18 = r28.OyIbF7L6XB()     // Catch:{ all -> 0x0330 }
            r30 = r7
            int r7 = r28.OooO0O0()     // Catch:{ all -> 0x0330 }
            r31 = r6
            r6 = r18
        L_0x0107:
            if (r6 >= r7) goto L_0x0336
            r19 = r14
            byte r14 = r3.get(r6)     // Catch:{ all -> 0x0330 }
            r15 = r14 & 255(0xff, float:3.57E-43)
            r21 = r3
            r3 = r14 & 128(0x80, float:1.794E-43)
            r22 = r13
            java.lang.String r13 = " exceeded"
            r23 = r10
            java.lang.String r10 = "Too many characters in line: limit "
            r24 = r14
            r14 = 13
            r25 = -1
            if (r3 != 0) goto L_0x01b0
            int r3 = r5.element     // Catch:{ all -> 0x0165 }
            if (r3 != 0) goto L_0x0195
            char r3 = (char) r15
            if (r3 != r14) goto L_0x0142
            boolean r3 = r9.element     // Catch:{ all -> 0x013f }
            if (r3 == 0) goto L_0x0139
            r14 = 1
            r8.element = r14     // Catch:{ all -> 0x0134 }
            goto L_0x0152
        L_0x0134:
            r0 = move-exception
        L_0x0135:
            r3 = r28
            goto L_0x0370
        L_0x0139:
            r14 = 1
            r9.element = r14     // Catch:{ all -> 0x0134 }
            r14 = r28
            goto L_0x0177
        L_0x013f:
            r0 = move-exception
            r14 = 1
            goto L_0x0135
        L_0x0142:
            r14 = 1
            r15 = 10
            if (r3 != r15) goto L_0x014c
            r8.element = r14     // Catch:{ all -> 0x0134 }
            r0.element = r14     // Catch:{ all -> 0x0134 }
            goto L_0x0152
        L_0x014c:
            boolean r15 = r9.element     // Catch:{ all -> 0x0165 }
            if (r15 == 0) goto L_0x0169
            r8.element = r14     // Catch:{ all -> 0x0165 }
        L_0x0152:
            int r6 = r6 - r18
            r14 = r28
            r14.eyd3OXAZgV(r6)     // Catch:{ all -> 0x0161 }
            r3 = r14
        L_0x015a:
            r10 = r23
            r2 = r25
        L_0x015e:
            r13 = 0
            goto L_0x0347
        L_0x0161:
            r0 = move-exception
        L_0x0162:
            r3 = r14
            goto L_0x0370
        L_0x0165:
            r0 = move-exception
            r14 = r28
            goto L_0x0162
        L_0x0169:
            r14 = r28
            int r15 = r11.element     // Catch:{ all -> 0x0161 }
            if (r15 == r1) goto L_0x017d
            int r15 = r15 + 1
            r11.element = r15     // Catch:{ all -> 0x0161 }
            char r3 = (char) r3     // Catch:{ all -> 0x0161 }
            r12.append(r3)     // Catch:{ all -> 0x0161 }
        L_0x0177:
            r24 = r5
            r3 = r14
        L_0x017a:
            r13 = 0
            goto L_0x0320
        L_0x017d:
            io.ktor.utils.io.charsets.TooLongLineException r0 = new io.ktor.utils.io.charsets.TooLongLineException     // Catch:{ all -> 0x0161 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0161 }
            r2.<init>()     // Catch:{ all -> 0x0161 }
            r2.append(r10)     // Catch:{ all -> 0x0161 }
            r2.append(r1)     // Catch:{ all -> 0x0161 }
            r2.append(r13)     // Catch:{ all -> 0x0161 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0161 }
            r0.<init>(r1)     // Catch:{ all -> 0x0161 }
            throw r0     // Catch:{ all -> 0x0161 }
        L_0x0195:
            r14 = r28
            io.ktor.utils.io.core.internal.MalformedUTF8InputException r0 = new io.ktor.utils.io.core.internal.MalformedUTF8InputException     // Catch:{ all -> 0x0161 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0161 }
            java.lang.String r2 = "Expected "
            r1.<init>(r2)     // Catch:{ all -> 0x0161 }
            r1.append(r3)     // Catch:{ all -> 0x0161 }
            java.lang.String r2 = " more character bytes"
            r1.append(r2)     // Catch:{ all -> 0x0161 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0161 }
            r0.<init>(r1)     // Catch:{ all -> 0x0161 }
            throw r0     // Catch:{ all -> 0x0161 }
        L_0x01b0:
            r3 = r28
            int r14 = r5.element     // Catch:{ all -> 0x01d3 }
            if (r14 != 0) goto L_0x01f4
            r4.element = r15     // Catch:{ all -> 0x01d3 }
            r10 = 128(0x80, float:1.794E-43)
            r13 = 1
        L_0x01bb:
            r14 = 7
            if (r13 >= r14) goto L_0x01d6
            int r14 = r4.element     // Catch:{ all -> 0x01d3 }
            r15 = r14 & r10
            if (r15 == 0) goto L_0x01d6
            int r15 = ~r10     // Catch:{ all -> 0x01d3 }
            r14 = r14 & r15
            r4.element = r14     // Catch:{ all -> 0x01d3 }
            int r10 = r10 >> 1
            int r14 = r5.element     // Catch:{ all -> 0x01d3 }
            r15 = 1
            int r14 = r14 + r15
            r5.element = r14     // Catch:{ all -> 0x01d3 }
            int r13 = r13 + 1
            goto L_0x01bb
        L_0x01d3:
            r0 = move-exception
            goto L_0x0370
        L_0x01d6:
            int r10 = r5.element     // Catch:{ all -> 0x01d3 }
            r2.element = r10     // Catch:{ all -> 0x01d3 }
            int r10 = r5.element     // Catch:{ all -> 0x01d3 }
            int r10 = r10 + -1
            r5.element = r10     // Catch:{ all -> 0x01d3 }
            int r10 = r2.element     // Catch:{ all -> 0x01d3 }
            int r13 = r7 - r6
            if (r10 <= r13) goto L_0x01f1
            int r6 = r6 - r18
            r3.eyd3OXAZgV(r6)     // Catch:{ all -> 0x01d3 }
            int r2 = r2.element     // Catch:{ all -> 0x01d3 }
            r10 = r23
            goto L_0x015e
        L_0x01f1:
            r24 = r5
            goto L_0x017a
        L_0x01f4:
            int r14 = r4.element     // Catch:{ all -> 0x01d3 }
            int r14 = r14 << 6
            r15 = r24 & 127(0x7f, float:1.78E-43)
            r14 = r14 | r15
            r4.element = r14     // Catch:{ all -> 0x01d3 }
            int r14 = r5.element     // Catch:{ all -> 0x01d3 }
            int r14 = r14 + -1
            r5.element = r14     // Catch:{ all -> 0x01d3 }
            if (r14 != 0) goto L_0x01f1
            int r14 = r4.element     // Catch:{ all -> 0x01d3 }
            int r15 = r14 >>> 16
            if (r15 != 0) goto L_0x0266
            char r14 = (char) r14
            r15 = 13
            if (r14 != r15) goto L_0x0222
            boolean r10 = r9.element     // Catch:{ all -> 0x021e }
            if (r10 == 0) goto L_0x0218
            r15 = 1
            r8.element = r15     // Catch:{ all -> 0x01d3 }
            goto L_0x0234
        L_0x0218:
            r15 = 1
            r9.element = r15     // Catch:{ all -> 0x01d3 }
            r24 = r5
            goto L_0x024b
        L_0x021e:
            r0 = move-exception
            r15 = 1
            goto L_0x0370
        L_0x0222:
            r24 = r5
            r5 = 10
            r15 = 1
            if (r14 != r5) goto L_0x022e
            r8.element = r15     // Catch:{ all -> 0x01d3 }
            r0.element = r15     // Catch:{ all -> 0x01d3 }
            goto L_0x0234
        L_0x022e:
            boolean r5 = r9.element     // Catch:{ all -> 0x01d3 }
            if (r5 == 0) goto L_0x023f
            r8.element = r15     // Catch:{ all -> 0x01d3 }
        L_0x0234:
            int r6 = r6 - r18
            int r2 = r2.element     // Catch:{ all -> 0x01d3 }
            int r6 = r6 - r2
            int r6 = r6 + r15
            r3.eyd3OXAZgV(r6)     // Catch:{ all -> 0x01d3 }
            goto L_0x015a
        L_0x023f:
            int r5 = r11.element     // Catch:{ all -> 0x01d3 }
            if (r5 == r1) goto L_0x024e
            int r5 = r5 + 1
            r11.element = r5     // Catch:{ all -> 0x01d3 }
            char r5 = (char) r14     // Catch:{ all -> 0x01d3 }
            r12.append(r5)     // Catch:{ all -> 0x01d3 }
        L_0x024b:
            r13 = 0
            goto L_0x02e8
        L_0x024e:
            io.ktor.utils.io.charsets.TooLongLineException r0 = new io.ktor.utils.io.charsets.TooLongLineException     // Catch:{ all -> 0x01d3 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d3 }
            r2.<init>()     // Catch:{ all -> 0x01d3 }
            r2.append(r10)     // Catch:{ all -> 0x01d3 }
            r2.append(r1)     // Catch:{ all -> 0x01d3 }
            r2.append(r13)     // Catch:{ all -> 0x01d3 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x01d3 }
            r0.<init>(r1)     // Catch:{ all -> 0x01d3 }
            throw r0     // Catch:{ all -> 0x01d3 }
        L_0x0266:
            r24 = r5
            r5 = 1114111(0x10ffff, float:1.561202E-39)
            if (r14 > r5) goto L_0x031b
            int r5 = r14 >>> 10
            r14 = 55232(0xd7c0, float:7.7397E-41)
            int r5 = r5 + r14
            char r5 = (char) r5
            r14 = 13
            if (r5 != r14) goto L_0x0288
            boolean r5 = r9.element     // Catch:{ all -> 0x0284 }
            if (r5 == 0) goto L_0x0280
            r14 = 1
            r8.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x0298
        L_0x0280:
            r14 = 1
            r9.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x02a6
        L_0x0284:
            r0 = move-exception
            r14 = 1
            goto L_0x0370
        L_0x0288:
            r14 = 1
            r15 = 10
            if (r5 != r15) goto L_0x0292
            r8.element = r14     // Catch:{ all -> 0x01d3 }
            r0.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x0298
        L_0x0292:
            boolean r15 = r9.element     // Catch:{ all -> 0x01d3 }
            if (r15 == 0) goto L_0x029a
            r8.element = r14     // Catch:{ all -> 0x01d3 }
        L_0x0298:
            r14 = 1
            goto L_0x02cf
        L_0x029a:
            int r14 = r11.element     // Catch:{ all -> 0x01d3 }
            if (r14 == r1) goto L_0x0303
            int r14 = r14 + 1
            r11.element = r14     // Catch:{ all -> 0x01d3 }
            char r5 = (char) r5     // Catch:{ all -> 0x01d3 }
            r12.append(r5)     // Catch:{ all -> 0x01d3 }
        L_0x02a6:
            int r5 = r4.element     // Catch:{ all -> 0x01d3 }
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            r14 = 56320(0xdc00, float:7.8921E-41)
            int r5 = r5 + r14
            char r5 = (char) r5
            r14 = 13
            if (r5 != r14) goto L_0x02bf
            boolean r5 = r9.element     // Catch:{ all -> 0x0284 }
            if (r5 == 0) goto L_0x02bb
            r14 = 1
            r8.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x02cf
        L_0x02bb:
            r14 = 1
            r9.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x024b
        L_0x02bf:
            r14 = 1
            r15 = 10
            if (r5 != r15) goto L_0x02c9
            r8.element = r14     // Catch:{ all -> 0x01d3 }
            r0.element = r14     // Catch:{ all -> 0x01d3 }
            goto L_0x02cf
        L_0x02c9:
            boolean r15 = r9.element     // Catch:{ all -> 0x01d3 }
            if (r15 == 0) goto L_0x02da
            r8.element = r14     // Catch:{ all -> 0x01d3 }
        L_0x02cf:
            int r6 = r6 - r18
            int r2 = r2.element     // Catch:{ all -> 0x01d3 }
            int r6 = r6 - r2
            int r6 = r6 + r14
            r3.eyd3OXAZgV(r6)     // Catch:{ all -> 0x01d3 }
            goto L_0x015a
        L_0x02da:
            int r14 = r11.element     // Catch:{ all -> 0x01d3 }
            if (r14 == r1) goto L_0x02eb
            int r14 = r14 + 1
            r11.element = r14     // Catch:{ all -> 0x01d3 }
            char r5 = (char) r5     // Catch:{ all -> 0x01d3 }
            r12.append(r5)     // Catch:{ all -> 0x01d3 }
            goto L_0x024b
        L_0x02e8:
            r4.element = r13     // Catch:{ all -> 0x01d3 }
            goto L_0x0320
        L_0x02eb:
            io.ktor.utils.io.charsets.TooLongLineException r0 = new io.ktor.utils.io.charsets.TooLongLineException     // Catch:{ all -> 0x01d3 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d3 }
            r2.<init>()     // Catch:{ all -> 0x01d3 }
            r2.append(r10)     // Catch:{ all -> 0x01d3 }
            r2.append(r1)     // Catch:{ all -> 0x01d3 }
            r2.append(r13)     // Catch:{ all -> 0x01d3 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x01d3 }
            r0.<init>(r1)     // Catch:{ all -> 0x01d3 }
            throw r0     // Catch:{ all -> 0x01d3 }
        L_0x0303:
            io.ktor.utils.io.charsets.TooLongLineException r0 = new io.ktor.utils.io.charsets.TooLongLineException     // Catch:{ all -> 0x01d3 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d3 }
            r2.<init>()     // Catch:{ all -> 0x01d3 }
            r2.append(r10)     // Catch:{ all -> 0x01d3 }
            r2.append(r1)     // Catch:{ all -> 0x01d3 }
            r2.append(r13)     // Catch:{ all -> 0x01d3 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x01d3 }
            r0.<init>(r1)     // Catch:{ all -> 0x01d3 }
            throw r0     // Catch:{ all -> 0x01d3 }
        L_0x031b:
            eyd3OXAZgV(r14)     // Catch:{ all -> 0x01d3 }
            r0 = 0
            throw r0     // Catch:{ all -> 0x01d3 }
        L_0x0320:
            int r6 = r6 + 1
            r28 = r3
            r14 = r19
            r3 = r21
            r13 = r22
            r10 = r23
            r5 = r24
            goto L_0x0107
        L_0x0330:
            r0 = move-exception
            r3 = r28
            r22 = r13
            goto L_0x0370
        L_0x0336:
            r3 = r28
            r23 = r10
            r22 = r13
            r19 = r14
            r13 = 0
            int r7 = r7 - r18
            r3.eyd3OXAZgV(r7)     // Catch:{ all -> 0x01d3 }
            r2 = r13
            r10 = r23
        L_0x0347:
            r10.element = r2     // Catch:{ all -> 0x01d3 }
            int r0 = r0.element     // Catch:{ all -> 0x01d3 }
            if (r0 <= 0) goto L_0x0350
            r3.eyd3OXAZgV(r0)     // Catch:{ all -> 0x01d3 }
        L_0x0350:
            boolean r0 = r8.element     // Catch:{ all -> 0x01d3 }
            if (r0 == 0) goto L_0x0356
            r0 = r13
            goto L_0x035d
        L_0x0356:
            int r14 = r10.element     // Catch:{ all -> 0x01d3 }
            r2 = 1
            if (r14 >= r2) goto L_0x035c
            r14 = 1
        L_0x035c:
            r0 = r14
        L_0x035d:
            r10.element = r0     // Catch:{ all -> 0x01d3 }
            int r2 = r3.OooO0O0()     // Catch:{ all -> 0x036a }
            int r4 = r3.OyIbF7L6XB()     // Catch:{ all -> 0x036a }
            int r5 = r2 - r4
            goto L_0x0380
        L_0x036a:
            r0 = move-exception
            r2 = r22
        L_0x036d:
            r4 = 1
            goto L_0x03e5
        L_0x0370:
            throw r0     // Catch:{ all -> 0x036a }
        L_0x0371:
            r17 = r2
            r29 = r3
            r31 = r6
            r30 = r7
            r22 = r13
            r19 = r14
            r13 = 0
            r3 = r28
        L_0x0380:
            if (r5 != 0) goto L_0x038d
            r2 = r22
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r4 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.eyd3OXAZgV(r2, r3)     // Catch:{ all -> 0x0389 }
            goto L_0x03a8
        L_0x0389:
            r0 = move-exception
            r4 = r13
            goto L_0x03e5
        L_0x038d:
            r2 = r22
            if (r5 < r0) goto L_0x03a1
            int r4 = r3.R7N8DF4OVS()     // Catch:{ all -> 0x0389 }
            int r5 = r3.cWbN6pumKk()     // Catch:{ all -> 0x0389 }
            int r4 = r4 - r5
            r5 = 8
            if (r4 >= r5) goto L_0x039f
            goto L_0x03a1
        L_0x039f:
            r4 = r3
            goto L_0x03a8
        L_0x03a1:
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r2, r3)     // Catch:{ all -> 0x0389 }
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r4 = r2.o00ooo(r0)     // Catch:{ all -> 0x0389 }
        L_0x03a8:
            if (r4 != 0) goto L_0x03ac
            r14 = r13
            goto L_0x03b0
        L_0x03ac:
            if (r0 > 0) goto L_0x03d0
            r3 = r4
            r14 = 1
        L_0x03b0:
            if (r14 == 0) goto L_0x03b5
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r2, r3)
        L_0x03b5:
            long r2 = r2.Oooo0o()
            long r14 = r19 - r2
            int r0 = (int) r14
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            r6 = r31
            r6.invoke(r2)
            r3 = r29
            r7 = r30
            r0 = r12
            r2 = r17
            r4 = 1
            goto L_0x0083
        L_0x03d0:
            r3 = r29
            r7 = r30
            r6 = r31
            r13 = r2
            r28 = r4
            r2 = r17
            r14 = r19
            r4 = 1
            goto L_0x00d1
        L_0x03e0:
            r0 = move-exception
            r3 = r28
            r2 = r13
            goto L_0x036d
        L_0x03e5:
            if (r4 == 0) goto L_0x03ea
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r2, r3)
        L_0x03ea:
            throw r0
        L_0x03eb:
            int r0 = r10.element
            r1 = 1
            if (r0 > r1) goto L_0x0407
            boolean r0 = r9.element
            if (r0 == 0) goto L_0x03f6
            r8.element = r1
        L_0x03f6:
            int r0 = r11.element
            if (r0 > 0) goto L_0x0401
            boolean r0 = r8.element
            if (r0 == 0) goto L_0x03ff
            goto L_0x0401
        L_0x03ff:
            r4 = r13
            goto L_0x0402
        L_0x0401:
            r4 = r1
        L_0x0402:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L_0x0407:
            java.io.EOFException r1 = new java.io.EOFException
            java.lang.String r2 = "Premature end of stream: expected "
            java.lang.String r3 = " bytes to decode UTF-8 char"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r2, r0, r3)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.internal.HISPj7KHQ7.HISPj7KHQ7(java.lang.StringBuilder, int, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0106, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01dd, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01de, code lost:
        r0 = (short) (r6 - r21);
        r1 = (short) (r5 - r23);
        r2 = 65535;
     */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0109 A[LOOP:2: B:38:0x0109->B:76:0x01d0, LOOP_START, PHI: r5 r6 r9 
      PHI: (r5v5 int) = (r5v3 int), (r5v7 int) binds: [B:37:0x0107, B:76:0x01d0] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v5 int) = (r6v3 int), (r6v10 int) binds: [B:37:0x0107, B:76:0x01d0] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v2 char) = (r9v1 char), (r9v5 char) binds: [B:37:0x0107, B:76:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int Wja3o2vx62(java.nio.ByteBuffer r19, java.lang.CharSequence r20, int r21, int r22, int r23, int r24) {
        /*
            r0 = r19
            r1 = r20
            java.lang.String r2 = "$this$encodeUTF8"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.lang.String r2 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            r2 = 65535(0xffff, float:9.1834E-41)
            int r3 = r21 + r2
            r4 = r22
            int r3 = java.lang.Math.min(r4, r3)
            r4 = r24
            if (r4 <= r2) goto L_0x001e
            r4 = r2
        L_0x001e:
            r6 = r21
            r5 = r23
        L_0x0022:
            if (r5 >= r4) goto L_0x01f8
            if (r6 < r3) goto L_0x0028
            goto L_0x01f8
        L_0x0028:
            int r7 = r6 + 1
            char r8 = r1.charAt(r6)
            r9 = r8 & r2
            r10 = 65408(0xff80, float:9.1656E-41)
            r8 = r8 & r10
            if (r8 != 0) goto L_0x003f
            int r6 = r5 + 1
            byte r8 = (byte) r9
            r0.put(r5, r8)
            r5 = r6
            r6 = r7
            goto L_0x0022
        L_0x003f:
            int r7 = r4 + -3
        L_0x0041:
            int r8 = r7 - r5
            r9 = 56320(0xdc00, float:7.8921E-41)
            r10 = 55232(0xd7c0, float:7.7397E-41)
            r11 = 0
            r14 = 63
            r16 = 4
            r12 = 1114112(0x110000, float:1.561203E-39)
            r13 = 65536(0x10000, float:9.18355E-41)
            r2 = 2048(0x800, float:2.87E-42)
            r15 = 128(0x80, float:1.794E-43)
            if (r8 <= 0) goto L_0x0107
            if (r6 < r3) goto L_0x005c
            goto L_0x0107
        L_0x005c:
            int r8 = r6 + 1
            char r17 = r1.charAt(r6)
            boolean r18 = java.lang.Character.isHighSurrogate(r17)
            if (r18 == 0) goto L_0x0088
            if (r8 == r3) goto L_0x0085
            char r18 = r1.charAt(r8)
            boolean r18 = java.lang.Character.isLowSurrogate(r18)
            if (r18 != 0) goto L_0x0075
            goto L_0x0085
        L_0x0075:
            int r6 = r6 + 2
            char r8 = r1.charAt(r8)
            int r17 = r17 - r10
            int r8 = r8 - r9
            int r9 = r17 << 10
            r17 = r9 | r8
        L_0x0082:
            r8 = r17
            goto L_0x008a
        L_0x0085:
            r6 = r8
            r8 = r14
            goto L_0x008a
        L_0x0088:
            r6 = r8
            goto L_0x0082
        L_0x008a:
            if (r8 < 0) goto L_0x0094
            if (r8 >= r15) goto L_0x0094
            byte r2 = (byte) r8
            r0.put(r5, r2)
            r12 = 1
            goto L_0x00fd
        L_0x0094:
            if (r15 > r8) goto L_0x00ad
            if (r8 >= r2) goto L_0x00ad
            int r2 = r8 >> 6
            r2 = r2 & 31
            r2 = r2 | 192(0xc0, float:2.69E-43)
            byte r2 = (byte) r2
            r0.put(r5, r2)
            int r2 = r5 + 1
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r2, r8)
            r12 = 2
            goto L_0x00fd
        L_0x00ad:
            if (r2 > r8) goto L_0x00d0
            if (r8 >= r13) goto L_0x00d0
            int r2 = r8 >> 12
            r2 = r2 & 15
            r2 = r2 | 224(0xe0, float:3.14E-43)
            byte r2 = (byte) r2
            r0.put(r5, r2)
            int r2 = r5 + 1
            int r9 = r8 >> 6
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r2, r9)
            int r2 = r5 + 2
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r2, r8)
            r12 = 3
            goto L_0x00fd
        L_0x00d0:
            if (r13 > r8) goto L_0x0103
            if (r8 >= r12) goto L_0x0103
            int r2 = r8 >> 18
            r2 = r2 & 7
            r2 = r2 | 240(0xf0, float:3.36E-43)
            byte r2 = (byte) r2
            r0.put(r5, r2)
            int r2 = r5 + 1
            int r9 = r8 >> 12
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r2, r9)
            int r2 = r5 + 2
            int r9 = r8 >> 6
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r2, r9)
            int r2 = r5 + 3
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r2, r8)
            r12 = r16
        L_0x00fd:
            int r5 = r5 + r12
            r2 = 65535(0xffff, float:9.1834E-41)
            goto L_0x0041
        L_0x0103:
            eyd3OXAZgV(r8)
            throw r11
        L_0x0107:
            if (r5 != r7) goto L_0x01ed
        L_0x0109:
            int r7 = r4 - r5
            if (r7 <= 0) goto L_0x01de
            if (r6 < r3) goto L_0x0111
            goto L_0x01de
        L_0x0111:
            int r8 = r6 + 1
            char r17 = r1.charAt(r6)
            boolean r18 = java.lang.Character.isHighSurrogate(r17)
            if (r18 != 0) goto L_0x0122
            r6 = r8
        L_0x011e:
            r8 = r17
        L_0x0120:
            r9 = 1
            goto L_0x0140
        L_0x0122:
            if (r8 == r3) goto L_0x013d
            char r18 = r1.charAt(r8)
            boolean r18 = java.lang.Character.isLowSurrogate(r18)
            if (r18 != 0) goto L_0x012f
            goto L_0x013d
        L_0x012f:
            int r6 = r6 + 2
            char r8 = r1.charAt(r8)
            int r17 = r17 - r10
            int r8 = r8 - r9
            int r17 = r17 << 10
            r17 = r17 | r8
            goto L_0x011e
        L_0x013d:
            r6 = r8
            r8 = r14
            goto L_0x0120
        L_0x0140:
            if (r9 > r8) goto L_0x0145
            if (r8 >= r15) goto L_0x0145
            goto L_0x0157
        L_0x0145:
            if (r15 > r8) goto L_0x014b
            if (r8 >= r2) goto L_0x014b
            r9 = 2
            goto L_0x0157
        L_0x014b:
            if (r2 > r8) goto L_0x0151
            if (r8 >= r13) goto L_0x0151
            r9 = 3
            goto L_0x0157
        L_0x0151:
            if (r13 > r8) goto L_0x01da
            if (r8 >= r12) goto L_0x01da
            r9 = r16
        L_0x0157:
            if (r9 <= r7) goto L_0x015d
            int r6 = r6 + -1
            goto L_0x01de
        L_0x015d:
            if (r8 < 0) goto L_0x0167
            if (r8 >= r15) goto L_0x0167
            byte r7 = (byte) r8
            r0.put(r5, r7)
            r7 = 1
            goto L_0x01d0
        L_0x0167:
            if (r15 > r8) goto L_0x0180
            if (r8 >= r2) goto L_0x0180
            int r7 = r8 >> 6
            r7 = r7 & 31
            r7 = r7 | 192(0xc0, float:2.69E-43)
            byte r7 = (byte) r7
            r0.put(r5, r7)
            int r7 = r5 + 1
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r7, r8)
            r7 = 2
            goto L_0x01d0
        L_0x0180:
            if (r2 > r8) goto L_0x01a3
            if (r8 >= r13) goto L_0x01a3
            int r7 = r8 >> 12
            r7 = r7 & 15
            r7 = r7 | 224(0xe0, float:3.14E-43)
            byte r7 = (byte) r7
            r0.put(r5, r7)
            int r7 = r5 + 1
            int r9 = r8 >> 6
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r7, r9)
            int r7 = r5 + 2
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r7, r8)
            r7 = 3
            goto L_0x01d0
        L_0x01a3:
            if (r13 > r8) goto L_0x01d6
            if (r8 >= r12) goto L_0x01d6
            int r7 = r8 >> 18
            r7 = r7 & 7
            r7 = r7 | 240(0xf0, float:3.36E-43)
            byte r7 = (byte) r7
            r0.put(r5, r7)
            int r7 = r5 + 1
            int r9 = r8 >> 12
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r7, r9)
            int r7 = r5 + 2
            int r9 = r8 >> 6
            r9 = r9 & r14
            r9 = r9 | r15
            byte r9 = (byte) r9
            r0.put(r7, r9)
            int r7 = r5 + 3
            r8 = r8 & 63
            r8 = r8 | r15
            byte r8 = (byte) r8
            r0.put(r7, r8)
            r7 = r16
        L_0x01d0:
            int r5 = r5 + r7
            r9 = 56320(0xdc00, float:7.8921E-41)
            goto L_0x0109
        L_0x01d6:
            eyd3OXAZgV(r8)
            throw r11
        L_0x01da:
            eyd3OXAZgV(r8)
            throw r11
        L_0x01de:
            int r6 = r6 - r21
            short r0 = (short) r6
            int r5 = r5 - r23
            short r1 = (short) r5
            r2 = 65535(0xffff, float:9.1834E-41)
        L_0x01e7:
            r0 = r0 & r2
            int r0 = r0 << 16
            r1 = r1 & r2
            r0 = r0 | r1
            goto L_0x01f7
        L_0x01ed:
            r2 = 65535(0xffff, float:9.1834E-41)
            int r6 = r6 - r21
            short r0 = (short) r6
            int r5 = r5 - r23
            short r1 = (short) r5
            goto L_0x01e7
        L_0x01f7:
            return r0
        L_0x01f8:
            int r6 = r6 - r21
            short r0 = (short) r6
            int r5 = r5 - r23
            short r1 = (short) r5
            r2 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r2
            int r0 = r0 << 16
            r1 = r1 & r2
            r0 = r0 | r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.core.internal.HISPj7KHQ7.Wja3o2vx62(java.nio.ByteBuffer, java.lang.CharSequence, int, int, int, int):int");
    }

    public static final void eyd3OXAZgV(int i) {
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Malformed code-point ", i, " found"));
    }
}
