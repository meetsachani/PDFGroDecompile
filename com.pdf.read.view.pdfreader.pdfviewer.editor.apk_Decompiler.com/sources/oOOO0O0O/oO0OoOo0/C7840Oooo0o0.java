package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.network.VungleApiClient;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.Oooo0o0  reason: case insensitive filesystem */
public final class C7840Oooo0o0 extends C7830OooOoo {
    final /* synthetic */ C7846OoooO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7840Oooo0o0(C7846OoooO0O ooooO0O) {
        super(ooooO0O, false, 1, (C8263OyIbF7L6XB) null);
        this.this$0 = ooooO0O;
    }

    @NotNull
    public VungleApiClient create() {
        return new VungleApiClient(this.this$0.ctx, (C9918DxDJysLV5r) this.this$0.getOrBuild(C9918DxDJysLV5r.class), (C8033Wja3o2vx62) this.this$0.getOrBuild(C8033Wja3o2vx62.class));
    }
}
