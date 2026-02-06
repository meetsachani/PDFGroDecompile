package oOOO0O0O.o00OOoo;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.preference.SeekBarPreference;
import com.grow.pdfpro.ui.activities.PdfViewActivity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o implements View.OnKeyListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0o(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        switch (this.o0000OO0) {
            case 0:
                if (keyEvent.getAction() == 0) {
                    SeekBarPreference seekBarPreference = (SeekBarPreference) this.o0000OO;
                    if (!((!seekBarPreference.o0000OOo && (i == 21 || i == 22)) || i == 23 || i == 66)) {
                        seekBarPreference.getClass();
                        Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                    }
                }
                return false;
            default:
                C8255OooO0o0.OooOOO0(keyEvent, "keyEvent");
                if (keyEvent.getAction() == 0 && i == 66) {
                    ((PdfViewActivity) this.o0000OO).Oooo0O0(1);
                }
                return false;
        }
    }
}
