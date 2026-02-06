package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

final class ByteBufferChannel$readUTF8LineToUtf8Suspend$2 extends Lambda implements Function1<ByteBuffer, Unit> {
    final /* synthetic */ Ref$BooleanRef $caret;
    final /* synthetic */ Ref$IntRef $consumed;
    final /* synthetic */ int $limit;
    final /* synthetic */ Ref$BooleanRef $newLine;
    final /* synthetic */ Appendable $out;
    final /* synthetic */ char[] $output;
    final /* synthetic */ Ref$IntRef $required;
    final /* synthetic */ Ref$ObjectRef<ByteBuffer> $transferBuffer;
    final /* synthetic */ Ref$IntRef $transferredRemaining;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readUTF8LineToUtf8Suspend$2(Ref$ObjectRef<ByteBuffer> ref$ObjectRef, int i, char[] cArr, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Appendable appendable, Ref$IntRef ref$IntRef3) {
        super(1);
        this.$transferBuffer = ref$ObjectRef;
        this.$limit = i;
        this.$output = cArr;
        this.$consumed = ref$IntRef;
        this.$required = ref$IntRef2;
        this.$newLine = ref$BooleanRef;
        this.$caret = ref$BooleanRef2;
        this.$out = appendable;
        this.$transferredRemaining = ref$IntRef3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ByteBuffer) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:138:0x029a, code lost:
        if (r5 != false) goto L_0x0298;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x02e9, code lost:
        if (r5 != false) goto L_0x02e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x0341, code lost:
        if (r5 != false) goto L_0x033f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:208:0x03eb, code lost:
        r3.position(r3.position() - 4);
        r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, -1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        if (r12 != false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01e8, code lost:
        r3.position(r11 - r3.arrayOffset());
        r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, -1);
     */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x02af  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x02fe  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03df  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x00a4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x029f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:292:0x0346 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x03eb A[EDGE_INSN: B:294:0x03eb->B:208:0x03eb ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x02ee A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(@org.jetbrains.annotations.NotNull java.nio.ByteBuffer r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            java.lang.String r2 = "buffer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            int r2 = r24.position()
            kotlin.jvm.internal.Ref$ObjectRef<java.nio.ByteBuffer> r3 = r0.$transferBuffer
            T r3 = r3.element
            java.nio.ByteBuffer r3 = (java.nio.ByteBuffer) r3
            if (r3 == 0) goto L_0x0037
            int r4 = r24.limit()
            int r5 = r24.limit()
            int r6 = r24.position()
            int r7 = r3.remaining()
            int r7 = r7 + r6
            int r5 = java.lang.Math.min(r5, r7)
            r1.limit(r5)
            r3.put(r1)
            r3.flip()
            r1.limit(r4)
            goto L_0x0038
        L_0x0037:
            r3 = r1
        L_0x0038:
            int r4 = r0.$limit
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L_0x0043
            char[] r4 = r0.$output
            int r4 = r4.length
            goto L_0x004f
        L_0x0043:
            char[] r6 = r0.$output
            int r6 = r6.length
            kotlin.jvm.internal.Ref$IntRef r7 = r0.$consumed
            int r7 = r7.element
            int r4 = r4 - r7
            int r4 = java.lang.Math.min(r6, r4)
        L_0x004f:
            char[] r6 = r0.$output
            java.lang.String r7 = "out"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r7)
            boolean r7 = r3.hasArray()
            r15 = 10
            r8 = 13
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r19 = 32
            r9 = -1
            if (r7 == 0) goto L_0x027a
            byte[] r7 = r3.array()
            int r21 = r3.arrayOffset()
            int r22 = r3.position()
            int r11 = r22 + r21
            int r21 = r3.remaining()
            int r13 = r21 + r11
            java.lang.String r21 = "Failed requirement."
            if (r11 > r13) goto L_0x0270
            int r12 = r7.length
            if (r13 > r12) goto L_0x0266
            int r12 = r6.length
            if (r4 > r12) goto L_0x0260
            r12 = 0
            r14 = 0
        L_0x0088:
            if (r11 >= r13) goto L_0x0210
            if (r14 >= r4) goto L_0x0210
            int r5 = r11 + 1
            byte r10 = r7[r11]
            if (r10 < 0) goto L_0x00b9
            char r10 = (char) r10
            if (r10 != r8) goto L_0x0099
            r12 = 1
        L_0x0096:
            r21 = 1
            goto L_0x00a2
        L_0x0099:
            if (r10 != r15) goto L_0x009f
            r12 = 0
        L_0x009c:
            r21 = 0
            goto L_0x00a2
        L_0x009f:
            if (r12 == 0) goto L_0x0096
            goto L_0x009c
        L_0x00a2:
            if (r21 != 0) goto L_0x00b2
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r9)
            goto L_0x021f
        L_0x00b2:
            int r11 = r14 + 1
            r6[r14] = r10
            r14 = r11
            r11 = r5
            goto L_0x0088
        L_0x00b9:
            r9 = r10 & 224(0xe0, float:3.14E-43)
            r15 = 192(0xc0, float:2.69E-43)
            if (r9 != r15) goto L_0x0108
            if (r5 < r13) goto L_0x00d1
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = 2
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
        L_0x00ce:
            r4 = r9
            goto L_0x021f
        L_0x00d1:
            int r9 = r11 + 2
            byte r5 = r7[r5]
            r10 = r10 & 31
            int r10 = r10 << 6
            r5 = r5 & 63
            r5 = r5 | r10
            char r5 = (char) r5
            if (r5 != r8) goto L_0x00e2
            r10 = 1
            r12 = 1
            goto L_0x00ee
        L_0x00e2:
            r10 = 10
            if (r5 != r10) goto L_0x00e9
            r10 = 0
            r12 = 0
            goto L_0x00ee
        L_0x00e9:
            if (r12 == 0) goto L_0x00ed
            r10 = 0
            goto L_0x00ee
        L_0x00ed:
            r10 = 1
        L_0x00ee:
            if (r10 != 0) goto L_0x00fe
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x00ce
        L_0x00fe:
            int r10 = r14 + 1
            r6[r14] = r5
            r11 = r9
            r14 = r10
        L_0x0104:
            r9 = -1
            r15 = 10
            goto L_0x0088
        L_0x0108:
            r9 = r10 & 240(0xf0, float:3.36E-43)
            r15 = 224(0xe0, float:3.14E-43)
            if (r9 != r15) goto L_0x0161
            int r9 = r13 - r5
            r15 = 2
            if (r9 >= r15) goto L_0x0122
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = 3
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x021f
        L_0x0122:
            int r9 = r11 + 2
            byte r5 = r7[r5]
            int r15 = r11 + 3
            byte r9 = r7[r9]
            r10 = r10 & 15
            int r10 = r10 << 12
            r5 = r5 & 63
            int r5 = r5 << 6
            r5 = r5 | r10
            r9 = r9 & 63
            r5 = r5 | r9
            char r5 = (char) r5
            if (r5 != r8) goto L_0x013c
            r9 = 1
            r12 = 1
            goto L_0x0148
        L_0x013c:
            r9 = 10
            if (r5 != r9) goto L_0x0143
            r9 = 0
            r12 = 0
            goto L_0x0148
        L_0x0143:
            if (r12 == 0) goto L_0x0147
            r9 = 0
            goto L_0x0148
        L_0x0147:
            r9 = 1
        L_0x0148:
            if (r9 != 0) goto L_0x015a
            r9 = -1
            int r11 = r11 + r9
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r9)
            goto L_0x021f
        L_0x015a:
            int r9 = r14 + 1
            r6[r14] = r5
            r14 = r9
            r11 = r15
            goto L_0x0104
        L_0x0161:
            r9 = r10 & 248(0xf8, float:3.48E-43)
            r15 = 240(0xf0, float:3.36E-43)
            if (r9 != r15) goto L_0x020b
            int r9 = r13 - r5
            r15 = 3
            if (r9 >= r15) goto L_0x017b
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = 4
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x021f
        L_0x017b:
            int r9 = r11 + 2
            byte r5 = r7[r5]
            int r15 = r11 + 3
            byte r9 = r7[r9]
            int r21 = r11 + 4
            byte r15 = r7[r15]
            r10 = r10 & 7
            int r10 = r10 << 18
            r5 = r5 & 63
            int r5 = r5 << 12
            r5 = r5 | r10
            r9 = r9 & 63
            int r9 = r9 << 6
            r5 = r5 | r9
            r9 = r15 & 63
            r5 = r5 | r9
            r9 = 1114111(0x10ffff, float:1.561202E-39)
            if (r5 > r9) goto L_0x0206
            int r9 = r4 - r14
            r10 = 2
            if (r9 < r10) goto L_0x01f7
            int r9 = r5 >>> 10
            r10 = 55232(0xd7c0, float:7.7397E-41)
            int r9 = r9 + r10
            char r9 = (char) r9
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            r10 = 56320(0xdc00, float:7.8921E-41)
            int r5 = r5 + r10
            char r5 = (char) r5
            if (r9 != r8) goto L_0x01b7
            r10 = 10
            r12 = 1
            r15 = 1
            goto L_0x01c5
        L_0x01b7:
            r10 = 10
            if (r9 != r10) goto L_0x01be
            r12 = 0
            r15 = 0
            goto L_0x01c5
        L_0x01be:
            if (r12 == 0) goto L_0x01c3
            r15 = r12
            r12 = 0
            goto L_0x01c5
        L_0x01c3:
            r15 = r12
            r12 = 1
        L_0x01c5:
            if (r12 == 0) goto L_0x01e7
            if (r5 != r8) goto L_0x01cc
            r10 = 1
            r12 = 1
            goto L_0x01d8
        L_0x01cc:
            if (r5 != r10) goto L_0x01d1
            r10 = 0
            r12 = 0
            goto L_0x01d8
        L_0x01d1:
            if (r15 == 0) goto L_0x01d6
            r12 = r15
            r10 = 0
            goto L_0x01d8
        L_0x01d6:
            r12 = r15
            r10 = 1
        L_0x01d8:
            if (r10 != 0) goto L_0x01db
            goto L_0x01e8
        L_0x01db:
            int r10 = r14 + 1
            r6[r14] = r9
            int r14 = r14 + 2
            r6[r10] = r5
            r11 = r21
            goto L_0x0104
        L_0x01e7:
            r12 = r15
        L_0x01e8:
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x00ce
        L_0x01f7:
            int r4 = r3.arrayOffset()
            int r11 = r11 - r4
            r3.position(r11)
            r4 = 0
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x00ce
        L_0x0206:
            oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.eyd3OXAZgV(r5)
            r1 = 0
            throw r1
        L_0x020b:
            r1 = 0
            oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.DxDJysLV5r(r10)
            throw r1
        L_0x0210:
            r4 = 0
            int r5 = r3.arrayOffset()
            int r11 = r11 - r5
            r3.position(r11)
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r14, r4)
            goto L_0x00ce
        L_0x021f:
            long r9 = r4 & r17
            int r7 = (int) r9
            r9 = -1
            if (r7 != r9) goto L_0x0248
            long r10 = r4 >> r19
            int r7 = (int) r10
            if (r12 == 0) goto L_0x0232
            r10 = 1
            int r7 = r7 - r10
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r9)
            goto L_0x0458
        L_0x0232:
            r10 = 1
            int r11 = r3.position()
            int r11 = r11 + r10
            r3.position(r11)
            if (r7 <= 0) goto L_0x0458
            int r7 = r7 - r10
            char r3 = r6[r7]
            if (r3 != r8) goto L_0x0458
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r9)
            goto L_0x0458
        L_0x0248:
            if (r7 != 0) goto L_0x0458
            if (r12 == 0) goto L_0x0458
            long r4 = r4 >> r19
            int r4 = (int) r4
            int r5 = r3.position()
            r6 = 1
            int r5 = r5 - r6
            r3.position(r5)
            int r4 = r4 - r6
            r3 = 2
            long r4 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r4, r3)
            goto L_0x0458
        L_0x0260:
            int r1 = r6.length
            java.lang.IndexOutOfBoundsException r1 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.Wja3o2vx62(r4, r1)
            throw r1
        L_0x0266:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r21.toString()
            r1.<init>(r2)
            throw r1
        L_0x0270:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r21.toString()
            r1.<init>(r2)
            throw r1
        L_0x027a:
            int r5 = r6.length
            if (r4 > r5) goto L_0x0531
            r5 = 0
            r7 = 0
        L_0x027f:
            boolean r9 = r3.hasRemaining()
            if (r9 == 0) goto L_0x0413
            if (r7 >= r4) goto L_0x0413
            byte r9 = r3.get()
            if (r9 < 0) goto L_0x02b5
            char r9 = (char) r9
            if (r9 != r8) goto L_0x0293
            r5 = 1
        L_0x0291:
            r10 = 1
            goto L_0x029d
        L_0x0293:
            r10 = 10
            if (r9 != r10) goto L_0x029a
            r5 = 0
        L_0x0298:
            r10 = 0
            goto L_0x029d
        L_0x029a:
            if (r5 == 0) goto L_0x0291
            goto L_0x0298
        L_0x029d:
            if (r10 != 0) goto L_0x02af
            int r4 = r3.position()
            r9 = 1
            int r4 = r4 - r9
            r3.position(r4)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x02af:
            int r10 = r7 + 1
            r6[r7] = r9
        L_0x02b3:
            r7 = r10
            goto L_0x027f
        L_0x02b5:
            r10 = r9 & 224(0xe0, float:3.14E-43)
            r11 = 192(0xc0, float:2.69E-43)
            if (r10 != r11) goto L_0x0303
            boolean r10 = r3.hasRemaining()
            if (r10 != 0) goto L_0x02d1
            int r4 = r3.position()
            r9 = 1
            int r4 = r4 - r9
            r3.position(r4)
            r4 = 2
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x02d1:
            byte r10 = r3.get()
            r9 = r9 & 31
            int r9 = r9 << 6
            r10 = r10 & 63
            r9 = r9 | r10
            char r9 = (char) r9
            if (r9 != r8) goto L_0x02e2
            r5 = 1
        L_0x02e0:
            r10 = 1
            goto L_0x02ec
        L_0x02e2:
            r10 = 10
            if (r9 != r10) goto L_0x02e9
            r5 = 0
        L_0x02e7:
            r10 = 0
            goto L_0x02ec
        L_0x02e9:
            if (r5 == 0) goto L_0x02e0
            goto L_0x02e7
        L_0x02ec:
            if (r10 != 0) goto L_0x02fe
            int r4 = r3.position()
            r9 = 2
            int r4 = r4 - r9
            r3.position(r4)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x02fe:
            int r10 = r7 + 1
            r6[r7] = r9
            goto L_0x02b3
        L_0x0303:
            r10 = r9 & 240(0xf0, float:3.36E-43)
            r12 = 224(0xe0, float:3.14E-43)
            if (r10 != r12) goto L_0x035c
            int r10 = r3.remaining()
            r13 = 2
            if (r10 >= r13) goto L_0x0320
            int r4 = r3.position()
            r9 = 1
            int r4 = r4 - r9
            r3.position(r4)
            r4 = 3
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x0320:
            byte r10 = r3.get()
            byte r13 = r3.get()
            r9 = r9 & 15
            int r9 = r9 << 12
            r10 = r10 & 63
            int r10 = r10 << 6
            r9 = r9 | r10
            r10 = r13 & 63
            r9 = r9 | r10
            char r9 = (char) r9
            if (r9 != r8) goto L_0x033a
            r5 = 1
        L_0x0338:
            r10 = 1
            goto L_0x0344
        L_0x033a:
            r10 = 10
            if (r9 != r10) goto L_0x0341
            r5 = 0
        L_0x033f:
            r10 = 0
            goto L_0x0344
        L_0x0341:
            if (r5 == 0) goto L_0x0338
            goto L_0x033f
        L_0x0344:
            if (r10 != 0) goto L_0x0356
            int r4 = r3.position()
            r9 = 3
            int r4 = r4 - r9
            r3.position(r4)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x0356:
            int r10 = r7 + 1
            r6[r7] = r9
            goto L_0x02b3
        L_0x035c:
            r10 = r9 & 248(0xf8, float:3.48E-43)
            r13 = 240(0xf0, float:3.36E-43)
            if (r10 != r13) goto L_0x040e
            int r10 = r3.remaining()
            r14 = 3
            if (r10 >= r14) goto L_0x0379
            int r4 = r3.position()
            r9 = 1
            int r4 = r4 - r9
            r3.position(r4)
            r4 = 4
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x0379:
            byte r10 = r3.get()
            byte r15 = r3.get()
            byte r21 = r3.get()
            r9 = r9 & 7
            int r9 = r9 << 18
            r10 = r10 & 63
            int r10 = r10 << 12
            r9 = r9 | r10
            r10 = r15 & 63
            int r10 = r10 << 6
            r9 = r9 | r10
            r10 = r21 & 63
            r9 = r9 | r10
            r10 = 1114111(0x10ffff, float:1.561202E-39)
            if (r9 > r10) goto L_0x0409
            int r15 = r4 - r7
            r10 = 2
            if (r15 < r10) goto L_0x03fa
            int r10 = r9 >>> 10
            r15 = 55232(0xd7c0, float:7.7397E-41)
            int r10 = r10 + r15
            char r10 = (char) r10
            r9 = r9 & 1023(0x3ff, float:1.434E-42)
            r16 = 56320(0xdc00, float:7.8921E-41)
            int r9 = r9 + r16
            char r9 = (char) r9
            if (r10 != r8) goto L_0x03b7
            r5 = 1
            r11 = 10
            r20 = 1
            goto L_0x03c8
        L_0x03b7:
            r11 = 10
            if (r10 != r11) goto L_0x03bf
            r5 = 0
            r20 = 0
            goto L_0x03c8
        L_0x03bf:
            if (r5 == 0) goto L_0x03c5
            r20 = r5
            r5 = 0
            goto L_0x03c8
        L_0x03c5:
            r20 = r5
            r5 = 1
        L_0x03c8:
            if (r5 == 0) goto L_0x03e9
            if (r9 != r8) goto L_0x03cf
            r5 = 1
        L_0x03cd:
            r11 = 1
            goto L_0x03dc
        L_0x03cf:
            if (r9 != r11) goto L_0x03d4
            r5 = 0
        L_0x03d2:
            r11 = 0
            goto L_0x03dc
        L_0x03d4:
            if (r20 == 0) goto L_0x03d9
            r5 = r20
            goto L_0x03d2
        L_0x03d9:
            r5 = r20
            goto L_0x03cd
        L_0x03dc:
            if (r11 != 0) goto L_0x03df
            goto L_0x03eb
        L_0x03df:
            int r11 = r7 + 1
            r6[r7] = r10
            int r7 = r7 + 2
            r6[r11] = r9
            goto L_0x027f
        L_0x03e9:
            r5 = r20
        L_0x03eb:
            int r4 = r3.position()
            r9 = 4
            int r4 = r4 - r9
            r3.position(r4)
            r4 = -1
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x03fa:
            r9 = 4
            int r4 = r3.position()
            int r4 = r4 - r9
            r3.position(r4)
            r4 = 0
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
            goto L_0x0418
        L_0x0409:
            oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.eyd3OXAZgV(r9)
            r1 = 0
            throw r1
        L_0x040e:
            r1 = 0
            oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.DxDJysLV5r(r9)
            throw r1
        L_0x0413:
            r4 = 0
            long r9 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r7, r4)
        L_0x0418:
            long r11 = r9 & r17
            int r4 = (int) r11
            r7 = -1
            if (r4 != r7) goto L_0x0440
            long r11 = r9 >> r19
            int r4 = (int) r11
            if (r5 == 0) goto L_0x042b
            r5 = 1
            int r4 = r4 - r5
            long r3 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r4, r7)
        L_0x0429:
            r4 = r3
            goto L_0x0458
        L_0x042b:
            r5 = 1
            int r11 = r3.position()
            int r11 = r11 + r5
            r3.position(r11)
            if (r4 <= 0) goto L_0x0457
            int r4 = r4 - r5
            char r3 = r6[r4]
            if (r3 != r8) goto L_0x0457
            long r3 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r4, r7)
            goto L_0x0429
        L_0x0440:
            if (r4 != 0) goto L_0x0457
            if (r5 == 0) goto L_0x0457
            long r4 = r9 >> r19
            int r4 = (int) r4
            int r5 = r3.position()
            r6 = 1
            int r5 = r5 - r6
            r3.position(r5)
            int r4 = r4 - r6
            r3 = 2
            long r3 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.HISPj7KHQ7(r4, r3)
            goto L_0x0429
        L_0x0457:
            r4 = r9
        L_0x0458:
            kotlin.jvm.internal.Ref$ObjectRef<java.nio.ByteBuffer> r3 = r0.$transferBuffer
            T r6 = r3.element
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            if (r6 == 0) goto L_0x047a
            kotlin.jvm.internal.Ref$IntRef r7 = r0.$transferredRemaining
            int r9 = r6.position()
            int r9 = r9 + r2
            int r2 = r7.element
            int r9 = r9 - r2
            r1.position(r9)
            oOOO0O0O.oO0OO00.BsUTWEAMAI r2 = oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r()
            r2.o00000O0(r6)
            r2 = 0
            r3.element = r2
            r2 = 0
            r7.element = r2
        L_0x047a:
            long r2 = r4 >> r19
            int r2 = (int) r2
            long r3 = r4 & r17
            int r3 = (int) r3
            kotlin.jvm.internal.Ref$IntRef r4 = r0.$required
            r5 = 1
            int r6 = java.lang.Math.max(r5, r3)
            r4.element = r6
            r4 = -1
            if (r3 != r4) goto L_0x0490
            kotlin.jvm.internal.Ref$BooleanRef r6 = r0.$newLine
            r6.element = r5
        L_0x0490:
            if (r3 == r4) goto L_0x04af
            boolean r4 = r24.hasRemaining()
            if (r4 == 0) goto L_0x04ae
            int r4 = r24.position()
            byte r4 = r1.get(r4)
            if (r4 != r8) goto L_0x04ae
            int r4 = r24.position()
            int r4 = r4 + r5
            r1.position(r4)
            kotlin.jvm.internal.Ref$BooleanRef r4 = r0.$caret
            r4.element = r5
        L_0x04ae:
            r4 = -1
        L_0x04af:
            if (r3 == r4) goto L_0x04d0
            boolean r4 = r24.hasRemaining()
            if (r4 == 0) goto L_0x04d0
            int r4 = r24.position()
            byte r4 = r1.get(r4)
            r5 = 10
            if (r4 != r5) goto L_0x04d0
            int r4 = r24.position()
            r5 = 1
            int r4 = r4 + r5
            r1.position(r4)
            kotlin.jvm.internal.Ref$BooleanRef r4 = r0.$newLine
            r4.element = r5
        L_0x04d0:
            java.lang.Appendable r4 = r0.$out
            boolean r5 = r4 instanceof java.lang.StringBuilder
            if (r5 == 0) goto L_0x04df
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            char[] r5 = r0.$output
            r6 = 0
            r4.append(r5, r6, r2)
            goto L_0x04eb
        L_0x04df:
            r6 = 0
            char[] r4 = r0.$output
            java.nio.CharBuffer r4 = java.nio.CharBuffer.wrap(r4, r6, r2)
            java.lang.Appendable r5 = r0.$out
            r5.append(r4, r6, r2)
        L_0x04eb:
            kotlin.jvm.internal.Ref$IntRef r4 = r0.$consumed
            int r5 = r4.element
            int r5 = r5 + r2
            r4.element = r5
            if (r2 != 0) goto L_0x0514
            int r2 = r24.remaining()
            if (r2 >= r3) goto L_0x0514
            kotlin.jvm.internal.Ref$ObjectRef<java.nio.ByteBuffer> r2 = r0.$transferBuffer
            oOOO0O0O.oO0OO00.BsUTWEAMAI r3 = oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r()
            java.lang.Object r3 = r3.OooooO0()
            kotlin.jvm.internal.Ref$IntRef r4 = r0.$transferredRemaining
            r5 = r3
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            int r6 = r24.remaining()
            r4.element = r6
            r5.put(r1)
            r2.element = r3
        L_0x0514:
            int r1 = r0.$limit
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r2) goto L_0x0530
            kotlin.jvm.internal.Ref$IntRef r2 = r0.$consumed
            int r2 = r2.element
            if (r2 < r1) goto L_0x0530
            kotlin.jvm.internal.Ref$BooleanRef r1 = r0.$newLine
            boolean r1 = r1.element
            if (r1 == 0) goto L_0x0528
            goto L_0x0530
        L_0x0528:
            io.ktor.utils.io.charsets.TooLongLineException r1 = new io.ktor.utils.io.charsets.TooLongLineException
            java.lang.String r2 = "Line is longer than limit"
            r1.<init>(r2)
            throw r1
        L_0x0530:
            return
        L_0x0531:
            int r1 = r6.length
            java.lang.IndexOutOfBoundsException r1 = oOOO0O0O.ooOOO00O.C9945Wja3o2vx62.Wja3o2vx62(r4, r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$2.invoke(java.nio.ByteBuffer):void");
    }
}
