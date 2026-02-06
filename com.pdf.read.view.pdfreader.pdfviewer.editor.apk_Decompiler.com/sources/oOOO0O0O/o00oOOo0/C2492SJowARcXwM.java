package oOOO0O0O.o00OoOO0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: oOOO0O0O.o00OoOO0.SJowARcXwM  reason: case insensitive filesystem */
public final class C2492SJowARcXwM implements OyIbF7L6XB {
    private IBinder mRemote;

    public C2492SJowARcXwM(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public final void HISPj7KHQ7(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(OyIbF7L6XB.OooO0o0);
            obtain.writeStringArray(strArr);
            this.mRemote.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.mRemote;
    }
}
