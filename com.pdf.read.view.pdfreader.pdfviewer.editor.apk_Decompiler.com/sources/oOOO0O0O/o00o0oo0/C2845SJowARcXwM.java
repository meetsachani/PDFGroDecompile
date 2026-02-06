package oOOO0O0O.o00o0Oo0;

import android.app.Notification;

/* renamed from: oOOO0O0O.o00o0Oo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C2845SJowARcXwM {
    private final int mForegroundServiceType;
    private final Notification mNotification;
    private final int mNotificationId;

    public C2845SJowARcXwM(int i, int i2, Notification notification) {
        this.mNotificationId = i;
        this.mNotification = notification;
        this.mForegroundServiceType = i2;
    }

    public final int HISPj7KHQ7() {
        return this.mForegroundServiceType;
    }

    public final Notification Wja3o2vx62() {
        return this.mNotification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2845SJowARcXwM.class != obj.getClass()) {
            return false;
        }
        C2845SJowARcXwM sJowARcXwM = (C2845SJowARcXwM) obj;
        if (this.mNotificationId == sJowARcXwM.mNotificationId && this.mForegroundServiceType == sJowARcXwM.mForegroundServiceType) {
            return this.mNotification.equals(sJowARcXwM.mNotification);
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        return this.mNotificationId;
    }

    public final int hashCode() {
        return this.mNotification.hashCode() + (((this.mNotificationId * 31) + this.mForegroundServiceType) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.mNotificationId + ", mForegroundServiceType=" + this.mForegroundServiceType + ", mNotification=" + this.mNotification + '}';
    }
}
