package androidx.datastore.preferences.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1703OooOooo;

public final class DxDJysLV5r extends C1681OooO0oo {
    private final byte[] buffer;
    private int bufferSizeAfterLimit;
    private int currentLimit = Integer.MAX_VALUE;
    private boolean enableAliasing;
    private final boolean immutable;
    private int lastTag;
    private int limit;
    private int pos;
    private int startPos;

    public DxDJysLV5r(byte[] bArr, int i, int i2, boolean z) {
        this.buffer = bArr;
        this.limit = i2 + i;
        this.pos = i;
        this.startPos = i;
        this.immutable = z;
    }

    public final boolean BsUTWEAMAI() {
        return this.pos == this.limit;
    }

    public final int DxDJysLV5r() {
        return this.pos - this.startPos;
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
        byte[] bArr;
        int OooOo0O = OooOo0O();
        if (OooOo0O > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (OooOo0O <= i - i2) {
                ByteString copyFrom = (!this.immutable || !this.enableAliasing) ? ByteString.copyFrom(this.buffer, i2, OooOo0O) : ByteString.wrap(this.buffer, i2, OooOo0O);
                this.pos += OooOo0O;
                return copyFrom;
            }
        }
        if (OooOo0O == 0) {
            return ByteString.EMPTY;
        }
        if (OooOo0O > 0) {
            int i3 = this.limit;
            int i4 = this.pos;
            if (OooOo0O <= i3 - i4) {
                int i5 = OooOo0O + i4;
                this.pos = i5;
                bArr = Arrays.copyOfRange(this.buffer, i4, i5);
                return ByteString.wrap(bArr);
            }
        }
        if (OooOo0O > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (OooOo0O == 0) {
            bArr = C1703OooOooo.Wja3o2vx62;
            return ByteString.wrap(bArr);
        } else {
            throw InvalidProtocolBufferException.negativeSize();
        }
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
            int i = this.limit;
            int i2 = this.pos;
            if (OooOo0O <= i - i2) {
                String DxDJysLV5r = C0359OooOOo0.DxDJysLV5r(this.buffer, i2, OooOo0O);
                this.pos += OooOo0O;
                return DxDJysLV5r;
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
            int i = this.limit;
            int i2 = this.pos;
            if (OooOo0O <= i - i2) {
                String str = new String(this.buffer, i2, OooOo0O, C1703OooOooo.HISPj7KHQ7);
                this.pos += OooOo0O;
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
            if (this.limit - this.pos >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.buffer;
                    int i4 = this.pos;
                    this.pos = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i3 < 10) {
                int i5 = this.pos;
                if (i5 != this.limit) {
                    byte[] bArr2 = this.buffer;
                    this.pos = i5 + 1;
                    if (bArr2[i5] < 0) {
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
            int i2 = this.pos;
            if (i2 != this.limit) {
                byte[] bArr = this.buffer;
                this.pos = i2 + 1;
                byte b2 = bArr[i2];
                j |= ((long) (b2 & Byte.MAX_VALUE)) << i;
                if ((b2 & 128) == 0) {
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
        int i = this.pos;
        if (this.limit - i >= 8) {
            byte[] bArr = this.buffer;
            this.pos = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final int OooOo00() {
        int i = this.pos;
        if (this.limit - i >= 4) {
            byte[] bArr = this.buffer;
            this.pos = i + 4;
            return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final int OooOo0O() {
        byte b2;
        byte b3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b4 = bArr[i];
            if (b4 >= 0) {
                this.pos = i3;
                return b4;
            } else if (i2 - i3 >= 9) {
                int i4 = i + 2;
                byte b5 = (bArr[i3] << 7) ^ b4;
                if (b5 < 0) {
                    b2 = b5 ^ Byte.MIN_VALUE;
                } else {
                    int i5 = i + 3;
                    byte b6 = (bArr[i4] << 14) ^ b5;
                    if (b6 >= 0) {
                        b3 = b6 ^ 16256;
                    } else {
                        int i6 = i + 4;
                        byte b7 = b6 ^ (bArr[i5] << 21);
                        if (b7 < 0) {
                            b2 = -2080896 ^ b7;
                        } else {
                            i5 = i + 5;
                            byte b8 = bArr[i6];
                            byte b9 = (b7 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                i6 = i + 6;
                                if (bArr[i5] < 0) {
                                    i5 = i + 7;
                                    if (bArr[i6] < 0) {
                                        i6 = i + 8;
                                        if (bArr[i5] < 0) {
                                            i5 = i + 9;
                                            if (bArr[i6] < 0) {
                                                int i7 = i + 10;
                                                if (bArr[i5] >= 0) {
                                                    byte b10 = b9;
                                                    i4 = i7;
                                                    b2 = b10;
                                                }
                                            }
                                        }
                                    }
                                }
                                b2 = b9;
                            }
                            b3 = b9;
                        }
                        i4 = i6;
                    }
                    i4 = i5;
                }
                this.pos = i4;
                return b2;
            }
        }
        return (int) OooOo();
    }

    public final long OooOo0o() {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.limit;
        if (i2 != i) {
            byte[] bArr = this.buffer;
            int i3 = i + 1;
            byte b2 = bArr[i];
            if (b2 >= 0) {
                this.pos = i3;
                return (long) b2;
            } else if (i2 - i3 >= 9) {
                int i4 = i + 2;
                byte b3 = (bArr[i3] << 7) ^ b2;
                if (b3 < 0) {
                    j = (long) (b3 ^ Byte.MIN_VALUE);
                } else {
                    int i5 = i + 3;
                    byte b4 = (bArr[i4] << 14) ^ b3;
                    if (b4 >= 0) {
                        j = (long) (b4 ^ 16256);
                        i4 = i5;
                    } else {
                        int i6 = i + 4;
                        byte b5 = b4 ^ (bArr[i5] << 21);
                        if (b5 < 0) {
                            i4 = i6;
                            j = (long) (-2080896 ^ b5);
                        } else {
                            long j4 = (long) b5;
                            int i7 = i + 5;
                            long j5 = j4 ^ (((long) bArr[i6]) << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i8 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i7]) << 35);
                                if (j6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i7 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i8]) << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j7 = (j6 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                int i9 = i + 10;
                                                if (((long) bArr[i4]) >= 0) {
                                                    i4 = i9;
                                                }
                                            }
                                            j = j7;
                                        }
                                    }
                                }
                                j = j6 ^ j2;
                                i4 = i8;
                            }
                            j = j5 ^ j3;
                        }
                    }
                }
                this.pos = i4;
                return j;
            }
        }
        return OooOo();
    }

    public final void OooOoO(int i) {
        if (i >= 0) {
            int i2 = this.limit;
            int i3 = this.pos;
            if (i <= i2 - i3) {
                this.pos = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final void OooOoO0() {
        int i = this.limit + this.bufferSizeAfterLimit;
        this.limit = i;
        int i2 = i - this.startPos;
        int i3 = this.currentLimit;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.bufferSizeAfterLimit = i4;
            this.limit = i - i4;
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
            if (DxDJysLV5r >= 0) {
                int i2 = this.currentLimit;
                if (DxDJysLV5r <= i2) {
                    this.currentLimit = DxDJysLV5r;
                    OooOoO0();
                    return i2;
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.parseFailure();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public final void cWbN6pumKk(int i) {
        this.currentLimit = i;
        OooOoO0();
    }
}
