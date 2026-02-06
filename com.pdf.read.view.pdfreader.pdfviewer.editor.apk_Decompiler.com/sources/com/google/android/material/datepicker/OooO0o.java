package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o0OoOOoO.C5066OooO00o;

public final class OooO0o extends OooO0OO {
    @NonNull
    private final CalendarConstraints calendarConstraints;
    private final DateSelector<?> dateSelector;
    @Nullable
    private final DayViewDecorator dayViewDecorator;
    private final int itemHeight;
    /* access modifiers changed from: private */
    public final C5066OooO00o onDayClickListener;

    public OooO0o(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector2, CalendarConstraints calendarConstraints2, DayViewDecorator dayViewDecorator2, SJowARcXwM sJowARcXwM) {
        Month OooO0o = calendarConstraints2.OooO0o();
        Month OooO00o = calendarConstraints2.OooO00o();
        Month OooO0o0 = calendarConstraints2.OooO0o0();
        if (OooO0o.compareTo(OooO0o0) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (OooO0o0.compareTo(OooO00o) <= 0) {
            this.itemHeight = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * OooO0OO.o0000Oo) + (OooO00o.OooO0O0(16843277, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
            this.calendarConstraints = calendarConstraints2;
            this.dateSelector = dateSelector2;
            this.dayViewDecorator = dayViewDecorator2;
            this.onDayClickListener = sJowARcXwM;
            setHasStableIds(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    public final Month Wja3o2vx62(int i) {
        return this.calendarConstraints.OooO0o().OooO0OO(i);
    }

    public final int eyd3OXAZgV(Month month) {
        return this.calendarConstraints.OooO0o().OooO0Oo(month);
    }

    public final int getItemCount() {
        return this.calendarConstraints.OooO0Oo();
    }

    public final long getItemId(int i) {
        return this.calendarConstraints.OooO0o().OooO0OO(i).OooO00o();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C4885OooO0o0 oooO0o0 = (C4885OooO0o0) oooOO0o;
        Month OooO0OO = this.calendarConstraints.OooO0o().OooO0OO(i);
        oooO0o0.Wja3o2vx62.setText(OooO0OO.OyIbF7L6XB());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) oooO0o0.eyd3OXAZgV.findViewById(R.id.month_grid);
        if (materialCalendarGridView.HISPj7KHQ7() == null || !OooO0OO.equals(materialCalendarGridView.HISPj7KHQ7().o0000OO0)) {
            OooO0OO oooO0OO = new OooO0OO(OooO0OO, this.dateSelector, this.calendarConstraints, this.dayViewDecorator);
            materialCalendarGridView.setNumColumns(OooO0OO.o0000OOO);
            materialCalendarGridView.setAdapter((ListAdapter) oooO0OO);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.HISPj7KHQ7().R7N8DF4OVS(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new C4884OooO0Oo(this, materialCalendarGridView));
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!OooO00o.OooO0O0(16843277, viewGroup.getContext())) {
            return new C4885OooO0o0(linearLayout, false);
        }
        linearLayout.setLayoutParams(new C2435Oooooo(-1, this.itemHeight));
        return new C4885OooO0o0(linearLayout, true);
    }
}
