package oOOO0O0O.o000oOoO;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OoooO0.C0698Oooo0OO;
import oOOO0O0O.cWbN6pumKk.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.o000oOoO.OooO00o  reason: case insensitive filesystem */
public final class C1652OooO00o extends Binder implements HISPj7KHQ7 {
    private Handler mHandler = new Handler(Looper.getMainLooper());
    public final /* synthetic */ C1669eyd3OXAZgV o0000OO0;

    public C1652OooO00o(C1669eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
        attachInterface(this, HISPj7KHQ7.eyd3OXAZgV);
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = HISPj7KHQ7.eyd3OXAZgV;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        C1669eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        switch (i) {
            case 2:
                int readInt = parcel.readInt();
                Bundle bundle = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C0698Oooo0OO((Object) this, readInt, (Parcelable) bundle, 1));
                    break;
                }
                break;
            case 3:
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1665R7N8DF4OVS(this, readString, bundle2, 0));
                    break;
                }
                break;
            case 4:
                Bundle bundle3 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1648BsUTWEAMAI(this, bundle3, 1));
                }
                parcel2.writeNoException();
                break;
            case 5:
                String readString2 = parcel.readString();
                Bundle bundle4 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1665R7N8DF4OVS(this, readString2, bundle4, 1));
                }
                parcel2.writeNoException();
                break;
            case 6:
                int readInt2 = parcel.readInt();
                Uri uri = (Uri) SJowARcXwM.OyIbF7L6XB(parcel, Uri.CREATOR);
                boolean z = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1668cWbN6pumKk(this, readInt2, uri, z, bundle5));
                    break;
                }
                break;
            case 7:
                Bundle extraCallbackWithResult = eyd3oxazgv == null ? null : eyd3oxazgv.extraCallbackWithResult(parcel.readString(), (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (extraCallbackWithResult == null) {
                    parcel2.writeInt(0);
                    break;
                } else {
                    parcel2.writeInt(1);
                    extraCallbackWithResult.writeToParcel(parcel2, 1);
                    break;
                }
            case 8:
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                Bundle bundle6 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1666SJowARcXwM(this, readInt3, readInt4, bundle6));
                    break;
                }
                break;
            case 9:
                Bundle bundle7 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1648BsUTWEAMAI(this, bundle7, 2));
                    break;
                }
                break;
            case 10:
                int readInt5 = parcel.readInt();
                int readInt6 = parcel.readInt();
                int readInt7 = parcel.readInt();
                int readInt8 = parcel.readInt();
                int readInt9 = parcel.readInt();
                Bundle bundle8 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1664OyIbF7L6XB(this, readInt5, readInt6, readInt7, readInt8, readInt9, bundle8));
                    break;
                }
                break;
            case 11:
                Bundle bundle9 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1648BsUTWEAMAI(this, bundle9, 3));
                    break;
                }
                break;
            case 12:
                Bundle bundle10 = (Bundle) SJowARcXwM.OyIbF7L6XB(parcel, Bundle.CREATOR);
                if (eyd3oxazgv != null) {
                    this.mHandler.post(new C1648BsUTWEAMAI(this, bundle10, 0));
                    break;
                }
                break;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
        return true;
    }
}
