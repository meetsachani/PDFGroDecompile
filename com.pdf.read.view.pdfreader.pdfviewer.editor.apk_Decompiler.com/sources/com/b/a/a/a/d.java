package com.b.a.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import oOOO0O0O.o00O.BsUTWEAMAI;

public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new BsUTWEAMAI(25);
    public String o0000OO;
    public String o0000OO0;
    public String o0000OOO;
    public Date o0000OOo;
    public String o0000Oo;
    public f o0000Oo0;
    public String o0000OoO;
    public boolean o0000o0;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
        Date date = this.o0000OOo;
        parcel.writeLong(date != null ? date.getTime() : -1);
        f fVar = this.o0000Oo0;
        parcel.writeInt(fVar == null ? -1 : fVar.ordinal());
        parcel.writeString(this.o0000Oo);
        parcel.writeString(this.o0000OoO);
        parcel.writeByte(this.o0000o0 ? (byte) 1 : 0);
    }
}
