package com.google.protobuf;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.OooOO0;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.o0o00oo0.oo0o0Oo;

public final class cWbN6pumKk extends OyIbF7L6XB {
    /* access modifiers changed from: private */
    public final byte[] buffer;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private final InputStream input;
    private int lastTag;
    /* access modifiers changed from: private */
    public int pos;
    private OooOO0 refillCallback;
    private int totalBytesRetired;

    private static int available(InputStream inputStream) throws IOException {
        try {
            return inputStream.available();
        } catch (InvalidProtocolBufferException e) {
            e.setThrownFromInputStream();
            throw e;
        }
    }

    private static int read(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        try {
            return inputStream.read(bArr, i, i2);
        } catch (InvalidProtocolBufferException e) {
            e.setThrownFromInputStream();
            throw e;
        }
    }

    private ByteString readBytesSlowPath(int i) throws IOException {
        byte[] readRawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i);
        if (readRawBytesSlowPathOneChunk != null) {
            return ByteString.copyFrom(readRawBytesSlowPathOneChunk);
        }
        int i2 = this.pos;
        int i3 = this.bufferSize;
        int i4 = i3 - i2;
        this.totalBytesRetired += i3;
        this.pos = 0;
        this.bufferSize = 0;
        List<byte[]> readRawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.buffer, i2, bArr, 0, i4);
        for (byte[] next : readRawBytesSlowPathRemainingChunks) {
            System.arraycopy(next, 0, bArr, i4, next.length);
            i4 += next.length;
        }
        return ByteString.wrap(bArr);
    }

    private byte[] readRawBytesSlowPath(int i, boolean z) throws IOException {
        byte[] readRawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i);
        if (readRawBytesSlowPathOneChunk != null) {
            return z ? (byte[]) readRawBytesSlowPathOneChunk.clone() : readRawBytesSlowPathOneChunk;
        }
        int i2 = this.pos;
        int i3 = this.bufferSize;
        int i4 = i3 - i2;
        this.totalBytesRetired += i3;
        this.pos = 0;
        this.bufferSize = 0;
        List<byte[]> readRawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.buffer, i2, bArr, 0, i4);
        for (byte[] next : readRawBytesSlowPathRemainingChunks) {
            System.arraycopy(next, 0, bArr, i4, next.length);
            i4 += next.length;
        }
        return bArr;
    }

    private byte[] readRawBytesSlowPathOneChunk(int i) throws IOException {
        if (i == 0) {
            return C5706OooOooo.EMPTY_BYTE_ARRAY;
        }
        if (i >= 0) {
            int i2 = this.totalBytesRetired;
            int i3 = this.pos;
            int i4 = i2 + i3 + i;
            if (i4 - this.sizeLimit <= 0) {
                int i5 = this.currentLimit;
                if (i4 <= i5) {
                    int i6 = this.bufferSize - i3;
                    int i7 = i - i6;
                    if (i7 >= 4096 && i7 > available(this.input)) {
                        return null;
                    }
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.buffer, this.pos, bArr, 0, i6);
                    this.totalBytesRetired += this.bufferSize;
                    this.pos = 0;
                    this.bufferSize = 0;
                    while (i6 < i) {
                        int read = read(this.input, bArr, i6, i - i6);
                        if (read != -1) {
                            this.totalBytesRetired += read;
                            i6 += read;
                        } else {
                            throw InvalidProtocolBufferException.truncatedMessage();
                        }
                    }
                    return bArr;
                }
                skipRawBytes((i5 - i2) - i3);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    private List<byte[]> readRawBytesSlowPathRemainingChunks(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.input.read(bArr, i2, min - i2);
                if (read != -1) {
                    this.totalBytesRetired += read;
                    i2 += read;
                } else {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private void recomputeBufferSizeAfterLimit() {
        int i = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i;
        int i2 = this.totalBytesRetired + i;
        int i3 = this.currentLimit;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.bufferSizeAfterLimit = i4;
            this.bufferSize = i - i4;
            return;
        }
        this.bufferSizeAfterLimit = 0;
    }

    private void refillBuffer(int i) throws IOException {
        if (tryRefillBuffer(i)) {
            return;
        }
        if (i > (this.sizeLimit - this.totalBytesRetired) - this.pos) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    private static long skip(InputStream inputStream, long j) throws IOException {
        try {
            return inputStream.skip(j);
        } catch (InvalidProtocolBufferException e) {
            e.setThrownFromInputStream();
            throw e;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0057, code lost:
        throw new java.lang.IllegalStateException(r7.input.getClass() + "#skip returned invalid result: " + r1 + "\nThe InputStream implementation is buggy.");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void skipRawBytesSlowPath(int r8) throws java.io.IOException {
        /*
            r7 = this;
            if (r8 < 0) goto L_0x0092
            int r0 = r7.totalBytesRetired
            int r1 = r7.pos
            int r2 = r0 + r1
            int r2 = r2 + r8
            int r3 = r7.currentLimit
            if (r2 > r3) goto L_0x0088
            int r0 = r0 + r1
            r7.totalBytesRetired = r0
            int r0 = r7.bufferSize
            int r0 = r0 - r1
            r1 = 0
            r7.bufferSize = r1
            r7.pos = r1
        L_0x0018:
            if (r0 >= r8) goto L_0x0062
            int r1 = r8 - r0
            java.io.InputStream r2 = r7.input     // Catch:{ all -> 0x0058 }
            long r3 = (long) r1     // Catch:{ all -> 0x0058 }
            long r1 = skip(r2, r3)     // Catch:{ all -> 0x0058 }
            r5 = 0
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0033
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0033
            if (r5 != 0) goto L_0x0030
            goto L_0x0062
        L_0x0030:
            int r1 = (int) r1     // Catch:{ all -> 0x0058 }
            int r0 = r0 + r1
            goto L_0x0018
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0058 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r3.<init>()     // Catch:{ all -> 0x0058 }
            java.io.InputStream r4 = r7.input     // Catch:{ all -> 0x0058 }
            java.lang.Class r4 = r4.getClass()     // Catch:{ all -> 0x0058 }
            r3.append(r4)     // Catch:{ all -> 0x0058 }
            java.lang.String r4 = "#skip returned invalid result: "
            r3.append(r4)     // Catch:{ all -> 0x0058 }
            r3.append(r1)     // Catch:{ all -> 0x0058 }
            java.lang.String r1 = "\nThe InputStream implementation is buggy."
            r3.append(r1)     // Catch:{ all -> 0x0058 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0058 }
            r8.<init>(r1)     // Catch:{ all -> 0x0058 }
            throw r8     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r8 = move-exception
            int r1 = r7.totalBytesRetired
            int r1 = r1 + r0
            r7.totalBytesRetired = r1
            r7.recomputeBufferSizeAfterLimit()
            throw r8
        L_0x0062:
            int r1 = r7.totalBytesRetired
            int r1 = r1 + r0
            r7.totalBytesRetired = r1
            r7.recomputeBufferSizeAfterLimit()
            if (r0 >= r8) goto L_0x0087
            int r0 = r7.bufferSize
            int r1 = r7.pos
            int r1 = r0 - r1
            r7.pos = r0
            r0 = 1
            r7.refillBuffer(r0)
        L_0x0078:
            int r2 = r8 - r1
            int r3 = r7.bufferSize
            if (r2 <= r3) goto L_0x0085
            int r1 = r1 + r3
            r7.pos = r3
            r7.refillBuffer(r0)
            goto L_0x0078
        L_0x0085:
            r7.pos = r2
        L_0x0087:
            return
        L_0x0088:
            int r3 = r3 - r0
            int r3 = r3 - r1
            r7.skipRawBytes(r3)
            com.google.protobuf.InvalidProtocolBufferException r8 = com.google.protobuf.InvalidProtocolBufferException.truncatedMessage()
            throw r8
        L_0x0092:
            com.google.protobuf.InvalidProtocolBufferException r8 = com.google.protobuf.InvalidProtocolBufferException.negativeSize()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.cWbN6pumKk.skipRawBytesSlowPath(int):void");
    }

    private void skipRawVarint() throws IOException {
        if (this.bufferSize - this.pos >= 10) {
            skipRawVarintFastPath();
        } else {
            skipRawVarintSlowPath();
        }
    }

    private void skipRawVarintFastPath() throws IOException {
        int i = 0;
        while (i < 10) {
            byte[] bArr = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            if (bArr[i2] < 0) {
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

    private boolean tryRefillBuffer(int i) throws IOException {
        int i2 = this.pos;
        int i3 = i2 + i;
        int i4 = this.bufferSize;
        if (i3 > i4) {
            int i5 = this.sizeLimit;
            int i6 = this.totalBytesRetired;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.currentLimit) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.buffer;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.totalBytesRetired += i2;
                this.bufferSize -= i2;
                this.pos = 0;
            }
            InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i7 = this.bufferSize;
            int read = read(inputStream, bArr2, i7, Math.min(bArr2.length - i7, (this.sizeLimit - this.totalBytesRetired) - i7));
            if (read == 0 || read < -1 || read > this.buffer.length) {
                throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
            } else if (read <= 0) {
                return false;
            } else {
                this.bufferSize += read;
                recomputeBufferSizeAfterLimit();
                if (this.bufferSize >= i) {
                    return true;
                }
                return tryRefillBuffer(i);
            }
        } else {
            throw new IllegalStateException(OooOOO0.SJowARcXwM("refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
    }

    public void checkLastTagWas(int i) throws InvalidProtocolBufferException {
        if (this.lastTag != i) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public void enableAliasing(boolean z) {
    }

    public int getBytesUntilLimit() {
        int i = this.currentLimit;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.totalBytesRetired + this.pos);
    }

    public int getLastTag() {
        return this.lastTag;
    }

    public int getTotalBytesRead() {
        return this.totalBytesRetired + this.pos;
    }

    public boolean isAtEnd() throws IOException {
        return this.pos == this.bufferSize && !tryRefillBuffer(1);
    }

    public void popLimit(int i) {
        this.currentLimit = i;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i) throws InvalidProtocolBufferException {
        if (i >= 0) {
            int i2 = this.totalBytesRetired + this.pos + i;
            int i3 = this.currentLimit;
            if (i2 <= i3) {
                this.currentLimit = i2;
                recomputeBufferSizeAfterLimit();
                return i3;
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    public byte[] readByteArray() throws IOException {
        int readRawVarint32 = readRawVarint32();
        int i = this.bufferSize;
        int i2 = this.pos;
        if (readRawVarint32 <= i - i2 && readRawVarint32 > 0) {
            byte[] copyOfRange = Arrays.copyOfRange(this.buffer, i2, i2 + readRawVarint32);
            this.pos += readRawVarint32;
            return copyOfRange;
        } else if (readRawVarint32 >= 0) {
            return readRawBytesSlowPath(readRawVarint32, false);
        } else {
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public ByteBuffer readByteBuffer() throws IOException {
        int readRawVarint32 = readRawVarint32();
        int i = this.bufferSize;
        int i2 = this.pos;
        if (readRawVarint32 <= i - i2 && readRawVarint32 > 0) {
            ByteBuffer wrap = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, i2, i2 + readRawVarint32));
            this.pos += readRawVarint32;
            return wrap;
        } else if (readRawVarint32 == 0) {
            return C5706OooOooo.EMPTY_BYTE_BUFFER;
        } else {
            if (readRawVarint32 >= 0) {
                return ByteBuffer.wrap(readRawBytesSlowPath(readRawVarint32, true));
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
    }

    public ByteString readBytes() throws IOException {
        int readRawVarint32 = readRawVarint32();
        int i = this.bufferSize;
        int i2 = this.pos;
        if (readRawVarint32 <= i - i2 && readRawVarint32 > 0) {
            ByteString copyFrom = ByteString.copyFrom(this.buffer, i2, readRawVarint32);
            this.pos += readRawVarint32;
            return copyFrom;
        } else if (readRawVarint32 == 0) {
            return ByteString.EMPTY;
        } else {
            if (readRawVarint32 >= 0) {
                return readBytesSlowPath(readRawVarint32);
            }
            throw InvalidProtocolBufferException.negativeSize();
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
        if (this.pos == this.bufferSize) {
            refillBuffer(1);
        }
        byte[] bArr = this.buffer;
        int i = this.pos;
        this.pos = i + 1;
        return bArr[i];
    }

    public byte[] readRawBytes(int i) throws IOException {
        int i2 = this.pos;
        if (i > this.bufferSize - i2 || i <= 0) {
            return readRawBytesSlowPath(i, false);
        }
        int i3 = i + i2;
        this.pos = i3;
        return Arrays.copyOfRange(this.buffer, i2, i3);
    }

    public int readRawLittleEndian32() throws IOException {
        int i = this.pos;
        if (this.bufferSize - i < 4) {
            refillBuffer(4);
            i = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i + 4;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public long readRawLittleEndian64() throws IOException {
        int i = this.pos;
        if (this.bufferSize - i < 8) {
            refillBuffer(8);
            i = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public int readRawVarint32() throws IOException {
        byte b2;
        byte b3;
        int i = this.pos;
        int i2 = this.bufferSize;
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
        return (int) readRawVarint64SlowPath();
    }

    public long readRawVarint64() throws IOException {
        long j;
        long j2;
        long j3;
        int i = this.pos;
        int i2 = this.bufferSize;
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
            int i = this.bufferSize;
            int i2 = this.pos;
            if (readRawVarint32 <= i - i2) {
                String str = new String(this.buffer, i2, readRawVarint32, C5706OooOooo.UTF_8);
                this.pos += readRawVarint32;
                return str;
            }
        }
        if (readRawVarint32 == 0) {
            return "";
        }
        if (readRawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        } else if (readRawVarint32 > this.bufferSize) {
            return new String(readRawBytesSlowPath(readRawVarint32, false), C5706OooOooo.UTF_8);
        } else {
            refillBuffer(readRawVarint32);
            String str2 = new String(this.buffer, this.pos, readRawVarint32, C5706OooOooo.UTF_8);
            this.pos += readRawVarint32;
            return str2;
        }
    }

    public String readStringRequireUtf8() throws IOException {
        byte[] bArr;
        int readRawVarint32 = readRawVarint32();
        int i = this.pos;
        int i2 = this.bufferSize;
        if (readRawVarint32 <= i2 - i && readRawVarint32 > 0) {
            bArr = this.buffer;
            this.pos = i + readRawVarint32;
        } else if (readRawVarint32 == 0) {
            return "";
        } else {
            if (readRawVarint32 >= 0) {
                i = 0;
                if (readRawVarint32 <= i2) {
                    refillBuffer(readRawVarint32);
                    bArr = this.buffer;
                    this.pos = readRawVarint32;
                } else {
                    bArr = readRawBytesSlowPath(readRawVarint32, false);
                }
            } else {
                throw InvalidProtocolBufferException.negativeSize();
            }
        }
        return C5726Ooooo00.decodeUtf8(bArr, i, readRawVarint32);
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
        this.totalBytesRetired = -this.pos;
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
        int i2 = this.bufferSize;
        int i3 = this.pos;
        if (i > i2 - i3 || i < 0) {
            skipRawBytesSlowPath(i);
        } else {
            this.pos = i3 + i;
        }
    }

    private cWbN6pumKk(InputStream inputStream, int i) {
        super();
        this.currentLimit = Integer.MAX_VALUE;
        C5706OooOooo.checkNotNull(inputStream, "input");
        this.input = inputStream;
        this.buffer = new byte[i];
        this.bufferSize = 0;
        this.pos = 0;
        this.totalBytesRetired = 0;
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
