package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new BsUTWEAMAI(16);
    public final long o0000OO;
    public final long o0000OO0;
    public final byte[] o0000OOO;

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.o0000OO0 = j2;
        this.o0000OO = j;
        this.o0000OOO = bArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb.append(this.o0000OO0);
        sb.append(", identifier= ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000OO, " }");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
        parcel.writeByteArray(this.o0000OOO);
    }

    public PrivateCommand(Parcel parcel) {
        this.o0000OO0 = parcel.readLong();
        this.o0000OO = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OOO = createByteArray;
    }
}
