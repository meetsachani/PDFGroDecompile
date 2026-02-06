package oOOO0O0O.OooOoO0;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: oOOO0O0O.OooOoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0477eyd3OXAZgV extends Handler {
    private static final int MSG_DISMISS_DIALOG = 1;
    private WeakReference<DialogInterface> mDialog;

    public C0477eyd3OXAZgV(DialogInterface dialogInterface) {
        this.mDialog = new WeakReference<>(dialogInterface);
    }

    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            ((DialogInterface) message.obj).dismiss();
        } else if (i == -3 || i == -2 || i == -1) {
            ((DialogInterface.OnClickListener) message.obj).onClick(this.mDialog.get(), message.what);
        }
    }
}
