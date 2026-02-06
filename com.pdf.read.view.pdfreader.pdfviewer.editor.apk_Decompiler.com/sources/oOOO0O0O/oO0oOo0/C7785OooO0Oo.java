package oOOO0O0O.oO0OOO0;

import com.ironsource.d9;
import io.reactivex.internal.util.NotificationLite;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooO0Oo  reason: case insensitive filesystem */
public final class C7785OooO0Oo {
    public static final C7785OooO0Oo Wja3o2vx62 = new C7785OooO0Oo((Object) null);
    public final Object HISPj7KHQ7;

    public C7785OooO0Oo(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7785OooO0Oo) {
            return C7880Wja3o2vx62.HISPj7KHQ7(this.HISPj7KHQ7, ((C7785OooO0Oo) obj).HISPj7KHQ7);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.HISPj7KHQ7;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.HISPj7KHQ7;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + d9.i.e;
        }
        return "OnNextNotification[" + obj + d9.i.e;
    }
}
