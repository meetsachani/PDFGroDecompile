package oOOO0O0O.o00OoOO0;

import android.os.IBinder;
import android.os.Parcel;

public final class OooO00o implements OooO0OO {
    private IBinder mRemote;

    public OooO00o(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public final int BsUTWEAMAI(OyIbF7L6XB oyIbF7L6XB, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(OooO0OO.OooO0o);
            obtain.writeStrongInterface(oyIbF7L6XB);
            obtain.writeString(str);
            this.mRemote.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.mRemote;
    }

    public final void cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB, int i) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(OooO0OO.OooO0o);
            obtain.writeStrongInterface(oyIbF7L6XB);
            obtain.writeInt(i);
            this.mRemote.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void eyd3OXAZgV(int i, String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(OooO0OO.OooO0o);
            obtain.writeInt(i);
            obtain.writeStringArray(strArr);
            this.mRemote.transact(3, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
