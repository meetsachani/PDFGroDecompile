package oOOO0O0O.o000ooO;

import com.google.firebase.sessions.settings.RemoteSettings;

/* renamed from: oOOO0O0O.o000ooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1796BsUTWEAMAI {
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;

    public C1796BsUTWEAMAI(long j, long j2) {
        if (j2 == 0) {
            this.HISPj7KHQ7 = 0;
            this.Wja3o2vx62 = 1;
            return;
        }
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = j2;
    }

    public final String toString() {
        return this.HISPj7KHQ7 + RemoteSettings.FORWARD_SLASH_STRING + this.Wja3o2vx62;
    }
}
