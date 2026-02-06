package org.koin.androidx.scope;

import androidx.activity.ComponentActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0OO.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class LifecycleViewModelScopeDelegate$1 extends Lambda implements Function1<HISPj7KHQ7, org.koin.core.scope.HISPj7KHQ7> {
    final /* synthetic */ ComponentActivity $lifecycleOwner;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LifecycleViewModelScopeDelegate$1(ComponentActivity componentActivity) {
        super(1);
        this.$lifecycleOwner = componentActivity;
    }

    @NotNull
    public final org.koin.core.scope.HISPj7KHQ7 invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, CampaignEx.JSON_KEY_AD_K);
        return hISPj7KHQ7.Wja3o2vx62(C8255OooO0o0.Oooo0o0(this.$lifecycleOwner).getValue(), C8255OooO0o0.Oooo0o0(this.$lifecycleOwner), (Object) null);
    }
}
