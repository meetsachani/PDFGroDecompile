package com.google.firebase.inappmessaging.internal.injection.modules;

import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OooO0.C8022eyd3OXAZgV;
import oOOO0O0O.oO0o0oo.C8157BsUTWEAMAI;

@Module
public class SchedulerModule {
    @Provides
    public C7793OooOOO providesComputeScheduler() {
        return C8157BsUTWEAMAI.HISPj7KHQ7;
    }

    @Provides
    public C7793OooOOO providesIOScheduler() {
        return C8157BsUTWEAMAI.Wja3o2vx62;
    }

    @Provides
    public C7793OooOOO providesMainThreadScheduler() {
        return C8022eyd3OXAZgV.HISPj7KHQ7();
    }
}
