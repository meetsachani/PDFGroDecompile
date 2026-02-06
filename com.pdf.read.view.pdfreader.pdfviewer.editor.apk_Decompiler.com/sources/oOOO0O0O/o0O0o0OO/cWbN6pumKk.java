package oOOO0O0O.o0O0O0Oo;

import android.app.Activity;
import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class cWbN6pumKk implements SJowARcXwM {
    public volatile boolean o0000OO;
    public final Set o0000OO0 = Collections.newSetFromMap(new WeakHashMap());

    public final void R7N8DF4OVS(Activity activity) {
        if (!this.o0000OO && this.o0000OO0.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new R7N8DF4OVS(this, decorView));
        }
    }
}
