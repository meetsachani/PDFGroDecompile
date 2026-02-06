package oOOO0O0O.oO0oOOOo;

import android.util.Log;
import java.io.InputStream;

/* renamed from: oOOO0O0O.oO0oOOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public class C8287eyd3OXAZgV extends InputStream {
    private final C8280BsUTWEAMAI input;
    private long position = 0;

    public C8287eyd3OXAZgV(C8280BsUTWEAMAI bsUTWEAMAI) {
        this.input = bsUTWEAMAI;
    }

    public final int available() {
        this.input.seek(this.position);
        long length = this.input.length() - this.input.getPosition();
        if (length > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) length;
    }

    public final int read() {
        this.input.seek(this.position);
        if (this.input.R7N8DF4OVS()) {
            return -1;
        }
        int read = this.input.read();
        if (read != -1) {
            this.position++;
        } else {
            Log.e("PdfBox-Android", "read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return read;
    }

    public final long skip(long j) {
        this.input.seek(this.position);
        this.input.seek(this.position + j);
        this.position += j;
        return j;
    }

    public final int read(byte[] bArr, int i, int i2) {
        this.input.seek(this.position);
        if (this.input.R7N8DF4OVS()) {
            return -1;
        }
        int read = this.input.read(bArr, i, i2);
        if (read != -1) {
            this.position += (long) read;
        } else {
            Log.e("PdfBox-Android", "read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return read;
    }
}
