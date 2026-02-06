package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okio.c;
import com.mbridge.msdk.thrid.okio.e;
import java.io.Closeable;
import java.io.InputStream;

public abstract class z implements Closeable {

    public static class a extends z {
        final /* synthetic */ long a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f5987b;

        public a(s sVar, long j, e eVar) {
            this.a = j;
            this.f5987b = eVar;
        }

        public long h() {
            return this.a;
        }

        public e k() {
            return this.f5987b;
        }
    }

    public static z a(s sVar, byte[] bArr) {
        return a(sVar, (long) bArr.length, new c().write(bArr));
    }

    public void close() {
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Closeable) k());
    }

    public final InputStream d() {
        return k().j();
    }

    public abstract long h();

    public abstract e k();

    public static z a(s sVar, long j, e eVar) {
        if (eVar != null) {
            return new a(sVar, j, eVar);
        }
        throw new NullPointerException("source == null");
    }
}
