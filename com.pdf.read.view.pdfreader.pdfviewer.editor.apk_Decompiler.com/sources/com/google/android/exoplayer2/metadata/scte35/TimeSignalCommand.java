package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new C4487HISPj7KHQ7(25);
    public final long o0000OO;
    public final long o0000OO0;

    public TimeSignalCommand(long j, long j2) {
        this.o0000OO0 = j;
        this.o0000OO = j2;
    }

    public static long HISPj7KHQ7(long j, C4643OooOoo0 oooOoo0) {
        long OooOOOo = (long) oooOoo0.OooOOOo();
        return (128 & OooOOOo) != 0 ? 8589934591L & ((((OooOOOo & 1) << 32) | oooOoo0.OooOOo()) + j) : C.TIME_UNSET;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
    }
}
