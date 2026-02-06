package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.InetSocketAddress;
import java.net.Proxy;

public final class a0 {
    final a a;

    /* renamed from: b  reason: collision with root package name */
    final Proxy f5902b;
    final InetSocketAddress c;

    public a0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        } else if (proxy == null) {
            throw new NullPointerException("proxy == null");
        } else if (inetSocketAddress != null) {
            this.a = aVar;
            this.f5902b = proxy;
            this.c = inetSocketAddress;
        } else {
            throw new NullPointerException("inetSocketAddress == null");
        }
    }

    public a a() {
        return this.a;
    }

    public Proxy b() {
        return this.f5902b;
    }

    public boolean c() {
        return this.a.i != null && this.f5902b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            return a0Var.a.equals(this.a) && a0Var.f5902b.equals(this.f5902b) && a0Var.c.equals(this.c);
        }
    }

    public int hashCode() {
        int hashCode = this.f5902b.hashCode();
        return this.c.hashCode() + ((hashCode + ((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31);
    }

    public String toString() {
        return "Route{" + this.c + "}";
    }
}
