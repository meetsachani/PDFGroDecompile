package oOOO0O0O.SJowARcXwM;

import android.app.Notification;
import android.os.IBinder;
import android.os.Parcel;

public final class HISPj7KHQ7 implements eyd3OXAZgV {
    private IBinder mRemote;

    public HISPj7KHQ7(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public final void SJowARcXwM(String str, Notification notification) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(eyd3OXAZgV.Wja3o2vx62);
            obtain.writeString(str);
            obtain.writeInt(129);
            obtain.writeString((String) null);
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.mRemote.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.mRemote;
    }
}
