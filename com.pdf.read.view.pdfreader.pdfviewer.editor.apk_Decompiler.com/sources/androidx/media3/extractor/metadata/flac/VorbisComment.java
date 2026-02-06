package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.eyd3OXAZgV;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new BsUTWEAMAI(10);
    public final String o0000OO;
    public final String o0000OO0;

    public VorbisComment(String str, String str2) {
        this.o0000OO0 = C5362HISPj7KHQ7.DxDJysLV5r(str);
        this.o0000OO = str2;
    }

    public final void Oooo0o0(eyd3OXAZgV eyd3oxazgv) {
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
                eyd3oxazgv.OooOoOO(str2);
                return;
            case 1:
                eyd3oxazgv.Oooo0oO(str2);
                return;
            case 2:
                eyd3oxazgv.OooOooo(str2);
                return;
            case 3:
                eyd3oxazgv.OooOoO(str2);
                return;
            case 4:
                eyd3oxazgv.OooOoo0(str2);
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
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = parcel.readString();
    }
}
