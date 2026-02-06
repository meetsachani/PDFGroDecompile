package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"javax.inject.Named"})
@ScopeMetadata("javax.inject.Singleton")
public final class Schedulers_Factory implements Factory<Schedulers> {
    private final C8196HISPj7KHQ7 computeSchedulerProvider;
    private final C8196HISPj7KHQ7 ioSchedulerProvider;
    private final C8196HISPj7KHQ7 mainThreadSchedulerProvider;

    public Schedulers_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73) {
        this.ioSchedulerProvider = hISPj7KHQ7;
        this.computeSchedulerProvider = hISPj7KHQ72;
        this.mainThreadSchedulerProvider = hISPj7KHQ73;
    }

    public static Schedulers_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73) {
        return new Schedulers_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73);
    }

    public static Schedulers newInstance(C7793OooOOO oooOOO, C7793OooOOO oooOOO2, C7793OooOOO oooOOO3) {
        return new Schedulers(oooOOO, oooOOO2, oooOOO3);
    }

    public Schedulers get() {
        return newInstance((C7793OooOOO) this.ioSchedulerProvider.get(), (C7793OooOOO) this.computeSchedulerProvider.get(), (C7793OooOOO) this.mainThreadSchedulerProvider.get());
    }
}
