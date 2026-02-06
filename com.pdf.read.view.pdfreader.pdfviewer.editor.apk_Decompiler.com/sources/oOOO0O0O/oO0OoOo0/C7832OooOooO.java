package oOOO0O0O.oO0OOOo0;

import com.vungle.ads.internal.bidding.BidTokenEncoder;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOooO  reason: case insensitive filesystem */
public final class C7832OooOooO extends C7830OooOoo {
    final /* synthetic */ C7846OoooO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7832OooOooO(C7846OoooO0O ooooO0O) {
        super(ooooO0O, false, 1, (C8263OyIbF7L6XB) null);
        this.this$0 = ooooO0O;
    }

    @NotNull
    public BidTokenEncoder create() {
        return new BidTokenEncoder(this.this$0.ctx);
    }
}
