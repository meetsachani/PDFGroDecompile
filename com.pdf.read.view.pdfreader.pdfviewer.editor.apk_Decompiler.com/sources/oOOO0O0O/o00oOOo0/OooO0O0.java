package oOOO0O0O.o00OoOO0;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class OooO0O0 extends Binder implements OooO0OO {
    public static final /* synthetic */ int o0000OO0 = 0;

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = OooO0OO.OooO0o;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        OyIbF7L6XB oyIbF7L6XB = null;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(OyIbF7L6XB.OooO0o0);
                oyIbF7L6XB = (queryLocalInterface == null || !(queryLocalInterface instanceof OyIbF7L6XB)) ? new C2492SJowARcXwM(readStrongBinder) : (OyIbF7L6XB) queryLocalInterface;
            }
            int BsUTWEAMAI = ((OooOO0O) this).BsUTWEAMAI(oyIbF7L6XB, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(BsUTWEAMAI);
        } else if (i == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(OyIbF7L6XB.OooO0o0);
                oyIbF7L6XB = (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof OyIbF7L6XB)) ? new C2492SJowARcXwM(readStrongBinder2) : (OyIbF7L6XB) queryLocalInterface2;
            }
            ((OooOO0O) this).cWbN6pumKk(oyIbF7L6XB, parcel.readInt());
            parcel2.writeNoException();
        } else if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            ((OooOO0O) this).eyd3OXAZgV(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }
}
