package oOOO0O0O.o00OoOO0;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O extends OooO0O0 {
    public final /* synthetic */ MultiInstanceInvalidationService o0000OO;

    public OooOO0O(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.o0000OO = multiInstanceInvalidationService;
        attachInterface(this, OooO0OO.OooO0o);
    }

    public final int BsUTWEAMAI(OyIbF7L6XB oyIbF7L6XB, String str) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "callback");
        int i = 0;
        if (str == null) {
            return 0;
        }
        RemoteCallbackList HISPj7KHQ7 = this.o0000OO.HISPj7KHQ7();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.o0000OO;
        synchronized (HISPj7KHQ7) {
            try {
                multiInstanceInvalidationService.DxDJysLV5r(multiInstanceInvalidationService.eyd3OXAZgV() + 1);
                int eyd3OXAZgV = multiInstanceInvalidationService.eyd3OXAZgV();
                if (multiInstanceInvalidationService.HISPj7KHQ7().register(oyIbF7L6XB, Integer.valueOf(eyd3OXAZgV))) {
                    multiInstanceInvalidationService.Wja3o2vx62().put(Integer.valueOf(eyd3OXAZgV), str);
                    i = eyd3OXAZgV;
                } else {
                    multiInstanceInvalidationService.DxDJysLV5r(multiInstanceInvalidationService.eyd3OXAZgV() - 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final void cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB, int i) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "callback");
        RemoteCallbackList HISPj7KHQ7 = this.o0000OO.HISPj7KHQ7();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.o0000OO;
        synchronized (HISPj7KHQ7) {
            multiInstanceInvalidationService.HISPj7KHQ7().unregister(oyIbF7L6XB);
            String str = (String) multiInstanceInvalidationService.Wja3o2vx62().remove(Integer.valueOf(i));
        }
    }

    public final void eyd3OXAZgV(int i, String[] strArr) {
        C8255OooO0o0.OooOOO0(strArr, "tables");
        RemoteCallbackList HISPj7KHQ7 = this.o0000OO.HISPj7KHQ7();
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.o0000OO;
        synchronized (HISPj7KHQ7) {
            String str = (String) multiInstanceInvalidationService.Wja3o2vx62().get(Integer.valueOf(i));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.HISPj7KHQ7().beginBroadcast();
            int i2 = 0;
            while (i2 < beginBroadcast) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.HISPj7KHQ7().getBroadcastCookie(i2);
                    C8255OooO0o0.OooOO0O(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.Wja3o2vx62().get(num);
                    if (i != intValue && str.equals(str2)) {
                        try {
                            ((OyIbF7L6XB) multiInstanceInvalidationService.HISPj7KHQ7().getBroadcastItem(i2)).HISPj7KHQ7(strArr);
                            Unit unit = Unit.INSTANCE;
                        } catch (RemoteException e) {
                            Log.w("ROOM", "Error invoking a remote callback", e);
                        }
                    }
                    i2++;
                } catch (Throwable th) {
                    multiInstanceInvalidationService.HISPj7KHQ7().finishBroadcast();
                    throw th;
                }
            }
            multiInstanceInvalidationService.HISPj7KHQ7().finishBroadcast();
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
