package com.inmobi.media;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

public final class Yb implements Closeable {
    public final FileInputStream a;

    /* renamed from: b  reason: collision with root package name */
    public final Charset f4448b;
    public byte[] c;
    public int d;
    public int e;

    public Yb(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (charset.equals(Wc.a)) {
            this.a = fileInputStream;
            this.f4448b = charset;
            this.c = new byte[8192];
            return;
        }
        throw new IllegalArgumentException("Unsupported encoding");
    }

    public final String a() {
        int i;
        synchronized (this.a) {
            try {
                byte[] bArr = this.c;
                if (bArr != null) {
                    if (this.d >= this.e) {
                        int read = this.a.read(bArr, 0, bArr.length);
                        if (read != -1) {
                            this.d = 0;
                            this.e = read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    for (int i2 = this.d; i2 != this.e; i2++) {
                        byte[] bArr2 = this.c;
                        if (bArr2[i2] == 10) {
                            int i3 = this.d;
                            if (i2 != i3) {
                                i = i2 - 1;
                                if (bArr2[i] == 13) {
                                    String str = new String(bArr2, i3, i - i3, this.f4448b.name());
                                    this.d = i2 + 1;
                                    return str;
                                }
                            }
                            i = i2;
                            String str2 = new String(bArr2, i3, i - i3, this.f4448b.name());
                            this.d = i2 + 1;
                            return str2;
                        }
                    }
                    Xb xb = new Xb(this, (this.e - this.d) + 80);
                    while (true) {
                        byte[] bArr3 = this.c;
                        int i4 = this.d;
                        xb.write(bArr3, i4, this.e - i4);
                        this.e = -1;
                        FileInputStream fileInputStream = this.a;
                        byte[] bArr4 = this.c;
                        int read2 = fileInputStream.read(bArr4, 0, bArr4.length);
                        if (read2 != -1) {
                            this.d = 0;
                            this.e = read2;
                            int i5 = 0;
                            while (true) {
                                if (i5 != this.e) {
                                    byte[] bArr5 = this.c;
                                    if (bArr5[i5] == 10) {
                                        int i6 = this.d;
                                        if (i5 != i6) {
                                            xb.write(bArr5, i6, i5 - i6);
                                        }
                                        this.d = i5 + 1;
                                        String xb2 = xb.toString();
                                        return xb2;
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
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
