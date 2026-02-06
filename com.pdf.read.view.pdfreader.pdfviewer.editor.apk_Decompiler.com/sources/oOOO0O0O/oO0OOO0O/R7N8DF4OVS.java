package oOOO0O0O.oO0OOO0O;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AdInternal;
import oOOO0O0O.oO00oO0o.C7509DxDJysLV5r;
import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class R7N8DF4OVS extends C7509DxDJysLV5r {
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(C7513eyd3OXAZgV eyd3oxazgv, cWbN6pumKk cwbn6pumkk) {
        super(eyd3oxazgv);
        this.this$0 = cwbn6pumkk;
    }

    public void onAdEnd(@Nullable String str) {
        this.this$0.setAdState(AdInternal.AdState.FINISHED);
        super.onAdEnd(str);
    }

    public void onAdStart(@Nullable String str) {
        this.this$0.setAdState(AdInternal.AdState.PLAYING);
        super.onAdStart(str);
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        this.this$0.setAdState(AdInternal.AdState.ERROR);
        super.onFailure(vungleError);
    }
}
