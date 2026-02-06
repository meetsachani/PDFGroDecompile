package oOOO0O0O.o000ooo0;

import android.content.DialogInterface;
import androidx.fragment.app.cWbN6pumKk;

/* renamed from: oOOO0O0O.o000ooo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1856R7N8DF4OVS implements DialogInterface.OnDismissListener {
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public C1856R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        if (cwbn6pumkk.mDialog != null) {
            cwbn6pumkk.onDismiss(cwbn6pumkk.mDialog);
        }
    }
}
