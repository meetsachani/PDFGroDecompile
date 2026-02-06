package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope;
import io.grpc.stub.Wja3o2vx62;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0o00oOO.C5565OooO0OO;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0o00oOO.C5569OooO0oO;
import oOOO0O0O.o0o00oOO.C5570OooO0oo;

@FirebaseAppScope
public class GrpcClient {
    private final C5569OooO0oO stub;

    public GrpcClient(C5569OooO0oO oooO0oO) {
        this.stub = oooO0oO;
    }

    public C5567OooO0o fetchEligibleCampaigns(C5565OooO0OO oooO0OO) {
        C5569OooO0oO eyd3OXAZgV = this.stub.eyd3OXAZgV(TimeUnit.MILLISECONDS);
        return (C5567OooO0o) Wja3o2vx62.HISPj7KHQ7(eyd3OXAZgV.Wja3o2vx62(), C5570OooO0oo.HISPj7KHQ7(), eyd3OXAZgV.HISPj7KHQ7(), oooO0OO);
    }
}
