package oOOO0O0O.oO0o000O;

import com.ironsource.d9;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Objects;

public final class OyIbF7L6XB {
    public static final OyIbF7L6XB Wja3o2vx62 = new OyIbF7L6XB((Object) null);
    public final Object HISPj7KHQ7;

    public OyIbF7L6XB(Object obj) {
        this.HISPj7KHQ7 = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OyIbF7L6XB) {
            return Objects.equals(this.HISPj7KHQ7, ((OyIbF7L6XB) obj).HISPj7KHQ7);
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
