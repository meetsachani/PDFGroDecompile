package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import oOOO0O0O.o0o00oo0.C6149OoooOoO;
import oOOO0O0O.o0o00oo0.C6163eyd3OXAZgV;
import oOOO0O0O.o0o00oo0.OooO00o;
import oOOO0O0O.o0o00oo0.o0000;
import oOOO0O0O.o0o00oo0.o0O0O00;

/* renamed from: com.google.protobuf.OooO0o0  reason: case insensitive filesystem */
public final class C5689OooO0o0 extends OooO0OO {
    private final OooO00o out;

    public C5689OooO0o0(OooO00o oooO00o, int i) {
        super(i);
        if (oooO00o != null) {
            this.out = oooO00o;
            return;
        }
        throw new NullPointerException("out");
    }

    private void doFlush() throws IOException {
        this.out.write(this.buffer, 0, this.position);
        this.position = 0;
    }

    private void flushIfNotAvailable(int i) throws IOException {
        if (this.limit - this.position < i) {
            doFlush();
        }
    }

    public void flush() throws IOException {
        if (this.position > 0) {
            doFlush();
        }
    }

    public void write(byte b2) throws IOException {
        if (this.position == this.limit) {
            doFlush();
        }
        buffer(b2);
    }

    public void writeBool(int i, boolean z) throws IOException {
        flushIfNotAvailable(11);
        bufferTag(i, 0);
        buffer(z ? (byte) 1 : 0);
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
        flushIfNotAvailable(14);
        bufferTag(i, 5);
        bufferFixed32NoTag(i2);
    }

    public void writeFixed32NoTag(int i) throws IOException {
        flushIfNotAvailable(4);
        bufferFixed32NoTag(i);
    }

    public void writeFixed64(int i, long j) throws IOException {
        flushIfNotAvailable(18);
        bufferTag(i, 1);
        bufferFixed64NoTag(j);
    }

    public void writeFixed64NoTag(long j) throws IOException {
        flushIfNotAvailable(8);
        bufferFixed64NoTag(j);
    }

    public void writeInt32(int i, int i2) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i, 0);
        bufferInt32NoTag(i2);
    }

    public void writeInt32NoTag(int i) throws IOException {
        if (i >= 0) {
            writeUInt32NoTag(i);
        } else {
            writeUInt64NoTag((long) i);
        }
    }

    public void writeLazy(byte[] bArr, int i, int i2) throws IOException {
        flush();
        this.out.writeLazy(bArr, i, i2);
        this.totalBytesWritten += i2;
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
        int length = str.length() * 3;
        int computeUInt32SizeNoTag = OooO.computeUInt32SizeNoTag(length);
        int i = computeUInt32SizeNoTag + length;
        int i2 = this.limit;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int encode = C5726Ooooo00.encode(str, bArr, 0, length);
            writeUInt32NoTag(encode);
            writeLazy(bArr, 0, encode);
            return;
        }
        if (i > i2 - this.position) {
            doFlush();
        }
        int i3 = this.position;
        try {
            int computeUInt32SizeNoTag2 = OooO.computeUInt32SizeNoTag(str.length());
            if (computeUInt32SizeNoTag2 == computeUInt32SizeNoTag) {
                int i4 = i3 + computeUInt32SizeNoTag2;
                this.position = i4;
                int encode2 = C5726Ooooo00.encode(str, this.buffer, i4, this.limit - i4);
                this.position = i3;
                int i5 = (encode2 - i3) - computeUInt32SizeNoTag2;
                bufferUInt32NoTag(i5);
                this.position = encode2;
                this.totalBytesWritten += i5;
                return;
            }
            int encodedLength = C5726Ooooo00.encodedLength(str);
            bufferUInt32NoTag(encodedLength);
            this.position = C5726Ooooo00.encode(str, this.buffer, this.position, encodedLength);
            this.totalBytesWritten += encodedLength;
        } catch (Utf8$UnpairedSurrogateException e) {
            this.totalBytesWritten -= this.position - i3;
            this.position = i3;
            inefficientWriteStringNoTag(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
        }
    }

    public void writeTag(int i, int i2) throws IOException {
        writeUInt32NoTag(C5728OooooO0.makeTag(i, i2));
    }

    public void writeUInt32(int i, int i2) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i, 0);
        bufferUInt32NoTag(i2);
    }

    public void writeUInt32NoTag(int i) throws IOException {
        flushIfNotAvailable(5);
        bufferUInt32NoTag(i);
    }

    public void writeUInt64(int i, long j) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i, 0);
        bufferUInt64NoTag(j);
    }

    public void writeUInt64NoTag(long j) throws IOException {
        flushIfNotAvailable(10);
        bufferUInt64NoTag(j);
    }

    public void writeByteArray(int i, byte[] bArr, int i2, int i3) throws IOException {
        writeTag(i, 2);
        writeByteArrayNoTag(bArr, i2, i3);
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
        flush();
        this.out.write(bArr, i, i2);
        this.totalBytesWritten += i2;
    }

    public void writeLazy(ByteBuffer byteBuffer) throws IOException {
        flush();
        int remaining = byteBuffer.remaining();
        this.out.writeLazy(byteBuffer);
        this.totalBytesWritten += remaining;
    }

    public void write(ByteBuffer byteBuffer) throws IOException {
        flush();
        int remaining = byteBuffer.remaining();
        this.out.write(byteBuffer);
        this.totalBytesWritten += remaining;
    }
}
