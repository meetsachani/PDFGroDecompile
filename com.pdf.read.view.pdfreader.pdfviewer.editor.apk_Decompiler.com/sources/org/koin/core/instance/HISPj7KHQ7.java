package org.koin.core.instance;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO00o.Wja3o2vx62;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends eyd3OXAZgV {
    /* access modifiers changed from: private */
    @Nullable
    public Object value;

    public final boolean BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        return this.value != null;
    }

    public final Object HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "context");
        Object obj = this.value;
        if (obj == null) {
            return super.HISPj7KHQ7(wja3o2vx62);
        }
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value".toString());
    }

    public final Object Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        SingleInstanceFactory$get$1 singleInstanceFactory$get$1 = new SingleInstanceFactory$get$1(this, wja3o2vx62);
        synchronized (this) {
            singleInstanceFactory$get$1.invoke();
        }
        Object obj = this.value;
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException("Single instance created couldn't return value".toString());
    }
}
