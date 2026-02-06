package oOOO0O0O.o000ooo0;

import android.content.DialogInterface;
import androidx.fragment.app.cWbN6pumKk;

/* renamed from: oOOO0O0O.o000ooo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1825BsUTWEAMAI implements DialogInterface.OnCancelListener {
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public C1825BsUTWEAMAI(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        if (cwbn6pumkk.mDialog != null) {
            cwbn6pumkk.onCancel(cwbn6pumkk.mDialog);
        }
    }
}
