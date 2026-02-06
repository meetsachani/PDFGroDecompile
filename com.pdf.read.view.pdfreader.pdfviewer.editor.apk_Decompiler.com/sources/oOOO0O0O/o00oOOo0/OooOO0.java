package oOOO0O0O.o00OoOO0;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.Wja3o2vx62;
import androidx.room.eyd3OXAZgV;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;

public final class OooOO0 {
    private final Context appContext;
    /* access modifiers changed from: private */
    public int clientId;
    /* access modifiers changed from: private */
    public final C8365OooOo0 coroutineScope;
    /* access modifiers changed from: private */
    public final C8487OoooO invalidatedTables = C8497Ooooo00.HISPj7KHQ7(0, 0, BufferOverflow.SUSPEND);
    private final OyIbF7L6XB invalidationCallback;
    /* access modifiers changed from: private */
    public OooO0OO invalidationService;
    private final Wja3o2vx62 invalidationTracker;
    private final String name;
    private final C2470OooO0oo observer;
    private final ServiceConnection serviceConnection;
    /* access modifiers changed from: private */
    public final AtomicBoolean stopped = new AtomicBoolean(true);

    public OooOO0(Context context, String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "invalidationTracker");
        this.name = str;
        this.invalidationTracker = wja3o2vx62;
        this.appContext = context.getApplicationContext();
        this.coroutineScope = wja3o2vx62.OooO00o().OooO0Oo();
        this.observer = new C2470OooO0oo(this, wja3o2vx62.OooO0O0());
        this.invalidationCallback = new eyd3OXAZgV(this);
        this.serviceConnection = new OooO(this, 0);
    }

    public static final void R7N8DF4OVS(OooOO0 oooOO0) {
        oooOO0.getClass();
        try {
            OooO0OO oooO0OO = oooOO0.invalidationService;
            if (oooO0OO != null) {
                oooOO0.clientId = oooO0OO.BsUTWEAMAI(oooOO0.invalidationCallback, oooOO0.name);
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }

    public final void OooO00o() {
        if (this.stopped.compareAndSet(false, true)) {
            this.invalidationTracker.OooO0oo(this.observer);
            try {
                OooO0OO oooO0OO = this.invalidationService;
                if (oooO0OO != null) {
                    oooO0OO.cWbN6pumKk(this.invalidationCallback, this.clientId);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
            }
            this.appContext.unbindService(this.serviceConnection);
        }
    }

    public final void OyIbF7L6XB(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, "serviceIntent");
        if (this.stopped.compareAndSet(true, false)) {
            this.appContext.bindService(intent, this.serviceConnection, 1);
            Wja3o2vx62 wja3o2vx62 = this.invalidationTracker;
            C2470OooO0oo oooO0oo = this.observer;
            wja3o2vx62.getClass();
            C8255OooO0o0.OooOOO0(oooO0oo, "observer");
            wja3o2vx62.OyIbF7L6XB(oooO0oo);
        }
    }

    public final Wja3o2vx62 SJowARcXwM() {
        return this.invalidationTracker;
    }
}
