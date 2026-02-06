package com.moloco.sdk.internal.utils;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

public final class Wja3o2vx62 implements C9871cWbN6pumKk {
    public final C8593HISPj7KHQ7 o0000OO0;

    public Wja3o2vx62(kotlinx.coroutines.sync.Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "mutex");
        this.o0000OO0 = wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Wja3o2vx62) && C8255OooO0o0.OooO0o(this.o0000OO0, ((Wja3o2vx62) obj).o0000OO0);
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode();
    }

    public final String toString() {
        return "ReentrantMutexContextKey(mutex=" + this.o0000OO0 + ')';
    }
}
