package oOOO0O0O.o0oOOOoo;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: oOOO0O0O.o0oOOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5605HISPj7KHQ7 implements IInterface {
    private final IBinder zza;
    private final String zzb = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    public C5605HISPj7KHQ7(IBinder iBinder) {
        this.zza = iBinder;
    }

    public final void OyIbF7L6XB(int i, Parcel parcel) {
        try {
            this.zza.transact(i, parcel, (Parcel) null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel SJowARcXwM() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.zzb);
        return obtain;
    }

    public final IBinder asBinder() {
        return this.zza;
    }
}
