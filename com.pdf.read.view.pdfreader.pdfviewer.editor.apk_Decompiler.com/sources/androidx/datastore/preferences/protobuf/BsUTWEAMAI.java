package androidx.datastore.preferences.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000oOoo.C1681OooO0oo;
import oOOO0O0O.o000oOoo.C1703OooOooo;
import oOOO0O0O.o000oOoo.C1745o00oO0O;

public final class BsUTWEAMAI extends C1681OooO0oo {
    private int bufferSizeAfterCurrentLimit;
    private long currentAddress;
    private ByteBuffer currentByteBuffer;
    private long currentByteBufferLimit;
    private long currentByteBufferPos;
    private long currentByteBufferStartPos;
    private int currentLimit = Integer.MAX_VALUE;
    private boolean enableAliasing;
    private final boolean immutable;
    private final Iterable<ByteBuffer> input;
    private final Iterator<ByteBuffer> iterator;
    private int lastTag;
    private int startOffset;
    private int totalBufferSize;
    private int totalBytesRead;

    public BsUTWEAMAI(List list, int i) {
        this.totalBufferSize = i;
        this.input = list;
        this.iterator = list.iterator();
        this.immutable = true;
        this.totalBytesRead = 0;
        this.startOffset = 0;
        if (i == 0) {
            this.currentByteBuffer = C1703OooOooo.eyd3OXAZgV;
            this.currentByteBufferPos = 0;
            this.currentByteBufferStartPos = 0;
            this.currentByteBufferLimit = 0;
            this.currentAddress = 0;
            return;
        }
        Oooo00O();
    }

    public final boolean BsUTWEAMAI() {
        return (((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos == ((long) this.totalBufferSize);
    }

    public final int DxDJysLV5r() {
        return (int) ((((long) (this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
    }

    public final void HISPj7KHQ7(int i) {
        if (this.lastTag != i) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final int OooO() {
        return OooOo();
    }

    public final ByteString OooO00o() {
        int OooOoO = OooOoO();
        if (OooOoO > 0) {
            long j = (long) OooOoO;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                if (!this.immutable || !this.enableAliasing) {
                    byte[] bArr = new byte[OooOoO];
                    C1745o00oO0O.cWbN6pumKk(j3, bArr, 0, j);
                    this.currentByteBufferPos += j;
                    return ByteString.wrap(bArr);
                }
                int i = (int) (j3 - this.currentAddress);
                ByteString wrap = ByteString.wrap(Oooo000(i, OooOoO + i));
                this.currentByteBufferPos += j;
                return wrap;
            }
        }
        if (OooOoO <= 0 || OooOoO > OooOooO()) {
            if (OooOoO == 0) {
                return ByteString.EMPTY;
            }
            if (OooOoO < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (!this.immutable || !this.enableAliasing) {
            byte[] bArr2 = new byte[OooOoO];
            OooOo0o(OooOoO, bArr2);
            return ByteString.wrap(bArr2);
        } else {
            ArrayList arrayList = new ArrayList();
            while (OooOoO > 0) {
                if (OooOo00() == 0) {
                    OooOo0();
                }
                int min = Math.min(OooOoO, (int) OooOo00());
                int i2 = (int) (this.currentByteBufferPos - this.currentAddress);
                arrayList.add(ByteString.wrap(Oooo000(i2, i2 + min)));
                OooOoO -= min;
                this.currentByteBufferPos += (long) min;
            }
            return ByteString.copyFrom((Iterable<ByteString>) arrayList);
        }
    }

    public final double OooO0O0() {
        return Double.longBitsToDouble(OooOoO0());
    }

    public final int OooO0OO() {
        return OooOoO();
    }

    public final int OooO0Oo() {
        return OooOo();
    }

    public final float OooO0o() {
        return Float.intBitsToFloat(OooOo());
    }

    public final long OooO0o0() {
        return OooOoO0();
    }

    public final int OooO0oO() {
        return OooOoO();
    }

    public final long OooO0oo() {
        return OooOoOO();
    }

    public final long OooOO0() {
        return OooOoO0();
    }

    public final int OooOO0O() {
        return C1681OooO0oo.Wja3o2vx62(OooOoO());
    }

    public final long OooOO0o() {
        return C1681OooO0oo.eyd3OXAZgV(OooOoOO());
    }

    public final String OooOOO() {
        int OooOoO = OooOoO();
        if (OooOoO > 0) {
            long j = (long) OooOoO;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                String eyd3OXAZgV = C0359OooOOo0.eyd3OXAZgV(this.currentByteBuffer, (int) (j3 - this.currentByteBufferStartPos), OooOoO);
                this.currentByteBufferPos += j;
                return eyd3OXAZgV;
            }
        }
        if (OooOoO >= 0 && OooOoO <= OooOooO()) {
            byte[] bArr = new byte[OooOoO];
            OooOo0o(OooOoO, bArr);
            return C0359OooOOo0.DxDJysLV5r(bArr, 0, OooOoO);
        } else if (OooOoO == 0) {
            return "";
        } else {
            if (OooOoO <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final String OooOOO0() {
        int OooOoO = OooOoO();
        if (OooOoO > 0) {
            long j = (long) OooOoO;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[OooOoO];
                C1745o00oO0O.cWbN6pumKk(j3, bArr, 0, j);
                String str = new String(bArr, C1703OooOooo.HISPj7KHQ7);
                this.currentByteBufferPos += j;
                return str;
            }
        }
        if (OooOoO > 0 && OooOoO <= OooOooO()) {
            byte[] bArr2 = new byte[OooOoO];
            OooOo0o(OooOoO, bArr2);
            return new String(bArr2, C1703OooOooo.HISPj7KHQ7);
        } else if (OooOoO == 0) {
            return "";
        } else {
            if (OooOoO < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final int OooOOOO() {
        if (BsUTWEAMAI()) {
            this.lastTag = 0;
            return 0;
        }
        int OooOoO = OooOoO();
        this.lastTag = OooOoO;
        if ((OooOoO >>> 3) != 0) {
            return OooOoO;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public final int OooOOOo() {
        return OooOoO();
    }

    public final boolean OooOOo(int i) {
        int i2 = i & 7;
        if (i2 == 0) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (OooOo0O() >= 0) {
                    return true;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        } else if (i2 == 1) {
            OooOooo(8);
            return true;
        } else if (i2 == 2) {
            OooOooo(OooOoO());
            return true;
        } else if (i2 == 3) {
            OooOOoo();
            HISPj7KHQ7(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                OooOooo(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final long OooOOo0() {
        return OooOoOO();
    }

    public final int OooOo() {
        if (OooOo00() < 4) {
            return (OooOo0O() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((OooOo0O() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((OooOo0O() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((OooOo0O() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 4 + j;
        return ((C1745o00oO0O.OooO00o(j + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (C1745o00oO0O.OooO00o(j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((C1745o00oO0O.OooO00o(1 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((C1745o00oO0O.OooO00o(2 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public final void OooOo0() {
        if (this.iterator.hasNext()) {
            Oooo00O();
            return;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public final long OooOo00() {
        return this.currentByteBufferLimit - this.currentByteBufferPos;
    }

    public final byte OooOo0O() {
        if (OooOo00() == 0) {
            OooOo0();
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 1 + j;
        return C1745o00oO0O.OooO00o(j);
    }

    public final void OooOo0o(int i, byte[] bArr) {
        if (i >= 0 && i <= OooOooO()) {
            int i2 = i;
            while (i2 > 0) {
                if (OooOo00() == 0) {
                    OooOo0();
                }
                int min = Math.min(i2, (int) OooOo00());
                long j = (long) min;
                C1745o00oO0O.cWbN6pumKk(this.currentByteBufferPos, bArr, (long) (i - i2), j);
                i2 -= min;
                this.currentByteBufferPos += j;
            }
        } else if (i > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i != 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public final int OooOoO() {
        byte b2;
        byte b3;
        long j = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j) {
            long j2 = j + 1;
            byte OooO00o = C1745o00oO0O.OooO00o(j);
            if (OooO00o >= 0) {
                this.currentByteBufferPos++;
                return OooO00o;
            } else if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j3 = 2 + j;
                byte OooO00o2 = (C1745o00oO0O.OooO00o(j2) << 7) ^ OooO00o;
                if (OooO00o2 < 0) {
                    b2 = OooO00o2 ^ Byte.MIN_VALUE;
                } else {
                    long j4 = 3 + j;
                    byte OooO00o3 = (C1745o00oO0O.OooO00o(j3) << 14) ^ OooO00o2;
                    if (OooO00o3 >= 0) {
                        b3 = OooO00o3 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        byte OooO00o4 = OooO00o3 ^ (C1745o00oO0O.OooO00o(j4) << 21);
                        if (OooO00o4 < 0) {
                            b2 = -2080896 ^ OooO00o4;
                        } else {
                            j4 = 5 + j;
                            byte OooO00o5 = C1745o00oO0O.OooO00o(j5);
                            byte b4 = (OooO00o4 ^ (OooO00o5 << 28)) ^ 266354560;
                            if (OooO00o5 < 0) {
                                j5 = 6 + j;
                                if (C1745o00oO0O.OooO00o(j4) < 0) {
                                    j4 = 7 + j;
                                    if (C1745o00oO0O.OooO00o(j5) < 0) {
                                        j5 = 8 + j;
                                        if (C1745o00oO0O.OooO00o(j4) < 0) {
                                            j4 = 9 + j;
                                            if (C1745o00oO0O.OooO00o(j5) < 0) {
                                                long j6 = j + 10;
                                                if (C1745o00oO0O.OooO00o(j4) >= 0) {
                                                    long j7 = j6;
                                                    b2 = b4;
                                                    j3 = j7;
                                                }
                                            }
                                        }
                                    }
                                }
                                b2 = b4;
                            }
                            b3 = b4;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.currentByteBufferPos = j3;
                return b2;
            }
        }
        return (int) OooOoo0();
    }

    public final long OooOoO0() {
        long OooOo0O;
        byte OooOo0O2;
        if (OooOo00() >= 8) {
            long j = this.currentByteBufferPos;
            this.currentByteBufferPos = 8 + j;
            OooOo0O = (((long) C1745o00oO0O.OooO00o(j)) & 255) | ((((long) C1745o00oO0O.OooO00o(1 + j)) & 255) << 8) | ((((long) C1745o00oO0O.OooO00o(2 + j)) & 255) << 16) | ((((long) C1745o00oO0O.OooO00o(3 + j)) & 255) << 24) | ((((long) C1745o00oO0O.OooO00o(4 + j)) & 255) << 32) | ((((long) C1745o00oO0O.OooO00o(5 + j)) & 255) << 40) | ((((long) C1745o00oO0O.OooO00o(6 + j)) & 255) << 48);
            OooOo0O2 = C1745o00oO0O.OooO00o(j + 7);
        } else {
            OooOo0O = (((long) OooOo0O()) & 255) | ((((long) OooOo0O()) & 255) << 8) | ((((long) OooOo0O()) & 255) << 16) | ((((long) OooOo0O()) & 255) << 24) | ((((long) OooOo0O()) & 255) << 32) | ((((long) OooOo0O()) & 255) << 40) | ((((long) OooOo0O()) & 255) << 48);
            OooOo0O2 = OooOo0O();
        }
        return ((((long) OooOo0O2) & 255) << 56) | OooOo0O;
    }

    public final long OooOoOO() {
        long j;
        long j2;
        long j3;
        long j4 = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j4) {
            long j5 = j4 + 1;
            byte OooO00o = C1745o00oO0O.OooO00o(j4);
            if (OooO00o >= 0) {
                this.currentByteBufferPos++;
                return (long) OooO00o;
            } else if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j6 = 2 + j4;
                byte OooO00o2 = (C1745o00oO0O.OooO00o(j5) << 7) ^ OooO00o;
                if (OooO00o2 < 0) {
                    j = (long) (OooO00o2 ^ Byte.MIN_VALUE);
                } else {
                    long j7 = 3 + j4;
                    byte OooO00o3 = (C1745o00oO0O.OooO00o(j6) << 14) ^ OooO00o2;
                    if (OooO00o3 >= 0) {
                        j = (long) (OooO00o3 ^ 16256);
                        j6 = j7;
                    } else {
                        long j8 = 4 + j4;
                        byte OooO00o4 = OooO00o3 ^ (C1745o00oO0O.OooO00o(j7) << 21);
                        if (OooO00o4 < 0) {
                            j = (long) (-2080896 ^ OooO00o4);
                            j6 = j8;
                        } else {
                            long j9 = 5 + j4;
                            long OooO00o5 = (((long) C1745o00oO0O.OooO00o(j8)) << 28) ^ ((long) OooO00o4);
                            if (OooO00o5 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j10 = 6 + j4;
                                long OooO00o6 = OooO00o5 ^ (((long) C1745o00oO0O.OooO00o(j9)) << 35);
                                if (OooO00o6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j9 = 7 + j4;
                                    OooO00o5 = OooO00o6 ^ (((long) C1745o00oO0O.OooO00o(j10)) << 42);
                                    if (OooO00o5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j10 = 8 + j4;
                                        OooO00o6 = OooO00o5 ^ (((long) C1745o00oO0O.OooO00o(j9)) << 49);
                                        if (OooO00o6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j4;
                                            long OooO00o7 = (OooO00o6 ^ (((long) C1745o00oO0O.OooO00o(j10)) << 56)) ^ 71499008037633920L;
                                            if (OooO00o7 < 0) {
                                                long j11 = j4 + 10;
                                                if (((long) C1745o00oO0O.OooO00o(j9)) >= 0) {
                                                    long j12 = j11;
                                                    j = OooO00o7;
                                                    j6 = j12;
                                                }
                                            } else {
                                                j = OooO00o7;
                                                j6 = j9;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ OooO00o6;
                                j6 = j10;
                            }
                            j = j3 ^ OooO00o5;
                            j6 = j9;
                        }
                    }
                }
                this.currentByteBufferPos = j6;
                return j;
            }
        }
        return OooOoo0();
    }

    public final void OooOoo() {
        int i = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
        this.totalBufferSize = i;
        int i2 = i - this.startOffset;
        int i3 = this.currentLimit;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.bufferSizeAfterCurrentLimit = i4;
            this.totalBufferSize = i - i4;
            return;
        }
        this.bufferSizeAfterCurrentLimit = 0;
    }

    public final long OooOoo0() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte OooOo0O = OooOo0O();
            j |= ((long) (OooOo0O & Byte.MAX_VALUE)) << i;
            if ((OooOo0O & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public final int OooOooO() {
        return (int) ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
    }

    public final void OooOooo(int i) {
        if (i >= 0 && ((long) i) <= (((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos) {
            while (i > 0) {
                if (OooOo00() == 0) {
                    OooOo0();
                }
                int min = Math.min(i, (int) OooOo00());
                i -= min;
                this.currentByteBufferPos += (long) min;
            }
        } else if (i < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        throw androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        r2.position(r0);
        r2.limit(r1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0023 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.nio.ByteBuffer Oooo000(int r4, int r5) {
        /*
            r3 = this;
            java.nio.ByteBuffer r0 = r3.currentByteBuffer
            int r0 = r0.position()
            java.nio.ByteBuffer r1 = r3.currentByteBuffer
            int r1 = r1.limit()
            java.nio.ByteBuffer r2 = r3.currentByteBuffer
            r2.position(r4)     // Catch:{ IllegalArgumentException -> 0x0023 }
            r2.limit(r5)     // Catch:{ IllegalArgumentException -> 0x0023 }
            java.nio.ByteBuffer r4 = r3.currentByteBuffer     // Catch:{ IllegalArgumentException -> 0x0023 }
            java.nio.ByteBuffer r4 = r4.slice()     // Catch:{ IllegalArgumentException -> 0x0023 }
            r2.position(r0)
            r2.limit(r1)
            return r4
        L_0x0021:
            r4 = move-exception
            goto L_0x0028
        L_0x0023:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.truncatedMessage()     // Catch:{ all -> 0x0021 }
            throw r4     // Catch:{ all -> 0x0021 }
        L_0x0028:
            r2.position(r0)
            r2.limit(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.BsUTWEAMAI.Oooo000(int, int):java.nio.ByteBuffer");
    }

    public final void Oooo00O() {
        ByteBuffer next = this.iterator.next();
        this.currentByteBuffer = next;
        this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
        long position = (long) next.position();
        this.currentByteBufferPos = position;
        this.currentByteBufferStartPos = position;
        this.currentByteBufferLimit = (long) this.currentByteBuffer.limit();
        long Wja3o2vx62 = C1745o00oO0O.Wja3o2vx62(this.currentByteBuffer);
        this.currentAddress = Wja3o2vx62;
        this.currentByteBufferPos += Wja3o2vx62;
        this.currentByteBufferStartPos += Wja3o2vx62;
        this.currentByteBufferLimit += Wja3o2vx62;
    }

    public final boolean OyIbF7L6XB() {
        return OooOoOO() != 0;
    }

    public final int SJowARcXwM(int i) {
        if (i >= 0) {
            int DxDJysLV5r = DxDJysLV5r() + i;
            int i2 = this.currentLimit;
            if (DxDJysLV5r <= i2) {
                this.currentLimit = DxDJysLV5r;
                OooOoo();
                return i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public final void cWbN6pumKk(int i) {
        this.currentLimit = i;
        OooOoo();
    }
}
