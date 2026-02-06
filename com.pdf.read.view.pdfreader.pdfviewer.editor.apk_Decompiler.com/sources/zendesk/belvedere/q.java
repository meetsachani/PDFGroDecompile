package zendesk.belvedere;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;

public class q implements Parcelable, Comparable<q> {
    public static final Parcelable.Creator<q> CREATOR = new C5063DxDJysLV5r(17);
    private final File a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f6929b;
    private final Uri c;
    private final String d;
    private final String e;
    private final long f;
    private final long g;
    private final long h;

    public q(Parcel parcel) {
        this.a = (File) parcel.readSerializable();
        Class<q> cls = q.class;
        this.f6929b = (Uri) parcel.readParcelable(cls.getClassLoader());
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.c = (Uri) parcel.readParcelable(cls.getClassLoader());
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        this.h = parcel.readLong();
    }

    public final Uri BsUTWEAMAI() {
        return this.c;
    }

    public final File HISPj7KHQ7() {
        return this.a;
    }

    public final long OooO00o() {
        return this.h;
    }

    public final long OyIbF7L6XB() {
        return this.g;
    }

    public final String R7N8DF4OVS() {
        return this.d;
    }

    public final long SJowARcXwM() {
        return this.f;
    }

    public final String cWbN6pumKk() {
        return this.e;
    }

    public final int compareTo(Object obj) {
        return this.c.compareTo(((q) obj).c);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f == qVar.f && this.g == qVar.g && this.h == qVar.h) {
                File file = this.a;
                if (file == null ? qVar.a != null : !file.equals(qVar.a)) {
                    return false;
                }
                Uri uri = this.f6929b;
                if (uri == null ? qVar.f6929b != null : !uri.equals(qVar.f6929b)) {
                    return false;
                }
                Uri uri2 = this.c;
                if (uri2 == null ? qVar.c != null : !uri2.equals(qVar.c)) {
                    return false;
                }
                String str = this.d;
                if (str == null ? qVar.d != null : !str.equals(qVar.d)) {
                    return false;
                }
                String str2 = this.e;
                String str3 = qVar.e;
                return str2 != null ? str2.equals(str3) : str3 == null;
            }
        }
        return false;
    }

    public final Uri eyd3OXAZgV() {
        return this.f6929b;
    }

    public final int hashCode() {
        File file = this.a;
        int i = 0;
        int hashCode = file != null ? file.hashCode() : 0;
        Uri uri = this.f6929b;
        int hashCode2 = uri != null ? uri.hashCode() : 0;
        Uri uri2 = this.c;
        int hashCode3 = uri2 != null ? uri2.hashCode() : 0;
        String str = this.d;
        int hashCode4 = str != null ? str.hashCode() : 0;
        String str2 = this.e;
        if (str2 != null) {
            i = str2.hashCode();
        }
        long j = this.f;
        long j2 = this.g;
        int i2 = (int) (j2 ^ (j2 >>> 32));
        long j3 = this.h;
        return (((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + i2) * 31) + ((int) ((j3 >>> 32) ^ j3));
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.a);
        parcel.writeParcelable(this.f6929b, i);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeParcelable(this.c, i);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        parcel.writeLong(this.h);
    }

    public q(File file, Uri uri, Uri uri2, String str, String str2, long j, long j2, long j3) {
        this.a = file;
        this.f6929b = uri;
        this.c = uri2;
        this.e = str2;
        this.d = str;
        this.f = j;
        this.g = j2;
        this.h = j3;
    }
}
