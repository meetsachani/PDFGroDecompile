package org.koin.androidx.scope;

import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class ComponentActivityExtKt$activityScope$1 extends Lambda implements Function0<HISPj7KHQ7> {
    final /* synthetic */ ComponentActivity $this_activityScope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComponentActivityExtKt$activityScope$1(ComponentActivity componentActivity) {
        super(0);
        this.$this_activityScope = componentActivity;
    }

    @NotNull
    public final HISPj7KHQ7 invoke() {
        ComponentActivity componentActivity = this.$this_activityScope;
        C8255OooO0o0.OooOOO0(componentActivity, "<this>");
        if (componentActivity instanceof C9233HISPj7KHQ7) {
            HISPj7KHQ7 cWbN6pumKk = C8252OooO0OO.OooOO0o(componentActivity).cWbN6pumKk(C8255OooO0o0.Oooo0OO(componentActivity));
            return cWbN6pumKk == null ? C8253OooO0Oo.OooOOo(componentActivity, componentActivity) : cWbN6pumKk;
        }
        throw new IllegalStateException("Activity should implement AndroidScopeComponent".toString());
    }
}
