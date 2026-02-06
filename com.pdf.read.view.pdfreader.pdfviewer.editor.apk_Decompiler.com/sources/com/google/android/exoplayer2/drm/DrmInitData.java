package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o0OOo0O.C4144OooO0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new BsUTWEAMAI(28);
    private int hashCode;
    public final int o0000OO;
    public final String o0000OO0;
    private final SchemeData[] schemeDatas;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.google.android.exoplayer2.drm.DrmInitData$SchemeData[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DrmInitData(java.lang.String r1, boolean r2, com.google.android.exoplayer2.drm.DrmInitData.SchemeData... r3) {
        /*
            r0 = this;
            r0.<init>()
            r0.o0000OO0 = r1
            if (r2 == 0) goto L_0x000e
            java.lang.Object r1 = r3.clone()
            r3 = r1
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r3 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]) r3
        L_0x000e:
            r0.schemeDatas = r3
            int r1 = r3.length
            r0.o0000OO = r1
            java.util.Arrays.sort(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.DrmInitData.<init>(java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData$SchemeData[]):void");
    }

    public final DrmInitData HISPj7KHQ7(String str) {
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, str) ? this : new DrmInitData(str, false, this.schemeDatas);
    }

    public final int compare(Object obj, Object obj2) {
        SchemeData schemeData = (SchemeData) obj;
        SchemeData schemeData2 = (SchemeData) obj2;
        UUID uuid = C4144OooO0OO.HISPj7KHQ7;
        return uuid.equals(schemeData.o0000OO0) ? uuid.equals(schemeData2.o0000OO0) ? 0 : 1 : schemeData.o0000OO0.compareTo(schemeData2.o0000OO0);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        DrmInitData drmInitData = (DrmInitData) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, drmInitData.o0000OO0) && Arrays.equals(this.schemeDatas, drmInitData.schemeDatas);
    }

    public final SchemeData eyd3OXAZgV(int i) {
        return this.schemeDatas[i];
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            String str = this.o0000OO0;
            this.hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.schemeDatas);
        }
        return this.hashCode;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeTypedArray(this.schemeDatas, 0);
    }

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new Object();
        private int hashCode;
        public final String o0000OO;
        public final UUID o0000OO0;
        public final String o0000OOO;
        public final byte[] o0000OOo;

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            uuid.getClass();
            this.o0000OO0 = uuid;
            this.o0000OO = str;
            str2.getClass();
            this.o0000OOO = str2;
            this.o0000OOo = bArr;
        }

        public final boolean HISPj7KHQ7(UUID uuid) {
            UUID uuid2 = C4144OooO0OO.HISPj7KHQ7;
            UUID uuid3 = this.o0000OO0;
            return uuid2.equals(uuid3) || uuid.equals(uuid3);
        }

        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, schemeData.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, schemeData.o0000OOO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, schemeData.o0000OO0) && Arrays.equals(this.o0000OOo, schemeData.o0000OOo);
        }

        public final int hashCode() {
            if (this.hashCode == 0) {
                int hashCode2 = this.o0000OO0.hashCode() * 31;
                String str = this.o0000OO;
                this.hashCode = Arrays.hashCode(this.o0000OOo) + OooOOO0.HISPj7KHQ7((hashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.o0000OOO);
            }
            return this.hashCode;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            UUID uuid = this.o0000OO0;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.o0000OO);
            parcel.writeString(this.o0000OOO);
            parcel.writeByteArray(this.o0000OOo);
        }

        public SchemeData(Parcel parcel) {
            this.o0000OO0 = new UUID(parcel.readLong(), parcel.readLong());
            this.o0000OO = parcel.readString();
            String readString = parcel.readString();
            int i = C4650Oooo0o0.HISPj7KHQ7;
            this.o0000OOO = readString;
            this.o0000OOo = parcel.createByteArray();
        }
    }

    public DrmInitData(Parcel parcel) {
        this.o0000OO0 = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.schemeDatas = schemeDataArr;
        this.o0000OO = schemeDataArr.length;
    }
}
