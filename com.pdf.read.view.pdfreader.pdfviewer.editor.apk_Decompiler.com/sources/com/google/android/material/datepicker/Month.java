package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;

final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new Object();
    @NonNull
    private final Calendar firstOfMonth;
    @Nullable
    private String longName;
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final int o0000OOo;
    public final long o0000Oo0;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar eyd3OXAZgV = C5075OooOO0O.eyd3OXAZgV(calendar);
        this.firstOfMonth = eyd3OXAZgV;
        this.o0000OO0 = eyd3OXAZgV.get(2);
        this.o0000OO = eyd3OXAZgV.get(1);
        this.o0000OOO = eyd3OXAZgV.getMaximum(7);
        this.o0000OOo = eyd3OXAZgV.getActualMaximum(5);
        this.o0000Oo0 = eyd3OXAZgV.getTimeInMillis();
    }

    public static Month BsUTWEAMAI(long j) {
        Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
        cWbN6pumKk.setTimeInMillis(j);
        return new Month(cWbN6pumKk);
    }

    public static Month eyd3OXAZgV(int i, int i2) {
        Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
        cWbN6pumKk.set(1, i);
        cWbN6pumKk.set(2, i2);
        return new Month(cWbN6pumKk);
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(Month month) {
        return this.firstOfMonth.compareTo(month.firstOfMonth);
    }

    public final long OooO00o() {
        return this.firstOfMonth.getTimeInMillis();
    }

    public final Month OooO0OO(int i) {
        Calendar eyd3OXAZgV = C5075OooOO0O.eyd3OXAZgV(this.firstOfMonth);
        eyd3OXAZgV.add(2, i);
        return new Month(eyd3OXAZgV);
    }

    public final int OooO0Oo(Month month) {
        if (this.firstOfMonth instanceof GregorianCalendar) {
            return (month.o0000OO0 - this.o0000OO0) + ((month.o0000OO - this.o0000OO) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    public final String OyIbF7L6XB() {
        if (this.longName == null) {
            this.longName = C5075OooOO0O.Wja3o2vx62("yMMMM", Locale.getDefault()).format(new Date(this.firstOfMonth.getTimeInMillis()));
        }
        return this.longName;
    }

    public final int R7N8DF4OVS(int i) {
        int i2 = this.firstOfMonth.get(7);
        if (i <= 0) {
            i = this.firstOfMonth.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + this.o0000OOO : i3;
    }

    public final int SJowARcXwM(long j) {
        Calendar eyd3OXAZgV = C5075OooOO0O.eyd3OXAZgV(this.firstOfMonth);
        eyd3OXAZgV.setTimeInMillis(j);
        return eyd3OXAZgV.get(5);
    }

    public final long cWbN6pumKk(int i) {
        Calendar eyd3OXAZgV = C5075OooOO0O.eyd3OXAZgV(this.firstOfMonth);
        eyd3OXAZgV.set(5, i);
        return eyd3OXAZgV.getTimeInMillis();
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.o0000OO0 == month.o0000OO0 && this.o0000OO == month.o0000OO;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.o0000OO0), Integer.valueOf(this.o0000OO)});
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OO0);
    }
}
