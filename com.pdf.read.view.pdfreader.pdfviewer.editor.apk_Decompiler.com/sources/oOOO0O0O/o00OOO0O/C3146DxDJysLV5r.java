package oOOO0O0O.o00oOo0o;

import android.content.Context;
import android.util.DisplayMetrics;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOo0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3146DxDJysLV5r implements C3151SJowARcXwM {
    private final Context context;

    public C3146DxDJysLV5r(Context context2) {
        this.context = context2;
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        C3147HISPj7KHQ7 hISPj7KHQ7 = new C3147HISPj7KHQ7(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new C3153cWbN6pumKk(hISPj7KHQ7, hISPj7KHQ7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3146DxDJysLV5r) && C8255OooO0o0.OooO0o(this.context, ((C3146DxDJysLV5r) obj).context);
    }

    public final int hashCode() {
        return this.context.hashCode();
    }
}
