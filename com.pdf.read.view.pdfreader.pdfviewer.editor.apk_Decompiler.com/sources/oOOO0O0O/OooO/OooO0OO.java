package oOOO0O0O.OooO;

import android.view.View;
import android.view.WindowId;

public final class OooO0OO {
    private final WindowId a;

    public OooO0OO(View view) {
        this.a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooO0OO) && ((OooO0OO) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
