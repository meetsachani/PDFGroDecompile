package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.OooOO0;
import oOOO0O0O.o00OoOO0.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV extends Binder implements OyIbF7L6XB {
    public final /* synthetic */ OooOO0 o0000OO0;

    public eyd3OXAZgV(OooOO0 oooOO0) {
        this.o0000OO0 = oooOO0;
        attachInterface(this, OyIbF7L6XB.OooO0o0);
    }

    public final void HISPj7KHQ7(String[] strArr) {
        C8255OooO0o0.OooOOO0(strArr, "tables");
        OooOO0 oooOO0 = this.o0000OO0;
        HISPj7KHQ7.SJowARcXwM(oooOO0.coroutineScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(strArr, oooOO0, (C9872eyd3OXAZgV<? super MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1>) null), 3);
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = OyIbF7L6XB.OooO0o0;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            HISPj7KHQ7(parcel.createStringArray());
            return true;
        }
    }
}
