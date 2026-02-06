package oOOO0O0O.o0oOOOoo;

import android.os.IBinder;
import android.os.IInterface;
import oOOO0O0O.o00OoOO0.OooO;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO  reason: case insensitive filesystem */
public final class C5606OooO extends C5611OooO0o {
    public final /* synthetic */ OooO o0000OO;
    public final /* synthetic */ IBinder o0000OO0;

    public C5606OooO(OooO oooO, IBinder iBinder) {
        this.o0000OO = oooO;
        this.o0000OO0 = iBinder;
    }

    public final void HISPj7KHQ7() {
        IInterface iInterface;
        OooO oooO = this.o0000OO;
        C5615OooOO0 oooOO0 = (C5615OooOO0) oooO.o0000OO;
        int i = C5618SJowARcXwM.o0000OO0;
        IBinder iBinder = this.o0000OO0;
        if (iBinder == null) {
            iInterface = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            iInterface = queryLocalInterface instanceof C5616OyIbF7L6XB ? (C5616OyIbF7L6XB) queryLocalInterface : new C5605HISPj7KHQ7(iBinder);
        }
        oooOO0.zzn = (C5616OyIbF7L6XB) iInterface;
        C5615OooOO0 oooOO02 = (C5615OooOO0) oooO.o0000OO;
        C5615OooOO0.OooO0oO(oooOO02);
        oooOO02.zzh = false;
        for (Runnable run : oooOO02.zze) {
            run.run();
        }
        oooOO02.zze.clear();
    }
}
