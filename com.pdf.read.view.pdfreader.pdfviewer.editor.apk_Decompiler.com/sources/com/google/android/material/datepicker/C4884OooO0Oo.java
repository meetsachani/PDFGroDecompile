package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import java.util.Iterator;
import oOOO0O0O.o0OoOOoO.C5066OooO00o;
import oOOO0O0O.o0OoOOoO.C5068OooO0OO;

/* renamed from: com.google.android.material.datepicker.OooO0Oo  reason: case insensitive filesystem */
public final class C4884OooO0Oo implements AdapterView.OnItemClickListener {
    public final /* synthetic */ OooO0o o0000OO;
    public final /* synthetic */ MaterialCalendarGridView o0000OO0;

    public C4884OooO0Oo(OooO0o oooO0o, MaterialCalendarGridView materialCalendarGridView) {
        this.o0000OO = oooO0o;
        this.o0000OO0 = materialCalendarGridView;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.o0000OO0;
        OooO0OO HISPj7KHQ7 = materialCalendarGridView.HISPj7KHQ7();
        if (i >= HISPj7KHQ7.HISPj7KHQ7() && i <= HISPj7KHQ7.eyd3OXAZgV()) {
            C5066OooO00o HISPj7KHQ72 = this.o0000OO.onDayClickListener;
            long longValue = materialCalendarGridView.HISPj7KHQ7().getItem(i).longValue();
            MaterialCalendar materialCalendar = ((SJowARcXwM) HISPj7KHQ72).HISPj7KHQ7;
            if (materialCalendar.calendarConstraints.OyIbF7L6XB().OooOOO(longValue)) {
                materialCalendar.dateSelector.o0OOO0o(longValue);
                Iterator it2 = materialCalendar.o0000OO0.iterator();
                while (it2.hasNext()) {
                    ((C5068OooO0OO) it2.next()).Wja3o2vx62(materialCalendar.dateSelector.o00ooo());
                }
                materialCalendar.recyclerView.getAdapter().notifyDataSetChanged();
                if (materialCalendar.yearSelector != null) {
                    materialCalendar.yearSelector.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }
}
