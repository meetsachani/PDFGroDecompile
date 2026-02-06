package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new C4487HISPj7KHQ7(4);
    private static final String RESPONSE_HEADER_BITRATE = "icy-br";
    private static final String RESPONSE_HEADER_GENRE = "icy-genre";
    private static final String RESPONSE_HEADER_METADATA_INTERVAL = "icy-metaint";
    private static final String RESPONSE_HEADER_NAME = "icy-name";
    private static final String RESPONSE_HEADER_PUB = "icy-pub";
    private static final String RESPONSE_HEADER_URL = "icy-url";
    private static final String TAG = "IcyHeaders";
    public final String o0000OO;
    public final int o0000OO0;
    public final String o0000OOO;
    public final String o0000OOo;
    public final int o0000Oo;
    public final boolean o0000Oo0;

    public IcyHeaders(int i, String str, String str2, String str3, boolean z, int i2) {
        C3607eyd3OXAZgV.OooO00o(i2 == -1 || i2 > 0);
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = str3;
        this.o0000Oo0 = z;
        this.o0000Oo = i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.exoplayer2.metadata.icy.IcyHeaders HISPj7KHQ7(java.util.Map r14) {
        /*
            java.lang.String r0 = "Invalid metadata interval: "
            java.lang.String r1 = "Invalid bitrate: "
            java.lang.String r2 = "icy-br"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            java.lang.String r3 = "IcyHeaders"
            r4 = 1
            r5 = 0
            r6 = -1
            if (r2 == 0) goto L_0x003e
            java.lang.Object r2 = r2.get(r5)
            java.lang.String r2 = (java.lang.String) r2
            int r7 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x0036 }
            int r7 = r7 * 1000
            if (r7 <= 0) goto L_0x0023
            r1 = r4
            goto L_0x0034
        L_0x0023:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0037 }
            r8.<init>(r1)     // Catch:{ NumberFormatException -> 0x0037 }
            r8.append(r2)     // Catch:{ NumberFormatException -> 0x0037 }
            java.lang.String r1 = r8.toString()     // Catch:{ NumberFormatException -> 0x0037 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r3, r1)     // Catch:{ NumberFormatException -> 0x0037 }
            r1 = r5
            r7 = r6
        L_0x0034:
            r8 = r7
            goto L_0x0040
        L_0x0036:
            r7 = r6
        L_0x0037:
            java.lang.String r1 = "Invalid bitrate header: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r1, r2, r3)
            r1 = r5
            goto L_0x0034
        L_0x003e:
            r1 = r5
            r8 = r6
        L_0x0040:
            java.lang.String r2 = "icy-genre"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            r7 = 0
            if (r2 == 0) goto L_0x0054
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r9 = r1
            r1 = r4
            goto L_0x0055
        L_0x0054:
            r9 = r7
        L_0x0055:
            java.lang.String r2 = "icy-name"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L_0x0068
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r10 = r1
            r1 = r4
            goto L_0x0069
        L_0x0068:
            r10 = r7
        L_0x0069:
            java.lang.String r2 = "icy-url"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L_0x007c
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r11 = r1
            r1 = r4
            goto L_0x007d
        L_0x007c:
            r11 = r7
        L_0x007d:
            java.lang.String r2 = "icy-pub"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L_0x0096
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "1"
            boolean r1 = r1.equals(r2)
            r12 = r1
            r1 = r4
            goto L_0x0097
        L_0x0096:
            r12 = r5
        L_0x0097:
            java.lang.String r2 = "icy-metaint"
            java.lang.Object r14 = r14.get(r2)
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto L_0x00c0
            java.lang.Object r14 = r14.get(r5)
            java.lang.String r14 = (java.lang.String) r14
            int r2 = java.lang.Integer.parseInt(r14)     // Catch:{ NumberFormatException -> 0x00c3 }
            if (r2 <= 0) goto L_0x00af
            r6 = r2
            goto L_0x00bf
        L_0x00af:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x00c2 }
            r4.<init>(r0)     // Catch:{ NumberFormatException -> 0x00c2 }
            r4.append(r14)     // Catch:{ NumberFormatException -> 0x00c2 }
            java.lang.String r4 = r4.toString()     // Catch:{ NumberFormatException -> 0x00c2 }
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r3, r4)     // Catch:{ NumberFormatException -> 0x00c2 }
            r4 = r1
        L_0x00bf:
            r1 = r4
        L_0x00c0:
            r13 = r6
            goto L_0x00c7
        L_0x00c2:
            r6 = r2
        L_0x00c3:
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r0, r14, r3)
            goto L_0x00c0
        L_0x00c7:
            if (r1 == 0) goto L_0x00cf
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r14 = new com.google.android.exoplayer2.metadata.icy.IcyHeaders
            r7 = r14
            r7.<init>(r8, r9, r10, r11, r12, r13)
        L_0x00cf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.icy.IcyHeaders.HISPj7KHQ7(java.util.Map):com.google.android.exoplayer2.metadata.icy.IcyHeaders");
    }

    public final void OooOOOo(C4185OoooOoo ooooOoo) {
        String str = this.o0000OOO;
        if (str != null) {
            ooooOoo.OoooOO0(str);
        }
        String str2 = this.o0000OO;
        if (str2 != null) {
            ooooOoo.Oooo0o0(str2);
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyHeaders.class != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.o0000OO0 == icyHeaders.o0000OO0 && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, icyHeaders.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, icyHeaders.o0000OOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOo, icyHeaders.o0000OOo) && this.o0000Oo0 == icyHeaders.o0000Oo0 && this.o0000Oo == icyHeaders.o0000Oo;
    }

    public final int hashCode() {
        int i = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO0) * 31;
        int i2 = 0;
        String str = this.o0000OO;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o0000OOO;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o0000OOo;
        if (str3 != null) {
            i2 = str3.hashCode();
        }
        return ((((hashCode2 + i2) * 31) + (this.o0000Oo0 ? 1 : 0)) * 31) + this.o0000Oo;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.o0000OOO + "\", genre=\"" + this.o0000OO + "\", bitrate=" + this.o0000OO0 + ", metadataInterval=" + this.o0000Oo;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
        parcel.writeString(this.o0000OOo);
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        parcel.writeInt(this.o0000Oo0 ? 1 : 0);
        parcel.writeInt(this.o0000Oo);
    }

    public IcyHeaders(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
        this.o0000OO = parcel.readString();
        this.o0000OOO = parcel.readString();
        this.o0000OOo = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000Oo0 = parcel.readInt() != 0;
        this.o0000Oo = parcel.readInt();
    }
}
