package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.thrid.okhttp.internal.http2.d;
import com.mbridge.msdk.thrid.okio.c;
import com.mbridge.msdk.thrid.okio.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

final class j implements Closeable {
    private static final Logger g = Logger.getLogger(e.class.getName());
    private final d a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5961b;
    private final c c;
    private int d = 16384;
    private boolean e;
    final d.b f;

    public j(com.mbridge.msdk.thrid.okio.d dVar, boolean z) {
        this.a = dVar;
        this.f5961b = z;
        c cVar = new c();
        this.c = cVar;
        this.f = new d.b(cVar);
    }

    public synchronized void a(m mVar) throws IOException {
        try {
            if (!this.e) {
                this.d = mVar.c(this.d);
                if (mVar.b() != -1) {
                    this.f.b(mVar.b());
                }
                a(0, 0, (byte) 4, (byte) 1);
                this.a.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b(m mVar) throws IOException {
        try {
            if (!this.e) {
                int i = 0;
                a(0, mVar.d() * 6, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (mVar.d(i)) {
                        this.a.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.a.writeInt(mVar.a(i));
                    }
                    i++;
                }
                this.a.flush();
            } else {
                throw new IOException("closed");
            }
        } finally {
        }
    }

    public synchronized void close() throws IOException {
        this.e = true;
        this.a.close();
    }

    public synchronized void d() throws IOException {
        try {
            if (this.e) {
                throw new IOException("closed");
            } else if (this.f5961b) {
                Logger logger = g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a(">> CONNECTION %s", e.a.b()));
                }
                this.a.write(e.a.g());
                this.a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (!this.e) {
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public int h() {
        return this.d;
    }

    public synchronized void a(int i, int i2, List<c> list) throws IOException {
        if (!this.e) {
            this.f.a(list);
            long size = this.c.size();
            int min = (int) Math.min((long) (this.d - 4), size);
            long j = (long) min;
            int i3 = (size > j ? 1 : (size == j ? 0 : -1));
            a(i, min + 4, (byte) 5, i3 == 0 ? (byte) 4 : 0);
            this.a.writeInt(i2 & Integer.MAX_VALUE);
            this.a.a(this.c, j);
            if (i3 > 0) {
                b(i, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    private void b(int i, long j) throws IOException {
        while (j > 0) {
            int min = (int) Math.min((long) this.d, j);
            long j2 = (long) min;
            j -= j2;
            a(i, min, (byte) 9, j == 0 ? (byte) 4 : 0);
            this.a.a(this.c, j2);
        }
    }

    public synchronized void a(boolean z, int i, int i2, List<c> list) throws IOException {
        if (!this.e) {
            a(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, b bVar) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        } else if (bVar.a != -1) {
            a(i, 4, (byte) 3, (byte) 0);
            this.a.writeInt(bVar.a);
            this.a.flush();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void a(boolean z, int i, c cVar, int i2) throws IOException {
        if (!this.e) {
            a(i, z ? (byte) 1 : 0, cVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    public void a(int i, byte b2, c cVar, int i2) throws IOException {
        a(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.a.a(cVar, (long) i2);
        }
    }

    public synchronized void a(boolean z, int i, int i2) throws IOException {
        if (!this.e) {
            a(0, 8, (byte) 6, z ? (byte) 1 : 0);
            this.a.writeInt(i);
            this.a.writeInt(i2);
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i, b bVar, byte[] bArr) throws IOException {
        try {
            if (this.e) {
                throw new IOException("closed");
            } else if (bVar.a != -1) {
                a(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.a.writeInt(i);
                this.a.writeInt(bVar.a);
                if (bArr.length > 0) {
                    this.a.write(bArr);
                }
                this.a.flush();
            } else {
                throw e.a("errorCode.httpCode == -1", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(int i, long j) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        } else if (j == 0 || j > 2147483647L) {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        } else {
            a(i, 4, (byte) 8, (byte) 0);
            this.a.writeInt((int) j);
            this.a.flush();
        }
    }

    public void a(int i, int i2, byte b2, byte b3) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i, i2, b2, b3));
        }
        int i3 = this.d;
        if (i2 > i3) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        } else if ((Integer.MIN_VALUE & i) == 0) {
            a(this.a, i2);
            this.a.writeByte(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.a.writeByte(b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.a.writeInt(i & Integer.MAX_VALUE);
        } else {
            throw e.a("reserved bit set: %s", Integer.valueOf(i));
        }
    }

    private static void a(com.mbridge.msdk.thrid.okio.d dVar, int i) throws IOException {
        dVar.writeByte((i >>> 16) & 255);
        dVar.writeByte((i >>> 8) & 255);
        dVar.writeByte(i & 255);
    }

    public void a(boolean z, int i, List<c> list) throws IOException {
        if (!this.e) {
            this.f.a(list);
            long size = this.c.size();
            int min = (int) Math.min((long) this.d, size);
            long j = (long) min;
            int i2 = (size > j ? 1 : (size == j ? 0 : -1));
            byte b2 = i2 == 0 ? (byte) 4 : 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            a(i, min, (byte) 1, b2);
            this.a.a(this.c, j);
            if (i2 > 0) {
                b(i, size - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
