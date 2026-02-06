package oOOO0O0O.o0oo0O0o;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: oOOO0O0O.o0oo0O0o.OooO0Oo  reason: case insensitive filesystem */
public final class C6503OooO0Oo extends C6514eyd3OXAZgV {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6503OooO0Oo(RecyclerView recyclerView, int i) {
        super(recyclerView);
        this.HISPj7KHQ7 = i;
    }

    public final int SJowARcXwM(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 2;
                }
                throw new IllegalArgumentException();
            default:
                if (i == 0) {
                    return 1;
                }
                if (i == 1) {
                    return 3;
                }
                throw new IllegalArgumentException();
        }
    }
}
