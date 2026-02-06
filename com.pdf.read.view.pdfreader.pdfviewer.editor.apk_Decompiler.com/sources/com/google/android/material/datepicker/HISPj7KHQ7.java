package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.CalendarConstraints;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        Class<Month> cls = Month.class;
        return new CalendarConstraints((Month) parcel.readParcelable(cls.getClassLoader()), (Month) parcel.readParcelable(cls.getClassLoader()), (CalendarConstraints.DateValidator) parcel.readParcelable(CalendarConstraints.DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(cls.getClassLoader()), parcel.readInt());
    }

    public final Object[] newArray(int i) {
        return new CalendarConstraints[i];
    }
}
