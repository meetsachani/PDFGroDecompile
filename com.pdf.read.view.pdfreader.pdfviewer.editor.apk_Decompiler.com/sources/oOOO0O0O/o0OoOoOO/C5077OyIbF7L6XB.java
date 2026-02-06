package oOOO0O0O.o0OoOOoO;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.C4887OooO0oo;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Iterator;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;

/* renamed from: oOOO0O0O.o0OoOOoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5077OyIbF7L6XB extends C2432OooooO0 {
    public final /* synthetic */ MaterialCalendar HISPj7KHQ7;
    private final Calendar endItem = C5075OooOO0O.cWbN6pumKk((Calendar) null);
    private final Calendar startItem = C5075OooOO0O.cWbN6pumKk((Calendar) null);

    public C5077OyIbF7L6XB(MaterialCalendar materialCalendar) {
        this.HISPj7KHQ7 = materialCalendar;
    }

    public final void onDraw(Canvas canvas, RecyclerView recyclerView, C2448o00o0O o00o0o) {
        Object obj;
        int i;
        int i2;
        if ((recyclerView.getAdapter() instanceof C4887OooO0oo) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            C4887OooO0oo oooO0oo = (C4887OooO0oo) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.HISPj7KHQ7;
            Iterator it2 = materialCalendar.dateSelector.OooOoOO().iterator();
            while (it2.hasNext()) {
                C1506eyd3OXAZgV eyd3oxazgv = (C1506eyd3OXAZgV) it2.next();
                Object obj2 = eyd3oxazgv.HISPj7KHQ7;
                if (!(obj2 == null || (obj = eyd3oxazgv.Wja3o2vx62) == null)) {
                    this.startItem.setTimeInMillis(((Long) obj2).longValue());
                    this.endItem.setTimeInMillis(((Long) obj).longValue());
                    int Wja3o2vx62 = oooO0oo.Wja3o2vx62(this.startItem.get(1));
                    int Wja3o2vx622 = oooO0oo.Wja3o2vx62(this.endItem.get(1));
                    View findViewByPosition = gridLayoutManager.findViewByPosition(Wja3o2vx62);
                    View findViewByPosition2 = gridLayoutManager.findViewByPosition(Wja3o2vx622);
                    int i3 = gridLayoutManager.Wja3o2vx62;
                    int i4 = Wja3o2vx62 / i3;
                    int i5 = Wja3o2vx622 / i3;
                    for (int i6 = i4; i6 <= i5; i6++) {
                        View findViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.Wja3o2vx62 * i6);
                        if (findViewByPosition3 != null) {
                            int eyd3OXAZgV = materialCalendar.calendarStyle.DxDJysLV5r.eyd3OXAZgV() + findViewByPosition3.getTop();
                            int bottom = findViewByPosition3.getBottom() - materialCalendar.calendarStyle.DxDJysLV5r.Wja3o2vx62();
                            if (i6 != i4 || findViewByPosition == null) {
                                i = 0;
                            } else {
                                i = (findViewByPosition.getWidth() / 2) + findViewByPosition.getLeft();
                            }
                            if (i6 != i5 || findViewByPosition2 == null) {
                                i2 = recyclerView.getWidth();
                            } else {
                                i2 = (findViewByPosition2.getWidth() / 2) + findViewByPosition2.getLeft();
                            }
                            canvas.drawRect((float) i, (float) eyd3OXAZgV, (float) i2, (float) bottom, materialCalendar.calendarStyle.SJowARcXwM);
                        }
                    }
                }
            }
        }
    }
}
