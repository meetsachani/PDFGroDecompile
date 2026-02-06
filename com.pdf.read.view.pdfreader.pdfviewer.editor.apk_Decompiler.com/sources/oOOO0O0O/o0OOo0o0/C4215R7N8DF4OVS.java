package oOOO0O0O.o0OOo0O0;

import android.os.SystemClock;

/* renamed from: oOOO0O0O.o0OOo0O0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4215R7N8DF4OVS implements C4214HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4215R7N8DF4OVS(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final long getTime() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }
}
