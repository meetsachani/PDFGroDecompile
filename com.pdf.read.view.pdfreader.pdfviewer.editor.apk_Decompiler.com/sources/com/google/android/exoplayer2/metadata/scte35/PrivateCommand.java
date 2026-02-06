package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new C4487HISPj7KHQ7(21);
    public final long o0000OO;
    public final long o0000OO0;
    public final byte[] o0000OOO;

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.o0000OO0 = j2;
        this.o0000OO = j;
        this.o0000OOO = bArr;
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
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OOO = createByteArray;
    }
}
