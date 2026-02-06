package com.google.android.material.datepicker;

import android.os.Bundle;
import com.google.android.material.datepicker.CalendarConstraints;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;

public final class Wja3o2vx62 {
    private static final String DEEP_COPY_VALIDATOR_KEY = "DEEP_COPY_VALIDATOR_KEY";
    public static final long HISPj7KHQ7 = C5075OooOO0O.HISPj7KHQ7(Month.eyd3OXAZgV(1900, 0).o0000Oo0);
    public static final long Wja3o2vx62 = C5075OooOO0O.HISPj7KHQ7(Month.eyd3OXAZgV(2100, 11).o0000Oo0);
    private long end = Wja3o2vx62;
    private int firstDayOfWeek;
    private Long openAt;
    private long start = HISPj7KHQ7;
    private CalendarConstraints.DateValidator validator = new DateValidatorPointForward(Long.MIN_VALUE);

    public Wja3o2vx62(CalendarConstraints calendarConstraints) {
        this.start = calendarConstraints.start.o0000Oo0;
        this.end = calendarConstraints.end.o0000Oo0;
        this.openAt = Long.valueOf(calendarConstraints.openAt.o0000Oo0);
        this.firstDayOfWeek = calendarConstraints.firstDayOfWeek;
        this.validator = calendarConstraints.validator;
    }

    public final CalendarConstraints HISPj7KHQ7() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(DEEP_COPY_VALIDATOR_KEY, this.validator);
        Month BsUTWEAMAI = Month.BsUTWEAMAI(this.start);
        Month BsUTWEAMAI2 = Month.BsUTWEAMAI(this.end);
        CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) bundle.getParcelable(DEEP_COPY_VALIDATOR_KEY);
        Long l = this.openAt;
        return new CalendarConstraints(BsUTWEAMAI, BsUTWEAMAI2, dateValidator, l == null ? null : Month.BsUTWEAMAI(l.longValue()), this.firstDayOfWeek);
    }

    public final void Wja3o2vx62(long j) {
        this.openAt = Long.valueOf(j);
    }
}
