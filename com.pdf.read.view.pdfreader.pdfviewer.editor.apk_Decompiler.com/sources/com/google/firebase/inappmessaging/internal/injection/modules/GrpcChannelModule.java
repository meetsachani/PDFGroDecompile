package com.google.firebase.inappmessaging.internal.injection.modules;

import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import io.grpc.ManagedChannelProvider$ProviderNotFoundException;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7625o00oO0o;
import oOOO0O0O.oO00ooOo.C7626o00ooo;

@Module
public class GrpcChannelModule {
    @Provides
    public C7553OooO00o providesGrpcChannel(String str) {
        C7626o00ooo eyd3OXAZgV = C7625o00oO0o.HISPj7KHQ7().eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            return eyd3OXAZgV.HISPj7KHQ7(str).HISPj7KHQ7();
        }
        throw new ManagedChannelProvider$ProviderNotFoundException("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }

    @Provides
    public String providesServiceHost() {
        return "firebaseinappmessaging.googleapis.com";
    }
}
