package com.google.android.material.stateful;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = new C0401HISPj7KHQ7(11);
    public final C0787OooOOo o0000OO;

    public ExtendableSavedState(Parcelable parcelable) {
        super(parcelable);
        this.o0000OO = new C0787OooOOo(0);
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.o0000OO + "}";
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        C0787OooOOo oooOOo = this.o0000OO;
        int size = oooOOo.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = (String) oooOOo.SJowARcXwM(i2);
            bundleArr[i2] = (Bundle) oooOOo.OooO0OO(i2);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public ExtendableSavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.o0000OO = new C0787OooOOo(readInt);
        for (int i = 0; i < readInt; i++) {
            this.o0000OO.put(strArr[i], bundleArr[i]);
        }
    }
}
