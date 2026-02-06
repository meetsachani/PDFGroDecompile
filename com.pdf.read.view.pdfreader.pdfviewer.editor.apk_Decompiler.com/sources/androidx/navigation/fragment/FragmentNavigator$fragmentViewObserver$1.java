package androidx.navigation.fragment;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.eyd3OXAZgV;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FragmentNavigator$fragmentViewObserver$1 extends Lambda implements Function1<eyd3OXAZgV, LifecycleEventObserver> {
    final /* synthetic */ FragmentNavigator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentNavigator$fragmentViewObserver$1(FragmentNavigator fragmentNavigator) {
        super(1);
        this.this$0 = fragmentNavigator;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(FragmentNavigator fragmentNavigator, eyd3OXAZgV eyd3oxazgv, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(fragmentNavigator, "this$0");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "$entry");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_RESUME && ((List) fragmentNavigator.Wja3o2vx62().HISPj7KHQ7().getValue()).contains(eyd3oxazgv)) {
            if (FragmentNavigator.OooO()) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + eyd3oxazgv + " due to fragment " + lifecycleOwner + " view lifecycle reaching RESUMED");
            }
            fragmentNavigator.Wja3o2vx62().DxDJysLV5r(eyd3oxazgv);
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (FragmentNavigator.OooO()) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + eyd3oxazgv + " due to fragment " + lifecycleOwner + " view lifecycle reaching DESTROYED");
            }
            fragmentNavigator.Wja3o2vx62().DxDJysLV5r(eyd3oxazgv);
        }
    }

    public final LifecycleEventObserver invoke(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        return new HISPj7KHQ7(this.this$0, eyd3oxazgv);
    }
}
