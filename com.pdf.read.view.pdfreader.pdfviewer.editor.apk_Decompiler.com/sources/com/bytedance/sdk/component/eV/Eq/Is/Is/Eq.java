package com.bytedance.sdk.component.eV.Eq.Is.Is;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

class Eq implements Closeable {
    private int EM;
    private byte[] Eq;
    private final InputStream Is;
    private int eV;
    /* access modifiers changed from: private */
    public final Charset vDE;

    public Eq(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void Eq() throws IOException {
        InputStream inputStream = this.Is;
        byte[] bArr = this.Eq;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.EM = 0;
            this.eV = read;
            return;
        }
        throw new EOFException();
    }

    public void close() throws IOException {
        synchronized (this.Is) {
            try {
                if (this.Eq != null) {
                    this.Eq = null;
                    this.Is.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean vDE() {
        return this.eV == -1;
    }

    public Eq(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        } else if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        } else if (charset.equals(EM.Is)) {
            this.Is = inputStream;
            this.vDE = charset;
            this.Eq = new byte[i];
        } else {
            throw new IllegalArgumentException("Unsupported encoding");
        }
    }

    public String Is() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.Is) {
            try {
                if (this.Eq != null) {
                    if (this.EM >= this.eV) {
                        Eq();
                    }
                    for (int i3 = this.EM; i3 != this.eV; i3++) {
                        byte[] bArr2 = this.Eq;
                        if (bArr2[i3] == 10) {
                            int i4 = this.EM;
                            if (i3 != i4) {
                                i2 = i3 - 1;
                                if (bArr2[i2] == 13) {
                                    String str = new String(bArr2, i4, i2 - i4, this.vDE.name());
                                    this.EM = i3 + 1;
                                    return str;
                                }
                            }
                            i2 = i3;
                            String str2 = new String(bArr2, i4, i2 - i4, this.vDE.name());
                            this.EM = i3 + 1;
                            return str2;
                        }
                    }
                    AnonymousClass1 r1 = new ByteArrayOutputStream((this.eV - this.EM) + 80) {
                        public String toString() {
                            int i = this.count;
                            if (i > 0 && this.buf[i - 1] == 13) {
                                i--;
                            }
                            try {
                                return new String(this.buf, 0, i, Eq.this.vDE.name());
                            } catch (UnsupportedEncodingException e) {
                                throw new AssertionError(e);
                            }
                        }
                    };
                    loop1:
                    while (true) {
                        byte[] bArr3 = this.Eq;
                        int i5 = this.EM;
                        r1.write(bArr3, i5, this.eV - i5);
                        this.eV = -1;
                        Eq();
                        i = this.EM;
                        while (true) {
                            if (i != this.eV) {
                                bArr = this.Eq;
                                if (bArr[i] == 10) {
                                    break loop1;
                                }
                                i++;
                            }
                        }
                    }
                    int i6 = this.EM;
                    if (i != i6) {
                        r1.write(bArr, i6, i - i6);
                    }
                    this.EM = i + 1;
                    String r12 = r1.toString();
                    return r12;
                }
                throw new IOException("LineReader is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
