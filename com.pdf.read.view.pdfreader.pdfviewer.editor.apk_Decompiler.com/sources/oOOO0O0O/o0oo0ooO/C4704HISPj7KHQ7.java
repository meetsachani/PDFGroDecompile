package oOOO0O0O.o0Oo0Ooo;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: oOOO0O0O.o0Oo0Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4704HISPj7KHQ7 implements C4706eyd3OXAZgV {
    private IBinder mRemote;

    public C4704HISPj7KHQ7(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public final Bundle SJowARcXwM(Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            this.mRemote.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.mRemote;
    }
}
