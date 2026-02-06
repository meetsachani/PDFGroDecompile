package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

public final class R7N8DF4OVS extends OyIbF7L6XB {
    private int bufferSizeAfterCurrentLimit;
    private long currentAddress;
    private ByteBuffer currentByteBuffer;
    private long currentByteBufferLimit;
    private long currentByteBufferPos;
    private long currentByteBufferStartPos;
    private int currentLimit;
    private boolean enableAliasing;
    private final boolean immutable;
    private final Iterable<ByteBuffer> input;
    private final Iterator<ByteBuffer> iterator;
    private int lastTag;
    private int startOffset;
    private int totalBufferSize;
    private int totalBytesRead;

    private long currentRemaining() {
        return this.currentByteBufferLimit - this.currentByteBufferPos;
    }

    private void getNextByteBuffer() throws InvalidProtocolBufferException {
        if (this.iterator.hasNext()) {
            tryGetNextByteBuffer();
            return;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private void readRawBytesTo(byte[] bArr, int i, int i2) throws IOException {
        if (i2 >= 0 && i2 <= remaining()) {
            int i3 = i2;
            while (i3 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = Math.min(i3, (int) currentRemaining());
                long j = (long) min;
                C5722OoooOOo.copyMemory(this.currentByteBufferPos, bArr, (long) ((i2 - i3) + i), j);
                i3 -= min;
                this.currentByteBufferPos += j;
            }
        } else if (i2 > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i2 != 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    private void recomputeBufferSizeAfterLimit() {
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

    private int remaining() {
        return (int) ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
    }

    private void skipRawVarint() throws IOException {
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

    /* JADX WARNING: Can't wrap try/catch for region: R(3:6|7|8) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0021, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0027, code lost:
        throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
        r2.position(r0);
        r2.limit(r1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0023 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.nio.ByteBuffer slice(int r4, int r5) throws java.io.IOException {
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
            com.google.protobuf.InvalidProtocolBufferException r4 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()     // Catch:{ all -> 0x0021 }
            throw r4     // Catch:{ all -> 0x0021 }
        L_0x0028:
            r2.position(r0)
            r2.limit(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.R7N8DF4OVS.slice(int, int):java.nio.ByteBuffer");
    }

    private void tryGetNextByteBuffer() {
        ByteBuffer next = this.iterator.next();
        this.currentByteBuffer = next;
        this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
        long position = (long) next.position();
        this.currentByteBufferPos = position;
        this.currentByteBufferStartPos = position;
        this.currentByteBufferLimit = (long) this.currentByteBuffer.limit();
        long addressOffset = C5722OoooOOo.addressOffset(this.currentByteBuffer);
        this.currentAddress = addressOffset;
        this.currentByteBufferPos += addressOffset;
        this.currentByteBufferStartPos += addressOffset;
        this.currentByteBufferLimit += addressOffset;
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
        return (int) ((((long) (this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
    }

    public boolean isAtEnd() throws IOException {
        return (((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos == ((long) this.totalBufferSize);
    }

    public void popLimit(int i) {
        this.currentLimit = i;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i) throws InvalidProtocolBufferException {
        if (i >= 0) {
            int totalBytesRead2 = getTotalBytesRead() + i;
            int i2 = this.currentLimit;
            if (totalBytesRead2 <= i2) {
                this.currentLimit = totalBytesRead2;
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
        if (readRawVarint32 > 0) {
            long j = (long) readRawVarint32;
            if (j <= currentRemaining()) {
                if (this.immutable || !this.enableAliasing) {
                    byte[] bArr = new byte[readRawVarint32];
                    C5722OoooOOo.copyMemory(this.currentByteBufferPos, bArr, 0, j);
                    this.currentByteBufferPos += j;
                    return ByteBuffer.wrap(bArr);
                }
                long j2 = this.currentByteBufferPos + j;
                this.currentByteBufferPos = j2;
                long j3 = this.currentAddress;
                return slice((int) ((j2 - j3) - j), (int) (j2 - j3));
            }
        }
        if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
            byte[] bArr2 = new byte[readRawVarint32];
            readRawBytesTo(bArr2, 0, readRawVarint32);
            return ByteBuffer.wrap(bArr2);
        } else if (readRawVarint32 == 0) {
            return C5706OooOooo.EMPTY_BYTE_BUFFER;
        } else {
            if (readRawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public ByteString readBytes() throws IOException {
        int readRawVarint32 = readRawVarint32();
        if (readRawVarint32 > 0) {
            long j = (long) readRawVarint32;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                if (!this.immutable || !this.enableAliasing) {
                    byte[] bArr = new byte[readRawVarint32];
                    C5722OoooOOo.copyMemory(j3, bArr, 0, j);
                    this.currentByteBufferPos += j;
                    return ByteString.wrap(bArr);
                }
                int i = (int) (j3 - this.currentAddress);
                ByteString wrap = ByteString.wrap(slice(i, readRawVarint32 + i));
                this.currentByteBufferPos += j;
                return wrap;
            }
        }
        if (readRawVarint32 <= 0 || readRawVarint32 > remaining()) {
            if (readRawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (readRawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (!this.immutable || !this.enableAliasing) {
            byte[] bArr2 = new byte[readRawVarint32];
            readRawBytesTo(bArr2, 0, readRawVarint32);
            return ByteString.wrap(bArr2);
        } else {
            ArrayList arrayList = new ArrayList();
            while (readRawVarint32 > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = Math.min(readRawVarint32, (int) currentRemaining());
                int i2 = (int) (this.currentByteBufferPos - this.currentAddress);
                arrayList.add(ByteString.wrap(slice(i2, i2 + min)));
                readRawVarint32 -= min;
                this.currentByteBufferPos += (long) min;
            }
            return ByteString.copyFrom((Iterable<ByteString>) arrayList);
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
        if (currentRemaining() == 0) {
            getNextByteBuffer();
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 1 + j;
        return C5722OoooOOo.getByte(j);
    }

    public byte[] readRawBytes(int i) throws IOException {
        if (i >= 0) {
            long j = (long) i;
            if (j <= currentRemaining()) {
                byte[] bArr = new byte[i];
                C5722OoooOOo.copyMemory(this.currentByteBufferPos, bArr, 0, j);
                this.currentByteBufferPos += j;
                return bArr;
            }
        }
        if (i >= 0 && i <= remaining()) {
            byte[] bArr2 = new byte[i];
            readRawBytesTo(bArr2, 0, i);
            return bArr2;
        } else if (i > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        } else if (i == 0) {
            return C5706OooOooo.EMPTY_BYTE_ARRAY;
        } else {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public int readRawLittleEndian32() throws IOException {
        if (currentRemaining() < 4) {
            return (readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((readRawByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 4 + j;
        return ((C5722OoooOOo.getByte(j + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (C5722OoooOOo.getByte(j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((C5722OoooOOo.getByte(1 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((C5722OoooOOo.getByte(2 + j) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public long readRawLittleEndian64() throws IOException {
        long readRawByte;
        byte readRawByte2;
        if (currentRemaining() >= 8) {
            long j = this.currentByteBufferPos;
            this.currentByteBufferPos = 8 + j;
            readRawByte = (((long) C5722OoooOOo.getByte(j)) & 255) | ((((long) C5722OoooOOo.getByte(1 + j)) & 255) << 8) | ((((long) C5722OoooOOo.getByte(2 + j)) & 255) << 16) | ((((long) C5722OoooOOo.getByte(3 + j)) & 255) << 24) | ((((long) C5722OoooOOo.getByte(4 + j)) & 255) << 32) | ((((long) C5722OoooOOo.getByte(5 + j)) & 255) << 40) | ((((long) C5722OoooOOo.getByte(6 + j)) & 255) << 48);
            readRawByte2 = C5722OoooOOo.getByte(j + 7);
        } else {
            readRawByte = (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48);
            readRawByte2 = readRawByte();
        }
        return ((((long) readRawByte2) & 255) << 56) | readRawByte;
    }

    public int readRawVarint32() throws IOException {
        byte b2;
        byte b3;
        long j = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j) {
            long j2 = j + 1;
            byte b4 = C5722OoooOOo.getByte(j);
            if (b4 >= 0) {
                this.currentByteBufferPos++;
                return b4;
            } else if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j3 = 2 + j;
                byte b5 = (C5722OoooOOo.getByte(j2) << 7) ^ b4;
                if (b5 < 0) {
                    b2 = b5 ^ Byte.MIN_VALUE;
                } else {
                    long j4 = 3 + j;
                    byte b6 = (C5722OoooOOo.getByte(j3) << 14) ^ b5;
                    if (b6 >= 0) {
                        b3 = b6 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        byte b7 = b6 ^ (C5722OoooOOo.getByte(j4) << 21);
                        if (b7 < 0) {
                            b2 = -2080896 ^ b7;
                        } else {
                            j4 = 5 + j;
                            byte b8 = C5722OoooOOo.getByte(j5);
                            byte b9 = (b7 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                j5 = 6 + j;
                                if (C5722OoooOOo.getByte(j4) < 0) {
                                    j4 = 7 + j;
                                    if (C5722OoooOOo.getByte(j5) < 0) {
                                        j5 = 8 + j;
                                        if (C5722OoooOOo.getByte(j4) < 0) {
                                            j4 = 9 + j;
                                            if (C5722OoooOOo.getByte(j5) < 0) {
                                                long j6 = j + 10;
                                                if (C5722OoooOOo.getByte(j4) >= 0) {
                                                    long j7 = j6;
                                                    b2 = b9;
                                                    j3 = j7;
                                                }
                                            }
                                        }
                                    }
                                }
                                b2 = b9;
                            }
                            b3 = b9;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.currentByteBufferPos = j3;
                return b2;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    public long readRawVarint64() throws IOException {
        long j;
        long j2;
        long j3;
        long j4 = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j4) {
            long j5 = j4 + 1;
            byte b2 = C5722OoooOOo.getByte(j4);
            if (b2 >= 0) {
                this.currentByteBufferPos++;
                return (long) b2;
            } else if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j6 = 2 + j4;
                byte b3 = (C5722OoooOOo.getByte(j5) << 7) ^ b2;
                if (b3 < 0) {
                    j = (long) (b3 ^ Byte.MIN_VALUE);
                } else {
                    long j7 = 3 + j4;
                    byte b4 = (C5722OoooOOo.getByte(j6) << 14) ^ b3;
                    if (b4 >= 0) {
                        j = (long) (b4 ^ 16256);
                        j6 = j7;
                    } else {
                        long j8 = 4 + j4;
                        byte b5 = b4 ^ (C5722OoooOOo.getByte(j7) << 21);
                        if (b5 < 0) {
                            j = (long) (-2080896 ^ b5);
                            j6 = j8;
                        } else {
                            long j9 = 5 + j4;
                            long j10 = (((long) C5722OoooOOo.getByte(j8)) << 28) ^ ((long) b5);
                            if (j10 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j11 = 6 + j4;
                                long j12 = j10 ^ (((long) C5722OoooOOo.getByte(j9)) << 35);
                                if (j12 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j9 = 7 + j4;
                                    j10 = j12 ^ (((long) C5722OoooOOo.getByte(j11)) << 42);
                                    if (j10 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j11 = 8 + j4;
                                        j12 = j10 ^ (((long) C5722OoooOOo.getByte(j9)) << 49);
                                        if (j12 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j4;
                                            long j13 = (j12 ^ (((long) C5722OoooOOo.getByte(j11)) << 56)) ^ 71499008037633920L;
                                            if (j13 < 0) {
                                                long j14 = j4 + 10;
                                                if (((long) C5722OoooOOo.getByte(j9)) >= 0) {
                                                    long j15 = j14;
                                                    j = j13;
                                                    j6 = j15;
                                                }
                                            } else {
                                                j = j13;
                                                j6 = j9;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ j12;
                                j6 = j11;
                            }
                            j = j3 ^ j10;
                            j6 = j9;
                        }
                    }
                }
                this.currentByteBufferPos = j6;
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
        if (readRawVarint32 > 0) {
            long j = (long) readRawVarint32;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[readRawVarint32];
                C5722OoooOOo.copyMemory(j3, bArr, 0, j);
                String str = new String(bArr, C5706OooOooo.UTF_8);
                this.currentByteBufferPos += j;
                return str;
            }
        }
        if (readRawVarint32 > 0 && readRawVarint32 <= remaining()) {
            byte[] bArr2 = new byte[readRawVarint32];
            readRawBytesTo(bArr2, 0, readRawVarint32);
            return new String(bArr2, C5706OooOooo.UTF_8);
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
        if (readRawVarint32 > 0) {
            long j = (long) readRawVarint32;
            long j2 = this.currentByteBufferLimit;
            long j3 = this.currentByteBufferPos;
            if (j <= j2 - j3) {
                String decodeUtf8 = C5726Ooooo00.decodeUtf8(this.currentByteBuffer, (int) (j3 - this.currentByteBufferStartPos), readRawVarint32);
                this.currentByteBufferPos += j;
                return decodeUtf8;
            }
        }
        if (readRawVarint32 >= 0 && readRawVarint32 <= remaining()) {
            byte[] bArr = new byte[readRawVarint32];
            readRawBytesTo(bArr, 0, readRawVarint32);
            return C5726Ooooo00.decodeUtf8(bArr, 0, readRawVarint32);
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
        this.startOffset = (int) ((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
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
        if (i >= 0 && ((long) i) <= (((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos) {
            while (i > 0) {
                if (currentRemaining() == 0) {
                    getNextByteBuffer();
                }
                int min = Math.min(i, (int) currentRemaining());
                i -= min;
                this.currentByteBufferPos += (long) min;
            }
        } else if (i < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private R7N8DF4OVS(Iterable<ByteBuffer> iterable, int i, boolean z) {
        super();
        this.currentLimit = Integer.MAX_VALUE;
        this.totalBufferSize = i;
        this.input = iterable;
        this.iterator = iterable.iterator();
        this.immutable = z;
        this.totalBytesRead = 0;
        this.startOffset = 0;
        if (i == 0) {
            this.currentByteBuffer = C5706OooOooo.EMPTY_BYTE_BUFFER;
            this.currentByteBufferPos = 0;
            this.currentByteBufferStartPos = 0;
            this.currentByteBufferLimit = 0;
            this.currentAddress = 0;
            return;
        }
        tryGetNextByteBuffer();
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
