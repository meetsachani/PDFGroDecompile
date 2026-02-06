package oOOO0O0O.OooOooO;

import android.content.DialogInterface;
import android.supportv1.v7.appcompat.R;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import oOOO0O0O.OooOoO0.C0474R7N8DF4OVS;
import oOOO0O0O.OooOoO0.C0476cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooO.SJowARcXwM  reason: case insensitive filesystem */
public final class C0498SJowARcXwM implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, C0494OooO0oO {
    private C0476cWbN6pumKk mDialog;
    private C0500cWbN6pumKk mMenu;
    private C0494OooO0oO mPresenterCallback;
    public C0486BsUTWEAMAI o0000OO0;

    public C0498SJowARcXwM(C0500cWbN6pumKk cwbn6pumkk) {
        this.mMenu = cwbn6pumkk;
    }

    public final void HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, boolean z) {
        C0476cWbN6pumKk cwbn6pumkk2;
        if ((z || cwbn6pumkk == this.mMenu) && (cwbn6pumkk2 = this.mDialog) != null) {
            cwbn6pumkk2.dismiss();
        }
        C0494OooO0oO oooO0oO = this.mPresenterCallback;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7(cwbn6pumkk, z);
        }
    }

    public final boolean Wja3o2vx62(C0500cWbN6pumKk cwbn6pumkk) {
        C0494OooO0oO oooO0oO = this.mPresenterCallback;
        if (oooO0oO != null) {
            return oooO0oO.Wja3o2vx62(cwbn6pumkk);
        }
        return false;
    }

    public final void eyd3OXAZgV() {
        C0500cWbN6pumKk cwbn6pumkk = this.mMenu;
        C0474R7N8DF4OVS r7n8df4ovs = new C0474R7N8DF4OVS(cwbn6pumkk.OooO0OO());
        C0486BsUTWEAMAI bsUTWEAMAI = new C0486BsUTWEAMAI(r7n8df4ovs.Wja3o2vx62(), R.layout.abc_list_menu_item_layout);
        this.o0000OO0 = bsUTWEAMAI;
        bsUTWEAMAI.SJowARcXwM(this);
        this.mMenu.Wja3o2vx62(this.o0000OO0);
        r7n8df4ovs.eyd3OXAZgV(this.o0000OO0.eyd3OXAZgV(), this);
        View OooO0oO = cwbn6pumkk.OooO0oO();
        if (OooO0oO != null) {
            r7n8df4ovs.DxDJysLV5r(OooO0oO);
        } else {
            r7n8df4ovs.BsUTWEAMAI(cwbn6pumkk.OooO0o0());
            r7n8df4ovs.OooO00o(cwbn6pumkk.OooO0o());
        }
        r7n8df4ovs.SJowARcXwM(this);
        C0476cWbN6pumKk HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
        this.mDialog = HISPj7KHQ7;
        HISPj7KHQ7.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.mDialog.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        this.mDialog.show();
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        this.mMenu.OooOOOO(this.o0000OO0.eyd3OXAZgV().getItem(i), (C0495OooO0oo) null, 0);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.o0000OO0.HISPj7KHQ7(this.mMenu, true);
    }

    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.mDialog.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.mDialog.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.mMenu.DxDJysLV5r(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.mMenu.performShortcut(i, keyEvent, 0);
    }
}
