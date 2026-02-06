package android.supportv1.design.h;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.util.SimpleArrayMap;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class a extends AbsSavedState {
    public static final Parcelable.Creator<a> CREATOR = new C0401HISPj7KHQ7(0);
    public final SimpleArrayMap o0000OO;

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.o0000OO = new SimpleArrayMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.o0000OO.put(strArr[i], bundleArr[i]);
        }
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.o0000OO + "}";
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        int size = this.o0000OO.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = (String) this.o0000OO.keyAt(i2);
            bundleArr[i2] = (Bundle) this.o0000OO.valueAt(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
