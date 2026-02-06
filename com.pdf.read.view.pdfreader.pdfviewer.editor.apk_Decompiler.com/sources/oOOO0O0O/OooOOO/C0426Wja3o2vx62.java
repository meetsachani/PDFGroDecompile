package oOOO0O0O.OooOOo;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.supportv1.v4.os.ResultReceiver;

/* renamed from: oOOO0O0O.OooOOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C0426Wja3o2vx62 extends Binder implements C0427eyd3OXAZgV {
    private static final String DESCRIPTOR = "android.supportv1.v4.os.IResultReceiver";
    public static final /* synthetic */ int o0000OO0 = 0;

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            int readInt = parcel.readInt();
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            ResultReceiver resultReceiver = ((R7N8DF4OVS) this).o0000OO;
            resultReceiver.getClass();
            resultReceiver.HISPj7KHQ7(readInt, bundle);
            return true;
        } else if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }
}
