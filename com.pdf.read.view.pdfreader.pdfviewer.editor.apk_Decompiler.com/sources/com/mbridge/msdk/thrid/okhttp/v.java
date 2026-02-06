package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.e4;
import com.mbridge.msdk.thrid.okhttp.internal.cache.c;
import com.mbridge.msdk.thrid.okhttp.internal.http.g;
import com.mbridge.msdk.thrid.okhttp.internal.http.j;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

final class v implements d {
    final t a;

    /* renamed from: b  reason: collision with root package name */
    final j f5980b;
    final com.mbridge.msdk.thrid.okio.a c;
    /* access modifiers changed from: private */
    public n d;
    final w e;
    final boolean f;
    private boolean g;

    public class a extends com.mbridge.msdk.thrid.okio.a {
        public a() {
        }

        public void j() {
            v.this.cancel();
        }
    }

    public final class b extends com.mbridge.msdk.thrid.okhttp.internal.b {
        static final /* synthetic */ boolean c = true;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v f5981b;

        public void a(ExecutorService executorService) {
            if (c || !Thread.holdsLock(this.f5981b.a.j())) {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.f5981b.d.callFailed(this.f5981b, interruptedIOException);
                    throw null;
                } catch (Throwable th) {
                    this.f5981b.a.j().a(this);
                    throw th;
                }
            } else {
                throw new AssertionError();
            }
        }

        public void b() {
            boolean z;
            Throwable th;
            this.f5981b.c.h();
            try {
                this.f5981b.c();
                try {
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            } catch (IOException e) {
                this.f5981b.d.callFailed(this.f5981b, this.f5981b.a(e));
                throw null;
            } catch (Throwable th3) {
                this.f5981b.a.j().a(this);
                throw th3;
            }
        }

        public v c() {
            return this.f5981b;
        }

        public String d() {
            return this.f5981b.e.g().g();
        }
    }

    private v(t tVar, w wVar, boolean z) {
        this.a = tVar;
        this.e = wVar;
        this.f = z;
        this.f5980b = new j(tVar, z);
        a aVar = new a();
        this.c = aVar;
        aVar.a((long) tVar.b(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public v clone() {
        return a(this.a, this.e, this.f);
    }

    public y c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.p());
        arrayList.add(this.f5980b);
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.a(this.a.i()));
        this.a.q();
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.cache.a((c) null));
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.connection.a(this.a));
        if (!this.f) {
            arrayList.addAll(this.a.r());
        }
        arrayList.add(new com.mbridge.msdk.thrid.okhttp.internal.http.b(this.f));
        y a2 = new g(arrayList, (com.mbridge.msdk.thrid.okhttp.internal.connection.g) null, (com.mbridge.msdk.thrid.okhttp.internal.http.c) null, (com.mbridge.msdk.thrid.okhttp.internal.connection.c) null, 0, this.e, this, this.d, this.a.e(), this.a.y(), this.a.C()).a(this.e);
        if (!this.f5980b.b()) {
            return a2;
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Closeable) a2);
        throw new IOException("Canceled");
    }

    public void cancel() {
        this.f5980b.a();
    }

    public y d() throws IOException {
        synchronized (this) {
            if (!this.g) {
                this.g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        a();
        this.c.h();
        this.d.callStart(this);
        try {
            this.a.j().a(this);
            y c2 = c();
            if (c2 != null) {
                this.a.j().b(this);
                return c2;
            }
            throw new IOException("Canceled");
        } catch (IOException e2) {
            IOException a2 = a(e2);
            this.d.callFailed(this, a2);
            throw a2;
        } catch (Throwable th) {
            this.a.j().b(this);
            throw th;
        }
    }

    public boolean h() {
        return this.f5980b.b();
    }

    public static v a(t tVar, w wVar, boolean z) {
        v vVar = new v(tVar, wVar, z);
        vVar.d = tVar.l().a(vVar);
        return vVar;
    }

    public IOException a(IOException iOException) {
        if (!this.c.i()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(e4.f);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    private void a() {
        this.f5980b.a(com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("response.body().close()"));
    }
}
