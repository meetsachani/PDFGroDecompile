package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.thrid.okio.f;
import okhttp3.internal.http2.Header;

public final class c {
    public static final f d = f.c(":");
    public static final f e = f.c(Header.RESPONSE_STATUS_UTF8);
    public static final f f = f.c(Header.TARGET_METHOD_UTF8);
    public static final f g = f.c(Header.TARGET_PATH_UTF8);
    public static final f h = f.c(Header.TARGET_SCHEME_UTF8);
    public static final f i = f.c(Header.TARGET_AUTHORITY_UTF8);
    public final f a;

    /* renamed from: b  reason: collision with root package name */
    public final f f5934b;
    final int c;

    public interface a {
    }

    public c(String str, String str2) {
        this(f.c(str), f.c(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.a) && this.f5934b.equals(cVar.f5934b);
    }

    public int hashCode() {
        return this.f5934b.hashCode() + ((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public String toString() {
        return com.mbridge.msdk.thrid.okhttp.internal.c.a("%s: %s", this.a.h(), this.f5934b.h());
    }

    public c(f fVar, String str) {
        this(fVar, f.c(str));
    }

    public c(f fVar, f fVar2) {
        this.a = fVar;
        this.f5934b = fVar2;
        this.c = fVar2.e() + fVar.e() + 32;
    }
}
