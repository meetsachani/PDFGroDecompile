package oOOO0O0O.OooO0O0;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.os.ResultReceiver;

public final class eyd3OXAZgV extends Binder implements Wja3o2vx62 {
    public static final /* synthetic */ int o0000OO = 0;
    public final /* synthetic */ ResultReceiver o0000OO0;

    public eyd3OXAZgV(ResultReceiver resultReceiver) {
        this.o0000OO0 = resultReceiver;
        attachInterface(this, Wja3o2vx62.HISPj7KHQ7);
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = Wja3o2vx62.HISPj7KHQ7;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            int readInt = parcel.readInt();
            Object createFromParcel = parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null;
            ResultReceiver resultReceiver = this.o0000OO0;
            resultReceiver.getClass();
            resultReceiver.HISPj7KHQ7(readInt, (Bundle) createFromParcel);
            return true;
        }
    }
}
