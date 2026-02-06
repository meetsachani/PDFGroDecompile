package oOOO0O0O.oO000O0o;

import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;

/* renamed from: oOOO0O0O.oO000O0o.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7213Wja3o2vx62 {
    private static int currentCounter = 0;
    private static int dialogShowCounter = 5;

    public static boolean HISPj7KHQ7(FragmentActivity fragmentActivity) {
        int i = currentCounter + 1;
        currentCounter = i;
        return i % dialogShowCounter == 0 && PreferenceHolder.INSTANCE.getSessionCount(fragmentActivity) < 3;
    }

    public static void Wja3o2vx62() {
        currentCounter = 0;
    }

    public static void eyd3OXAZgV(int i) {
        dialogShowCounter = i;
    }
}
