package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import oOOO0O0O.o0Ooo0.C5298DxDJysLV5r;

class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new Object();
    private final C5298DxDJysLV5r hourInputValidator;
    private final C5298DxDJysLV5r minuteInputValidator = new C5298DxDJysLV5r(59);
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final int o0000OOo;

    public TimeModel(Parcel parcel) {
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        int readInt4 = parcel.readInt();
        this.o0000OO = readInt;
        this.o0000OOO = readInt2;
        this.o0000OOo = readInt3;
        this.o0000OO0 = readInt4;
        this.hourInputValidator = new C5298DxDJysLV5r(readInt4 == 1 ? 23 : 12);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.o0000OO == timeModel.o0000OO && this.o0000OOO == timeModel.o0000OOO && this.o0000OO0 == timeModel.o0000OO0 && this.o0000OOo == timeModel.o0000OOo;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.o0000OO0), Integer.valueOf(this.o0000OO), Integer.valueOf(this.o0000OOO), Integer.valueOf(this.o0000OOo)});
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000OO0);
    }
}
