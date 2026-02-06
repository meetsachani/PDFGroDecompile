package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.widget.ArrayAdapter;

/* renamed from: oOOO0O0O.OooOoO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0462DxDJysLV5r extends ArrayAdapter {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0462DxDJysLV5r(Context context, int i, int i2, Object[] objArr, int i3) {
        super(context, i, i2, objArr);
        this.o0000OO0 = i3;
    }

    public final long getItemId(int i) {
        switch (this.o0000OO0) {
            case 0:
                return (long) i;
            default:
                return (long) i;
        }
    }

    public final boolean hasStableIds() {
        switch (this.o0000OO0) {
            case 0:
                return true;
            default:
                return true;
        }
    }
}
