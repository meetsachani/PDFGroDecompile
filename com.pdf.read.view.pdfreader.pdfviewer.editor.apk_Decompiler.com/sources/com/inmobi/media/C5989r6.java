package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r6  reason: case insensitive filesystem */
public final class C5989r6 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        long readLong = parcel.readLong();
        String readString = parcel.readString();
        String str = readString == null ? "" : readString;
        String readString2 = parcel.readString();
        String str2 = readString2 == null ? "" : readString2;
        String readString3 = parcel.readString();
        String str3 = readString3 == null ? "" : readString3;
        String readString4 = parcel.readString();
        String str4 = readString4 == null ? "" : readString4;
        String readString5 = parcel.readString();
        String str5 = readString5 == null ? "" : readString5;
        String readString6 = parcel.readString();
        String str6 = readString6 == null ? "" : readString6;
        boolean z = parcel.readByte() != 0;
        String readString7 = parcel.readString();
        C6031u6 u6Var = new C6031u6(readLong, str, str2, str3, str4, str5, str6, z, readString7 == null ? "" : readString7);
        String readString8 = parcel.readString();
        C6017t6 t6Var = new C6017t6(u6Var, readString8 == null ? "" : readString8, parcel.readInt(), parcel.readLong());
        t6Var.f = parcel.readInt();
        t6Var.g = parcel.readString();
        return t6Var;
    }

    public final Object[] newArray(int i) {
        return new C6017t6[i];
    }
}
