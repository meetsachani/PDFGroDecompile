package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.internal.ShareConstants;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new C4487HISPj7KHQ7(3);
    public final String o0000OO;
    public final String o0000OO0;

    public VorbisComment(String str, String str2) {
        this.o0000OO0 = str;
        this.o0000OO = str2;
    }

    public final void OooOOOo(C4185OoooOoo ooooOoo) {
        String str = this.o0000OO0;
        str.getClass();
        String str2 = this.o0000OO;
        char c = 65535;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 0;
                    break;
                }
                break;
            case 79833656:
                if (str.equals(ShareConstants.TITLE)) {
                    c = 1;
                    break;
                }
                break;
            case 428414940:
                if (str.equals(ShareConstants.DESCRIPTION)) {
                    c = 2;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = 3;
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ooooOoo.OooOoO(str2);
                return;
            case 1:
                ooooOoo.OoooOOO(str2);
                return;
            case 2:
                ooooOoo.Oooo00O(str2);
                return;
            case 3:
                ooooOoo.OooOoO0(str2);
                return;
            case 4:
                ooooOoo.OooOoOO(str2);
                return;
            default:
                return;
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.o0000OO0.equals(vorbisComment.o0000OO0) && this.o0000OO.equals(vorbisComment.o0000OO);
    }

    public final int hashCode() {
        return this.o0000OO.hashCode() + OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO0);
    }

    public final String toString() {
        return "VC: " + this.o0000OO0 + d9.i.f4696b + this.o0000OO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
    }

    public VorbisComment(Parcel parcel) {
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = parcel.readString();
    }
}
