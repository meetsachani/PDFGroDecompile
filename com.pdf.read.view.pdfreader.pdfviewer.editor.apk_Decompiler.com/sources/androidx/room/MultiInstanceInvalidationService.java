package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o00OoOO0.C2471OooOO0o;
import oOOO0O0O.o00OoOO0.OooO0O0;
import oOOO0O0O.o00OoOO0.OooOO0O;
import oOOO0O0O.o00OoOO0.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MultiInstanceInvalidationService extends Service {
    private final OooO0O0 binder = new OooOO0O(this);
    private final RemoteCallbackList<OyIbF7L6XB> callbackList = new C2471OooOO0o(this);
    private final Map<Integer, String> clientNames = new LinkedHashMap();
    private int maxClientId;

    public final void DxDJysLV5r(int i) {
        this.maxClientId = i;
    }

    public final RemoteCallbackList HISPj7KHQ7() {
        return this.callbackList;
    }

    public final Map Wja3o2vx62() {
        return this.clientNames;
    }

    public final int eyd3OXAZgV() {
        return this.maxClientId;
    }

    public final IBinder onBind(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        return this.binder;
    }
}
