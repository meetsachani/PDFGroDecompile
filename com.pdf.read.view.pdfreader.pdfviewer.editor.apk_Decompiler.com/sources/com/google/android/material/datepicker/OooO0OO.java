package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;
import oOOO0O0O.o0OoOOoO.C5064HISPj7KHQ7;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.o0OoOOoO.C5080Wja3o2vx62;

public final class OooO0OO extends BaseAdapter {
    private static final int MAXIMUM_GRID_CELLS = ((C5075OooOO0O.cWbN6pumKk((Calendar) null).getMaximum(7) + C5075OooOO0O.cWbN6pumKk((Calendar) null).getMaximum(5)) - 1);
    private static final int NO_DAY_NUMBER = -1;
    public static final int o0000Oo = C5075OooOO0O.cWbN6pumKk((Calendar) null).getMaximum(4);
    public final DateSelector o0000OO;
    public final Month o0000OO0;
    public C5080Wja3o2vx62 o0000OOO;
    public final CalendarConstraints o0000OOo;
    public final DayViewDecorator o0000Oo0;
    private Collection<Long> previouslySelectedDates;

    public OooO0OO(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.o0000OO0 = month;
        this.o0000OO = dateSelector;
        this.o0000OOo = calendarConstraints;
        this.o0000Oo0 = dayViewDecorator;
        this.previouslySelectedDates = dateSelector.OoooOoO();
    }

    public final void BsUTWEAMAI(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month BsUTWEAMAI = Month.BsUTWEAMAI(j);
        Month month = this.o0000OO0;
        if (BsUTWEAMAI.equals(month)) {
            int SJowARcXwM = month.SJowARcXwM(j);
            DxDJysLV5r((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.HISPj7KHQ7().HISPj7KHQ7() + (SJowARcXwM - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j, SJowARcXwM);
        }
    }

    public final void DxDJysLV5r(TextView textView, long j, int i) {
        boolean z;
        boolean z2;
        C5064HISPj7KHQ7 hISPj7KHQ7;
        if (textView != null) {
            Context context = textView.getContext();
            boolean z3 = false;
            boolean z4 = C5075OooOO0O.R7N8DF4OVS().getTimeInMillis() == j;
            DateSelector dateSelector = this.o0000OO;
            Iterator it2 = dateSelector.OooOoOO().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                Object obj = ((C1506eyd3OXAZgV) it2.next()).HISPj7KHQ7;
                if (obj != null && ((Long) obj).longValue() == j) {
                    z = true;
                    break;
                }
            }
            Iterator it3 = dateSelector.OooOoOO().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                Object obj2 = ((C1506eyd3OXAZgV) it3.next()).Wja3o2vx62;
                if (obj2 != null && ((Long) obj2).longValue() == j) {
                    z2 = true;
                    break;
                }
            }
            Calendar R7N8DF4OVS = C5075OooOO0O.R7N8DF4OVS();
            Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
            cWbN6pumKk.setTimeInMillis(j);
            String format = R7N8DF4OVS.get(1) == cWbN6pumKk.get(1) ? C5075OooOO0O.Wja3o2vx62("MMMMEEEEd", Locale.getDefault()).format(new Date(j)) : C5075OooOO0O.Wja3o2vx62("yMMMMEEEEd", Locale.getDefault()).format(new Date(j));
            if (z4) {
                format = String.format(context.getString(R.string.mtrl_picker_today_description), new Object[]{format});
            }
            if (z) {
                format = String.format(context.getString(R.string.mtrl_picker_start_date_description), new Object[]{format});
            } else if (z2) {
                format = String.format(context.getString(R.string.mtrl_picker_end_date_description), new Object[]{format});
            }
            textView.setContentDescription(format);
            if (this.o0000OOo.OyIbF7L6XB().OooOOO(j)) {
                textView.setEnabled(true);
                Iterator it4 = dateSelector.OoooOoO().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (C5075OooOO0O.HISPj7KHQ7(j) == C5075OooOO0O.HISPj7KHQ7(((Long) it4.next()).longValue())) {
                        z3 = true;
                        break;
                    }
                }
                textView.setSelected(z3);
                hISPj7KHQ7 = z3 ? this.o0000OOO.Wja3o2vx62 : C5075OooOO0O.R7N8DF4OVS().getTimeInMillis() == j ? this.o0000OOO.eyd3OXAZgV : this.o0000OOO.HISPj7KHQ7;
            } else {
                textView.setEnabled(false);
                hISPj7KHQ7 = this.o0000OOO.cWbN6pumKk;
            }
            if (this.o0000Oo0 == null || i == -1) {
                hISPj7KHQ7.DxDJysLV5r(textView);
                return;
            }
            int i2 = this.o0000OO0.o0000OO;
            hISPj7KHQ7.DxDJysLV5r(textView);
            textView.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setContentDescription(format);
        }
    }

    public final int HISPj7KHQ7() {
        return this.o0000OO0.R7N8DF4OVS(this.o0000OOo.OooO0OO());
    }

    public final void R7N8DF4OVS(MaterialCalendarGridView materialCalendarGridView) {
        for (Long longValue : this.previouslySelectedDates) {
            BsUTWEAMAI(materialCalendarGridView, longValue.longValue());
        }
        DateSelector dateSelector = this.o0000OO;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.OoooOoO().iterator();
            while (it2.hasNext()) {
                BsUTWEAMAI(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.previouslySelectedDates = dateSelector.OoooOoO();
        }
    }

    /* renamed from: Wja3o2vx62 */
    public final Long getItem(int i) {
        if (i < HISPj7KHQ7() || i > eyd3OXAZgV()) {
            return null;
        }
        return Long.valueOf(this.o0000OO0.cWbN6pumKk((i - HISPj7KHQ7()) + 1));
    }

    public final int eyd3OXAZgV() {
        return (HISPj7KHQ7() + this.o0000OO0.o0000OOo) - 1;
    }

    public final int getCount() {
        return MAXIMUM_GRID_CELLS;
    }

    public final long getItemId(int i) {
        return (long) (i / this.o0000OO0.o0000OOO);
    }

    /* JADX WARNING: type inference failed for: r7v9, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            oOOO0O0O.o0OoOOoO.Wja3o2vx62 r1 = r5.o0000OOO
            if (r1 != 0) goto L_0x000f
            oOOO0O0O.o0OoOOoO.Wja3o2vx62 r1 = new oOOO0O0O.o0OoOOoO.Wja3o2vx62
            r1.<init>(r0)
            r5.o0000OOO = r1
        L_0x000f:
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L_0x0027
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r0 = 2131558772(0x7f0d0174, float:1.874287E38)
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L_0x0027:
            int r7 = r5.HISPj7KHQ7()
            int r7 = r6 - r7
            if (r7 < 0) goto L_0x005d
            com.google.android.material.datepicker.Month r8 = r5.o0000OO0
            int r2 = r8.o0000OOo
            if (r7 < r2) goto L_0x0036
            goto L_0x005d
        L_0x0036:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L_0x0066
        L_0x005d:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L_0x0066:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L_0x006d
            goto L_0x0074
        L_0x006d:
            long r1 = r6.longValue()
            r5.DxDJysLV5r(r0, r1, r7)
        L_0x0074:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.OooO0OO.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final boolean hasStableIds() {
        return true;
    }
}
