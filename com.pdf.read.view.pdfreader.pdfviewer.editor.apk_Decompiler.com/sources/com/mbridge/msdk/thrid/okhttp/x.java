package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okio.d;
import java.io.IOException;

public abstract class x {

    public static class a extends x {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ byte[] f5984b;
        final /* synthetic */ int c;

        public a(s sVar, int i, byte[] bArr, int i2) {
            this.a = i;
            this.f5984b = bArr;
            this.c = i2;
        }

        public long a() {
            return (long) this.a;
        }

        public s b() {
            return null;
        }

        public void a(d dVar) throws IOException {
            dVar.write(this.f5984b, this.c, this.a);
        }
    }

    public static x a(s sVar, byte[] bArr) {
        return a(sVar, bArr, 0, bArr.length);
    }

    public abstract long a() throws IOException;

    public abstract void a(d dVar) throws IOException;

    public abstract s b();

    public static x a(s sVar, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            c.a((long) bArr.length, (long) i, (long) i2);
            return new a(sVar, i2, bArr, i);
        }
        throw new NullPointerException("content == null");
    }
}
