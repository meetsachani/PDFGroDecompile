package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00OO00O.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new BsUTWEAMAI(17);
    public final boolean o0000OO;
    public final long o0000OO0;
    public final boolean o0000OOO;
    public final boolean o0000OOo;
    public final long o0000Oo;
    public final boolean o0000Oo0;
    public final long o0000OoO;
    public final int o0000o;
    public final List o0000o0;
    public final boolean o0000o0O;
    public final long o0000o0o;
    public final int o0000oO0;
    public final int o0000oOO;

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.o0000OO0 = j;
        this.o0000OO = z;
        this.o0000OOO = z2;
        this.o0000OOo = z3;
        this.o0000Oo0 = z4;
        this.o0000Oo = j2;
        this.o0000OoO = j3;
        this.o0000o0 = Collections.unmodifiableList(list);
        this.o0000o0O = z5;
        this.o0000o0o = j4;
        this.o0000o = i;
        this.o0000oO0 = i2;
        this.o0000oOO = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.o0000Oo);
        sb.append(", programSplicePlaybackPositionUs= ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000OoO, " }");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeByte(this.o0000OO ? (byte) 1 : 0);
        parcel.writeByte(this.o0000OOO ? (byte) 1 : 0);
        parcel.writeByte(this.o0000OOo ? (byte) 1 : 0);
        parcel.writeByte(this.o0000Oo0 ? (byte) 1 : 0);
        parcel.writeLong(this.o0000Oo);
        parcel.writeLong(this.o0000OoO);
        List list = this.o0000o0;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) list.get(i2);
            parcel.writeInt(wja3o2vx62.HISPj7KHQ7);
            parcel.writeLong(wja3o2vx62.Wja3o2vx62);
            parcel.writeLong(wja3o2vx62.eyd3OXAZgV);
        }
        parcel.writeByte(this.o0000o0O ? (byte) 1 : 0);
        parcel.writeLong(this.o0000o0o);
        parcel.writeInt(this.o0000o);
        parcel.writeInt(this.o0000oO0);
        parcel.writeInt(this.o0000oOO);
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.o0000OO0 = parcel.readLong();
        boolean z = true;
        this.o0000OO = parcel.readByte() == 1;
        this.o0000OOO = parcel.readByte() == 1;
        this.o0000OOo = parcel.readByte() == 1;
        this.o0000Oo0 = parcel.readByte() == 1;
        this.o0000Oo = parcel.readLong();
        this.o0000OoO = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add(new Wja3o2vx62(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.o0000o0 = Collections.unmodifiableList(arrayList);
        this.o0000o0O = parcel.readByte() != 1 ? false : z;
        this.o0000o0o = parcel.readLong();
        this.o0000o = parcel.readInt();
        this.o0000oO0 = parcel.readInt();
        this.o0000oOO = parcel.readInt();
    }
}
