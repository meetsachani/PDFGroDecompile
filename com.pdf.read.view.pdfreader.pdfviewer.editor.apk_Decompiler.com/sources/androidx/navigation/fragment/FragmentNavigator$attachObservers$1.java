package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.eyd3OXAZgV;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FragmentNavigator$attachObservers$1 extends Lambda implements Function1<LifecycleOwner, Unit> {
    final /* synthetic */ eyd3OXAZgV $entry;
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ FragmentNavigator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentNavigator$attachObservers$1(FragmentNavigator fragmentNavigator, Fragment fragment, eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.this$0 = fragmentNavigator;
        this.$fragment = fragment;
        this.$entry = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LifecycleOwner) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(LifecycleOwner lifecycleOwner) {
        Iterable OooO0oo = this.this$0.OooO0oo();
        Fragment fragment = this.$fragment;
        boolean z = false;
        if (!(OooO0oo instanceof Collection) || !((Collection) OooO0oo).isEmpty()) {
            Iterator it2 = OooO0oo.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (C8255OooO0o0.OooO0o(((Pair) it2.next()).getFirst(), fragment.getTag())) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (lifecycleOwner != null && !z) {
            Lifecycle lifecycle = this.$fragment.getViewLifecycleOwner().getLifecycle();
            if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                lifecycle.addObserver((LifecycleObserver) this.this$0.fragmentViewObserver.invoke(this.$entry));
            }
        }
    }
}
