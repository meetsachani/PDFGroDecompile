package oOOO0O0O.oO00ooo0;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo.C7632HISPj7KHQ7;
import oOOO0O0O.oOo0000O.C9602OooO0Oo;
import oOOO0O0O.oOo0000O.C9603OooO0o0;
import oOOO0O0O.oOo0000O.C9622Oooo00O;
import oOOO0O0O.oOo0000O.C9623Oooo00o;
import oOOO0O0O.oOo0000O.C9627Oooo0o0;
import oOOO0O0O.oOo0000O.C9721o00O0OoO;
import oOOO0O0O.oOo0000O.o00000O0;
import oOOO0O0O.oOo0000O.o000O;
import oOOO0O0O.oOo0000O.oo0o0O0;

/* renamed from: oOOO0O0O.oO00ooo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C7657SJowARcXwM implements C9623Oooo00o {
    private boolean closed;
    private final boolean enableKeepAlive;
    private final o000O executorPool;
    private final C9603OooO0o0 keepAliveBackoff;
    private final long keepAliveTimeNanos;
    private final long keepAliveTimeoutNanos;
    private final boolean keepAliveWithoutCalls;
    public final ScheduledExecutorService o0000OO;
    public final Executor o0000OO0;
    public final C9721o00O0OoO o0000OOO;
    public final SocketFactory o0000OOo;
    public final HostnameVerifier o0000Oo;
    public final SSLSocketFactory o0000Oo0;
    public final C7632HISPj7KHQ7 o0000OoO;
    public final boolean o0000o = false;
    public final int o0000o0;
    public final int o0000o0O;
    public final int o0000o0o;
    private final o000O scheduledExecutorServicePool;

    public C7657SJowARcXwM(o000O o000o, o000O o000o2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C7632HISPj7KHQ7 hISPj7KHQ7, int i, boolean z, long j, long j2, int i2, boolean z2, int i3, C9721o00O0OoO o00o0ooo) {
        o000O o000o3 = o000o;
        o000O o000o4 = o000o2;
        long j3 = j;
        C9721o00O0OoO o00o0ooo2 = o00o0ooo;
        this.executorPool = o000o3;
        this.o0000OO0 = (Executor) ((oo0o0O0) o000o3).HISPj7KHQ7();
        this.scheduledExecutorServicePool = o000o4;
        this.o0000OO = (ScheduledExecutorService) ((oo0o0O0) o000o4).HISPj7KHQ7();
        this.o0000OOo = socketFactory;
        this.o0000Oo0 = sSLSocketFactory;
        this.o0000Oo = hostnameVerifier;
        this.o0000OoO = hISPj7KHQ7;
        this.o0000o0 = i;
        this.enableKeepAlive = z;
        this.keepAliveTimeNanos = j3;
        this.keepAliveBackoff = new C9603OooO0o0(j3);
        this.keepAliveTimeoutNanos = j2;
        this.o0000o0O = i2;
        this.keepAliveWithoutCalls = z2;
        this.o0000o0o = i3;
        C5505OooOOO0.OoooO0O(o00o0ooo2, "transportTracerFactory");
        this.o0000OOO = o00o0ooo2;
    }

    public final ScheduledExecutorService Oooo() {
        return this.o0000OO;
    }

    public final C9627Oooo0o0 Ooooo00(SocketAddress socketAddress, C9622Oooo00O oooo00O, o00000O0 o00000o0) {
        if (!this.closed) {
            C9602OooO0Oo DxDJysLV5r = this.keepAliveBackoff.DxDJysLV5r();
            OooO0o oooO0o = new OooO0o(this, (InetSocketAddress) socketAddress, oooo00O.HISPj7KHQ7(), oooo00O.DxDJysLV5r(), oooo00O.Wja3o2vx62(), oooo00O.eyd3OXAZgV(), new Wja3o2vx62(DxDJysLV5r, 8));
            if (this.enableKeepAlive) {
                oooO0o.Oooo000(DxDJysLV5r.Wja3o2vx62(), this.keepAliveTimeoutNanos, this.keepAliveWithoutCalls);
            }
            return oooO0o;
        }
        throw new IllegalStateException("The transport factory is closed.");
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            ((oo0o0O0) this.executorPool).Wja3o2vx62(this.o0000OO0);
            ((oo0o0O0) this.scheduledExecutorServicePool).Wja3o2vx62(this.o0000OO);
        }
    }

    public final Collection o00000oo() {
        return Collections.singleton(InetSocketAddress.class);
    }
}
