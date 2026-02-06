package io.grpc.internal;

import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.ConnectivityState;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7608Oooooo0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o00O0O;
import oOOO0O0O.oOo0000O.C9605OooO0oo;
import oOOO0O0O.oOo0000O.C9655o0000OOo;
import oOOO0O0O.oOo0000O.OooO;
import oOOO0O0O.oOo0000O.o00O0;

public final class HISPj7KHQ7 {
    public final /* synthetic */ Wja3o2vx62 HISPj7KHQ7;
    private C7629ooOO delegate;
    private o00O0O delegateProvider;
    private final C7604OooooO0 helper;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C9655o0000OOo o0000ooo) {
        this.HISPj7KHQ7 = wja3o2vx62;
        this.helper = o0000ooo;
        o00O0O Wja3o2vx62 = wja3o2vx62.registry.Wja3o2vx62(wja3o2vx62.defaultPolicy);
        this.delegateProvider = Wja3o2vx62;
        if (Wja3o2vx62 != null) {
            this.delegate = Wja3o2vx62.HISPj7KHQ7(o0000ooo);
            return;
        }
        throw new IllegalStateException("Could not find policy '" + wja3o2vx62.defaultPolicy + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
    }

    public final void HISPj7KHQ7(C7622o0000oO o0000oo) {
        this.delegate.eyd3OXAZgV(o0000oo);
    }

    public final void Wja3o2vx62() {
        this.delegate.R7N8DF4OVS();
        this.delegate = null;
    }

    /* JADX WARNING: type inference failed for: r7v8, types: [oOOO0O0O.oO00ooOo.ooOO, java.lang.Object] */
    public final C7622o0000oO eyd3OXAZgV(C7607Oooooo oooooo) {
        o00O0 o00o0 = (o00O0) oooooo.eyd3OXAZgV();
        if (o00o0 == null) {
            try {
                Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
                o00o0 = new o00O0(Wja3o2vx62.eyd3OXAZgV(wja3o2vx62, wja3o2vx62.defaultPolicy), (Object) null);
            } catch (AutoConfiguredLoadBalancerFactory$PolicyException e) {
                this.helper.R7N8DF4OVS(ConnectivityState.TRANSIENT_FAILURE, new OooO(C7622o0000oO.OyIbF7L6XB.OooO0OO(e.getMessage())));
                this.delegate.R7N8DF4OVS();
                this.delegateProvider = null;
                this.delegate = new Object();
                return C7622o0000oO.HISPj7KHQ7;
            }
        }
        o00O0O o00o0o = this.delegateProvider;
        o00O0O o00o0o2 = o00o0.HISPj7KHQ7;
        if (o00o0o == null || !o00o0o2.Wja3o2vx62().equals(this.delegateProvider.Wja3o2vx62())) {
            this.helper.R7N8DF4OVS(ConnectivityState.CONNECTING, new C9605OooO0oo(0));
            this.delegate.R7N8DF4OVS();
            this.delegateProvider = o00o0o2;
            C7629ooOO oooo = this.delegate;
            this.delegate = o00o0o2.HISPj7KHQ7(this.helper);
            this.helper.Wja3o2vx62().Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Load balancer changed from {0} to {1}", oooo.getClass().getSimpleName(), this.delegate.getClass().getSimpleName());
        }
        Object obj = o00o0.Wja3o2vx62;
        if (obj != null) {
            this.helper.Wja3o2vx62().Wja3o2vx62(ChannelLogger$ChannelLogLevel.DEBUG, "Load-balancing config: {0}", obj);
        }
        C7629ooOO oooo2 = this.delegate;
        C7608Oooooo0 oooooo0 = new C7608Oooooo0();
        oooooo0.Wja3o2vx62(oooooo.HISPj7KHQ7());
        oooooo0.eyd3OXAZgV(oooooo.Wja3o2vx62());
        oooooo0.DxDJysLV5r(obj);
        return oooo2.HISPj7KHQ7(oooooo0.HISPj7KHQ7());
    }
}
