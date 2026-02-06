package oOOO0O0O.o000oOoO;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.cWbN6pumKk.BsUTWEAMAI;

/* renamed from: oOOO0O0O.o000oOoO.OooOO0O  reason: case insensitive filesystem */
public final class C1661OooOO0O extends Binder implements BsUTWEAMAI {
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    public final /* synthetic */ C1663OooOOO0 o0000OO0;

    public C1661OooOO0O(C1663OooOOO0 oooOOO0) {
        this.o0000OO0 = oooOOO0;
        attachInterface(this, BsUTWEAMAI.BsUTWEAMAI);
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = BsUTWEAMAI.BsUTWEAMAI;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        Object obj = null;
        boolean z = false;
        C1663OooOOO0 oooOOO0 = this.o0000OO0;
        if (i == 2) {
            if (parcel.readInt() != 0) {
                z = true;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator.createFromParcel(parcel);
            }
            this.mHandler.post(new C1660OooOO0(oooOOO0, z, (Bundle) obj, 1));
        } else if (i == 3) {
            int readInt = parcel.readInt();
            Parcelable.Creator creator2 = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator2.createFromParcel(parcel);
            }
            this.mHandler.post(new C0588OooO0o0((Object) oooOOO0, readInt, (Object) (Bundle) obj, 2));
        } else if (i != 4) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            if (parcel.readInt() != 0) {
                z = true;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator3.createFromParcel(parcel);
            }
            this.mHandler.post(new C1660OooOO0(oooOOO0, z, (Bundle) obj, 0));
        }
        return true;
    }
}
