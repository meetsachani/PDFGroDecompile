package oOOO0O0O.o0oooo0O;

import android.net.ConnectivityManager;
import android.net.Network;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooo0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7135cWbN6pumKk extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ParentBaseActivity HISPj7KHQ7;

    public C7135cWbN6pumKk(ParentBaseActivity parentBaseActivity) {
        this.HISPj7KHQ7 = parentBaseActivity;
    }

    public final void onAvailable(Network network) {
        C8255OooO0o0.OooOOO0(network, "network");
        super.onAvailable(network);
        ParentBaseActivity parentBaseActivity = this.HISPj7KHQ7;
        if (parentBaseActivity.ignoreNetwork) {
            parentBaseActivity.ignoreNetwork = false;
        } else {
            parentBaseActivity.runOnUiThread(new C7133R7N8DF4OVS(parentBaseActivity, 1));
        }
    }
}
