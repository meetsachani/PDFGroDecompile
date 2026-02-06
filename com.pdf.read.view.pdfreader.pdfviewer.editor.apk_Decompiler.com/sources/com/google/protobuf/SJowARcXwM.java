package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

public final class SJowARcXwM extends OyIbF7L6XB {
    private final long address;
    private final ByteBuffer buffer;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private boolean enableAliasing;
    private final boolean immutable;
    private int lastTag;
    private long limit;
    private long pos;
    private long startPos;

    private int bufferPos(long j) {
        return (int) (j - this.address);
    }

    public static boolean isSupported() {
        return C5722OoooOOo.hasUnsafeByteBufferOperations();
    }

    private void recomputeBufferSizeAfterLimit() {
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

    private int remaining() {
        return (int) (this.limit - this.pos);
    }

    private void skipRawVarint() throws IOException {
        if (remaining() >= 10) {
            skipRawVarintFastPath();
        } else {
            skipRawVarintSlowPath();
        }
    }

    private void skipRawVarintFastPath() throws IOException {
        int i = 0;
        while (i < 10) {
            long j = this.pos;
            this.pos = 1 + j;
            if (C5722OoooOOo.getByte(j) < 0) {
                i++;
            } else {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private void skipRawVarintSlowPath() throws IOException {
        int i = 0;
        while (i < 10) {
            if (readRawByte() < 0) {
                i++;
            } else {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private ByteBuffer slice(long j, long j2) throws IOException {
        int position = this.buffer.position();
        int limit2 = this.buffer.limit();
        ByteBuffer byteBuffer = this.buffer;
        try {
            byteBuffer.position(bufferPos(j));
            byteBuffer.limit(bufferPos(j2));
            ByteBuffer slice = this.buffer.slice();
            byteBuffer.position(position);
            byteBuffer.limit(limit2);
            return slice;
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

    public void checkLastTagWas(int i) throws InvalidProtocolBufferException {
        if (this.lastTag != i) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public void enableAliasing(boolean z) {
        this.enableAliasing = z;
    }

    public int getBytesUntilLimit() {
        int i = this.currentLimit;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - getTotalBytesRead();
    }

    public int getLastTag() {
        return this.lastTag;
    }

    public int getTotalBytesRead() {
        return (int) (this.pos - this.startPos);
    }

    public boolean isAtEnd() throws IOException {
        return this.pos == this.limit;
    }

    public void popLimit(int i) {
        this.currentLimit = i;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i) throws InvalidProtocolBufferException {
        if (i >= 0) {
            int totalBytesRead = getTotalBytesRead() + i;
            int i2 = this.currentLimit;
            if (totalBytesRead <= i2) {
                this.currentLimit = totalBytesRead;
                recomputeBufferSizeAfterLimit();
                return i2;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    public byte[] readByteArray() throws IOException {
        return readRawBytes(readRawVarint32());
    }

    public ByteBuffer readByteBuffer() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
            if (readRawVarint32 == 0) {
                return C5706OooOooo.EMPTY_BYTE_BUFFER;
            }
            if (readRawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (this.immutable || !this.enableAliasing) {
            byte[] bArr = new byte[readRawVarint32];
            long j = (long) readRawVarint32;
            C5722OoooOOo.copyMemory(this.pos, bArr, 0, j);
            this.pos += j;
            return ByteBuffer.wrap(bArr);
        } else {
            long j2 = this.pos;
            long j3 = (long) readRawVarint32;
            ByteBuffer slice = slice(j2, j2 + j3);
            this.pos += j3;
            return slice;
        }
    }

    public ByteString readBytes() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
            if (readRawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (readRawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (!this.immutable || !this.enableAliasing) {
            byte[] bArr = new byte[readRawVarint32];
            long j = (long) readRawVarint32;
            C5722OoooOOo.copyMemory(this.pos, bArr, 0, j);
            this.pos += j;
            return ByteString.wrap(bArr);
        } else {
            long j2 = this.pos;
            long j3 = (long) readRawVarint32;
            ByteBuffer slice = slice(j2, j2 + j3);
            this.pos += j3;
            return ByteString.wrap(slice);
        }
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(int i, oo0o0Oo oo0o0oo, OooOo oooOo) throws IOException {
        checkRecursionLimit();
        this.recursionDepth++;
        oo0o0oo.mergeFrom((OyIbF7L6XB) this, oooOo);
        checkLastTagWas(C5728OooooO0.makeTag(i, 4));
        this.recursionDepth--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(oo0o0Oo oo0o0oo, OooOo oooOo) throws IOException {
        int readRawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int pushLimit = pushLimit(readRawVarint32);
        this.recursionDepth++;
        oo0o0oo.mergeFrom((OyIbF7L6XB) this, oooOo);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() == 0) {
            popLimit(pushLimit);
            return;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public byte readRawByte() throws IOException {
        long j = this.pos;
        if (j != this.limit) {
            this.pos = 1 + j;
            return C5722OoooOOo.getByte(j);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public byte[] readRawBytes(int i) throws IOException {
        if (i >= 0 && i <= remaining()) {
            byte[] bArr = new byte[i];
            long j = this.pos;
            long j2 = (long) i;
            slice(j, j + j2).get(bArr);
            this.pos += j2;
            return bArr;
        } else if (i > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i == 0) {
            return C5706OooOooo.EMPTY_BYTE_ARRAY;
        } else {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public int readRawLittleEndian32() throws IOException {
        long j = this.pos;
        if (this.limit - j >= 4) {
            this.pos = 4 + j;
            return ((C5722OoooOOo.getByte(j + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (C5722OoooOOo.getByte(j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((C5722OoooOOo.getByte(1 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((C5722OoooOOo.getByte(2 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public long readRawLittleEndian64() throws IOException {
        long j = this.pos;
        if (this.limit - j >= 8) {
            this.pos = 8 + j;
            return ((((long) C5722OoooOOo.getByte(j + 7)) & 255) << 56) | (((long) C5722OoooOOo.getByte(j)) & 255) | ((((long) C5722OoooOOo.getByte(1 + j)) & 255) << 8) | ((((long) C5722OoooOOo.getByte(2 + j)) & 255) << 16) | ((((long) C5722OoooOOo.getByte(3 + j)) & 255) << 24) | ((((long) C5722OoooOOo.getByte(4 + j)) & 255) << 32) | ((((long) C5722OoooOOo.getByte(5 + j)) & 255) << 40) | ((((long) C5722OoooOOo.getByte(6 + j)) & 255) << 48);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008c, code lost:
        if (com.google.protobuf.C5722OoooOOo.getByte(r3) < 0) goto L_0x008e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int readRawVarint32() throws java.io.IOException {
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
            byte r4 = com.google.protobuf.C5722OoooOOo.getByte(r0)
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
            byte r2 = com.google.protobuf.C5722OoooOOo.getByte(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r4
            if (r2 >= 0) goto L_0x0031
            r0 = r2 ^ -128(0xffffffffffffff80, float:NaN)
            goto L_0x0098
        L_0x0031:
            r3 = 3
            long r3 = r3 + r0
            byte r5 = com.google.protobuf.C5722OoooOOo.getByte(r5)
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
            byte r3 = com.google.protobuf.C5722OoooOOo.getByte(r3)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L_0x0052
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L_0x0098
        L_0x0052:
            r3 = 5
            long r3 = r3 + r0
            byte r5 = com.google.protobuf.C5722OoooOOo.getByte(r5)
            int r6 = r5 << 28
            r2 = r2 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r6
            if (r5 >= 0) goto L_0x0096
            r5 = 6
            long r5 = r5 + r0
            byte r3 = com.google.protobuf.C5722OoooOOo.getByte(r3)
            if (r3 >= 0) goto L_0x0094
            r3 = 7
            long r3 = r3 + r0
            byte r5 = com.google.protobuf.C5722OoooOOo.getByte(r5)
            if (r5 >= 0) goto L_0x0096
            r5 = 8
            long r5 = r5 + r0
            byte r3 = com.google.protobuf.C5722OoooOOo.getByte(r3)
            if (r3 >= 0) goto L_0x0094
            long r3 = r0 + r7
            byte r5 = com.google.protobuf.C5722OoooOOo.getByte(r5)
            if (r5 >= 0) goto L_0x0096
            r5 = 10
            long r5 = r5 + r0
            byte r0 = com.google.protobuf.C5722OoooOOo.getByte(r3)
            if (r0 >= 0) goto L_0x0094
        L_0x008e:
            long r0 = r9.readRawVarint64SlowPath()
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.SJowARcXwM.readRawVarint32():int");
    }

    public long readRawVarint64() throws IOException {
        long j;
        long j2;
        long j3;
        byte b2;
        long j4 = this.pos;
        if (this.limit != j4) {
            long j5 = 1 + j4;
            byte b3 = C5722OoooOOo.getByte(j4);
            if (b3 >= 0) {
                this.pos = j5;
                return (long) b3;
            } else if (this.limit - j5 >= 9) {
                long j6 = 2 + j4;
                byte b4 = (C5722OoooOOo.getByte(j5) << 7) ^ b3;
                if (b4 < 0) {
                    b2 = b4 ^ Byte.MIN_VALUE;
                } else {
                    long j7 = 3 + j4;
                    byte b5 = b4 ^ (C5722OoooOOo.getByte(j6) << 14);
                    if (b5 >= 0) {
                        j = (long) (b5 ^ 16256);
                        j6 = j7;
                    } else {
                        j6 = 4 + j4;
                        byte b6 = b5 ^ (C5722OoooOOo.getByte(j7) << 21);
                        if (b6 < 0) {
                            b2 = -2080896 ^ b6;
                        } else {
                            long j8 = 5 + j4;
                            long j9 = ((long) b6) ^ (((long) C5722OoooOOo.getByte(j6)) << 28);
                            if (j9 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j10 = 6 + j4;
                                long j11 = j9 ^ (((long) C5722OoooOOo.getByte(j8)) << 35);
                                if (j11 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j8 = 7 + j4;
                                    j9 = j11 ^ (((long) C5722OoooOOo.getByte(j10)) << 42);
                                    if (j9 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j10 = 8 + j4;
                                        j11 = j9 ^ (((long) C5722OoooOOo.getByte(j8)) << 49);
                                        if (j11 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j12 = j4 + 9;
                                            long j13 = (j11 ^ (((long) C5722OoooOOo.getByte(j10)) << 56)) ^ 71499008037633920L;
                                            if (j13 < 0) {
                                                long j14 = j4 + 10;
                                                if (((long) C5722OoooOOo.getByte(j12)) >= 0) {
                                                    j6 = j14;
                                                    j = j13;
                                                }
                                            } else {
                                                j = j13;
                                                j6 = j12;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ j11;
                                j6 = j10;
                            }
                            j = j3 ^ j9;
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
        return readRawVarint64SlowPath();
    }

    public long readRawVarint64SlowPath() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte readRawByte = readRawByte();
            j |= ((long) (readRawByte & Byte.MAX_VALUE)) << i;
            if ((readRawByte & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return OyIbF7L6XB.decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return OyIbF7L6XB.decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
            byte[] bArr = new byte[readRawVarint32];
            long j = (long) readRawVarint32;
            C5722OoooOOo.copyMemory(this.pos, bArr, 0, j);
            String str = new String(bArr, C5706OooOooo.UTF_8);
            this.pos += j;
            return str;
        } else if (readRawVarint32 == 0) {
            return "";
        } else {
            if (readRawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public String readStringRequireUtf8() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
            String decodeUtf8 = C5726Ooooo00.decodeUtf8(this.buffer, bufferPos(this.pos), readRawVarint32);
            this.pos += (long) readRawVarint32;
            return decodeUtf8;
        } else if (readRawVarint32 == 0) {
            return "";
        } else {
            if (readRawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int readRawVarint32 = readRawVarint32();
        this.lastTag = readRawVarint32;
        if (C5728OooooO0.getTagFieldNumber(readRawVarint32) != 0) {
            return this.lastTag;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    @Deprecated
    public void readUnknownGroup(int i, oo0o0Oo oo0o0oo) throws IOException {
        readGroup(i, oo0o0oo, OooOo.getEmptyRegistry());
    }

    public void resetSizeCounter() {
        this.startPos = this.pos;
    }

    public boolean skipField(int i) throws IOException {
        int tagWireType = C5728OooooO0.getTagWireType(i);
        if (tagWireType == 0) {
            skipRawVarint();
            return true;
        } else if (tagWireType == 1) {
            skipRawBytes(8);
            return true;
        } else if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        } else if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(C5728OooooO0.makeTag(C5728OooooO0.getTagFieldNumber(i), 4));
            return true;
        } else if (tagWireType == 4) {
            return false;
        } else {
            if (tagWireType == 5) {
                skipRawBytes(4);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public void skipRawBytes(int i) throws IOException {
        if (i >= 0 && i <= remaining()) {
            this.pos += (long) i;
        } else if (i < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private SJowARcXwM(ByteBuffer byteBuffer, boolean z) {
        super();
        this.currentLimit = Integer.MAX_VALUE;
        this.buffer = byteBuffer;
        long addressOffset = C5722OoooOOo.addressOffset(byteBuffer);
        this.address = addressOffset;
        this.limit = ((long) byteBuffer.limit()) + addressOffset;
        long position = addressOffset + ((long) byteBuffer.position());
        this.pos = position;
        this.startPos = position;
        this.immutable = z;
    }

    public <T extends o0O0O00> T readGroup(int i, o00000O o00000o, OooOo oooOo) throws IOException {
        checkRecursionLimit();
        this.recursionDepth++;
        T t = (o0O0O00) ((C6136Oooo0OO) o00000o).parsePartialFrom((OyIbF7L6XB) this, oooOo);
        checkLastTagWas(C5728OooooO0.makeTag(i, 4));
        this.recursionDepth--;
        return t;
    }

    public boolean skipField(int i, OooO oooO) throws IOException {
        int tagWireType = C5728OooooO0.getTagWireType(i);
        if (tagWireType == 0) {
            long readInt64 = readInt64();
            oooO.writeUInt32NoTag(i);
            oooO.writeUInt64NoTag(readInt64);
            return true;
        } else if (tagWireType == 1) {
            long readRawLittleEndian64 = readRawLittleEndian64();
            oooO.writeUInt32NoTag(i);
            oooO.writeFixed64NoTag(readRawLittleEndian64);
            return true;
        } else if (tagWireType == 2) {
            ByteString readBytes = readBytes();
            oooO.writeUInt32NoTag(i);
            oooO.writeBytesNoTag(readBytes);
            return true;
        } else if (tagWireType == 3) {
            oooO.writeUInt32NoTag(i);
            skipMessage(oooO);
            int makeTag = C5728OooooO0.makeTag(C5728OooooO0.getTagFieldNumber(i), 4);
            checkLastTagWas(makeTag);
            oooO.writeUInt32NoTag(makeTag);
            return true;
        } else if (tagWireType == 4) {
            return false;
        } else {
            if (tagWireType == 5) {
                int readRawLittleEndian32 = readRawLittleEndian32();
                oooO.writeUInt32NoTag(i);
                oooO.writeFixed32NoTag(readRawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public <T extends o0O0O00> T readMessage(o00000O o00000o, OooOo oooOo) throws IOException {
        int readRawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int pushLimit = pushLimit(readRawVarint32);
        this.recursionDepth++;
        T t = (o0O0O00) ((C6136Oooo0OO) o00000o).parsePartialFrom((OyIbF7L6XB) this, oooOo);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() == 0) {
            popLimit(pushLimit);
            return t;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
