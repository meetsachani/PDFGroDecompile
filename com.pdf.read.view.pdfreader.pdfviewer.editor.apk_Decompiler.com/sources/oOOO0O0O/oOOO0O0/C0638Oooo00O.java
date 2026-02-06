package oOOO0O0O.Oooo0o0;

import androidx.appcompat.widget.ActionMenuView;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooOOOO;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo00O  reason: case insensitive filesystem */
public final class C0638Oooo00O implements OooOOOO {
    private boolean mClosingActionMenu;
    public final /* synthetic */ C0639Oooo00o o0000OO0;

    public C0638Oooo00O(C0639Oooo00o oooo00o) {
        this.o0000OO0 = oooo00o;
    }

    public final boolean BsUTWEAMAI(C0744OooO0Oo oooO0Oo) {
        this.o0000OO0.Wja3o2vx62.onMenuOpened(108, oooO0Oo);
        return true;
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        if (!this.mClosingActionMenu) {
            this.mClosingActionMenu = true;
            C0639Oooo00o oooo00o = this.o0000OO0;
            ActionMenuView actionMenuView = oooo00o.HISPj7KHQ7.HISPj7KHQ7.o0000OO0;
            if (actionMenuView != null) {
                actionMenuView.OooO0O0();
            }
            oooo00o.Wja3o2vx62.onPanelClosed(108, oooO0Oo);
            this.mClosingActionMenu = false;
        }
    }
}
