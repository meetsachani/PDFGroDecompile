package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new C4487HISPj7KHQ7(11);
    public final String o0000OO;
    public final int o0000OOO;
    public final int o0000OOo;
    public final long o0000Oo;
    public final long o0000Oo0;
    private final Id3Frame[] subFrames;

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.ID);
        this.o0000OO = str;
        this.o0000OOO = i;
        this.o0000OOo = i2;
        this.o0000Oo0 = j;
        this.o0000Oo = j2;
        this.subFrames = id3FrameArr;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.o0000OOO == chapterFrame.o0000OOO && this.o0000OOo == chapterFrame.o0000OOo && this.o0000Oo0 == chapterFrame.o0000Oo0 && this.o0000Oo == chapterFrame.o0000Oo && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, chapterFrame.o0000OO) && Arrays.equals(this.subFrames, chapterFrame.subFrames);
    }

    public final int hashCode() {
        int i = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OOO) * 31) + this.o0000OOo) * 31) + ((int) this.o0000Oo0)) * 31) + ((int) this.o0000Oo)) * 31;
        String str = this.o0000OO;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeLong(this.o0000Oo0);
        parcel.writeLong(this.o0000Oo);
        parcel.writeInt(this.subFrames.length);
        for (Id3Frame writeParcelable : this.subFrames) {
            parcel.writeParcelable(writeParcelable, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterFrame.ID);
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readInt();
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.readLong();
        this.o0000Oo = parcel.readLong();
        int readInt = parcel.readInt();
        this.subFrames = new Id3Frame[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            this.subFrames[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
