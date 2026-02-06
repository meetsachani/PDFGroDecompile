package androidx.navigation.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.eyd3OXAZgV;

public final /* synthetic */ class HISPj7KHQ7 implements LifecycleEventObserver {
    public final /* synthetic */ eyd3OXAZgV o0000OO;
    public final /* synthetic */ FragmentNavigator o0000OO0;

    public /* synthetic */ HISPj7KHQ7(FragmentNavigator fragmentNavigator, eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = fragmentNavigator;
        this.o0000OO = eyd3oxazgv;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        FragmentNavigator$fragmentViewObserver$1.invoke$lambda$0(this.o0000OO0, this.o0000OO, lifecycleOwner, event);
    }
}
