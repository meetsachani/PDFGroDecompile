package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooOOO;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.o000OoOo.C1467HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0o0.C5016DxDJysLV5r;
import oOOO0O0O.o0OoOOoO.C5062BsUTWEAMAI;
import oOOO0O0O.o0OoOOoO.C5068OooO0OO;
import oOOO0O0O.o0OoOOoO.C5071OooO0o0;
import oOOO0O0O.o0OoOOoO.C5077OyIbF7L6XB;
import oOOO0O0O.o0OoOOoO.C5078R7N8DF4OVS;
import oOOO0O0O.o0OoOOoO.C5079SJowARcXwM;
import oOOO0O0O.o0OoOOoO.C5080Wja3o2vx62;
import oOOO0O0O.o0OoOOoO.C5081cWbN6pumKk;

public final class MaterialCalendar<S> extends C5071OooO0o0 {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";
    private static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";
    private static final int SMOOTH_SCROLL_MAX = 3;
    private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
    /* access modifiers changed from: private */
    @Nullable
    public CalendarConstraints calendarConstraints;
    private CalendarSelector calendarSelector;
    /* access modifiers changed from: private */
    public C5080Wja3o2vx62 calendarStyle;
    /* access modifiers changed from: private */
    @Nullable
    public Month current;
    /* access modifiers changed from: private */
    @Nullable
    public DateSelector<S> dateSelector;
    /* access modifiers changed from: private */
    public View dayFrame;
    @Nullable
    private DayViewDecorator dayViewDecorator;
    private View monthNext;
    private View monthPrev;
    /* access modifiers changed from: private */
    public RecyclerView recyclerView;
    private int themeResId;
    private View yearFrame;
    /* access modifiers changed from: private */
    public RecyclerView yearSelector;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    public final void OooO(CalendarSelector calendarSelector2) {
        this.calendarSelector = calendarSelector2;
        if (calendarSelector2 == CalendarSelector.YEAR) {
            this.yearSelector.getLayoutManager().scrollToPosition(((C4887OooO0oo) this.yearSelector.getAdapter()).Wja3o2vx62(this.current.o0000OO));
            this.yearFrame.setVisibility(0);
            this.dayFrame.setVisibility(8);
            this.monthPrev.setVisibility(8);
            this.monthNext.setVisibility(8);
        } else if (calendarSelector2 == CalendarSelector.DAY) {
            this.yearFrame.setVisibility(8);
            this.dayFrame.setVisibility(0);
            this.monthPrev.setVisibility(0);
            this.monthNext.setVisibility(0);
            OooO0oo(this.current);
        }
    }

    public final CalendarConstraints OooO0OO() {
        return this.calendarConstraints;
    }

    public final C5080Wja3o2vx62 OooO0Oo() {
        return this.calendarStyle;
    }

    public final DateSelector OooO0o() {
        return this.dateSelector;
    }

    public final Month OooO0o0() {
        return this.current;
    }

    public final LinearLayoutManager OooO0oO() {
        return (LinearLayoutManager) this.recyclerView.getLayoutManager();
    }

    public final void OooO0oo(Month month) {
        OooO0o oooO0o = (OooO0o) this.recyclerView.getAdapter();
        int eyd3OXAZgV = oooO0o.eyd3OXAZgV(month);
        int eyd3OXAZgV2 = eyd3OXAZgV - oooO0o.eyd3OXAZgV(this.current);
        boolean z = false;
        boolean z2 = Math.abs(eyd3OXAZgV2) > 3;
        if (eyd3OXAZgV2 > 0) {
            z = true;
        }
        this.current = month;
        if (z2 && z) {
            this.recyclerView.scrollToPosition(eyd3OXAZgV - 3);
            this.recyclerView.post(new C1467HISPj7KHQ7(this, eyd3OXAZgV, 3));
        } else if (z2) {
            this.recyclerView.scrollToPosition(eyd3OXAZgV + 3);
            this.recyclerView.post(new C1467HISPj7KHQ7(this, eyd3OXAZgV, 3));
        } else {
            this.recyclerView.post(new C1467HISPj7KHQ7(this, eyd3OXAZgV, 3));
        }
    }

    public final void OooOO0() {
        CalendarSelector calendarSelector2 = this.calendarSelector;
        CalendarSelector calendarSelector3 = CalendarSelector.YEAR;
        if (calendarSelector2 == calendarSelector3) {
            OooO(CalendarSelector.DAY);
        } else if (calendarSelector2 == CalendarSelector.DAY) {
            OooO(calendarSelector3);
        }
    }

    public final void eyd3OXAZgV(C5068OooO0OO oooO0OO) {
        this.o0000OO0.add(oooO0OO);
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.themeResId = bundle.getInt(THEME_RES_ID_KEY);
        this.dateSelector = (DateSelector) bundle.getParcelable(GRID_SELECTOR_KEY);
        this.calendarConstraints = (CalendarConstraints) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
        this.dayViewDecorator = (DayViewDecorator) bundle.getParcelable(DAY_VIEW_DECORATOR_KEY);
        this.current = (Month) bundle.getParcelable(CURRENT_MONTH_KEY);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        C5062BsUTWEAMAI bsUTWEAMAI;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.themeResId);
        this.calendarStyle = new C5080Wja3o2vx62(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month OooO0o = this.calendarConstraints.OooO0o();
        if (OooO00o.OooO0O0(16843277, contextThemeWrapper)) {
            i2 = R.layout.mtrl_calendar_vertical;
            i = 1;
        } else {
            i2 = R.layout.mtrl_calendar_horizontal;
            i = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = OooO0OO.o0000Oo;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        C1550OoooOo0.OooO0o0(gridView, new C5081cWbN6pumKk(0));
        int OooO0OO = this.calendarConstraints.OooO0OO();
        if (OooO0OO <= 0) {
            bsUTWEAMAI = new C5062BsUTWEAMAI();
        }
        gridView.setAdapter(bsUTWEAMAI);
        gridView.setNumColumns(OooO0o.o0000OOO);
        gridView.setEnabled(false);
        this.recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        getContext();
        this.recyclerView.setLayoutManager(new C5079SJowARcXwM(this, i, i));
        this.recyclerView.setTag("MONTHS_VIEW_GROUP_TAG");
        OooO0o oooO0o = new OooO0o(contextThemeWrapper, this.dateSelector, this.calendarConstraints, this.dayViewDecorator, new SJowARcXwM(this));
        this.recyclerView.setAdapter(oooO0o);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.yearSelector = recyclerView2;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
            this.yearSelector.setLayoutManager(new GridLayoutManager(integer, 0));
            this.yearSelector.setAdapter(new C4887OooO0oo(this));
            this.yearSelector.addItemDecoration(new C5077OyIbF7L6XB(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            C1550OoooOo0.OooO0o0(materialButton, new C5016DxDJysLV5r(this, 2));
            View findViewById = inflate.findViewById(R.id.month_navigation_previous);
            this.monthPrev = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(R.id.month_navigation_next);
            this.monthNext = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.yearFrame = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.dayFrame = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            OooO(CalendarSelector.DAY);
            materialButton.setText(this.current.OyIbF7L6XB());
            this.recyclerView.addOnScrollListener(new OyIbF7L6XB(this, oooO0o, materialButton));
            materialButton.setOnClickListener(new C0463HISPj7KHQ7(this, 9));
            this.monthNext.setOnClickListener(new C5078R7N8DF4OVS(this, oooO0o, 1));
            this.monthPrev.setOnClickListener(new C5078R7N8DF4OVS(this, oooO0o, 0));
        }
        if (!OooO00o.OooO0O0(16843277, contextThemeWrapper)) {
            new OooOOO().attachToRecyclerView(this.recyclerView);
        }
        this.recyclerView.scrollToPosition(oooO0o.eyd3OXAZgV(this.current));
        C1550OoooOo0.OooO0o0(this.recyclerView, new C5081cWbN6pumKk(1));
        return inflate;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(THEME_RES_ID_KEY, this.themeResId);
        bundle.putParcelable(GRID_SELECTOR_KEY, this.dateSelector);
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, this.calendarConstraints);
        bundle.putParcelable(DAY_VIEW_DECORATOR_KEY, this.dayViewDecorator);
        bundle.putParcelable(CURRENT_MONTH_KEY, this.current);
    }
}
