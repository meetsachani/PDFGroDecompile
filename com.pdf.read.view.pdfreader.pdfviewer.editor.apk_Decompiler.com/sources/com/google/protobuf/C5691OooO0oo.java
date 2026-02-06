package com.google.protobuf;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.o0o00oo0.C6149OoooOoO;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.OooO00o;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooO0oo  reason: case insensitive filesystem */
public final class C5691OooO0oo extends OooO {
    private final long address;
    private final ByteBuffer buffer;
    private final long initialPosition;
    private final long limit;
    private final long oneVarintLimit;
    private final ByteBuffer originalBuffer;
    private long position;

    public C5691OooO0oo(ByteBuffer byteBuffer) {
        super();
        this.originalBuffer = byteBuffer;
        this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        long addressOffset = C5722OoooOOo.addressOffset(byteBuffer);
        this.address = addressOffset;
        long position2 = ((long) byteBuffer.position()) + addressOffset;
        this.initialPosition = position2;
        long limit2 = addressOffset + ((long) byteBuffer.limit());
        this.limit = limit2;
        this.oneVarintLimit = limit2 - 10;
        this.position = position2;
    }

    private int bufferPos(long j) {
        return (int) (j - this.address);
    }

    public static boolean isSupported() {
        return C5722OoooOOo.hasUnsafeByteBufferOperations();
    }

    private void repositionBuffer(long j) {
        C6149OoooOoO.position(this.buffer, bufferPos(j));
    }

    public void flush() {
        C6149OoooOoO.position(this.originalBuffer, bufferPos(this.position));
    }

    public int getTotalBytesWritten() {
        return (int) (this.position - this.initialPosition);
    }

    public int spaceLeft() {
        return (int) (this.limit - this.position);
    }

    public void write(byte b2) throws IOException {
        long j = this.position;
        if (j < this.limit) {
            this.position = 1 + j;
            C5722OoooOOo.putByte(j, b2);
            return;
        }
        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.position), Long.valueOf(this.limit), 1}));
    }

    public void writeBool(int i, boolean z) throws IOException {
        writeTag(i, 0);
        write(z ? (byte) 1 : 0);
    }

    public void writeByteArray(int i, byte[] bArr) throws IOException {
        writeByteArray(i, bArr, 0, bArr.length);
    }

    public void writeByteArrayNoTag(byte[] bArr, int i, int i2) throws IOException {
        writeUInt32NoTag(i2);
        write(bArr, i, i2);
    }

    public void writeByteBuffer(int i, ByteBuffer byteBuffer) throws IOException {
        writeTag(i, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    public void writeBytes(int i, ByteString byteString) throws IOException {
        writeTag(i, 2);
        writeBytesNoTag(byteString);
    }

    public void writeBytesNoTag(ByteString byteString) throws IOException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo((OooO00o) this);
    }

    public void writeFixed32(int i, int i2) throws IOException {
        writeTag(i, 5);
        writeFixed32NoTag(i2);
    }

    public void writeFixed32NoTag(int i) throws IOException {
        this.buffer.putInt(bufferPos(this.position), i);
        this.position += 4;
    }

    public void writeFixed64(int i, long j) throws IOException {
        writeTag(i, 1);
        writeFixed64NoTag(j);
    }

    public void writeFixed64NoTag(long j) throws IOException {
        this.buffer.putLong(bufferPos(this.position), j);
        this.position += 8;
    }

    public void writeInt32(int i, int i2) throws IOException {
        writeTag(i, 0);
        writeInt32NoTag(i2);
    }

    public void writeInt32NoTag(int i) throws IOException {
        if (i >= 0) {
            writeUInt32NoTag(i);
        } else {
            writeUInt64NoTag((long) i);
        }
    }

    public void writeLazy(byte[] bArr, int i, int i2) throws IOException {
        write(bArr, i, i2);
    }

    public void writeMessage(int i, o0O0O00 o0o0o00) throws IOException {
        writeTag(i, 2);
        writeMessageNoTag(o0o0o00);
    }

    public void writeMessageNoTag(o0O0O00 o0o0o00) throws IOException {
        writeUInt32NoTag(o0o0o00.getSerializedSize());
        o0o0o00.writeTo((OooO) this);
    }

    public void writeMessageSetExtension(int i, o0O0O00 o0o0o00) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i);
        writeMessage(3, o0o0o00);
        writeTag(1, 4);
    }

    public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer duplicate = byteBuffer.duplicate();
        C6149OoooOoO.clear(duplicate);
        write(duplicate);
    }

    public void writeRawMessageSetExtension(int i, ByteString byteString) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    public void writeString(int i, String str) throws IOException {
        writeTag(i, 2);
        writeStringNoTag(str);
    }

    public void writeStringNoTag(String str) throws IOException {
        long j = this.position;
        try {
            int computeUInt32SizeNoTag = OooO.computeUInt32SizeNoTag(str.length() * 3);
            int computeUInt32SizeNoTag2 = OooO.computeUInt32SizeNoTag(str.length());
            if (computeUInt32SizeNoTag2 == computeUInt32SizeNoTag) {
                int bufferPos = bufferPos(this.position) + computeUInt32SizeNoTag2;
                C6149OoooOoO.position(this.buffer, bufferPos);
                C5726Ooooo00.encodeUtf8(str, this.buffer);
                int position2 = this.buffer.position() - bufferPos;
                writeUInt32NoTag(position2);
                this.position += (long) position2;
                return;
            }
            int encodedLength = C5726Ooooo00.encodedLength(str);
            writeUInt32NoTag(encodedLength);
            repositionBuffer(this.position);
            C5726Ooooo00.encodeUtf8(str, this.buffer);
            this.position += (long) encodedLength;
        } catch (Utf8$UnpairedSurrogateException e) {
            this.position = j;
            repositionBuffer(j);
            inefficientWriteStringNoTag(str, e);
        } catch (IllegalArgumentException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e3);
        }
    }

    public void writeTag(int i, int i2) throws IOException {
        writeUInt32NoTag(C5728OooooO0.makeTag(i, i2));
    }

    public void writeUInt32(int i, int i2) throws IOException {
        writeTag(i, 0);
        writeUInt32NoTag(i2);
    }

    public void writeUInt32NoTag(int i) throws IOException {
        if (this.position <= this.oneVarintLimit) {
            while ((i & -128) != 0) {
                long j = this.position;
                this.position = j + 1;
                C5722OoooOOo.putByte(j, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            long j2 = this.position;
            this.position = 1 + j2;
            C5722OoooOOo.putByte(j2, (byte) i);
            return;
        }
        while (true) {
            long j3 = this.position;
            if (j3 >= this.limit) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.position), Long.valueOf(this.limit), 1}));
            } else if ((i & -128) == 0) {
                this.position = 1 + j3;
                C5722OoooOOo.putByte(j3, (byte) i);
                return;
            } else {
                this.position = j3 + 1;
                C5722OoooOOo.putByte(j3, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
        }
    }

    public void writeUInt64(int i, long j) throws IOException {
        writeTag(i, 0);
        writeUInt64NoTag(j);
    }

    public void writeUInt64NoTag(long j) throws IOException {
        if (this.position <= this.oneVarintLimit) {
            while ((j & -128) != 0) {
                long j2 = this.position;
                this.position = j2 + 1;
                C5722OoooOOo.putByte(j2, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            long j3 = this.position;
            this.position = 1 + j3;
            C5722OoooOOo.putByte(j3, (byte) ((int) j));
            return;
        }
        while (true) {
            long j4 = this.position;
            if (j4 >= this.limit) {
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.position), Long.valueOf(this.limit), 1}));
            } else if ((j & -128) == 0) {
                this.position = 1 + j4;
                C5722OoooOOo.putByte(j4, (byte) ((int) j));
                return;
            } else {
                this.position = j4 + 1;
                C5722OoooOOo.putByte(j4, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
        }
    }

    public void writeByteArray(int i, byte[] bArr, int i2, int i3) throws IOException {
        writeTag(i, 2);
        writeByteArrayNoTag(bArr, i2, i3);
    }

    public void writeLazy(ByteBuffer byteBuffer) throws IOException {
        write(byteBuffer);
    }

    public void writeMessage(int i, o0O0O00 o0o0o00, o0000 o0000) throws IOException {
        writeTag(i, 2);
        writeMessageNoTag(o0o0o00, o0000);
    }

    public void writeMessageNoTag(o0O0O00 o0o0o00, o0000 o0000) throws IOException {
        writeUInt32NoTag(((C6163eyd3OXAZgV) o0o0o00).getSerializedSize(o0000));
        o0000.writeTo(o0o0o00, this.wrapper);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
            long j = (long) i2;
            long j2 = this.position;
            if (this.limit - j >= j2) {
                C5722OoooOOo.copyMemory(bArr, (long) i, j2, j);
                this.position += j;
                return;
            }
        }
        if (bArr == null) {
            throw new NullPointerException("value");
        }
        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(this.position), Long.valueOf(this.limit), Integer.valueOf(i2)}));
    }

    public void write(ByteBuffer byteBuffer) throws IOException {
        try {
            int remaining = byteBuffer.remaining();
            repositionBuffer(this.position);
            this.buffer.put(byteBuffer);
            this.position += (long) remaining;
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }
}
