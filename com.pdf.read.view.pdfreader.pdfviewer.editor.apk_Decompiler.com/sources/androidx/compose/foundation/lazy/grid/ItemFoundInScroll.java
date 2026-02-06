package androidx.compose.foundation.lazy.grid;

import java.util.concurrent.CancellationException;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Oooooo.C1011R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ItemFoundInScroll extends CancellationException {
    private final C1011R7N8DF4OVS item;
    private final C0831BsUTWEAMAI previousAnimation;

    public ItemFoundInScroll(C1011R7N8DF4OVS r7n8df4ovs, C0831BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "item");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "previousAnimation");
        this.previousAnimation = bsUTWEAMAI;
    }

    public final C1011R7N8DF4OVS getItem() {
        return this.item;
    }

    public final C0831BsUTWEAMAI getPreviousAnimation() {
        return this.previousAnimation;
    }
}
