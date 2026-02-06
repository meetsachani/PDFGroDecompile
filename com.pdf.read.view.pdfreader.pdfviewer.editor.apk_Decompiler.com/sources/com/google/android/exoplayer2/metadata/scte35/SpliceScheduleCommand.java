package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo00o0.C4556eyd3OXAZgV;
import oOOO0O0O.o0Oo00o0.DxDJysLV5r;

public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new C4487HISPj7KHQ7(24);
    public final List o0000OO0;

    public SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new DxDJysLV5r(parcel));
        }
        this.o0000OO0 = Collections.unmodifiableList(arrayList);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.o0000OO0;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) list.get(i2);
            parcel.writeLong(dxDJysLV5r.HISPj7KHQ7);
            parcel.writeByte(dxDJysLV5r.Wja3o2vx62 ? (byte) 1 : 0);
            parcel.writeByte(dxDJysLV5r.eyd3OXAZgV ? (byte) 1 : 0);
            parcel.writeByte(dxDJysLV5r.DxDJysLV5r ? (byte) 1 : 0);
            List list2 = dxDJysLV5r.R7N8DF4OVS;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                C4556eyd3OXAZgV eyd3oxazgv = (C4556eyd3OXAZgV) list2.get(i3);
                parcel.writeInt(eyd3oxazgv.HISPj7KHQ7);
                parcel.writeLong(eyd3oxazgv.Wja3o2vx62);
            }
            parcel.writeLong(dxDJysLV5r.BsUTWEAMAI);
            parcel.writeByte(dxDJysLV5r.cWbN6pumKk ? (byte) 1 : 0);
            parcel.writeLong(dxDJysLV5r.SJowARcXwM);
            parcel.writeInt(dxDJysLV5r.OyIbF7L6XB);
            parcel.writeInt(dxDJysLV5r.OooO00o);
            parcel.writeInt(dxDJysLV5r.OooO0O0);
        }
    }

    public SpliceScheduleCommand(ArrayList arrayList) {
        this.o0000OO0 = Collections.unmodifiableList(arrayList);
    }
}
