package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new BsUTWEAMAI(20);
    public final long o0000OO;
    public final long o0000OO0;

    public TimeSignalCommand(long j, long j2) {
        this.o0000OO0 = j;
        this.o0000OO = j2;
    }

    public static long HISPj7KHQ7(long j, C1913OooOOOo oooOOOo) {
        long OooOOo = (long) oooOOOo.OooOOo();
        return (128 & OooOOo) != 0 ? 8589934591L & ((((OooOOo & 1) << 32) | oooOOOo.OooOo00()) + j) : C.TIME_UNSET;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb.append(this.o0000OO0);
        sb.append(", playbackPositionUs= ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000OO, " }");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
    }
}
