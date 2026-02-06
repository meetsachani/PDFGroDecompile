package org.koin.androidx.scope;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class FragmentExtKt$fragmentScope$1 extends Lambda implements Function0<HISPj7KHQ7> {
    final /* synthetic */ Fragment $this_fragmentScope;
    final /* synthetic */ boolean $useParentActivityScope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentExtKt$fragmentScope$1(Fragment fragment, boolean z) {
        super(0);
        this.$this_fragmentScope = fragment;
        this.$useParentActivityScope = z;
    }

    @NotNull
    public final HISPj7KHQ7 invoke() {
        Fragment fragment = this.$this_fragmentScope;
        boolean z = this.$useParentActivityScope;
        C8255OooO0o0.OooOOO0(fragment, "<this>");
        if (fragment instanceof C9233HISPj7KHQ7) {
            HISPj7KHQ7 cWbN6pumKk = C8252OooO0OO.OooOO0o(fragment).cWbN6pumKk(C8255OooO0o0.Oooo0OO(fragment));
            if (cWbN6pumKk == null) {
                cWbN6pumKk = C8253OooO0Oo.OooOOo(fragment, fragment);
            }
            if (z) {
                FragmentActivity requireActivity = fragment.requireActivity();
                C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                HISPj7KHQ7 cWbN6pumKk2 = C8252OooO0OO.OooOO0o(requireActivity).cWbN6pumKk(C8255OooO0o0.Oooo0OO(requireActivity));
                if (cWbN6pumKk2 != null) {
                    cWbN6pumKk.OooO0O0(cWbN6pumKk2);
                } else {
                    Wja3o2vx62 R7N8DF4OVS = cWbN6pumKk.R7N8DF4OVS();
                    R7N8DF4OVS.HISPj7KHQ7("Fragment '" + fragment + "' can't be linked to parent activity scope");
                }
            }
            return cWbN6pumKk;
        }
        throw new IllegalStateException("Fragment should implement AndroidScopeComponent".toString());
    }
}
