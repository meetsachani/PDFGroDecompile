package com.google.android.material.checkbox;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.View$BaseSavedState, com.google.android.material.checkbox.MaterialCheckBox$SavedState, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? baseSavedState = new View.BaseSavedState(parcel);
        baseSavedState.o0000OO0 = ((Integer) parcel.readValue(MaterialCheckBox$SavedState.class.getClassLoader())).intValue();
        return baseSavedState;
    }

    public final Object[] newArray(int i) {
        return new MaterialCheckBox$SavedState[i];
    }
}
