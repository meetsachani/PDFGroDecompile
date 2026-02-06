package oOOO0O0O.o00OoOO0;

import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOO0.OooO0oo  reason: case insensitive filesystem */
public final class C2470OooO0oo extends OooO0o {
    public final /* synthetic */ OooOO0 HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2470OooO0oo(OooOO0 oooOO0, String[] strArr) {
        super(strArr);
        this.HISPj7KHQ7 = oooOO0;
    }

    public final void Wja3o2vx62(Set set) {
        C8255OooO0o0.OooOOO0(set, "tables");
        OooOO0 oooOO0 = this.HISPj7KHQ7;
        if (!oooOO0.stopped.get()) {
            try {
                OooO0OO DxDJysLV5r = oooOO0.invalidationService;
                if (DxDJysLV5r != null) {
                    DxDJysLV5r.eyd3OXAZgV(oooOO0.clientId, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot broadcast invalidation", e);
            }
        }
    }
}
