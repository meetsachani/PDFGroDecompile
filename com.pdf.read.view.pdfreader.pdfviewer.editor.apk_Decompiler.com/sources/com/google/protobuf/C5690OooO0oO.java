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

/* renamed from: com.google.protobuf.OooO0oO  reason: case insensitive filesystem */
public final class C5690OooO0oO extends OooO {
    private final ByteBuffer buffer;
    private final int initialPosition;
    private final ByteBuffer originalBuffer;

    public C5690OooO0oO(ByteBuffer byteBuffer) {
        super();
        this.originalBuffer = byteBuffer;
        this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        this.initialPosition = byteBuffer.position();
    }

    private void encode(String str) throws IOException {
        try {
            C5726Ooooo00.encodeUtf8(str, this.buffer);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }

    public void flush() {
        C6149OoooOoO.position(this.originalBuffer, this.buffer.position());
    }

    public int getTotalBytesWritten() {
        return this.buffer.position() - this.initialPosition;
    }

    public int spaceLeft() {
        return this.buffer.remaining();
    }

    public void write(byte b2) throws IOException {
        try {
            this.buffer.put(b2);
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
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
        try {
            this.buffer.putInt(i);
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }

    public void writeFixed64(int i, long j) throws IOException {
        writeTag(i, 1);
        writeFixed64NoTag(j);
    }

    public void writeFixed64NoTag(long j) throws IOException {
        try {
            this.buffer.putLong(j);
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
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
        int position = this.buffer.position();
        try {
            int computeUInt32SizeNoTag = OooO.computeUInt32SizeNoTag(str.length() * 3);
            int computeUInt32SizeNoTag2 = OooO.computeUInt32SizeNoTag(str.length());
            if (computeUInt32SizeNoTag2 == computeUInt32SizeNoTag) {
                int position2 = this.buffer.position() + computeUInt32SizeNoTag2;
                C6149OoooOoO.position(this.buffer, position2);
                encode(str);
                int position3 = this.buffer.position();
                C6149OoooOoO.position(this.buffer, position);
                writeUInt32NoTag(position3 - position2);
                C6149OoooOoO.position(this.buffer, position3);
                return;
            }
            writeUInt32NoTag(C5726Ooooo00.encodedLength(str));
            encode(str);
        } catch (Utf8$UnpairedSurrogateException e) {
            C6149OoooOoO.position(this.buffer, position);
            inefficientWriteStringNoTag(str, e);
        } catch (IllegalArgumentException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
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
        while ((i & -128) != 0) {
            this.buffer.put((byte) ((i & 127) | 128));
            i >>>= 7;
        }
        try {
            this.buffer.put((byte) i);
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }

    public void writeUInt64(int i, long j) throws IOException {
        writeTag(i, 0);
        writeUInt64NoTag(j);
    }

    public void writeUInt64NoTag(long j) throws IOException {
        while ((-128 & j) != 0) {
            this.buffer.put((byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        try {
            this.buffer.put((byte) ((int) j));
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }

    public void writeByteArray(int i, byte[] bArr, int i2, int i3) throws IOException {
        writeTag(i, 2);
        writeByteArrayNoTag(bArr, i2, i3);
    }

    public void writeLazy(ByteBuffer byteBuffer) throws IOException {
        write(byteBuffer);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            this.buffer.put(bArr, i, i2);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        } catch (BufferOverflowException e2) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e2);
        }
    }

    public void writeMessage(int i, o0O0O00 o0o0o00, o0000 o0000) throws IOException {
        writeTag(i, 2);
        writeMessageNoTag(o0o0o00, o0000);
    }

    public void writeMessageNoTag(o0O0O00 o0o0o00, o0000 o0000) throws IOException {
        writeUInt32NoTag(((C6163eyd3OXAZgV) o0o0o00).getSerializedSize(o0000));
        o0000.writeTo(o0o0o00, this.wrapper);
    }

    public void write(ByteBuffer byteBuffer) throws IOException {
        try {
            this.buffer.put(byteBuffer);
        } catch (BufferOverflowException e) {
            throw new CodedOutputStream$OutOfSpaceException((Throwable) e);
        }
    }
}
