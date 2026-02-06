package oOOO0O0O.oO0O0ooO;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import io.ktor.utils.io.core.internal.HISPj7KHQ7;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O0ooO.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C7743SJowARcXwM implements Appendable, Closeable {
    @Nullable
    private C7750eyd3OXAZgV _head;
    @Nullable
    private C7750eyd3OXAZgV _tail;
    private int chainedSize;
    @NotNull
    private final BsUTWEAMAI pool;
    private int tailEndExclusive;
    private int tailInitialPosition;
    @NotNull
    private ByteBuffer tailMemory = C9763eyd3OXAZgV.Empty;
    private int tailPosition;

    public C7743SJowARcXwM(BsUTWEAMAI bsUTWEAMAI) {
        this.pool = bsUTWEAMAI;
    }

    public final void DxDJysLV5r(char c) {
        int i = this.tailPosition;
        int i2 = 4;
        if (this.tailEndExclusive - i >= 3) {
            ByteBuffer byteBuffer = this.tailMemory;
            if (c >= 0 && c < 128) {
                byteBuffer.put(i, (byte) c);
                i2 = 1;
            } else if (128 <= c && c < 2048) {
                byteBuffer.put(i, (byte) (((c >> 6) & 31) | PsExtractor.AUDIO_STREAM));
                byteBuffer.put(i + 1, (byte) ((c & '?') | 128));
                i2 = 2;
            } else if (2048 <= c && c < 0) {
                byteBuffer.put(i, (byte) (((c >> 12) & 15) | 224));
                byteBuffer.put(i + 1, (byte) (((c >> 6) & 63) | 128));
                byteBuffer.put(i + 2, (byte) ((c & '?') | 128));
                i2 = 3;
            } else if (0 > c || c >= 0) {
                HISPj7KHQ7.eyd3OXAZgV(c);
                throw null;
            } else {
                byteBuffer.put(i, (byte) (((c >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                byteBuffer.put(i + 1, (byte) (((c >> 12) & 63) | 128));
                byteBuffer.put(i + 2, (byte) (((c >> 6) & 63) | 128));
                byteBuffer.put(i + 3, (byte) ((c & '?') | 128));
            }
            this.tailPosition = i + i2;
            return;
        }
        C7750eyd3OXAZgV Oooo000 = Oooo000(3);
        try {
            ByteBuffer SJowARcXwM = Oooo000.SJowARcXwM();
            int OooO0O0 = Oooo000.OooO0O0();
            if (c >= 0 && c < 128) {
                SJowARcXwM.put(OooO0O0, (byte) c);
                i2 = 1;
            } else if (128 <= c && c < 2048) {
                SJowARcXwM.put(OooO0O0, (byte) (((c >> 6) & 31) | PsExtractor.AUDIO_STREAM));
                SJowARcXwM.put(OooO0O0 + 1, (byte) ((c & '?') | 128));
                i2 = 2;
            } else if (2048 <= c && c < 0) {
                SJowARcXwM.put(OooO0O0, (byte) (((c >> 12) & 15) | 224));
                SJowARcXwM.put(OooO0O0 + 1, (byte) (((c >> 6) & 63) | 128));
                SJowARcXwM.put(OooO0O0 + 2, (byte) ((c & '?') | 128));
                i2 = 3;
            } else if (0 > c || c >= 0) {
                HISPj7KHQ7.eyd3OXAZgV(c);
                throw null;
            } else {
                SJowARcXwM.put(OooO0O0, (byte) (((c >> 18) & 7) | PsExtractor.VIDEO_STREAM_MASK));
                SJowARcXwM.put(OooO0O0 + 1, (byte) (((c >> 12) & 63) | 128));
                SJowARcXwM.put(OooO0O0 + 2, (byte) (((c >> 6) & 63) | 128));
                SJowARcXwM.put(OooO0O0 + 3, (byte) ((c & '?') | 128));
            }
            Oooo000.HISPj7KHQ7(i2);
            if (i2 >= 0) {
                eyd3OXAZgV();
                return;
            }
            throw new IllegalStateException("The returned value shouldn't be negative".toString());
        } catch (Throwable th) {
            eyd3OXAZgV();
            throw th;
        }
    }

    public final void OooO0O0(C7750eyd3OXAZgV eyd3oxazgv, C7750eyd3OXAZgV eyd3oxazgv2, int i) {
        C7750eyd3OXAZgV eyd3oxazgv3 = this._tail;
        if (eyd3oxazgv3 == null) {
            this._head = eyd3oxazgv;
            this.chainedSize = 0;
        } else {
            eyd3oxazgv3.OooOo0(eyd3oxazgv);
            int i2 = this.tailPosition;
            eyd3oxazgv3.Wja3o2vx62(i2);
            this.chainedSize = (i2 - this.tailInitialPosition) + this.chainedSize;
        }
        this._tail = eyd3oxazgv2;
        this.chainedSize += i;
        this.tailMemory = eyd3oxazgv2.SJowARcXwM();
        this.tailPosition = eyd3oxazgv2.OooO0O0();
        this.tailInitialPosition = eyd3oxazgv2.OyIbF7L6XB();
        this.tailEndExclusive = eyd3oxazgv2.cWbN6pumKk();
    }

    public final void OooO0oo(C7750eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv.OooOOo0() == null) {
            OooO0O0(eyd3oxazgv, eyd3oxazgv, 0);
            return;
        }
        throw new IllegalStateException("It should be a single buffer chunk.".toString());
    }

    public final BsUTWEAMAI OooOOO() {
        return this.pool;
    }

    public final int OooOOOo() {
        return this.tailEndExclusive;
    }

    public final ByteBuffer OooOOoo() {
        return this.tailMemory;
    }

    public final int OooOo0o() {
        return this.tailPosition;
    }

    public final int OooOoOO() {
        return (this.tailPosition - this.tailInitialPosition) + this.chainedSize;
    }

    public final C7750eyd3OXAZgV Oooo000(int i) {
        C7750eyd3OXAZgV eyd3oxazgv;
        int i2 = this.tailEndExclusive;
        int i3 = this.tailPosition;
        if (i2 - i3 < i || (eyd3oxazgv = this._tail) == null) {
            C7750eyd3OXAZgV eyd3oxazgv2 = (C7750eyd3OXAZgV) this.pool.OooooO0();
            eyd3oxazgv2.OooO0o();
            OooO0oo(eyd3oxazgv2);
            return eyd3oxazgv2;
        }
        eyd3oxazgv.Wja3o2vx62(i3);
        return eyd3oxazgv;
    }

    public final void Oooo00O(int i) {
        this.tailPosition = i;
    }

    public final void Oooo0o(byte b2) {
        int i = this.tailPosition;
        if (i < this.tailEndExclusive) {
            this.tailPosition = i + 1;
            this.tailMemory.put(i, b2);
            return;
        }
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) this.pool.OooooO0();
        eyd3oxazgv.OooO0o();
        OooO0oo(eyd3oxazgv);
        eyd3oxazgv.OooOO0o(b2);
        this.tailPosition++;
    }

    public final C7750eyd3OXAZgV Oooo0o0() {
        C7750eyd3OXAZgV eyd3oxazgv = this._head;
        if (eyd3oxazgv == null) {
            return null;
        }
        C7750eyd3OXAZgV eyd3oxazgv2 = this._tail;
        if (eyd3oxazgv2 != null) {
            eyd3oxazgv2.Wja3o2vx62(this.tailPosition);
        }
        this._head = null;
        this._tail = null;
        this.tailPosition = 0;
        this.tailEndExclusive = 0;
        this.tailInitialPosition = 0;
        this.chainedSize = 0;
        this.tailMemory = C9763eyd3OXAZgV.Empty;
        return eyd3oxazgv;
    }

    public final void OoooO00(C7750eyd3OXAZgV eyd3oxazgv) {
        C7750eyd3OXAZgV eyd3oxazgv2 = this._tail;
        if (eyd3oxazgv2 == null) {
            OyIbF7L6XB(eyd3oxazgv);
        } else {
            o0OOO0o(eyd3oxazgv2, eyd3oxazgv, this.pool);
        }
    }

    public final void OoooOoO(C7737BsUTWEAMAI bsUTWEAMAI, int i) {
        int OyIbF7L6XB;
        int OooO0O0;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, TtmlNode.TAG_P);
        while (i > 0) {
            int OooOoOO = bsUTWEAMAI.OooOoOO() - bsUTWEAMAI.Oooo00O();
            if (OooOoOO <= i) {
                i -= OooOoOO;
                C7750eyd3OXAZgV o0000O0 = bsUTWEAMAI.o0000O0();
                if (o0000O0 != null) {
                    OooO0oo(o0000O0);
                } else {
                    throw new EOFException("Unexpected end of packet");
                }
            } else {
                C7750eyd3OXAZgV OoooOoO = bsUTWEAMAI.OoooOoO();
                if (OoooOoO != null) {
                    int OyIbF7L6XB2 = OoooOoO.OyIbF7L6XB();
                    try {
                        C8368OooOo0o.OoooooO(this, OoooOoO, i);
                        if (OyIbF7L6XB < OyIbF7L6XB2) {
                            throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                        } else if (OyIbF7L6XB != OooO0O0) {
                            bsUTWEAMAI.o000000(OyIbF7L6XB);
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        OyIbF7L6XB = OoooOoO.OyIbF7L6XB();
                        if (OyIbF7L6XB >= OyIbF7L6XB2) {
                            if (OyIbF7L6XB == OoooOoO.OooO0O0()) {
                                bsUTWEAMAI.OooO0oo(OoooOoO);
                            } else {
                                bsUTWEAMAI.o000000(OyIbF7L6XB);
                            }
                            throw th;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                } else {
                    C9591OooOO0o.OooOooO(1);
                    throw null;
                }
            }
        }
    }

    public final void OyIbF7L6XB(C7750eyd3OXAZgV eyd3oxazgv) {
        C7750eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        while (true) {
            C7750eyd3OXAZgV OooOOo0 = eyd3oxazgv2.OooOOo0();
            if (OooOOo0 == null) {
                break;
            }
            eyd3oxazgv2 = OooOOo0;
        }
        long OooOo = C8252OooO0OO.OooOo(eyd3oxazgv) - ((long) (eyd3oxazgv2.OooO0O0() - eyd3oxazgv2.OyIbF7L6XB()));
        if (OooOo < 2147483647L) {
            OooO0O0(eyd3oxazgv, eyd3oxazgv2, (int) OooOo);
        } else {
            C7747DxDJysLV5r.Wja3o2vx62(OooOo, "total size increase");
            throw null;
        }
    }

    public final void Wja3o2vx62() {
        C7750eyd3OXAZgV eyd3oxazgv = this._head;
        if (eyd3oxazgv == null) {
            eyd3oxazgv = C7750eyd3OXAZgV.Empty;
        }
        if (eyd3oxazgv == C7750eyd3OXAZgV.Empty) {
            return;
        }
        if (eyd3oxazgv.OooOOo0() == null) {
            eyd3oxazgv.OooOO0();
            eyd3oxazgv.OooO0o();
            int OooO0O0 = eyd3oxazgv.OooO0O0();
            this.tailPosition = OooO0O0;
            this.tailInitialPosition = OooO0O0;
            this.tailEndExclusive = eyd3oxazgv.cWbN6pumKk();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public final void close() {
        /*
            r5 = this;
            java.lang.String r0 = "pool"
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r1 = r5.Oooo0o0()
            if (r1 != 0) goto L_0x0009
            goto L_0x0029
        L_0x0009:
            r2 = r1
        L_0x000a:
            java.nio.ByteBuffer r3 = r2.SJowARcXwM()     // Catch:{ all -> 0x002a }
            java.lang.String r4 = "source"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)     // Catch:{ all -> 0x002a }
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r2 = r2.OooOOo0()     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x000a
            oOOO0O0O.oO0OO00.BsUTWEAMAI r2 = r5.pool
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
        L_0x001e:
            if (r1 == 0) goto L_0x0029
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = r1.OooOOOO()
            r1.OooOo00(r2)
            r1 = r0
            goto L_0x001e
        L_0x0029:
            return
        L_0x002a:
            r2 = move-exception
            oOOO0O0O.oO0OO00.BsUTWEAMAI r3 = r5.pool
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
        L_0x0030:
            if (r1 == 0) goto L_0x003b
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = r1.OooOOOO()
            r1.OooOo00(r3)
            r1 = r0
            goto L_0x0030
        L_0x003b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0ooO.C7743SJowARcXwM.close():void");
    }

    public final void eyd3OXAZgV() {
        C7750eyd3OXAZgV eyd3oxazgv = this._tail;
        if (eyd3oxazgv != null) {
            this.tailPosition = eyd3oxazgv.OooO0O0();
        }
    }

    public final void o000oOoO(C7737BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "packet");
        C7750eyd3OXAZgV OooOo0o = bsUTWEAMAI.OooOo0o();
        C7750eyd3OXAZgV OooOOO0 = C7750eyd3OXAZgV.Empty;
        if (OooOo0o == OooOOO0) {
            OooOo0o = null;
        } else {
            bsUTWEAMAI.o0000oO(OooOOO0);
            bsUTWEAMAI.o00000o0(0);
        }
        if (OooOo0o == null) {
            bsUTWEAMAI.release();
            return;
        }
        C7750eyd3OXAZgV eyd3oxazgv = this._tail;
        if (eyd3oxazgv == null) {
            OyIbF7L6XB(OooOo0o);
        } else {
            o0OOO0o(eyd3oxazgv, OooOo0o, bsUTWEAMAI.Oooo0o0());
        }
    }

    public final void o00ooo(C7737BsUTWEAMAI bsUTWEAMAI, long j) {
        int OyIbF7L6XB;
        int OooO0O0;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, TtmlNode.TAG_P);
        while (j > 0) {
            long OooOoOO = (long) (bsUTWEAMAI.OooOoOO() - bsUTWEAMAI.Oooo00O());
            if (OooOoOO <= j) {
                j -= OooOoOO;
                C7750eyd3OXAZgV o0000O0 = bsUTWEAMAI.o0000O0();
                if (o0000O0 != null) {
                    OooO0oo(o0000O0);
                } else {
                    throw new EOFException("Unexpected end of packet");
                }
            } else {
                C7750eyd3OXAZgV OoooOoO = bsUTWEAMAI.OoooOoO();
                if (OoooOoO != null) {
                    int OyIbF7L6XB2 = OoooOoO.OyIbF7L6XB();
                    try {
                        C8368OooOo0o.OoooooO(this, OoooOoO, (int) j);
                        if (OyIbF7L6XB < OyIbF7L6XB2) {
                            throw new IllegalStateException("Buffer's position shouldn't be rewinded");
                        } else if (OyIbF7L6XB != OooO0O0) {
                            bsUTWEAMAI.o000000(OyIbF7L6XB);
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        OyIbF7L6XB = OoooOoO.OyIbF7L6XB();
                        if (OyIbF7L6XB >= OyIbF7L6XB2) {
                            if (OyIbF7L6XB == OoooOoO.OooO0O0()) {
                                bsUTWEAMAI.OooO0oo(OoooOoO);
                            } else {
                                bsUTWEAMAI.o000000(OyIbF7L6XB);
                            }
                            throw th;
                        }
                        IllegalStateException illegalStateException = new IllegalStateException("Buffer's position shouldn't be rewinded");
                    }
                } else {
                    C9591OooOO0o.OooOooO(1);
                    throw null;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
        if (r1 <= ((r8.cWbN6pumKk() - r8.OooO0O0()) + (r8.R7N8DF4OVS() - r8.cWbN6pumKk()))) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0OOO0o(oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r8, oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r9, oOOO0O0O.oO0OO00.BsUTWEAMAI r10) {
        /*
            r7 = this;
            int r0 = r7.tailPosition
            r8.Wja3o2vx62(r0)
            int r0 = r8.OooO0O0()
            int r1 = r8.OyIbF7L6XB()
            int r0 = r0 - r1
            int r1 = r9.OooO0O0()
            int r2 = r9.OyIbF7L6XB()
            int r1 = r1 - r2
            int r2 = oOOO0O0O.oO0O0ooO.C7741OyIbF7L6XB.HISPj7KHQ7()
            r3 = -1
            if (r1 >= r2) goto L_0x0034
            int r4 = r8.R7N8DF4OVS()
            int r5 = r8.cWbN6pumKk()
            int r4 = r4 - r5
            int r5 = r8.cWbN6pumKk()
            int r6 = r8.OooO0O0()
            int r5 = r5 - r6
            int r5 = r5 + r4
            if (r1 > r5) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r1 = r3
        L_0x0035:
            if (r0 >= r2) goto L_0x0045
            int r2 = r9.OooO00o()
            if (r0 > r2) goto L_0x0045
            int r2 = r9.OooOOoo()
            r4 = 1
            if (r2 != r4) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r0 = r3
        L_0x0046:
            if (r1 != r3) goto L_0x004f
            if (r0 != r3) goto L_0x004f
            r7.OyIbF7L6XB(r9)
            goto L_0x00ed
        L_0x004f:
            if (r0 == r3) goto L_0x00c8
            if (r1 > r0) goto L_0x0055
            goto L_0x00c8
        L_0x0055:
            if (r1 == r3) goto L_0x0068
            if (r0 >= r1) goto L_0x005a
            goto L_0x0068
        L_0x005a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "prep = "
            java.lang.String r10 = ", app = "
            java.lang.String r9 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.eyd3OXAZgV(r0, r1, r9, r10)
            r8.<init>(r9)
            throw r8
        L_0x0068:
            int r10 = r8.OooO0O0()
            int r0 = r8.OyIbF7L6XB()
            int r10 = r10 - r0
            int r0 = r9.OyIbF7L6XB()
            if (r0 < r10) goto L_0x00c0
            int r0 = r0 - r10
            java.nio.ByteBuffer r1 = r8.SJowARcXwM()
            java.nio.ByteBuffer r2 = r9.SJowARcXwM()
            int r3 = r8.OyIbF7L6XB()
            oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.eyd3OXAZgV(r1, r2, r3, r10, r0)
            r8.eyd3OXAZgV(r10)
            r9.OooO0o0(r0)
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r10 = r7._head
            if (r10 == 0) goto L_0x00b4
            if (r10 != r8) goto L_0x0096
            r7._head = r9
            goto L_0x00a4
        L_0x0096:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = r10.OooOOo0()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            if (r0 == r8) goto L_0x00a1
            r10 = r0
            goto L_0x0096
        L_0x00a1:
            r10.OooOo0(r9)
        L_0x00a4:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r10 = r7.pool
            r8.OooOo00(r10)
        L_0x00a9:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r8 = r9.OooOOo0()
            if (r8 != 0) goto L_0x00b2
            r7._tail = r9
            goto L_0x00ed
        L_0x00b2:
            r9 = r8
            goto L_0x00a9
        L_0x00b4:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "head should't be null since it is already handled in the fast-path"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x00c0:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Not enough space in the beginning to prepend bytes"
            r8.<init>(r9)
            throw r8
        L_0x00c8:
            int r0 = r8.cWbN6pumKk()
            int r1 = r8.OooO0O0()
            int r0 = r0 - r1
            int r1 = r8.R7N8DF4OVS()
            int r2 = r8.cWbN6pumKk()
            int r1 = r1 - r2
            int r1 = r1 + r0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0oO(r8, r9, r1)
            r7.eyd3OXAZgV()
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r8 = r9.OooOOOO()
            if (r8 == 0) goto L_0x00ea
            r7.OyIbF7L6XB(r8)
        L_0x00ea:
            r9.OooOo00(r10)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0ooO.C7743SJowARcXwM.o0OOO0o(oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oO0OO00.BsUTWEAMAI):void");
    }
}
