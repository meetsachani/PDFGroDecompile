package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new C4487HISPj7KHQ7(12);
    public final String o0000OO;
    public final boolean o0000OOO;
    public final boolean o0000OOo;
    public final String[] o0000Oo0;
    private final Id3Frame[] subFrames;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.ID);
        this.o0000OO = str;
        this.o0000OOO = z;
        this.o0000OOo = z2;
        this.o0000Oo0 = strArr;
        this.subFrames = id3FrameArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.o0000OOO == chapterTocFrame.o0000OOO && this.o0000OOo == chapterTocFrame.o0000OOo && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, chapterTocFrame.o0000OO) && Arrays.equals(this.o0000Oo0, chapterTocFrame.o0000Oo0) && Arrays.equals(this.subFrames, chapterTocFrame.subFrames);
    }

    public final int hashCode() {
        int i = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.o0000OOO ? 1 : 0)) * 31) + (this.o0000OOo ? 1 : 0)) * 31;
        String str = this.o0000OO;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeByte(this.o0000OOO ? (byte) 1 : 0);
        parcel.writeByte(this.o0000OOo ? (byte) 1 : 0);
        parcel.writeStringArray(this.o0000Oo0);
        parcel.writeInt(this.subFrames.length);
        for (Id3Frame writeParcelable : this.subFrames) {
            parcel.writeParcelable(writeParcelable, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame.ID);
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readByte() != 0;
        this.o0000OOo = parcel.readByte() != 0;
        this.o0000Oo0 = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.subFrames = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.subFrames[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
