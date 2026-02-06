package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.d;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.q;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

public final class f {
    private final com.mbridge.msdk.thrid.okhttp.a a;

    /* renamed from: b  reason: collision with root package name */
    private final d f5919b;
    private final d c;
    private final n d;
    private List<Proxy> e = Collections.emptyList();
    private int f;
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<a0> h = new ArrayList();

    public static final class a {
        private final List<a0> a;

        /* renamed from: b  reason: collision with root package name */
        private int f5920b = 0;

        public a(List<a0> list) {
            this.a = list;
        }

        public List<a0> a() {
            return new ArrayList(this.a);
        }

        public boolean b() {
            return this.f5920b < this.a.size();
        }

        public a0 c() {
            if (b()) {
                List<a0> list = this.a;
                int i = this.f5920b;
                this.f5920b = i + 1;
                return list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public f(com.mbridge.msdk.thrid.okhttp.a aVar, d dVar, d dVar2, n nVar) {
        this.a = aVar;
        this.f5919b = dVar;
        this.c = dVar2;
        this.d = nVar;
        a(aVar.k(), aVar.f());
    }

    private boolean b() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (b()) {
            List<Proxy> list = this.e;
            int i = this.f;
            this.f = i + 1;
            Proxy proxy = list.get(i);
            a(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.a.k().g() + "; exhausted proxy configurations: " + this.e);
    }

    public boolean a() {
        return b() || !this.h.isEmpty();
    }

    public a c() throws IOException {
        if (a()) {
            ArrayList arrayList = new ArrayList();
            while (b()) {
                Proxy d2 = d();
                int size = this.g.size();
                for (int i = 0; i < size; i++) {
                    a0 a0Var = new a0(this.a, d2, this.g.get(i));
                    if (this.f5919b.c(a0Var)) {
                        this.h.add(a0Var);
                    } else {
                        arrayList.add(a0Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(this.h);
                this.h.clear();
            }
            return new a(arrayList);
        }
        throw new NoSuchElementException();
    }

    public void a(a0 a0Var, IOException iOException) {
        if (!(a0Var.b().type() == Proxy.Type.DIRECT || this.a.h() == null)) {
            this.a.h().connectFailed(this.a.k().m(), a0Var.b().address(), iOException);
        }
        this.f5919b.b(a0Var);
    }

    private void a(q qVar, Proxy proxy) {
        List<Proxy> list;
        if (proxy != null) {
            this.e = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = this.a.h().select(qVar.m());
            if (select == null || select.isEmpty()) {
                list = c.a((T[]) new Proxy[]{Proxy.NO_PROXY});
            } else {
                list = c.a(select);
            }
            this.e = list;
        }
        this.f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String str;
        int i;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            str = this.a.k().g();
            i = this.a.k().j();
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                str = a(inetSocketAddress);
                i = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        if (i < 1 || i > 65535) {
            throw new SocketException("No route to " + str + ":" + i + "; port is out of range");
        } else if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(str, i));
        } else {
            this.d.dnsStart(this.c, str);
            List<InetAddress> a2 = this.a.c().a(str);
            if (!a2.isEmpty()) {
                this.d.dnsEnd(this.c, str, a2);
                int size = a2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    this.g.add(new InetSocketAddress(a2.get(i2), i));
                }
                return;
            }
            throw new UnknownHostException(this.a.c() + " returned no addresses for " + str);
        }
    }

    public static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
