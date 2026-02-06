package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.ironsource.e4;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

public class a extends t {
    private static final long h;
    private static final long i;
    @Nullable
    static a j;
    private boolean e;
    @Nullable
    private a f;
    private long g;

    /* renamed from: com.mbridge.msdk.thrid.okio.a$a  reason: collision with other inner class name */
    public class C0238a implements r {
        final /* synthetic */ r a;

        public C0238a(r rVar) {
            this.a = rVar;
        }

        public void a(c cVar, long j) throws IOException {
            u.a(cVar.f5991b, 0, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    o oVar = cVar.a;
                    while (true) {
                        if (j2 >= 65536) {
                            break;
                        }
                        j2 += (long) (oVar.c - oVar.f5999b);
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        oVar = oVar.f;
                    }
                    a.this.h();
                    try {
                        this.a.a(cVar, j2);
                        j -= j2;
                        a.this.a(true);
                    } catch (IOException e) {
                        throw a.this.a(e);
                    } catch (Throwable th) {
                        a.this.a(false);
                        throw th;
                    }
                } else {
                    return;
                }
            }
        }

        public t b() {
            return a.this;
        }

        public void close() throws IOException {
            a.this.h();
            try {
                this.a.close();
                a.this.a(true);
            } catch (IOException e) {
                throw a.this.a(e);
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public void flush() throws IOException {
            a.this.h();
            try {
                this.a.flush();
                a.this.a(true);
            } catch (IOException e) {
                throw a.this.a(e);
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.a + ")";
        }
    }

    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
            r1.j();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r3 = this;
            L_0x0000:
                java.lang.Class<com.mbridge.msdk.thrid.okio.a> r0 = com.mbridge.msdk.thrid.okio.a.class
                monitor-enter(r0)     // Catch:{ InterruptedException -> 0x0000 }
                com.mbridge.msdk.thrid.okio.a r1 = com.mbridge.msdk.thrid.okio.a.g()     // Catch:{ all -> 0x000b }
                if (r1 != 0) goto L_0x000d
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                goto L_0x0000
            L_0x000b:
                r1 = move-exception
                goto L_0x001b
            L_0x000d:
                com.mbridge.msdk.thrid.okio.a r2 = com.mbridge.msdk.thrid.okio.a.j     // Catch:{ all -> 0x000b }
                if (r1 != r2) goto L_0x0016
                r1 = 0
                com.mbridge.msdk.thrid.okio.a.j = r1     // Catch:{ all -> 0x000b }
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                return
            L_0x0016:
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                r1.j()     // Catch:{ InterruptedException -> 0x0000 }
                goto L_0x0000
            L_0x001b:
                monitor-exit(r0)     // Catch:{ all -> 0x000b }
                throw r1     // Catch:{ InterruptedException -> 0x0000 }
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    private static synchronized void a(a aVar, long j2, boolean z) {
        synchronized (a.class) {
            try {
                if (j == null) {
                    j = new a();
                    new c().start();
                }
                long nanoTime = System.nanoTime();
                int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
                if (i2 != 0 && z) {
                    aVar.g = Math.min(j2, aVar.c() - nanoTime) + nanoTime;
                } else if (i2 != 0) {
                    aVar.g = j2 + nanoTime;
                } else if (z) {
                    aVar.g = aVar.c();
                } else {
                    throw new AssertionError();
                }
                long b2 = aVar.b(nanoTime);
                a aVar2 = j;
                while (true) {
                    a aVar3 = aVar2.f;
                    if (aVar3 == null) {
                        break;
                    } else if (b2 < aVar3.b(nanoTime)) {
                        break;
                    } else {
                        aVar2 = aVar2.f;
                    }
                }
                aVar.f = aVar2.f;
                aVar2.f = aVar;
                if (aVar2 == j) {
                    a.class.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long b(long j2) {
        return this.g - j2;
    }

    @Nullable
    public static a g() throws InterruptedException {
        a aVar = j.f;
        Class<a> cls = a.class;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            cls.wait(h);
            if (j.f != null || System.nanoTime() - nanoTime < i) {
                return null;
            }
            return j;
        }
        long b2 = aVar.b(System.nanoTime());
        if (b2 > 0) {
            long j2 = b2 / 1000000;
            cls.wait(j2, (int) (b2 - (1000000 * j2)));
            return null;
        }
        j.f = aVar.f;
        aVar.f = null;
        return aVar;
    }

    public final void h() {
        if (!this.e) {
            long f2 = f();
            boolean d = d();
            if (f2 != 0 || d) {
                this.e = true;
                a(this, f2, d);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final boolean i() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    public void j() {
    }

    public IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(e4.f);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public class b implements s {
        final /* synthetic */ s a;

        public b(s sVar) {
            this.a = sVar;
        }

        public long b(c cVar, long j) throws IOException {
            a.this.h();
            try {
                long b2 = this.a.b(cVar, j);
                a.this.a(true);
                return b2;
            } catch (IOException e) {
                throw a.this.a(e);
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public void close() throws IOException {
            try {
                this.a.close();
                a.this.a(true);
            } catch (IOException e) {
                throw a.this.a(e);
            } catch (Throwable th) {
                a.this.a(false);
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.a + ")";
        }

        public t b() {
            return a.this;
        }
    }

    private static synchronized boolean a(a aVar) {
        synchronized (a.class) {
            a aVar2 = j;
            while (aVar2 != null) {
                a aVar3 = aVar2.f;
                if (aVar3 == aVar) {
                    aVar2.f = aVar.f;
                    aVar.f = null;
                    return false;
                }
                aVar2 = aVar3;
            }
            return true;
        }
    }

    public final r a(r rVar) {
        return new C0238a(rVar);
    }

    public final s a(s sVar) {
        return new b(sVar);
    }

    public final void a(boolean z) throws IOException {
        if (i() && z) {
            throw b((IOException) null);
        }
    }

    public final IOException a(IOException iOException) throws IOException {
        if (!i()) {
            return iOException;
        }
        return b(iOException);
    }
}
