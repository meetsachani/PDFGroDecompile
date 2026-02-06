package com.ironsource;

import androidx.lifecycle.ProcessLifecycleOwner;

public final class tc implements cg {
    public boolean a() {
        try {
            ProcessLifecycleOwner.Companion.get();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
