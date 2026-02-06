package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator<CommentFrame> CREATOR = new Wja3o2vx62(26);
    public final String o0000OO;
    public final String o0000OOO;
    public final String o0000OOo;

    public CommentFrame(String str, String str2, String str3) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.ID);
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CommentFrame.class != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        return C1919OooOo0o.HISPj7KHQ7(this.o0000OOO, commentFrame.o0000OOO) && C1919OooOo0o.HISPj7KHQ7(this.o0000OO, commentFrame.o0000OO) && C1919OooOo0o.HISPj7KHQ7(this.o0000OOo, commentFrame.o0000OOo);
    }

    public final int hashCode() {
        int i = 0;
        String str = this.o0000OO;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o0000OOO;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o0000OOo;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return this.o0000OO0 + ": language=" + this.o0000OO + ", description=" + this.o0000OOO + ", text=" + this.o0000OOo;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOo);
    }

    public CommentFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame.ID);
        String readString = parcel.readString();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readString();
        this.o0000OOo = parcel.readString();
    }
}
