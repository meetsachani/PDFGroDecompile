package oOOO0O0O.o0o00OOO;

import com.google.firebase.inappmessaging.internal.Logging;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o00OOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C4773BsUTWEAMAI implements C7864HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4773BsUTWEAMAI(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void run() {
        switch (this.HISPj7KHQ7) {
            case 0:
                Logging.logd("Impression store write success");
                return;
            case 1:
                Logging.logd("Rate limiter client write success");
                return;
            default:
                Logging.logd("Wrote to cache");
                return;
        }
    }
}
