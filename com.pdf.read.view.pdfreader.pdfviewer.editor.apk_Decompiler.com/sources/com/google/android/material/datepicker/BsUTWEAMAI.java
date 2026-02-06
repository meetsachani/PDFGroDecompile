package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;

public final class BsUTWEAMAI implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        ArrayList readArrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
        int readInt = parcel.readInt();
        R7N8DF4OVS HISPj7KHQ7 = readInt == 2 ? CompositeDateValidator.ALL_OPERATOR : readInt == 1 ? CompositeDateValidator.ANY_OPERATOR : CompositeDateValidator.ALL_OPERATOR;
        readArrayList.getClass();
        return new CompositeDateValidator(readArrayList, HISPj7KHQ7);
    }

    public final Object[] newArray(int i) {
        return new CompositeDateValidator[i];
    }
}
