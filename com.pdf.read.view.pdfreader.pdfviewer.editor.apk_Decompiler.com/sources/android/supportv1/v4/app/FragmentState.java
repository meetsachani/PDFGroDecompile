package android.supportv1.v4.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooOO0.cWbN6pumKk;

final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new HISPj7KHQ7(2);
    public final String o0000OO;
    public final Bundle o0000OO0;
    public final int o0000OOO;
    public final boolean o0000OOo;
    public final boolean o0000Oo;
    public final int o0000Oo0;
    public final boolean o0000OoO;
    public Bundle o0000o;
    public final int o0000o0;
    public cWbN6pumKk o0000o0O;
    public final boolean o0000o0o;
    public final String o0000oO0;

    public FragmentState(Parcel parcel) {
        this.o0000OO = parcel.readString();
        this.o0000o0 = parcel.readInt();
        boolean z = true;
        this.o0000Oo = parcel.readInt() != 0;
        this.o0000Oo0 = parcel.readInt();
        this.o0000OOO = parcel.readInt();
        this.o0000oO0 = parcel.readString();
        this.o0000o0o = parcel.readInt() != 0;
        this.o0000OOo = parcel.readInt() != 0;
        this.o0000OO0 = parcel.readBundle();
        this.o0000OoO = parcel.readInt() == 0 ? false : z;
        this.o0000o = parcel.readBundle();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeInt(this.o0000o0);
        parcel.writeInt(this.o0000Oo ? 1 : 0);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000OOO);
        parcel.writeString(this.o0000oO0);
        parcel.writeInt(this.o0000o0o ? 1 : 0);
        parcel.writeInt(this.o0000OOo ? 1 : 0);
        parcel.writeBundle(this.o0000OO0);
        parcel.writeInt(this.o0000OoO ? 1 : 0);
        parcel.writeBundle(this.o0000o);
    }

    public FragmentState(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO = cwbn6pumkk.getClass().getName();
        this.o0000o0 = cwbn6pumkk.o000OoO;
        this.o0000Oo = cwbn6pumkk.o0000oOo;
        this.o0000Oo0 = cwbn6pumkk.o0000oO0;
        this.o0000OOO = cwbn6pumkk.o0000o0O;
        this.o0000oO0 = cwbn6pumkk.o000OO00;
        this.o0000o0o = cwbn6pumkk.o000O0O0;
        this.o0000OOo = cwbn6pumkk.o0000o;
        this.o0000OO0 = cwbn6pumkk.o0000OOO;
        this.o0000OoO = cwbn6pumkk.o0000oo0;
    }
}
