package com.google.firebase.inappmessaging.internal;

import oOOO0O0O.oO0OOO0.C7793OooOOO;

public class Schedulers {
    private final C7793OooOOO computeScheduler;
    private final C7793OooOOO ioScheduler;
    private final C7793OooOOO mainThreadScheduler;

    public Schedulers(C7793OooOOO oooOOO, C7793OooOOO oooOOO2, C7793OooOOO oooOOO3) {
        this.ioScheduler = oooOOO;
        this.computeScheduler = oooOOO2;
        this.mainThreadScheduler = oooOOO3;
    }

    public C7793OooOOO computation() {
        return this.computeScheduler;
    }

    public C7793OooOOO io() {
        return this.ioScheduler;
    }

    public C7793OooOOO mainThread() {
        return this.mainThreadScheduler;
    }
}
