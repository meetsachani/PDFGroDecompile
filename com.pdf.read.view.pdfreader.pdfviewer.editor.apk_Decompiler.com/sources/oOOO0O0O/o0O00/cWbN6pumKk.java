package oOOO0O0O.o0O00;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class cWbN6pumKk implements Closeable {
    private static final byte CR = 13;
    private static final byte LF = 10;
    private byte[] buf;
    /* access modifiers changed from: private */
    public final Charset charset;
    private int end;
    private final InputStream in;
    private int pos;

    public cWbN6pumKk(FileInputStream fileInputStream) {
        Charset charset2 = SJowARcXwM.HISPj7KHQ7;
        if (charset2 == null) {
            throw null;
        } else if (charset2.equals(charset2)) {
            this.in = fileInputStream;
            this.charset = charset2;
            this.buf = new byte[8192];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    public final String DxDJysLV5r() {
        int i;
        synchronized (this.in) {
            try {
                byte[] bArr = this.buf;
                if (bArr != null) {
                    if (this.pos >= this.end) {
                        int read = this.in.read(bArr, 0, bArr.length);
                        if (read != -1) {
                            this.pos = 0;
                            this.end = read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    for (int i2 = this.pos; i2 != this.end; i2++) {
                        byte[] bArr2 = this.buf;
                        if (bArr2[i2] == 10) {
                            int i3 = this.pos;
                            if (i2 != i3) {
                                i = i2 - 1;
                                if (bArr2[i] == 13) {
                                    String str = new String(bArr2, i3, i - i3, this.charset.name());
                                    this.pos = i2 + 1;
                                    return str;
                                }
                            }
                            i = i2;
                            String str2 = new String(bArr2, i3, i - i3, this.charset.name());
                            this.pos = i2 + 1;
                            return str2;
                        }
                    }
                    R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(this, (this.end - this.pos) + 80, 0);
                    while (true) {
                        byte[] bArr3 = this.buf;
                        int i4 = this.pos;
                        r7n8df4ovs.write(bArr3, i4, this.end - i4);
                        this.end = -1;
                        InputStream inputStream = this.in;
                        byte[] bArr4 = this.buf;
                        int read2 = inputStream.read(bArr4, 0, bArr4.length);
                        if (read2 != -1) {
                            this.pos = 0;
                            this.end = read2;
                            int i5 = 0;
                            while (true) {
                                if (i5 != this.end) {
                                    byte[] bArr5 = this.buf;
                                    if (bArr5[i5] == 10) {
                                        int i6 = this.pos;
                                        if (i5 != i6) {
                                            r7n8df4ovs.write(bArr5, i6, i5 - i6);
                                        }
                                        this.pos = i5 + 1;
                                        String r7n8df4ovs2 = r7n8df4ovs.toString();
                                        return r7n8df4ovs2;
                                    }
                                    i5++;
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                } else {
                    throw new IOException("LineReader is closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void close() {
        synchronized (this.in) {
            try {
                if (this.buf != null) {
                    this.buf = null;
                    this.in.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.end == -1;
    }
}
