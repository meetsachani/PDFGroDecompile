package org.koin.androidx.scope;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class ComponentActivityExtKt$activityRetainedScope$1 extends Lambda implements Function0<HISPj7KHQ7> {
    final /* synthetic */ ComponentActivity $this_activityRetainedScope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComponentActivityExtKt$activityRetainedScope$1(ComponentActivity componentActivity) {
        super(0);
        this.$this_activityRetainedScope = componentActivity;
    }

    @NotNull
    public final HISPj7KHQ7 invoke() {
        ComponentActivity componentActivity = this.$this_activityRetainedScope;
        C8255OooO0o0.OooOOO0(componentActivity, "<this>");
        if (componentActivity instanceof C9233HISPj7KHQ7) {
            ScopeHandlerViewModel scopeHandlerViewModel = (ScopeHandlerViewModel) new ViewModelLazy(C8256OooO0oO.Wja3o2vx62(ScopeHandlerViewModel.class), new ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$2(componentActivity), new ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$1(componentActivity), new ComponentActivityExtKt$createActivityRetainedScope$$inlined$viewModels$default$3((Function0) null, componentActivity)).getValue();
            if (scopeHandlerViewModel.Wja3o2vx62() == null) {
                scopeHandlerViewModel.DxDJysLV5r(C8252OooO0OO.OooOO0o(componentActivity).Wja3o2vx62(C8255OooO0o0.Oooo0OO(componentActivity), C8255OooO0o0.Oooo0o0(componentActivity), (Object) null));
            }
            HISPj7KHQ7 Wja3o2vx62 = scopeHandlerViewModel.Wja3o2vx62();
            C8255OooO0o0.OooOO0(Wja3o2vx62);
            return Wja3o2vx62;
        }
        throw new IllegalStateException("Activity should implement AndroidScopeComponent".toString());
    }
}
