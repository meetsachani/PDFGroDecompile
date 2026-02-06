package com.google.android.material.datepicker;

import com.google.android.material.datepicker.CalendarConstraints;
import java.util.Iterator;
import java.util.List;

public final class DxDJysLV5r implements R7N8DF4OVS {
    public final boolean HISPj7KHQ7(long j, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it2.next();
            if (dateValidator != null && !dateValidator.OooOOO(j)) {
                return false;
            }
        }
        return true;
    }

    public final int getId() {
        return 2;
    }
}
