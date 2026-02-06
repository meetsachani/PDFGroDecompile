package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new C4487HISPj7KHQ7(19);
    public final String o0000OO;
    public final String o0000OOO;

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.o0000OO = str2;
        this.o0000OOO = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UrlLinkFrame.class != obj.getClass()) {
            return false;
        }
        UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
        return this.o0000OO0.equals(urlLinkFrame.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, urlLinkFrame.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, urlLinkFrame.o0000OOO);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO0);
        int i = 0;
        String str = this.o0000OO;
        int hashCode = (HISPj7KHQ7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o0000OOO;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return this.o0000OO0 + ": url=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public UrlLinkFrame(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r2.<init>(r0)
            java.lang.String r0 = r3.readString()
            r2.o0000OO = r0
            java.lang.String r3 = r3.readString()
            r2.o0000OOO = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame.<init>(android.os.Parcel):void");
    }
}
