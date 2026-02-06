package oOOO0O0O.o00OoOO0;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room.MultiInstanceInvalidationService;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooOO0o  reason: case insensitive filesystem */
public final class C2471OooOO0o extends RemoteCallbackList {
    public final /* synthetic */ MultiInstanceInvalidationService HISPj7KHQ7;

    public C2471OooOO0o(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.HISPj7KHQ7 = multiInstanceInvalidationService;
    }

    public final void onCallbackDied(IInterface iInterface, Object obj) {
        C8255OooO0o0.OooOOO0((OyIbF7L6XB) iInterface, "callback");
        C8255OooO0o0.OooOOO0(obj, "cookie");
        this.HISPj7KHQ7.Wja3o2vx62().remove((Integer) obj);
    }
}
