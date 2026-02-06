package androidx.datastore.preferences.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1745o00oO0O;

public final class cWbN6pumKk extends C1681OooO0oo {
    private final long address;
    private final ByteBuffer buffer;
    private int bufferSizeAfterLimit;
    private int currentLimit = Integer.MAX_VALUE;
    private boolean enableAliasing;
    private final boolean immutable;
    private int lastTag;
    private long limit;
    private long pos;
    private long startPos;

    public cWbN6pumKk(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        long Wja3o2vx62 = C1745o00oO0O.Wja3o2vx62(byteBuffer);
        this.address = Wja3o2vx62;
        this.limit = ((long) byteBuffer.limit()) + Wja3o2vx62;
        long position = Wja3o2vx62 + ((long) byteBuffer.position());
        this.pos = position;
        this.startPos = position;
        this.immutable = true;
    }

    public final boolean BsUTWEAMAI() {
        return this.pos == this.limit;
    }

    public final int DxDJysLV5r() {
        return (int) (this.pos - this.startPos);
    }

    public final void HISPj7KHQ7(int i) {
        if (this.lastTag != i) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final int OooO() {
        return OooOo00();
    }

    public final ByteString OooO00o() {
        int OooOo0O = OooOo0O();
        if (OooOo0O > 0) {
            long j = this.limit;
            long j2 = this.pos;
            if (OooOo0O <= ((int) (j - j2))) {
                if (!this.immutable || !this.enableAliasing) {
                    byte[] bArr = new byte[OooOo0O];
                    long j3 = (long) OooOo0O;
                    C1745o00oO0O.cWbN6pumKk(j2, bArr, 0, j3);
                    this.pos += j3;
                    return ByteString.wrap(bArr);
                }
                long j4 = (long) OooOo0O;
                long j5 = j2 + j4;
                int position = this.buffer.position();
                int limit2 = this.buffer.limit();
                ByteBuffer byteBuffer = this.buffer;
                try {
                    byteBuffer.position((int) (j2 - this.address));
                    byteBuffer.limit((int) (j5 - this.address));
                    ByteBuffer slice = this.buffer.slice();
                    byteBuffer.position(position);
                    byteBuffer.limit(limit2);
                    this.pos += j4;
                    return ByteString.wrap(slice);
                } catch (IllegalArgumentException e) {
                    InvalidProtocolBufferException truncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                    truncatedMessage.initCause(e);
                    throw truncatedMessage;
                } catch (Throwable th) {
                    byteBuffer.position(position);
                    byteBuffer.limit(limit2);
                    throw th;
                }
            }
        }
        if (OooOo0O == 0) {
            return ByteString.EMPTY;
        }
        if (OooOo0O < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final double OooO0O0() {
        return Double.longBitsToDouble(OooOo0());
    }

    public final int OooO0OO() {
        return OooOo0O();
    }

    public final int OooO0Oo() {
        return OooOo00();
    }

    public final float OooO0o() {
        return Float.intBitsToFloat(OooOo00());
    }

    public final long OooO0o0() {
        return OooOo0();
    }

    public final int OooO0oO() {
        return OooOo0O();
    }

    public final long OooO0oo() {
        return OooOo0o();
    }

    public final long OooOO0() {
        return OooOo0();
    }

    public final int OooOO0O() {
        return C1681OooO0oo.Wja3o2vx62(OooOo0O());
    }

    public final long OooOO0o() {
        return C1681OooO0oo.eyd3OXAZgV(OooOo0o());
    }

    public final String OooOOO() {
        int OooOo0O = OooOo0O();
        if (OooOo0O > 0) {
            long j = this.limit;
            long j2 = this.pos;
            if (OooOo0O <= ((int) (j - j2))) {
                String eyd3OXAZgV = C0359OooOOo0.eyd3OXAZgV(this.buffer, (int) (j2 - this.address), OooOo0O);
                this.pos += (long) OooOo0O;
                return eyd3OXAZgV;
            }
        }
        if (OooOo0O == 0) {
            return "";
        }
        if (OooOo0O <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final String OooOOO0() {
        int OooOo0O = OooOo0O();
        if (OooOo0O > 0) {
            long j = this.limit;
            long j2 = this.pos;
            if (OooOo0O <= ((int) (j - j2))) {
                byte[] bArr = new byte[OooOo0O];
                long j3 = (long) OooOo0O;
                C1745o00oO0O.cWbN6pumKk(j2, bArr, 0, j3);
                String str = new String(bArr, C1703OooOooo.HISPj7KHQ7);
                this.pos += j3;
                return str;
            }
        }
        if (OooOo0O == 0) {
            return "";
        }
        if (OooOo0O < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final int OooOOOO() {
        if (BsUTWEAMAI()) {
            this.lastTag = 0;
            return 0;
        }
        int OooOo0O = OooOo0O();
        this.lastTag = OooOo0O;
        if ((OooOo0O >>> 3) != 0) {
            return OooOo0O;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public final int OooOOOo() {
        return OooOo0O();
    }

    public final boolean OooOOo(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (((int) (this.limit - this.pos)) >= 10) {
                while (i3 < 10) {
                    long j = this.pos;
                    this.pos = j + 1;
                    if (C1745o00oO0O.OooO00o(j) < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i3 < 10) {
                long j2 = this.pos;
                if (j2 != this.limit) {
                    this.pos = j2 + 1;
                    if (C1745o00oO0O.OooO00o(j2) < 0) {
                        i3++;
                    }
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
            return true;
        } else if (i2 == 1) {
            OooOoO(8);
            return true;
        } else if (i2 == 2) {
            OooOoO(OooOo0O());
            return true;
        } else if (i2 == 3) {
            OooOOoo();
            HISPj7KHQ7(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                OooOoO(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final long OooOOo0() {
        return OooOo0o();
    }

    public final long OooOo() {
        long j = 0;
        int i = 0;
        while (i < 64) {
            long j2 = this.pos;
            if (j2 != this.limit) {
                this.pos = 1 + j2;
                byte OooO00o = C1745o00oO0O.OooO00o(j2);
                j |= ((long) (OooO00o & Byte.MAX_VALUE)) << i;
                if ((OooO00o & 128) == 0) {
                    return j;
                }
                i += 7;
            } else {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final long OooOo0() {
        long j = this.pos;
        if (this.limit - j >= 8) {
            this.pos = 8 + j;
            return ((((long) C1745o00oO0O.OooO00o(j + 7)) & 255) << 56) | (((long) C1745o00oO0O.OooO00o(j)) & 255) | ((((long) C1745o00oO0O.OooO00o(1 + j)) & 255) << 8) | ((((long) C1745o00oO0O.OooO00o(2 + j)) & 255) << 16) | ((((long) C1745o00oO0O.OooO00o(3 + j)) & 255) << 24) | ((((long) C1745o00oO0O.OooO00o(4 + j)) & 255) << 32) | ((((long) C1745o00oO0O.OooO00o(5 + j)) & 255) << 40) | ((((long) C1745o00oO0O.OooO00o(6 + j)) & 255) << 48);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final int OooOo00() {
        long j = this.pos;
        if (this.limit - j >= 4) {
            this.pos = 4 + j;
            return ((C1745o00oO0O.OooO00o(j + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (C1745o00oO0O.OooO00o(j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((C1745o00oO0O.OooO00o(1 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((C1745o00oO0O.OooO00o(2 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008c, code lost:
        if (oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3) < 0) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooOo0O() {
        /*
            r9 = this;
            long r0 = r9.pos
            long r2 = r9.limit
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L_0x000a
            goto L_0x008e
        L_0x000a:
            r2 = 1
            long r2 = r2 + r0
            byte r4 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r0)
            if (r4 < 0) goto L_0x0016
            r9.pos = r2
            return r4
        L_0x0016:
            long r5 = r9.limit
            long r5 = r5 - r2
            r7 = 9
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L_0x0021
            goto L_0x008e
        L_0x0021:
            r5 = 2
            long r5 = r5 + r0
            byte r2 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r4
            if (r2 >= 0) goto L_0x0031
            r0 = r2 ^ -128(0xffffffffffffff80, float:NaN)
            goto L_0x0098
        L_0x0031:
            r3 = 3
            long r3 = r3 + r0
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r5)
            int r5 = r5 << 14
            r2 = r2 ^ r5
            if (r2 < 0) goto L_0x0041
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L_0x003f:
            r5 = r3
            goto L_0x0098
        L_0x0041:
            r5 = 4
            long r5 = r5 + r0
            byte r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L_0x0052
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L_0x0098
        L_0x0052:
            r3 = 5
            long r3 = r3 + r0
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r5)
            int r6 = r5 << 28
            r2 = r2 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r6
            if (r5 >= 0) goto L_0x0096
            r5 = 6
            long r5 = r5 + r0
            byte r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r3 >= 0) goto L_0x0094
            r3 = 7
            long r3 = r3 + r0
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r5)
            if (r5 >= 0) goto L_0x0096
            r5 = 8
            long r5 = r5 + r0
            byte r3 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r3 >= 0) goto L_0x0094
            long r3 = r0 + r7
            byte r5 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r5)
            if (r5 >= 0) goto L_0x0096
            r5 = 10
            long r5 = r5 + r0
            byte r0 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooO00o(r3)
            if (r0 >= 0) goto L_0x0094
        L_0x008e:
            long r0 = r9.OooOo()
            int r0 = (int) r0
            return r0
        L_0x0094:
            r0 = r2
            goto L_0x0098
        L_0x0096:
            r0 = r2
            goto L_0x003f
        L_0x0098:
            r9.pos = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.cWbN6pumKk.OooOo0O():int");
    }

    public final long OooOo0o() {
        long j;
        long j2;
        long j3;
        byte b2;
        long j4 = this.pos;
        if (this.limit != j4) {
            long j5 = 1 + j4;
            byte OooO00o = C1745o00oO0O.OooO00o(j4);
            if (OooO00o >= 0) {
                this.pos = j5;
                return (long) OooO00o;
            } else if (this.limit - j5 >= 9) {
                long j6 = 2 + j4;
                byte OooO00o2 = (C1745o00oO0O.OooO00o(j5) << 7) ^ OooO00o;
                if (OooO00o2 < 0) {
                    b2 = OooO00o2 ^ Byte.MIN_VALUE;
                } else {
                    long j7 = 3 + j4;
                    byte OooO00o3 = OooO00o2 ^ (C1745o00oO0O.OooO00o(j6) << 14);
                    if (OooO00o3 >= 0) {
                        j = (long) (OooO00o3 ^ 16256);
                        j6 = j7;
                    } else {
                        j6 = 4 + j4;
                        byte OooO00o4 = OooO00o3 ^ (C1745o00oO0O.OooO00o(j7) << 21);
                        if (OooO00o4 < 0) {
                            b2 = -2080896 ^ OooO00o4;
                        } else {
                            long j8 = 5 + j4;
                            long OooO00o5 = ((long) OooO00o4) ^ (((long) C1745o00oO0O.OooO00o(j6)) << 28);
                            if (OooO00o5 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j9 = 6 + j4;
                                long OooO00o6 = OooO00o5 ^ (((long) C1745o00oO0O.OooO00o(j8)) << 35);
                                if (OooO00o6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j8 = 7 + j4;
                                    OooO00o5 = OooO00o6 ^ (((long) C1745o00oO0O.OooO00o(j9)) << 42);
                                    if (OooO00o5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j9 = 8 + j4;
                                        OooO00o6 = OooO00o5 ^ (((long) C1745o00oO0O.OooO00o(j8)) << 49);
                                        if (OooO00o6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j10 = j4 + 9;
                                            long OooO00o7 = (OooO00o6 ^ (((long) C1745o00oO0O.OooO00o(j9)) << 56)) ^ 71499008037633920L;
                                            if (OooO00o7 < 0) {
                                                long j11 = j4 + 10;
                                                if (((long) C1745o00oO0O.OooO00o(j10)) >= 0) {
                                                    j6 = j11;
                                                    j = OooO00o7;
                                                }
                                            } else {
                                                j = OooO00o7;
                                                j6 = j10;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ OooO00o6;
                                j6 = j9;
                            }
                            j = j3 ^ OooO00o5;
                            j6 = j8;
                        }
                    }
                    this.pos = j6;
                    return j;
                }
                j = (long) b2;
                this.pos = j6;
                return j;
            }
        }
        return OooOo();
    }

    public final void OooOoO(int i) {
        if (i >= 0) {
            long j = this.limit;
            long j2 = this.pos;
            if (i <= ((int) (j - j2))) {
                this.pos = j2 + ((long) i);
                return;
            }
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final void OooOoO0() {
        long j = this.limit + ((long) this.bufferSizeAfterLimit);
        this.limit = j;
        int i = (int) (j - this.startPos);
        int i2 = this.currentLimit;
        if (i > i2) {
            int i3 = i - i2;
            this.bufferSizeAfterLimit = i3;
            this.limit = j - ((long) i3);
            return;
        }
        this.bufferSizeAfterLimit = 0;
    }

    public final boolean OyIbF7L6XB() {
        return OooOo0o() != 0;
    }

    public final int SJowARcXwM(int i) {
        if (i >= 0) {
            int DxDJysLV5r = DxDJysLV5r() + i;
            int i2 = this.currentLimit;
            if (DxDJysLV5r <= i2) {
                this.currentLimit = DxDJysLV5r;
                OooOoO0();
                return i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public final void cWbN6pumKk(int i) {
        this.currentLimit = i;
        OooOoO0();
    }
}
