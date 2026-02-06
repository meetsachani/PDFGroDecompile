package oOOO0O0O.o0Oo00o0;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DxDJysLV5r {
    public final long BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final int OooO00o;
    public final int OooO0O0;
    public final int OyIbF7L6XB;
    public final List R7N8DF4OVS;
    public final long SJowARcXwM;
    public final boolean Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final boolean eyd3OXAZgV;

    public DxDJysLV5r(long j, boolean z, boolean z2, boolean z3, ArrayList arrayList, long j2, boolean z4, long j3, int i, int i2, int i3) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = z;
        this.eyd3OXAZgV = z2;
        this.DxDJysLV5r = z3;
        this.R7N8DF4OVS = Collections.unmodifiableList(arrayList);
        this.BsUTWEAMAI = j2;
        this.cWbN6pumKk = z4;
        this.SJowARcXwM = j3;
        this.OyIbF7L6XB = i;
        this.OooO00o = i2;
        this.OooO0O0 = i3;
    }

    public DxDJysLV5r(Parcel parcel) {
        this.HISPj7KHQ7 = parcel.readLong();
        boolean z = false;
        this.Wja3o2vx62 = parcel.readByte() == 1;
        this.eyd3OXAZgV = parcel.readByte() == 1;
        this.DxDJysLV5r = parcel.readByte() == 1;
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new C4556eyd3OXAZgV(parcel.readInt(), parcel.readLong()));
        }
        this.R7N8DF4OVS = Collections.unmodifiableList(arrayList);
        this.BsUTWEAMAI = parcel.readLong();
        this.cWbN6pumKk = parcel.readByte() == 1 ? true : z;
        this.SJowARcXwM = parcel.readLong();
        this.OyIbF7L6XB = parcel.readInt();
        this.OooO00o = parcel.readInt();
        this.OooO0O0 = parcel.readInt();
    }
}
