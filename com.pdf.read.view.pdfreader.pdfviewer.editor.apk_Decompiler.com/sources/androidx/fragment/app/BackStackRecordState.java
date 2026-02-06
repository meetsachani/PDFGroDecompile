package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOo;

final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new Wja3o2vx62(0);
    private static final String TAG = "FragmentManager";
    public final ArrayList o0000OO;
    public final int[] o0000OO0;
    public final int[] o0000OOO;
    public final int[] o0000OOo;
    public final String o0000Oo;
    public final int o0000Oo0;
    public final int o0000OoO;
    public final CharSequence o0000o;
    public final int o0000o0;
    public final CharSequence o0000o0O;
    public final int o0000o0o;
    public final ArrayList o0000oO0;
    public final ArrayList o0000oOO;
    public final boolean o0000oOo;

    public BackStackRecordState(HISPj7KHQ7 hISPj7KHQ7) {
        int size = hISPj7KHQ7.HISPj7KHQ7.size();
        this.o0000OO0 = new int[(size * 6)];
        if (hISPj7KHQ7.cWbN6pumKk) {
            this.o0000OO = new ArrayList(size);
            this.o0000OOO = new int[size];
            this.o0000OOo = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                OooOo oooOo = (OooOo) hISPj7KHQ7.HISPj7KHQ7.get(i2);
                int i3 = i + 1;
                this.o0000OO0[i] = oooOo.HISPj7KHQ7;
                ArrayList arrayList = this.o0000OO;
                Fragment fragment = oooOo.Wja3o2vx62;
                arrayList.add(fragment != null ? fragment.mWho : null);
                int[] iArr = this.o0000OO0;
                iArr[i3] = oooOo.eyd3OXAZgV;
                iArr[i + 2] = oooOo.DxDJysLV5r;
                iArr[i + 3] = oooOo.BsUTWEAMAI;
                int i4 = i + 5;
                iArr[i + 4] = oooOo.R7N8DF4OVS;
                i += 6;
                iArr[i4] = oooOo.cWbN6pumKk;
                this.o0000OOO[i2] = oooOo.SJowARcXwM.ordinal();
                this.o0000OOo[i2] = oooOo.OyIbF7L6XB.ordinal();
            }
            this.o0000Oo0 = hISPj7KHQ7.R7N8DF4OVS;
            this.o0000Oo = hISPj7KHQ7.OyIbF7L6XB;
            this.o0000OoO = hISPj7KHQ7.OooOO0;
            this.o0000o0 = hISPj7KHQ7.OooO00o;
            this.o0000o0O = hISPj7KHQ7.OooO0O0;
            this.o0000o0o = hISPj7KHQ7.OooO0OO;
            this.o0000o = hISPj7KHQ7.OooO0Oo;
            this.o0000oO0 = hISPj7KHQ7.OooO0o0;
            this.o0000oOO = hISPj7KHQ7.OooO0o;
            this.o0000oOo = hISPj7KHQ7.OooO0oO;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.o000ooo0.OooOo, java.lang.Object] */
    public final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.o0000OO0;
            boolean z = true;
            if (i < iArr.length) {
                ? obj = new Object();
                int i3 = i + 1;
                obj.HISPj7KHQ7 = iArr[i];
                if (OooOO0O.OoooOo0(2)) {
                    Log.v(TAG, "Instantiate " + hISPj7KHQ7 + " op #" + i2 + " base fragment #" + iArr[i3]);
                }
                obj.SJowARcXwM = Lifecycle.State.values()[this.o0000OOO[i2]];
                obj.OyIbF7L6XB = Lifecycle.State.values()[this.o0000OOo[i2]];
                int i4 = i + 2;
                if (iArr[i3] == 0) {
                    z = false;
                }
                obj.eyd3OXAZgV = z;
                int i5 = iArr[i4];
                obj.DxDJysLV5r = i5;
                int i6 = iArr[i + 3];
                obj.BsUTWEAMAI = i6;
                int i7 = i + 5;
                int i8 = iArr[i + 4];
                obj.R7N8DF4OVS = i8;
                i += 6;
                int i9 = iArr[i7];
                obj.cWbN6pumKk = i9;
                hISPj7KHQ7.Wja3o2vx62 = i5;
                hISPj7KHQ7.eyd3OXAZgV = i6;
                hISPj7KHQ7.DxDJysLV5r = i8;
                hISPj7KHQ7.BsUTWEAMAI = i9;
                hISPj7KHQ7.Wja3o2vx62(obj);
                i2++;
            } else {
                hISPj7KHQ7.R7N8DF4OVS = this.o0000Oo0;
                hISPj7KHQ7.OyIbF7L6XB = this.o0000Oo;
                hISPj7KHQ7.cWbN6pumKk = true;
                hISPj7KHQ7.OooO00o = this.o0000o0;
                hISPj7KHQ7.OooO0O0 = this.o0000o0O;
                hISPj7KHQ7.OooO0OO = this.o0000o0o;
                hISPj7KHQ7.OooO0Oo = this.o0000o;
                hISPj7KHQ7.OooO0o0 = this.o0000oO0;
                hISPj7KHQ7.OooO0o = this.o0000oOO;
                hISPj7KHQ7.OooO0oO = this.o0000oOo;
                return;
            }
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.o0000OO0);
        parcel.writeStringList(this.o0000OO);
        parcel.writeIntArray(this.o0000OOO);
        parcel.writeIntArray(this.o0000OOo);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeString(this.o0000Oo);
        parcel.writeInt(this.o0000OoO);
        parcel.writeInt(this.o0000o0);
        TextUtils.writeToParcel(this.o0000o0O, parcel, 0);
        parcel.writeInt(this.o0000o0o);
        TextUtils.writeToParcel(this.o0000o, parcel, 0);
        parcel.writeStringList(this.o0000oO0);
        parcel.writeStringList(this.o0000oOO);
        parcel.writeInt(this.o0000oOo ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.o0000OO0 = parcel.createIntArray();
        this.o0000OO = parcel.createStringArrayList();
        this.o0000OOO = parcel.createIntArray();
        this.o0000OOo = parcel.createIntArray();
        this.o0000Oo0 = parcel.readInt();
        this.o0000Oo = parcel.readString();
        this.o0000OoO = parcel.readInt();
        this.o0000o0 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.o0000o0O = (CharSequence) creator.createFromParcel(parcel);
        this.o0000o0o = parcel.readInt();
        this.o0000o = (CharSequence) creator.createFromParcel(parcel);
        this.o0000oO0 = parcel.createStringArrayList();
        this.o0000oOO = parcel.createStringArrayList();
        this.o0000oOo = parcel.readInt() != 0;
    }
}
