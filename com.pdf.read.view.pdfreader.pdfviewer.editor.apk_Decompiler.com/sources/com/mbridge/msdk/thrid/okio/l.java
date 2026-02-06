package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.ironsource.e4;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class l {
    static final Logger a = Logger.getLogger(l.class.getName());

    public static class a implements r {
        final /* synthetic */ t a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f5995b;

        public a(t tVar, OutputStream outputStream) {
            this.a = tVar;
            this.f5995b = outputStream;
        }

        public void a(c cVar, long j) throws IOException {
            u.a(cVar.f5991b, 0, j);
            while (j > 0) {
                this.a.e();
                o oVar = cVar.a;
                int min = (int) Math.min(j, (long) (oVar.c - oVar.f5999b));
                this.f5995b.write(oVar.a, oVar.f5999b, min);
                int i = oVar.f5999b + min;
                oVar.f5999b = i;
                long j2 = (long) min;
                j -= j2;
                cVar.f5991b -= j2;
                if (i == oVar.c) {
                    cVar.a = oVar.b();
                    p.a(oVar);
                }
            }
        }

        public t b() {
            return this.a;
        }

        public void close() throws IOException {
            this.f5995b.close();
        }

        public void flush() throws IOException {
            this.f5995b.flush();
        }

        public String toString() {
            return "sink(" + this.f5995b + ")";
        }
    }

    public static class c extends a {
        final /* synthetic */ Socket k;

        public c(Socket socket) {
            this.k = socket;
        }

        public IOException b(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(e4.f);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public void j() {
            try {
                this.k.close();
            } catch (Exception e) {
                Logger logger = l.a;
                Level level = Level.WARNING;
                logger.log(level, "Failed to close timed out socket " + this.k, e);
            } catch (AssertionError e2) {
                if (l.a(e2)) {
                    Logger logger2 = l.a;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Failed to close timed out socket " + this.k, e2);
                    return;
                }
                throw e2;
            }
        }
    }

    private l() {
    }

    public static e a(s sVar) {
        return new n(sVar);
    }

    public static s b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            a c2 = c(socket);
            return c2.a(a(socket.getInputStream(), (t) c2));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    private static a c(Socket socket) {
        return new c(socket);
    }

    public static d a(r rVar) {
        return new m(rVar);
    }

    private static r a(OutputStream outputStream, t tVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (tVar != null) {
            return new a(tVar, outputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static r a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            a c2 = c(socket);
            return c2.a(a(socket.getOutputStream(), (t) c2));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    public static s a(InputStream inputStream) {
        return a(inputStream, new t());
    }

    private static s a(InputStream inputStream, t tVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (tVar != null) {
            return new b(tVar, inputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static class b implements s {
        final /* synthetic */ t a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InputStream f5996b;

        public b(t tVar, InputStream inputStream) {
            this.a = tVar;
            this.f5996b = inputStream;
        }

        public long b(c cVar, long j) throws IOException {
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
            } else if (i == 0) {
                return 0;
            } else {
                try {
                    this.a.e();
                    o b2 = cVar.b(1);
                    int read = this.f5996b.read(b2.a, b2.c, (int) Math.min(j, (long) (8192 - b2.c)));
                    if (read == -1) {
                        return -1;
                    }
                    b2.c += read;
                    long j2 = (long) read;
                    cVar.f5991b += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (l.a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }
        }

        public void close() throws IOException {
            this.f5996b.close();
        }

        public String toString() {
            return "source(" + this.f5996b + ")";
        }

        public t b() {
            return this.a;
        }
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
