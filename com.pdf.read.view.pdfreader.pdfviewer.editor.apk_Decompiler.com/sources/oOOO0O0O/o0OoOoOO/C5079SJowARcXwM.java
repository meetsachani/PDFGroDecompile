package oOOO0O0O.o0OoOOoO;

import com.google.android.material.datepicker.MaterialCalendar;
import oOOO0O0O.o00OoO.C2448o00o0O;

/* renamed from: oOOO0O0O.o0OoOOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C5079SJowARcXwM extends C5065OooO {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ MaterialCalendar Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5079SJowARcXwM(MaterialCalendar materialCalendar, int i, int i2) {
        super(i, false);
        this.Wja3o2vx62 = materialCalendar;
        this.HISPj7KHQ7 = i2;
    }

    public final void calculateExtraLayoutSpace(C2448o00o0O o00o0o, int[] iArr) {
        int i = this.HISPj7KHQ7;
        MaterialCalendar materialCalendar = this.Wja3o2vx62;
        if (i == 0) {
            iArr[0] = materialCalendar.recyclerView.getWidth();
            iArr[1] = materialCalendar.recyclerView.getWidth();
            return;
        }
        iArr[0] = materialCalendar.recyclerView.getHeight();
        iArr[1] = materialCalendar.recyclerView.getHeight();
    }
}
