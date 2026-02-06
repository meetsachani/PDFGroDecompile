package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.http2.d;
import com.mbridge.msdk.thrid.okio.e;
import com.mbridge.msdk.thrid.okio.f;
import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

final class h implements Closeable {
    static final Logger e = Logger.getLogger(e.class.getName());
    private final e a;

    /* renamed from: b  reason: collision with root package name */
    private final a f5956b;
    private final boolean c;
    final d.a d;

    public interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<c> list) throws IOException;

        void a(int i, long j);

        void a(int i, b bVar);

        void a(int i, b bVar, f fVar);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<c> list);

        void a(boolean z, int i, e eVar, int i2) throws IOException;

        void a(boolean z, m mVar);
    }

    public h(e eVar, boolean z) {
        this.a = eVar;
        this.c = z;
        a aVar = new a(eVar);
        this.f5956b = aVar;
        this.d = new d.a(4096, aVar);
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int readInt = this.a.readInt();
            int readInt2 = this.a.readInt();
            int i3 = i - 8;
            b a2 = b.a(readInt2);
            if (a2 != null) {
                f fVar = f.e;
                if (i3 > 0) {
                    fVar = this.a.b((long) i3);
                }
                bVar.a(readInt, a2, fVar);
                return;
            }
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
        } else {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b2 & 1) != 0;
            if ((b2 & 8) != 0) {
                s = (short) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            if ((b2 & 32) != 0) {
                a(bVar, i2);
                i -= 5;
            }
            bVar.a(z, i2, -1, a(a(i, b2, s), s, b2, i2));
            return;
        }
        throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i == 8) {
            boolean z = false;
            if (i2 == 0) {
                int readInt = this.a.readInt();
                int readInt2 = this.a.readInt();
                if ((b2 & 1) != 0) {
                    z = true;
                }
                bVar.a(z, readInt, readInt2);
                return;
            }
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        } else if (i2 != 0) {
            a(bVar, i2);
        } else {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b2 & 8) != 0) {
                s = (short) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
            bVar.a(i2, this.a.readInt() & Integer.MAX_VALUE, a(a(i - 4, b2, s), s, b2, i2));
            return;
        }
        throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        } else if (i2 != 0) {
            int readInt = this.a.readInt();
            b a2 = b.a(readInt);
            if (a2 != null) {
                bVar.a(i2, a2);
                return;
            }
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
        } else {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b2 & 1) != 0) {
            if (i == 0) {
                bVar.a();
                return;
            }
            throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i % 6 == 0) {
            m mVar = new m();
            for (int i3 = 0; i3 < i; i3 += 6) {
                short readShort = this.a.readShort() & 65535;
                int readInt = this.a.readInt();
                if (readShort != 2) {
                    if (readShort == 3) {
                        readShort = 4;
                    } else if (readShort != 4) {
                        if (readShort == 5 && (readInt < 16384 || readInt > 16777215)) {
                            throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                        }
                    } else if (readInt >= 0) {
                        readShort = 7;
                    } else {
                        throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    }
                } else if (!(readInt == 0 || readInt == 1)) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
                mVar.a(readShort, readInt);
            }
            bVar.a(false, mVar);
        } else {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i == 4) {
            long readInt = ((long) this.a.readInt()) & 2147483647L;
            if (readInt != 0) {
                bVar.a(i2, readInt);
                return;
            }
            throw e.b("windowSizeIncrement was 0", Long.valueOf(readInt));
        }
        throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    public void a(b bVar) throws IOException {
        if (!this.c) {
            e eVar = this.a;
            f fVar = e.a;
            f b2 = eVar.b((long) fVar.e());
            Logger logger = e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(c.a("<< CONNECTION %s", b2.b()));
            }
            if (!fVar.equals(b2)) {
                throw e.b("Expected a connection header but was %s", b2.h());
            }
        } else if (!a(true, bVar)) {
            throw e.b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    public void close() throws IOException {
        this.a.close();
    }

    public static final class a implements s {
        private final e a;

        /* renamed from: b  reason: collision with root package name */
        int f5957b;
        byte c;
        int d;
        int e;
        short f;

        public a(e eVar) {
            this.a = eVar;
        }

        private void d() throws IOException {
            int i = this.d;
            int a2 = h.a(this.a);
            this.e = a2;
            this.f5957b = a2;
            byte readByte = (byte) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.c = (byte) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            Logger logger = h.e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, this.d, this.f5957b, readByte, this.c));
            }
            int readInt = this.a.readInt() & Integer.MAX_VALUE;
            this.d = readInt;
            if (readByte != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
            } else if (readInt != i) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            while (true) {
                int i = this.e;
                if (i == 0) {
                    this.a.skip((long) this.f);
                    this.f = 0;
                    if ((this.c & 4) != 0) {
                        return -1;
                    }
                    d();
                } else {
                    long b2 = this.a.b(cVar, Math.min(j, (long) i));
                    if (b2 == -1) {
                        return -1;
                    }
                    this.e = (int) (((long) this.e) - b2);
                    return b2;
                }
            }
        }

        public void close() throws IOException {
        }

        public t b() {
            return this.a.b();
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.a.e(9);
            int a2 = a(this.a);
            if (a2 < 0 || a2 > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a2));
            }
            byte readByte = (byte) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                int readInt = this.a.readInt() & Integer.MAX_VALUE;
                Logger logger = e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(e.a(true, readInt, a2, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        a(bVar, a2, readByte2, readInt);
                        break;
                    case 1:
                        c(bVar, a2, readByte2, readInt);
                        break;
                    case 2:
                        e(bVar, a2, readByte2, readInt);
                        break;
                    case 3:
                        g(bVar, a2, readByte2, readInt);
                        break;
                    case 4:
                        h(bVar, a2, readByte2, readInt);
                        break;
                    case 5:
                        f(bVar, a2, readByte2, readInt);
                        break;
                    case 6:
                        d(bVar, a2, readByte2, readInt);
                        break;
                    case 7:
                        b(bVar, a2, readByte2, readInt);
                        break;
                    case 8:
                        i(bVar, a2, readByte2, readInt);
                        break;
                    default:
                        this.a.skip((long) a2);
                        break;
                }
                return true;
            }
            throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
        } catch (IOException unused) {
            return false;
        }
    }

    private List<c> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.f5956b;
        aVar.e = i;
        aVar.f5957b = i;
        aVar.f = s;
        aVar.c = b2;
        aVar.d = i2;
        this.d.f();
        return this.d.c();
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b2 & 1) != 0;
            if ((b2 & 32) == 0) {
                if ((b2 & 8) != 0) {
                    s = (short) (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
                bVar.a(z, i2, this.a, a(i, b2, s));
                this.a.skip((long) s);
                return;
            }
            throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    private void a(b bVar, int i) throws IOException {
        int readInt = this.a.readInt();
        bVar.a(i, readInt & Integer.MAX_VALUE, (this.a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    public static int a(e eVar) throws IOException {
        return (eVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((eVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((eVar.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
