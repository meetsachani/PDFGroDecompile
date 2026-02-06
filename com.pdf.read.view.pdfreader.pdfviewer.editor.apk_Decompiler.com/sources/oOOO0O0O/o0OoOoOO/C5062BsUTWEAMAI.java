package oOOO0O0O.o0OoOOoO;

import android.widget.BaseAdapter;
import androidx.annotation.NonNull;
import java.util.Calendar;

/* renamed from: oOOO0O0O.o0OoOOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5062BsUTWEAMAI extends BaseAdapter {
    private static final int CALENDAR_DAY_STYLE = 4;
    private static final int NARROW_FORMAT = 4;
    @NonNull
    private final Calendar calendar;
    private final int daysInWeek;
    private final int firstDayOfWeek;

    public C5062BsUTWEAMAI() {
        Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
        this.calendar = cWbN6pumKk;
        this.daysInWeek = cWbN6pumKk.getMaximum(7);
        this.firstDayOfWeek = cWbN6pumKk.getFirstDayOfWeek();
    }

    public final int getCount() {
        return this.daysInWeek;
    }

    public final Object getItem(int i) {
        int i2 = this.daysInWeek;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.firstDayOfWeek;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    public final long getItemId(int i) {
        return 0;
    }

    /* JADX WARNING: type inference failed for: r5v9, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r4, android.view.View r5, android.view.ViewGroup r6) {
        /*
            r3 = this;
            r0 = r5
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r5 != 0) goto L_0x0018
            android.content.Context r5 = r6.getContext()
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r0 = 2131558773(0x7f0d0175, float:1.8742871E38)
            r1 = 0
            android.view.View r5 = r5.inflate(r0, r6, r1)
            r0 = r5
            android.widget.TextView r0 = (android.widget.TextView) r0
        L_0x0018:
            java.util.Calendar r5 = r3.calendar
            int r1 = r3.firstDayOfWeek
            int r4 = r4 + r1
            int r1 = r3.daysInWeek
            if (r4 <= r1) goto L_0x0022
            int r4 = r4 - r1
        L_0x0022:
            r1 = 7
            r5.set(r1, r4)
            android.content.res.Resources r4 = r0.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            java.util.Locale r4 = r4.locale
            java.util.Calendar r5 = r3.calendar
            int r2 = CALENDAR_DAY_STYLE
            java.lang.String r4 = r5.getDisplayName(r1, r2, r4)
            r0.setText(r4)
            android.content.Context r4 = r6.getContext()
            r5 = 2131952773(0x7f130485, float:1.9541998E38)
            java.lang.String r4 = r4.getString(r5)
            java.util.Calendar r5 = r3.calendar
            r6 = 2
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r5 = r5.getDisplayName(r1, r6, r2)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r4 = java.lang.String.format(r4, r5)
            r0.setContentDescription(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOOoO.C5062BsUTWEAMAI.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public C5062BsUTWEAMAI(int i) {
        Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
        this.calendar = cWbN6pumKk;
        this.daysInWeek = cWbN6pumKk.getMaximum(7);
        this.firstDayOfWeek = i;
    }
}
