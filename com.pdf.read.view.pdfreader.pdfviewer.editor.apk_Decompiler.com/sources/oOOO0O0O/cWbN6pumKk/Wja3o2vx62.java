package oOOO0O0O.cWbN6pumKk;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import oOOO0O0O.o000oOoO.C1652OooO00o;
import oOOO0O0O.o000oOoO.C1661OooOO0O;
import oOOO0O0O.o00oo000.OooO0O0;

public final class Wja3o2vx62 implements DxDJysLV5r {
    private IBinder mRemote;

    public Wja3o2vx62(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    public final boolean OooO00o(C1652OooO00o oooO00o) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(oooO00o);
            boolean z = false;
            this.mRemote.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final int OooO0O0(HISPj7KHQ7 hISPj7KHQ7, String str, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            obtain.writeString(str);
            OooO0O0.Oooo0(obtain, bundle);
            this.mRemote.transact(8, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OooO0OO(HISPj7KHQ7 hISPj7KHQ7, Uri uri) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            OooO0O0.Oooo0(obtain, uri);
            boolean z = false;
            this.mRemote.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OooO0Oo(HISPj7KHQ7 hISPj7KHQ7, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            OooO0O0.Oooo0(obtain, uri);
            OooO0O0.Oooo0(obtain, bundle);
            boolean z = false;
            this.mRemote.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OooO0o(HISPj7KHQ7 hISPj7KHQ7, int i, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            obtain.writeInt(i);
            OooO0O0.Oooo0(obtain, uri);
            OooO0O0.Oooo0(obtain, bundle);
            boolean z = false;
            this.mRemote.transact(9, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OooO0o0(HISPj7KHQ7 hISPj7KHQ7, C1661OooOO0O oooOO0O, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            obtain.writeStrongBinder(oooOO0O);
            OooO0O0.Oooo0(obtain, bundle);
            boolean z = false;
            this.mRemote.transact(14, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OooO0oO() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeLong(0);
            boolean z = false;
            this.mRemote.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean OyIbF7L6XB(HISPj7KHQ7 hISPj7KHQ7, Uri uri, Bundle bundle, ArrayList arrayList) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            OooO0O0.Oooo0(obtain, uri);
            OooO0O0.Oooo0(obtain, bundle);
            boolean z = false;
            if (arrayList == null) {
                obtain.writeInt(-1);
            } else {
                int size = arrayList.size();
                obtain.writeInt(size);
                for (int i = 0; i < size; i++) {
                    OooO0O0.Oooo0(obtain, (Parcelable) arrayList.get(i));
                }
            }
            this.mRemote.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean SJowARcXwM(HISPj7KHQ7 hISPj7KHQ7, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(DxDJysLV5r.DxDJysLV5r);
            obtain.writeStrongInterface(hISPj7KHQ7);
            OooO0O0.Oooo0(obtain, bundle);
            boolean z = false;
            this.mRemote.transact(13, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.mRemote;
    }
}
