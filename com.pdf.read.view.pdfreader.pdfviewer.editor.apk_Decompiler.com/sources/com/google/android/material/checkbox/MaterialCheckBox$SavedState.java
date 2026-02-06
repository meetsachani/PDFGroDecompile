package com.google.android.material.checkbox;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class MaterialCheckBox$SavedState extends View.BaseSavedState {
    @NonNull
    public static final Parcelable.Creator<MaterialCheckBox$SavedState> CREATOR = new Object();
    public int o0000OO0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i = this.o0000OO0;
        return C2371HISPj7KHQ7.OooO0oO(sb, i != 1 ? i != 2 ? "unchecked" : "indeterminate" : "checked", "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.o0000OO0));
    }
}
