package android.supportv1.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import oOOO0O0O.OooOO0.Wja3o2vx62;
import oOOO0O0O.OooOO0.cWbN6pumKk;
import oOOO0O0O.OooOO0.eyd3OXAZgV;

final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new HISPj7KHQ7(0);
    public final CharSequence o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final CharSequence o0000OOo;
    public final String o0000Oo;
    public final int o0000Oo0;
    public final int[] o0000OoO;
    public final int o0000o;
    public final boolean o0000o0;
    public final ArrayList o0000o0O;
    public final ArrayList o0000o0o;
    public final int o0000oO0;

    public BackStackState(Parcel parcel) {
        this.o0000OoO = parcel.createIntArray();
        this.o0000o = parcel.readInt();
        this.o0000oO0 = parcel.readInt();
        this.o0000Oo = parcel.readString();
        this.o0000Oo0 = parcel.readInt();
        this.o0000OOO = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.o0000OOo = (CharSequence) creator.createFromParcel(parcel);
        this.o0000OO0 = parcel.readInt();
        this.o0000OO = (CharSequence) creator.createFromParcel(parcel);
        this.o0000o0O = parcel.createStringArrayList();
        this.o0000o0o = parcel.createStringArrayList();
        this.o0000o0 = parcel.readInt() != 0;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.o0000OoO);
        parcel.writeInt(this.o0000o);
        parcel.writeInt(this.o0000oO0);
        parcel.writeString(this.o0000Oo);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000OOO);
        TextUtils.writeToParcel(this.o0000OOo, parcel, 0);
        parcel.writeInt(this.o0000OO0);
        TextUtils.writeToParcel(this.o0000OO, parcel, 0);
        parcel.writeStringList(this.o0000o0O);
        parcel.writeStringList(this.o0000o0o);
        parcel.writeInt(this.o0000o0 ? 1 : 0);
    }

    public BackStackState(eyd3OXAZgV eyd3oxazgv) {
        int size = eyd3oxazgv.OooO0OO.size();
        this.o0000OoO = new int[(size * 6)];
        if (eyd3oxazgv.HISPj7KHQ7) {
            int i = 0;
            int i2 = 0;
            while (i < size) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) eyd3oxazgv.OooO0OO.get(i);
                int[] iArr = this.o0000OoO;
                int i3 = i2 + 1;
                iArr[i2] = wja3o2vx62.HISPj7KHQ7;
                int i4 = i2 + 2;
                cWbN6pumKk cwbn6pumkk = wja3o2vx62.DxDJysLV5r;
                iArr[i3] = cwbn6pumkk != null ? cwbn6pumkk.o000OoO : -1;
                iArr[i4] = wja3o2vx62.Wja3o2vx62;
                iArr[i2 + 3] = wja3o2vx62.eyd3OXAZgV;
                iArr[i2 + 4] = wja3o2vx62.BsUTWEAMAI;
                iArr[i2 + 5] = wja3o2vx62.R7N8DF4OVS;
                i++;
                i2 += 6;
            }
            this.o0000o = eyd3oxazgv.OooO;
            this.o0000oO0 = eyd3oxazgv.OooOO0;
            this.o0000Oo = eyd3oxazgv.OooO0O0;
            this.o0000Oo0 = eyd3oxazgv.OyIbF7L6XB;
            this.o0000OOO = eyd3oxazgv.DxDJysLV5r;
            this.o0000OOo = eyd3oxazgv.BsUTWEAMAI;
            this.o0000OO0 = eyd3oxazgv.Wja3o2vx62;
            this.o0000OO = eyd3oxazgv.eyd3OXAZgV;
            this.o0000o0O = eyd3oxazgv.OooO0oO;
            this.o0000o0o = eyd3oxazgv.OooO0oo;
            this.o0000o0 = eyd3oxazgv.OooO0o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }
}
