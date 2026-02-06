package oOOO0O0O.oO0O0ooO;

import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0ooO.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C7745cWbN6pumKk implements Closeable {
    @NotNull
    private C7750eyd3OXAZgV _head;
    private int headEndExclusive;
    @NotNull
    private ByteBuffer headMemory;
    private int headPosition;
    private boolean noMoreChunksAvailable;
    @NotNull
    private final BsUTWEAMAI pool;
    private long tailRemaining;

    public C7745cWbN6pumKk(C7750eyd3OXAZgV eyd3oxazgv, long j, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, TtmlNode.TAG_HEAD);
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
        this.pool = bsUTWEAMAI;
        this._head = eyd3oxazgv;
        this.headMemory = eyd3oxazgv.SJowARcXwM();
        this.headPosition = eyd3oxazgv.OyIbF7L6XB();
        int OooO0O0 = eyd3oxazgv.OooO0O0();
        this.headEndExclusive = OooO0O0;
        this.tailRemaining = j - ((long) (OooO0O0 - this.headPosition));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007e, code lost:
        r3.eyd3OXAZgV(r12 - r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0082, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r3.eyd3OXAZgV(r11 - r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0088, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00f1, code lost:
        r5 = 1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x023e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String o0Oo0oo(oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk r19) {
        /*
            r1 = r19
            boolean r0 = r19.OooOOoo()
            if (r0 == 0) goto L_0x000c
            java.lang.String r0 = ""
            goto L_0x0226
        L_0x000c:
            long r2 = r19.Oooo0o()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r0 <= 0) goto L_0x0035
            long r5 = (long) r4
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x0035
            int r0 = (int) r2
            java.nio.charset.Charset r2 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7
            java.lang.String r3 = "charset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.nio.charset.CharsetDecoder r2 = r2.newDecoder()
            java.lang.String r3 = "charset.newDecoder()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            java.lang.String r0 = oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.Wja3o2vx62(r2, r1, r0)
            goto L_0x0226
        L_0x0035:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r2 = 16
            r0.<init>(r2)
            boolean r2 = r19.OooOOoo()
            if (r2 == 0) goto L_0x0044
            goto L_0x021d
        L_0x0044:
            r2 = 1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r3 = r1.o00ooo(r2)
            r5 = 128(0x80, float:1.794E-43)
            if (r3 != 0) goto L_0x0050
            r7 = 0
            r8 = 0
            goto L_0x009f
        L_0x0050:
            r7 = 0
            r8 = 0
        L_0x0052:
            java.nio.ByteBuffer r9 = r3.SJowARcXwM()     // Catch:{ all -> 0x023a }
            int r10 = r3.OyIbF7L6XB()     // Catch:{ all -> 0x023a }
            int r11 = r3.OooO0O0()     // Catch:{ all -> 0x023a }
            r12 = r10
        L_0x005f:
            if (r12 >= r11) goto L_0x0084
            byte r13 = r9.get(r12)     // Catch:{ all -> 0x007b }
            r14 = r13 & 255(0xff, float:3.57E-43)
            r13 = r13 & r5
            if (r13 == r5) goto L_0x007e
            char r13 = (char) r14     // Catch:{ all -> 0x007b }
            if (r7 != r4) goto L_0x006f
            r13 = 0
            goto L_0x0075
        L_0x006f:
            r0.append(r13)     // Catch:{ all -> 0x007b }
            int r7 = r7 + 1
            r13 = r2
        L_0x0075:
            if (r13 != 0) goto L_0x0078
            goto L_0x007e
        L_0x0078:
            int r12 = r12 + 1
            goto L_0x005f
        L_0x007b:
            r0 = move-exception
            goto L_0x023c
        L_0x007e:
            int r12 = r12 - r10
            r3.eyd3OXAZgV(r12)     // Catch:{ all -> 0x007b }
            r9 = 0
            goto L_0x0089
        L_0x0084:
            int r11 = r11 - r10
            r3.eyd3OXAZgV(r11)     // Catch:{ all -> 0x023a }
            r9 = r2
        L_0x0089:
            if (r9 == 0) goto L_0x008d
            r9 = r2
            goto L_0x0093
        L_0x008d:
            if (r7 != r4) goto L_0x0091
        L_0x008f:
            r9 = 0
            goto L_0x0093
        L_0x0091:
            r8 = r2
            goto L_0x008f
        L_0x0093:
            if (r9 != 0) goto L_0x0099
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r3)
            goto L_0x009f
        L_0x0099:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r3 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.eyd3OXAZgV(r1, r3)     // Catch:{ all -> 0x0237 }
            if (r3 != 0) goto L_0x0232
        L_0x009f:
            java.lang.String r3 = " chars but had only "
            java.lang.String r9 = "Premature end of stream: expected at least "
            if (r8 == 0) goto L_0x021b
            int r8 = 0 - r7
            int r4 = r4 - r7
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r7 = r1.o00ooo(r2)
            if (r7 != 0) goto L_0x00b1
            r6 = 0
            goto L_0x0202
        L_0x00b1:
            r10 = r2
            r11 = 0
        L_0x00b3:
            int r12 = r7.OooO0O0()     // Catch:{ all -> 0x0213 }
            int r13 = r7.OyIbF7L6XB()     // Catch:{ all -> 0x0213 }
            int r12 = r12 - r13
            if (r12 < r10) goto L_0x01d0
            java.nio.ByteBuffer r10 = r7.SJowARcXwM()     // Catch:{ all -> 0x01ad }
            int r12 = r7.OyIbF7L6XB()     // Catch:{ all -> 0x01ad }
            int r13 = r7.OooO0O0()     // Catch:{ all -> 0x01ad }
            r14 = r12
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x00d0:
            if (r14 >= r13) goto L_0x01b0
            byte r5 = r10.get(r14)     // Catch:{ all -> 0x01ad }
            r6 = r5 & 255(0xff, float:3.57E-43)
            r2 = r5 & 128(0x80, float:1.794E-43)
            r18 = -1
            if (r2 != 0) goto L_0x0114
            if (r15 != 0) goto L_0x00fb
            char r2 = (char) r6
            if (r11 != r4) goto L_0x00e5
            r2 = 0
            goto L_0x00eb
        L_0x00e5:
            r0.append(r2)     // Catch:{ all -> 0x00f4 }
            int r11 = r11 + 1
            r2 = 1
        L_0x00eb:
            if (r2 != 0) goto L_0x00f8
            int r14 = r14 - r12
            r7.eyd3OXAZgV(r14)     // Catch:{ all -> 0x00f4 }
        L_0x00f1:
            r5 = 1
            goto L_0x01b7
        L_0x00f4:
            r0 = move-exception
            r5 = 1
            goto L_0x01cf
        L_0x00f8:
            r5 = 1
            goto L_0x01a6
        L_0x00fb:
            io.ktor.utils.io.core.internal.MalformedUTF8InputException r0 = new io.ktor.utils.io.core.internal.MalformedUTF8InputException     // Catch:{ all -> 0x00f4 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f4 }
            java.lang.String r3 = "Expected "
            r2.<init>(r3)     // Catch:{ all -> 0x00f4 }
            r2.append(r15)     // Catch:{ all -> 0x00f4 }
            java.lang.String r3 = " more character bytes"
            r2.append(r3)     // Catch:{ all -> 0x00f4 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00f4 }
            r0.<init>(r2)     // Catch:{ all -> 0x00f4 }
            throw r0     // Catch:{ all -> 0x00f4 }
        L_0x0114:
            if (r15 != 0) goto L_0x013f
            r16 = r6
            r2 = 1
            r5 = 128(0x80, float:1.794E-43)
        L_0x011b:
            r6 = 7
            if (r2 >= r6) goto L_0x012c
            r6 = r16 & r5
            if (r6 == 0) goto L_0x012c
            int r6 = ~r5     // Catch:{ all -> 0x00f4 }
            r16 = r16 & r6
            int r5 = r5 >> 1
            int r15 = r15 + 1
            int r2 = r2 + 1
            goto L_0x011b
        L_0x012c:
            int r2 = r15 + -1
            int r5 = r13 - r14
            if (r15 <= r5) goto L_0x0139
            int r14 = r14 - r12
            r7.eyd3OXAZgV(r14)     // Catch:{ all -> 0x00f4 }
            r18 = r15
            goto L_0x00f1
        L_0x0139:
            r17 = r15
            r5 = 1
            r15 = r2
            goto L_0x01a6
        L_0x013f:
            int r2 = r16 << 6
            r5 = r5 & 127(0x7f, float:1.78E-43)
            r2 = r2 | r5
            int r15 = r15 + -1
            if (r15 != 0) goto L_0x01a3
            int r5 = r2 >>> 16
            if (r5 != 0) goto L_0x0162
            char r2 = (char) r2     // Catch:{ all -> 0x00f4 }
            if (r11 != r4) goto L_0x0151
            r2 = 0
            goto L_0x0157
        L_0x0151:
            r0.append(r2)     // Catch:{ all -> 0x00f4 }
            int r11 = r11 + 1
            r2 = 1
        L_0x0157:
            if (r2 != 0) goto L_0x018e
            int r14 = r14 - r12
            int r14 = r14 - r17
            r2 = 1
            int r14 = r14 + r2
            r7.eyd3OXAZgV(r14)     // Catch:{ all -> 0x00f4 }
            goto L_0x00f1
        L_0x0162:
            r5 = 1114111(0x10ffff, float:1.561202E-39)
            if (r2 > r5) goto L_0x019d
            int r5 = r2 >>> 10
            r6 = 55232(0xd7c0, float:7.7397E-41)
            int r5 = r5 + r6
            char r5 = (char) r5     // Catch:{ all -> 0x00f4 }
            if (r11 != r4) goto L_0x0172
            r5 = 0
            goto L_0x0178
        L_0x0172:
            r0.append(r5)     // Catch:{ all -> 0x00f4 }
            int r11 = r11 + 1
            r5 = 1
        L_0x0178:
            if (r5 == 0) goto L_0x0192
            r2 = r2 & 1023(0x3ff, float:1.434E-42)
            r5 = 56320(0xdc00, float:7.8921E-41)
            int r2 = r2 + r5
            char r2 = (char) r2     // Catch:{ all -> 0x00f4 }
            if (r11 != r4) goto L_0x0185
            r2 = 0
            goto L_0x018b
        L_0x0185:
            r0.append(r2)     // Catch:{ all -> 0x00f4 }
            int r11 = r11 + 1
            r2 = 1
        L_0x018b:
            if (r2 != 0) goto L_0x018e
            goto L_0x0192
        L_0x018e:
            r5 = 1
            r16 = 0
            goto L_0x01a6
        L_0x0192:
            int r14 = r14 - r12
            int r14 = r14 - r17
            r5 = 1
            int r14 = r14 + r5
            r7.eyd3OXAZgV(r14)     // Catch:{ all -> 0x019b }
            goto L_0x01b7
        L_0x019b:
            r0 = move-exception
            goto L_0x01cf
        L_0x019d:
            r5 = 1
            io.ktor.utils.io.core.internal.HISPj7KHQ7.eyd3OXAZgV(r2)     // Catch:{ all -> 0x019b }
            r0 = 0
            throw r0     // Catch:{ all -> 0x019b }
        L_0x01a3:
            r5 = 1
            r16 = r2
        L_0x01a6:
            int r14 = r14 + 1
            r2 = r5
            r5 = 128(0x80, float:1.794E-43)
            goto L_0x00d0
        L_0x01ad:
            r0 = move-exception
            r5 = r2
            goto L_0x01cf
        L_0x01b0:
            r5 = r2
            int r13 = r13 - r12
            r7.eyd3OXAZgV(r13)     // Catch:{ all -> 0x019b }
            r18 = 0
        L_0x01b7:
            if (r18 != 0) goto L_0x01bb
            r10 = r5
            goto L_0x01c1
        L_0x01bb:
            if (r18 <= 0) goto L_0x01c0
            r10 = r18
            goto L_0x01c1
        L_0x01c0:
            r10 = 0
        L_0x01c1:
            int r2 = r7.OooO0O0()     // Catch:{ all -> 0x01cc }
            int r6 = r7.OyIbF7L6XB()     // Catch:{ all -> 0x01cc }
            int r12 = r2 - r6
            goto L_0x01d1
        L_0x01cc:
            r0 = move-exception
            r2 = r5
            goto L_0x0215
        L_0x01cf:
            throw r0     // Catch:{ all -> 0x01cc }
        L_0x01d0:
            r5 = r2
        L_0x01d1:
            if (r12 != 0) goto L_0x01db
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r2 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.eyd3OXAZgV(r1, r7)     // Catch:{ all -> 0x01d8 }
            goto L_0x01f4
        L_0x01d8:
            r0 = move-exception
            r2 = 0
            goto L_0x0215
        L_0x01db:
            if (r12 < r10) goto L_0x01ed
            int r2 = r7.R7N8DF4OVS()     // Catch:{ all -> 0x01d8 }
            int r6 = r7.cWbN6pumKk()     // Catch:{ all -> 0x01d8 }
            int r2 = r2 - r6
            r6 = 8
            if (r2 >= r6) goto L_0x01eb
            goto L_0x01ed
        L_0x01eb:
            r2 = r7
            goto L_0x01f4
        L_0x01ed:
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r7)     // Catch:{ all -> 0x01d8 }
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r2 = r1.o00ooo(r10)     // Catch:{ all -> 0x01d8 }
        L_0x01f4:
            if (r2 != 0) goto L_0x01f8
            r2 = 0
            goto L_0x01fc
        L_0x01f8:
            r7 = r2
            r2 = r5
            if (r10 > 0) goto L_0x020f
        L_0x01fc:
            if (r2 == 0) goto L_0x0201
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r7)
        L_0x0201:
            r6 = r11
        L_0x0202:
            if (r6 < r8) goto L_0x0205
            goto L_0x021d
        L_0x0205:
            io.ktor.utils.io.core.internal.MalformedUTF8InputException r0 = new io.ktor.utils.io.core.internal.MalformedUTF8InputException
            java.lang.String r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.eyd3OXAZgV(r8, r6, r9, r3)
            r0.<init>(r1)
            throw r0
        L_0x020f:
            r5 = 128(0x80, float:1.794E-43)
            goto L_0x00b3
        L_0x0213:
            r0 = move-exception
            r5 = r2
        L_0x0215:
            if (r2 == 0) goto L_0x021a
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r7)
        L_0x021a:
            throw r0
        L_0x021b:
            if (r7 < 0) goto L_0x0227
        L_0x021d:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
        L_0x0226:
            return r0
        L_0x0227:
            io.ktor.utils.io.core.internal.MalformedUTF8InputException r0 = new io.ktor.utils.io.core.internal.MalformedUTF8InputException
            r2 = 0
            java.lang.String r1 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.eyd3OXAZgV(r2, r7, r9, r3)
            r0.<init>(r1)
            throw r0
        L_0x0232:
            r5 = r2
            r5 = 128(0x80, float:1.794E-43)
            goto L_0x0052
        L_0x0237:
            r0 = move-exception
            r2 = 0
            goto L_0x023c
        L_0x023a:
            r0 = move-exception
            r5 = r2
        L_0x023c:
            if (r2 == 0) goto L_0x0241
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r1, r3)
        L_0x0241:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk.o0Oo0oo(oOOO0O0O.oO0O0ooO.cWbN6pumKk):java.lang.String");
    }

    public final int DxDJysLV5r(int i) {
        if (i >= 0) {
            int i2 = 0;
            while (i != 0) {
                C7750eyd3OXAZgV OoooOoO = OoooOoO();
                if (OoooOoO == null) {
                    break;
                }
                int min = Math.min(OoooOoO.OooO0O0() - OoooOoO.OyIbF7L6XB(), i);
                OoooOoO.eyd3OXAZgV(min);
                this.headPosition += min;
                if (OoooOoO.OooO0O0() - OoooOoO.OyIbF7L6XB() == 0) {
                    o0O0O00(OoooOoO);
                }
                i -= min;
                i2 += min;
            }
            return i2;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Negative discard is not allowed: ").toString());
    }

    public final void OooO0O0(int i) {
        if (DxDJysLV5r(i) != i) {
            throw new EOFException(OooOOO0.SJowARcXwM("Unable to discard ", i, " bytes due to end of packet"));
        }
    }

    public final C7750eyd3OXAZgV OooO0oo(C7750eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "current");
        C7750eyd3OXAZgV OooOOO0 = C7750eyd3OXAZgV.Empty;
        while (eyd3oxazgv != OooOOO0) {
            C7750eyd3OXAZgV OooOOOO = eyd3oxazgv.OooOOOO();
            eyd3oxazgv.OooOo00(this.pool);
            if (OooOOOO == null) {
                o0000oO(OooOOO0);
                o00000o0(0);
                eyd3oxazgv = OooOOO0;
            } else if (OooOOOO.OooO0O0() > OooOOOO.OyIbF7L6XB()) {
                o0000oO(OooOOOO);
                o00000o0(this.tailRemaining - ((long) (OooOOOO.OooO0O0() - OooOOOO.OyIbF7L6XB())));
                return OooOOOO;
            } else {
                eyd3oxazgv = OooOOOO;
            }
        }
        if (!this.noMoreChunksAvailable) {
            this.noMoreChunksAvailable = true;
        }
        return null;
    }

    public final void OooOOO(C7750eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "current");
        C7750eyd3OXAZgV OooOOo0 = eyd3oxazgv.OooOOo0();
        if (OooOOo0 == null) {
            OooOOOo(eyd3oxazgv);
            return;
        }
        int OooO0O0 = eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB();
        int min = Math.min(OooO0O0, 8 - (eyd3oxazgv.R7N8DF4OVS() - eyd3oxazgv.cWbN6pumKk()));
        if (OooOOo0.OooO00o() < min) {
            OooOOOo(eyd3oxazgv);
            return;
        }
        OooOOo0.OooO0o0(OooOOo0.OyIbF7L6XB() - min);
        if (OooO0O0 > min) {
            eyd3oxazgv.OooO0Oo();
            this.headEndExclusive = eyd3oxazgv.OooO0O0();
            o00000o0(this.tailRemaining + ((long) min));
            return;
        }
        o0000oO(OooOOo0);
        o00000o0(this.tailRemaining - ((long) ((OooOOo0.OooO0O0() - OooOOo0.OyIbF7L6XB()) - min)));
        eyd3oxazgv.OooOOOO();
        eyd3oxazgv.OooOo00(this.pool);
    }

    public final void OooOOOo(C7750eyd3OXAZgV eyd3oxazgv) {
        if (!this.noMoreChunksAvailable || eyd3oxazgv.OooOOo0() != null) {
            int OooO0O0 = eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB();
            int min = Math.min(OooO0O0, 8 - (eyd3oxazgv.R7N8DF4OVS() - eyd3oxazgv.cWbN6pumKk()));
            if (OooO0O0 > min) {
                C7750eyd3OXAZgV eyd3oxazgv2 = (C7750eyd3OXAZgV) this.pool.OooooO0();
                C7750eyd3OXAZgV eyd3oxazgv3 = (C7750eyd3OXAZgV) this.pool.OooooO0();
                eyd3oxazgv2.OooO0o();
                eyd3oxazgv3.OooO0o();
                eyd3oxazgv2.OooOo0(eyd3oxazgv3);
                eyd3oxazgv3.OooOo0(eyd3oxazgv.OooOOOO());
                C3607eyd3OXAZgV.Oooo0oO(eyd3oxazgv2, eyd3oxazgv, OooO0O0 - min);
                C3607eyd3OXAZgV.Oooo0oO(eyd3oxazgv3, eyd3oxazgv, min);
                o0000oO(eyd3oxazgv2);
                o00000o0(C8252OooO0OO.OooOo(eyd3oxazgv3));
            } else {
                C7750eyd3OXAZgV eyd3oxazgv4 = (C7750eyd3OXAZgV) this.pool.OooooO0();
                eyd3oxazgv4.OooO0o();
                eyd3oxazgv4.OooOo0(eyd3oxazgv.OooOOOO());
                C3607eyd3OXAZgV.Oooo0oO(eyd3oxazgv4, eyd3oxazgv, OooO0O0);
                o0000oO(eyd3oxazgv4);
            }
            eyd3oxazgv.OooOo00(this.pool);
            return;
        }
        this.headPosition = eyd3oxazgv.OyIbF7L6XB();
        this.headEndExclusive = eyd3oxazgv.OooO0O0();
        o00000o0(0);
    }

    public final boolean OooOOoo() {
        if (this.headEndExclusive - this.headPosition != 0 || this.tailRemaining != 0) {
            return false;
        }
        boolean z = this.noMoreChunksAvailable;
        if (z || z) {
            return true;
        }
        this.noMoreChunksAvailable = true;
        return true;
    }

    public final C7750eyd3OXAZgV OooOo0o() {
        C7750eyd3OXAZgV eyd3oxazgv = this._head;
        eyd3oxazgv.DxDJysLV5r(this.headPosition);
        return eyd3oxazgv;
    }

    public final int OooOoOO() {
        return this.headEndExclusive;
    }

    public final ByteBuffer Oooo000() {
        return this.headMemory;
    }

    public final int Oooo00O() {
        return this.headPosition;
    }

    public final long Oooo0o() {
        return ((long) (this.headEndExclusive - this.headPosition)) + this.tailRemaining;
    }

    public final BsUTWEAMAI Oooo0o0() {
        return this.pool;
    }

    public final boolean OoooO00(int i) {
        return ((long) (this.headEndExclusive - this.headPosition)) + this.tailRemaining >= ((long) i);
    }

    public final C7750eyd3OXAZgV OoooOoO() {
        C7750eyd3OXAZgV OooOo0o = OooOo0o();
        return this.headEndExclusive - this.headPosition >= 1 ? OooOo0o : o0OOO0o(1, OooOo0o);
    }

    public final long OyIbF7L6XB(long j) {
        C7750eyd3OXAZgV OoooOoO;
        if (j <= 0) {
            return 0;
        }
        long j2 = 0;
        while (j != 0 && (OoooOoO = OoooOoO()) != null) {
            int min = (int) Math.min((long) (OoooOoO.OooO0O0() - OoooOoO.OyIbF7L6XB()), j);
            OoooOoO.eyd3OXAZgV(min);
            this.headPosition += min;
            if (OoooOoO.OooO0O0() - OoooOoO.OyIbF7L6XB() == 0) {
                o0O0O00(OoooOoO);
            }
            long j3 = (long) min;
            j -= j3;
            j2 += j3;
        }
        return j2;
    }

    public final void Wja3o2vx62(C7750eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv != C7750eyd3OXAZgV.Empty) {
            long OooOo = C8252OooO0OO.OooOo(eyd3oxazgv);
            if (this._head == C7750eyd3OXAZgV.Empty) {
                o0000oO(eyd3oxazgv);
                o00000o0(OooOo - ((long) (this.headEndExclusive - this.headPosition)));
                return;
            }
            C7750eyd3OXAZgV eyd3oxazgv2 = this._head;
            C8255OooO0o0.OooOOO0(eyd3oxazgv2, "<this>");
            while (true) {
                C7750eyd3OXAZgV OooOOo0 = eyd3oxazgv2.OooOOo0();
                if (OooOOo0 == null) {
                    eyd3oxazgv2.OooOo0(eyd3oxazgv);
                    o00000o0(this.tailRemaining + OooOo);
                    return;
                }
                eyd3oxazgv2 = OooOOo0;
            }
        }
    }

    public final void close() {
        release();
        if (!this.noMoreChunksAvailable) {
            this.noMoreChunksAvailable = true;
        }
    }

    public final boolean eyd3OXAZgV() {
        return (this.headPosition == this.headEndExclusive && this.tailRemaining == 0) ? false : true;
    }

    public final void o000000(int i) {
        this.headPosition = i;
    }

    public final void o00000o0(long j) {
        if (j >= 0) {
            this.tailRemaining = j;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "tailRemaining shouldn't be negative: ").toString());
    }

    public final C7750eyd3OXAZgV o0000O0() {
        C7750eyd3OXAZgV OooOo0o = OooOo0o();
        C7750eyd3OXAZgV OooOOo0 = OooOo0o.OooOOo0();
        C7750eyd3OXAZgV OooOOO0 = C7750eyd3OXAZgV.Empty;
        if (OooOo0o == OooOOO0) {
            return null;
        }
        if (OooOOo0 == null) {
            o0000oO(OooOOO0);
            o00000o0(0);
        } else {
            o0000oO(OooOOo0);
            o00000o0(this.tailRemaining - ((long) (OooOOo0.OooO0O0() - OooOOo0.OyIbF7L6XB())));
        }
        OooOo0o.OooOo0((C7750eyd3OXAZgV) null);
        return OooOo0o;
    }

    public final boolean o0000O0O(C7750eyd3OXAZgV eyd3oxazgv) {
        C7750eyd3OXAZgV OooOo0o = OooOo0o();
        while (true) {
            C7750eyd3OXAZgV OooOOo0 = OooOo0o.OooOOo0();
            if (OooOOo0 == null) {
                break;
            }
            OooOo0o = OooOOo0;
        }
        int OooO0O0 = eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB();
        if (OooO0O0 == 0 || OooOo0o.cWbN6pumKk() - OooOo0o.OooO0O0() < OooO0O0) {
            return false;
        }
        C3607eyd3OXAZgV.Oooo0oO(OooOo0o, eyd3oxazgv, OooO0O0);
        if (OooOo0o() == OooOo0o) {
            this.headEndExclusive = OooOo0o.OooO0O0();
            return true;
        }
        o00000o0(this.tailRemaining + ((long) OooO0O0));
        return true;
    }

    public final void o0000oO(C7750eyd3OXAZgV eyd3oxazgv) {
        this._head = eyd3oxazgv;
        this.headMemory = eyd3oxazgv.SJowARcXwM();
        this.headPosition = eyd3oxazgv.OyIbF7L6XB();
        this.headEndExclusive = eyd3oxazgv.OooO0O0();
    }

    public final void o000oOoO() {
        if (!this.noMoreChunksAvailable) {
            this.noMoreChunksAvailable = true;
        }
    }

    public final C7750eyd3OXAZgV o00ooo(int i) {
        return o0OOO0o(i, OooOo0o());
    }

    public final void o0O0O00(C7750eyd3OXAZgV eyd3oxazgv) {
        C7750eyd3OXAZgV OooOOOO = eyd3oxazgv.OooOOOO();
        if (OooOOOO == null) {
            OooOOOO = C7750eyd3OXAZgV.Empty;
        }
        o0000oO(OooOOOO);
        o00000o0(this.tailRemaining - ((long) (OooOOOO.OooO0O0() - OooOOOO.OyIbF7L6XB())));
        eyd3oxazgv.OooOo00(this.pool);
    }

    public final C7750eyd3OXAZgV o0OOO0o(int i, C7750eyd3OXAZgV eyd3oxazgv) {
        while (true) {
            int i2 = this.headEndExclusive - this.headPosition;
            if (i2 >= i) {
                return eyd3oxazgv;
            }
            C7750eyd3OXAZgV OooOOo0 = eyd3oxazgv.OooOOo0();
            if (OooOOo0 == null) {
                if (!this.noMoreChunksAvailable) {
                    this.noMoreChunksAvailable = true;
                }
                return null;
            } else if (i2 == 0) {
                if (eyd3oxazgv != C7750eyd3OXAZgV.Empty) {
                    o0O0O00(eyd3oxazgv);
                }
                eyd3oxazgv = OooOOo0;
            } else {
                int Oooo0oO = C3607eyd3OXAZgV.Oooo0oO(eyd3oxazgv, OooOOo0, i - i2);
                this.headEndExclusive = eyd3oxazgv.OooO0O0();
                o00000o0(this.tailRemaining - ((long) Oooo0oO));
                if (OooOOo0.OooO0O0() > OooOOo0.OyIbF7L6XB()) {
                    OooOOo0.OooO0oO(Oooo0oO);
                } else {
                    eyd3oxazgv.OooOo0((C7750eyd3OXAZgV) null);
                    eyd3oxazgv.OooOo0(OooOOo0.OooOOOO());
                    OooOOo0.OooOo00(this.pool);
                }
                if (eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB() >= i) {
                    return eyd3oxazgv;
                }
                if (i > 8) {
                    throw new IllegalStateException(OooOOO0.SJowARcXwM("minSize of ", i, " is too big (should be less than 8)"));
                }
            }
        }
    }

    public final byte readByte() {
        int i = this.headPosition;
        int i2 = i + 1;
        int i3 = this.headEndExclusive;
        if (i2 < i3) {
            this.headPosition = i2;
            return this.headMemory.get(i);
        } else if (i < i3) {
            byte b2 = this.headMemory.get(i);
            this.headPosition = i;
            C7750eyd3OXAZgV eyd3oxazgv = this._head;
            eyd3oxazgv.DxDJysLV5r(i);
            OooO0oo(eyd3oxazgv);
            return b2;
        } else {
            C7750eyd3OXAZgV OoooOoO = OoooOoO();
            if (OoooOoO != null) {
                byte OooO0OO = OoooOoO.OooO0OO();
                C7747DxDJysLV5r.HISPj7KHQ7(this, OoooOoO);
                return OooO0OO;
            }
            C9591OooOO0o.OooOooO(1);
            throw null;
        }
    }

    public final void release() {
        C7750eyd3OXAZgV OooOo0o = OooOo0o();
        C7750eyd3OXAZgV OooOOO0 = C7750eyd3OXAZgV.Empty;
        if (OooOo0o != OooOOO0) {
            o0000oO(OooOOO0);
            o00000o0(0);
            BsUTWEAMAI bsUTWEAMAI = this.pool;
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
            while (OooOo0o != null) {
                C7750eyd3OXAZgV OooOOOO = OooOo0o.OooOOOO();
                OooOo0o.OooOo00(bsUTWEAMAI);
                OooOo0o = OooOOOO;
            }
        }
    }
}
