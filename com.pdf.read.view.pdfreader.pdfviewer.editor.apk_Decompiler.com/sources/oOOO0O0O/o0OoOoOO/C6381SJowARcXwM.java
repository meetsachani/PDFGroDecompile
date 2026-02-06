package oOOO0O0O.o0oOoOOo;

import androidx.fragment.app.Fragment;
import java.util.function.Predicate;

/* renamed from: oOOO0O0O.o0oOoOOo.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C6381SJowARcXwM implements Predicate {
    public final boolean test(Object obj) {
        Fragment fragment = (Fragment) obj;
        return fragment != null && fragment.isAdded() && !fragment.isDetached();
    }
}
