package com.b.a.a.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import java.util.Locale;
import oOOO0O0O.o00O.BsUTWEAMAI;

public class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new BsUTWEAMAI(27);
    public final String o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;
    public final Date o0000OOo;
    public final e o0000Oo0;

    public g(Parcel parcel) {
        e eVar = (e) parcel.readParcelable(e.class.getClassLoader());
        this.o0000Oo0 = eVar;
        d dVar = eVar.o0000OOO;
        this.o0000OO0 = dVar.o0000OOO;
        this.o0000OO = dVar.o0000OO0;
        this.o0000OOO = dVar.o0000OoO;
        this.o0000OOo = dVar.o0000OOo;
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
        String str = this.o0000OO;
        String str2 = ((g) obj).o0000OO;
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
        } else if (str2 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.o0000OO;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return String.format(Locale.US, "%s purchased at %s(%s). Token: %s, Signature: %s", new Object[]{this.o0000OO0, this.o0000OOo, this.o0000OO, this.o0000OOO, this.o0000Oo0.o0000OO});
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.o0000Oo0, i);
    }
}
