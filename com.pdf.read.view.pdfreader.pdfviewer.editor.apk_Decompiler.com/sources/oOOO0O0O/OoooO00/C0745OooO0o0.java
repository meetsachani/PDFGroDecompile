package oOOO0O0O.OoooO00;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import oOOO0O0O.Oooo0o0.C0648SJowARcXwM;
import oOOO0O0O.Oooo0o0.C0650cWbN6pumKk;

/* renamed from: oOOO0O0O.OoooO00.OooO0o0  reason: case insensitive filesystem */
public final class C0745OooO0o0 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, OooOOOO {
    private C0648SJowARcXwM mDialog;
    private C0744OooO0Oo mMenu;
    private OooOOOO mPresenterCallback;
    public OyIbF7L6XB o0000OO0;

    public C0745OooO0o0(C0744OooO0Oo oooO0Oo) {
        this.mMenu = oooO0Oo;
    }

    public final boolean BsUTWEAMAI(C0744OooO0Oo oooO0Oo) {
        OooOOOO oooOOOO = this.mPresenterCallback;
        if (oooOOOO != null) {
            return oooOOOO.BsUTWEAMAI(oooO0Oo);
        }
        return false;
    }

    public final void HISPj7KHQ7() {
        C0744OooO0Oo oooO0Oo = this.mMenu;
        C0650cWbN6pumKk cwbn6pumkk = new C0650cWbN6pumKk(oooO0Oo.OooO0o0());
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(cwbn6pumkk.getContext());
        this.o0000OO0 = oyIbF7L6XB;
        oyIbF7L6XB.R7N8DF4OVS(this);
        this.mMenu.Wja3o2vx62(this.o0000OO0);
        OyIbF7L6XB oyIbF7L6XB2 = this.o0000OO0;
        if (oyIbF7L6XB2.o0000Oo0 == null) {
            oyIbF7L6XB2.o0000Oo0 = new SJowARcXwM(oyIbF7L6XB2);
        }
        cwbn6pumkk.HISPj7KHQ7(oyIbF7L6XB2.o0000Oo0, this);
        View view = oooO0Oo.o0000OOO;
        if (view != null) {
            cwbn6pumkk.Wja3o2vx62(view);
        } else {
            cwbn6pumkk.eyd3OXAZgV(oooO0Oo.o0000OO);
            cwbn6pumkk.setTitle(oooO0Oo.o0000OO0);
        }
        cwbn6pumkk.DxDJysLV5r(this);
        C0648SJowARcXwM create = cwbn6pumkk.create();
        this.mDialog = create;
        create.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.mDialog.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        this.mDialog.show();
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        C0648SJowARcXwM sJowARcXwM;
        if ((z || oooO0Oo == this.mMenu) && (sJowARcXwM = this.mDialog) != null) {
            sJowARcXwM.dismiss();
        }
        OooOOOO oooOOOO = this.mPresenterCallback;
        if (oooOOOO != null) {
            oooOOOO.eyd3OXAZgV(oooO0Oo, z);
        }
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        C0744OooO0Oo oooO0Oo = this.mMenu;
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (oyIbF7L6XB.o0000Oo0 == null) {
            oyIbF7L6XB.o0000Oo0 = new SJowARcXwM(oyIbF7L6XB);
        }
        oooO0Oo.OooOOo(oyIbF7L6XB.o0000Oo0.getItem(i), (C0749OooOOOo) null, 0);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.o0000OO0.eyd3OXAZgV(this.mMenu, true);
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
                this.mMenu.BsUTWEAMAI(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.mMenu.performShortcut(i, keyEvent, 0);
    }
}
