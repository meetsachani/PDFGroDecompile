package oOOO0O0O.o0O0000O;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.Button;
import com.artifex.sonui.editor.NUIDocView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public final /* synthetic */ class BsUTWEAMAI implements DialogInterface.OnShowListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ KeyEvent.Callback Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ BsUTWEAMAI(int i, KeyEvent.Callback callback, Object obj) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = callback;
        this.eyd3OXAZgV = obj;
    }

    public final void onShow(DialogInterface dialogInterface) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((NUIDocView) this.Wja3o2vx62).lambda$prefinish$22((ProgressDialog) this.eyd3OXAZgV, dialogInterface);
                return;
            default:
                AlertDialog alertDialog = (AlertDialog) this.Wja3o2vx62;
                Button button = alertDialog.getButton(-1);
                Activity activity = (Activity) this.eyd3OXAZgV;
                if (button != null) {
                    button.setTextColor(activity.getColor(R.color.app_color));
                }
                Button button2 = alertDialog.getButton(-2);
                if (button2 != null) {
                    button2.setTextColor(activity.getColor(R.color.app_color));
                    return;
                }
                return;
        }
    }
}
