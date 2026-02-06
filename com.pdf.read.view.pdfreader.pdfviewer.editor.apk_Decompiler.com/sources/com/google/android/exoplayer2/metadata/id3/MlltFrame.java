package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new C4487HISPj7KHQ7(16);
    public final int o0000OO;
    public final int o0000OOO;
    public final int o0000OOo;
    public final int[] o0000Oo;
    public final int[] o0000Oo0;

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.o0000OO = i;
        this.o0000OOO = i2;
        this.o0000OOo = i3;
        this.o0000Oo0 = iArr;
        this.o0000Oo = iArr2;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.o0000OO == mlltFrame.o0000OO && this.o0000OOO == mlltFrame.o0000OOO && this.o0000OOo == mlltFrame.o0000OOo && Arrays.equals(this.o0000Oo0, mlltFrame.o0000Oo0) && Arrays.equals(this.o0000Oo, mlltFrame.o0000Oo);
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.o0000Oo0);
        return Arrays.hashCode(this.o0000Oo) + ((hashCode + ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO) * 31) + this.o0000OOO) * 31) + this.o0000OOo) * 31)) * 31);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeIntArray(this.o0000Oo0);
        parcel.writeIntArray(this.o0000Oo);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.o0000OO = parcel.readInt();
        this.o0000OOO = parcel.readInt();
        this.o0000OOo = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000Oo0 = createIntArray;
        this.o0000Oo = parcel.createIntArray();
    }
}
