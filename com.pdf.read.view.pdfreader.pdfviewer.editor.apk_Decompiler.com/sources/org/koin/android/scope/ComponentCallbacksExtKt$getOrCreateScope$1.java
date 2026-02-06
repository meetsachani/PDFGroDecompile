package org.koin.android.scope;

import android.content.ComponentCallbacks;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class ComponentCallbacksExtKt$getOrCreateScope$1 extends Lambda implements Function0<HISPj7KHQ7> {
    final /* synthetic */ ComponentCallbacks $this_getOrCreateScope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComponentCallbacksExtKt$getOrCreateScope$1(ComponentCallbacks componentCallbacks) {
        super(0);
        this.$this_getOrCreateScope = componentCallbacks;
    }

    @NotNull
    public final HISPj7KHQ7 invoke() {
        ComponentCallbacks componentCallbacks = this.$this_getOrCreateScope;
        C8255OooO0o0.OooOOO0(componentCallbacks, "<this>");
        HISPj7KHQ7 cWbN6pumKk = C8252OooO0OO.OooOO0o(componentCallbacks).cWbN6pumKk(C8255OooO0o0.Oooo0OO(componentCallbacks));
        if (cWbN6pumKk != null) {
            return cWbN6pumKk;
        }
        ComponentCallbacks componentCallbacks2 = this.$this_getOrCreateScope;
        C8255OooO0o0.OooOOO0(componentCallbacks2, "<this>");
        return C8252OooO0OO.OooOO0o(componentCallbacks2).Wja3o2vx62(C8255OooO0o0.Oooo0OO(componentCallbacks2), C8255OooO0o0.Oooo0o0(componentCallbacks2), (Object) null);
    }
}
