package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.navigation.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOooo0o.C3511OooOoOO;

final class FragmentNavigator$attachClearViewModel$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eyd3OXAZgV $entry;
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ C3511OooOoOO $state;
    final /* synthetic */ FragmentNavigator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentNavigator$attachClearViewModel$1(eyd3OXAZgV eyd3oxazgv, C3511OooOoOO oooOoOO, FragmentNavigator fragmentNavigator, Fragment fragment) {
        super(0);
        this.$entry = eyd3oxazgv;
        this.$state = oooOoOO;
        this.this$0 = fragmentNavigator;
        this.$fragment = fragment;
    }

    public final void invoke() {
        C3511OooOoOO oooOoOO = this.$state;
        FragmentNavigator fragmentNavigator = this.this$0;
        Fragment fragment = this.$fragment;
        for (eyd3OXAZgV eyd3oxazgv : (Iterable) oooOoOO.Wja3o2vx62().getValue()) {
            fragmentNavigator.getClass();
            if (FragmentNavigator.OooO()) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + eyd3oxazgv + " due to fragment " + fragment + " viewmodel being cleared");
            }
            oooOoOO.DxDJysLV5r(eyd3oxazgv);
        }
    }
}
