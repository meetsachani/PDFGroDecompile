package oOOO0O0O.o000ooo0;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.cWbN6pumKk;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

/* renamed from: oOOO0O0O.o000ooo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1859cWbN6pumKk implements Observer {
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public C1859cWbN6pumKk(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void onChanged(Object obj) {
        if (((LifecycleOwner) obj) != null) {
            cWbN6pumKk cwbn6pumkk = this.o0000OO0;
            if (cwbn6pumkk.mShowsDialog) {
                View requireView = cwbn6pumkk.requireView();
                if (requireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (cwbn6pumkk.mDialog != null) {
                    if (OooOO0O.OoooOo0(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + cwbn6pumkk.mDialog);
                    }
                    cwbn6pumkk.mDialog.setContentView(requireView);
                }
            }
        }
    }
}
