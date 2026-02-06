package oOOO0O0O.oO00oooo;

import com.google.protobuf.OooO;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o00oo0.OooOo;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o0O0O00;
import oOOO0O0O.oO00ooOo.C7598OoooOOo;

/* renamed from: oOOO0O0O.oO00oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7661HISPj7KHQ7 extends InputStream implements C7598OoooOOo {
    private o0O0O00 message;
    private final o00000O parser;
    private ByteArrayInputStream partial;

    public C7661HISPj7KHQ7(o0O0O00 o0o0o00, o00000O o00000o) {
        this.message = o0o0o00;
        this.parser = o00000o;
    }

    public final o00000O DxDJysLV5r() {
        return this.parser;
    }

    public final int Wja3o2vx62(OutputStream outputStream) {
        o0O0O00 o0o0o00 = this.message;
        if (o0o0o00 != null) {
            int serializedSize = o0o0o00.getSerializedSize();
            this.message.writeTo(outputStream);
            this.message = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = this.partial;
        if (byteArrayInputStream == null) {
            return 0;
        }
        OooOo oooOo = C7663eyd3OXAZgV.HISPj7KHQ7;
        C5505OooOOO0.OoooO0O(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int read = byteArrayInputStream.read(bArr);
            if (read == -1) {
                int i = (int) j;
                this.partial = null;
                return i;
            }
            outputStream.write(bArr, 0, read);
            j += (long) read;
        }
    }

    public final int available() {
        o0O0O00 o0o0o00 = this.message;
        if (o0o0o00 != null) {
            return o0o0o00.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.partial;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    public final o0O0O00 eyd3OXAZgV() {
        o0O0O00 o0o0o00 = this.message;
        if (o0o0o00 != null) {
            return o0o0o00;
        }
        throw new IllegalStateException("message not available");
    }

    public final int read() {
        if (this.message != null) {
            this.partial = new ByteArrayInputStream(this.message.toByteArray());
            this.message = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.partial;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    public final int read(byte[] bArr, int i, int i2) {
        o0O0O00 o0o0o00 = this.message;
        if (o0o0o00 != null) {
            int serializedSize = o0o0o00.getSerializedSize();
            if (serializedSize == 0) {
                this.message = null;
                this.partial = null;
                return -1;
            } else if (i2 >= serializedSize) {
                OooO newInstance = OooO.newInstance(bArr, i, serializedSize);
                this.message.writeTo(newInstance);
                newInstance.flush();
                newInstance.checkNoSpaceLeft();
                this.message = null;
                this.partial = null;
                return serializedSize;
            } else {
                this.partial = new ByteArrayInputStream(this.message.toByteArray());
                this.message = null;
            }
        }
        ByteArrayInputStream byteArrayInputStream = this.partial;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
