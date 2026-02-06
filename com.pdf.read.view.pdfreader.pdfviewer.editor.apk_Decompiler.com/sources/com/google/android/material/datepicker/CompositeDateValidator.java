package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.List;

public final class CompositeDateValidator implements CalendarConstraints.DateValidator {
    /* access modifiers changed from: private */
    public static final R7N8DF4OVS ALL_OPERATOR = new Object();
    /* access modifiers changed from: private */
    public static final R7N8DF4OVS ANY_OPERATOR = new Object();
    private static final int COMPARATOR_ALL_ID = 2;
    private static final int COMPARATOR_ANY_ID = 1;
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new Object();
    @NonNull
    private final R7N8DF4OVS operator;
    @NonNull
    private final List<CalendarConstraints.DateValidator> validators;

    public CompositeDateValidator(ArrayList arrayList, R7N8DF4OVS r7n8df4ovs) {
        this.validators = arrayList;
        this.operator = r7n8df4ovs;
    }

    public final boolean OooOOO(long j) {
        return this.operator.HISPj7KHQ7(j, this.validators);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.validators.equals(compositeDateValidator.validators) && this.operator.getId() == compositeDateValidator.operator.getId();
    }

    public final int hashCode() {
        return this.validators.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.validators);
        parcel.writeInt(this.operator.getId());
    }
}
