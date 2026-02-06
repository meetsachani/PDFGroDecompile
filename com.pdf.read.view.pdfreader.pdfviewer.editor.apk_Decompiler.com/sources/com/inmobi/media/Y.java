package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Y implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<Y> CREATOR = new X();
    public final long a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4441b;
    public Map c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;

    public Y(long j2, String str, String str2, String str3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.h = "";
        this.i = "activity";
        this.a = j2;
        this.f4441b = str;
        this.e = str2;
        this.f4441b = str == null ? "" : str;
        this.f = str3;
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }

    @NotNull
    public final String d() {
        String str = this.g;
        C8255OooO0o0.OooOO0(str);
        return str;
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String e() {
        return this.k;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y = (Y) obj;
        return this.a == y.a && C8255OooO0o0.OooO0o(this.i, y.i) && C8255OooO0o0.OooO0o(this.f4441b, y.f4441b) && C8255OooO0o0.OooO0o(this.e, y.e);
    }

    @Nullable
    public final Map<String, String> f() {
        return this.c;
    }

    public final long g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return "im";
    }

    public int hashCode() {
        long j2 = this.a;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        String str = this.e;
        return this.i.hashCode() + ((i2 + (str != null ? str.hashCode() : 0)) * 30);
    }

    @Nullable
    public final String i() {
        return this.d;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    public final long l() {
        return this.a;
    }

    @Nullable
    public final String m() {
        return this.f;
    }

    @Nullable
    public final String o() {
        return this.f4441b;
    }

    public final boolean p() {
        return this.j;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }

    public void writeToParcel(@NotNull Parcel parcel, int i2) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeLong(this.a);
        parcel.writeString(this.i);
        parcel.writeString(this.e);
    }

    @Nullable
    public final String b() {
        return this.e;
    }

    public final void a(@Nullable Map<String, String> map) {
        this.c = map;
    }

    public final void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.i = str;
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.h = str;
    }

    public Y(Parcel parcel, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.h = "";
        String str = "activity";
        this.i = str;
        this.a = parcel.readLong();
        String readString = parcel.readString();
        if (readString != null && !readString.equals(str) && readString.equals("others")) {
            str = "others";
        }
        this.i = str;
        this.e = parcel.readString();
    }
}
