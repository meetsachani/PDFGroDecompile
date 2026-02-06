package androidx.compose.foundation.lazy;

import java.util.concurrent.CancellationException;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Oooooo0.C1021OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ItemFoundInScroll extends CancellationException {
    private final C1021OooO0O0 item;
    private final C0831BsUTWEAMAI previousAnimation;

    public ItemFoundInScroll(C1021OooO0O0 oooO0O0, C0831BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(oooO0O0, "item");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "previousAnimation");
        this.previousAnimation = bsUTWEAMAI;
    }

    public final C1021OooO0O0 getItem() {
        return this.item;
    }

    public final C0831BsUTWEAMAI getPreviousAnimation() {
        return this.previousAnimation;
    }
}
