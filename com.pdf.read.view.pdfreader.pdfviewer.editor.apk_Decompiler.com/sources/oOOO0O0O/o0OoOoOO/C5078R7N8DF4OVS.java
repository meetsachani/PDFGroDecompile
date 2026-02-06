package oOOO0O0O.o0OoOOoO;

import android.view.View;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.datepicker.OooO0o;

/* renamed from: oOOO0O0O.o0OoOOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5078R7N8DF4OVS implements View.OnClickListener {
    public final /* synthetic */ OooO0o o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ MaterialCalendar o0000OOO;

    public /* synthetic */ C5078R7N8DF4OVS(MaterialCalendar materialCalendar, OooO0o oooO0o, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = materialCalendar;
        this.o0000OO = oooO0o;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                MaterialCalendar materialCalendar = this.o0000OOO;
                int findLastVisibleItemPosition = materialCalendar.OooO0oO().findLastVisibleItemPosition() - 1;
                if (findLastVisibleItemPosition >= 0) {
                    materialCalendar.OooO0oo(this.o0000OO.Wja3o2vx62(findLastVisibleItemPosition));
                    return;
                }
                return;
            default:
                MaterialCalendar materialCalendar2 = this.o0000OOO;
                int findFirstVisibleItemPosition = materialCalendar2.OooO0oO().findFirstVisibleItemPosition() + 1;
                if (findFirstVisibleItemPosition < materialCalendar2.recyclerView.getAdapter().getItemCount()) {
                    materialCalendar2.OooO0oo(this.o0000OO.Wja3o2vx62(findFirstVisibleItemPosition));
                    return;
                }
                return;
        }
    }
}
