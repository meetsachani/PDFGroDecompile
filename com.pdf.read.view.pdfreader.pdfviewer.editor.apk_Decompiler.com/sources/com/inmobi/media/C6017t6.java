package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.t6  reason: case insensitive filesystem */
public final class C6017t6 implements Parcelable {
    @NotNull
    public static final C5989r6 CREATOR = new C5989r6();
    public final C6031u6 a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4568b;
    public final int c;
    public final long d;
    public final C8218SJowARcXwM e;
    public int f;
    public String g;

    public C6017t6(C6031u6 u6Var, String str, int i, long j) {
        C8255OooO0o0.OooOOO0(u6Var, "landingPageTelemetryMetaData");
        C8255OooO0o0.OooOOO0(str, "urlType");
        this.a = u6Var;
        this.f4568b = str;
        this.c = i;
        this.d = j;
        this.e = HISPj7KHQ7.Wja3o2vx62(C6003s6.a);
        this.f = -1;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6017t6)) {
            return false;
        }
        C6017t6 t6Var = (C6017t6) obj;
        return C8255OooO0o0.OooO0o(this.a, t6Var.a) && C8255OooO0o0.OooO0o(this.f4568b, t6Var.f4568b) && this.c == t6Var.c && this.d == t6Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + C0810OooO0o.Wja3o2vx62(this.c, OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f4568b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LandingPageTelemetryControlInfo(landingPageTelemetryMetaData=");
        sb.append(this.a);
        sb.append(", urlType=");
        sb.append(this.f4568b);
        sb.append(", counter=");
        sb.append(this.c);
        sb.append(", startTime=");
        return C0810OooO0o.OooO(sb, this.d, ')');
    }

    public final void writeToParcel(Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        parcel.writeLong(this.a.a);
        parcel.writeString(this.a.f4575b);
        parcel.writeString(this.a.c);
        parcel.writeString(this.a.d);
        parcel.writeString(this.a.e);
        parcel.writeString(this.a.f);
        parcel.writeString(this.a.g);
        parcel.writeByte(this.a.h ? (byte) 1 : 0);
        parcel.writeString(this.a.i);
        parcel.writeString(this.f4568b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6017t6(C6031u6 u6Var, String str, int i, int i2) {
        this(u6Var, str, (i2 & 4) != 0 ? 0 : i, SystemClock.elapsedRealtime());
    }
}
