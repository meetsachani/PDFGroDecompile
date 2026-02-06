package oOOO0O0O.o00OOoo;

import android.text.TextUtils;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o00OOoo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2327DxDJysLV5r implements C2336OyIbF7L6XB {
    private static C2327DxDJysLV5r sSimpleSummaryProvider;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.o00OOoo.DxDJysLV5r] */
    public static C2327DxDJysLV5r Wja3o2vx62() {
        if (sSimpleSummaryProvider == null) {
            sSimpleSummaryProvider = new Object();
        }
        return sSimpleSummaryProvider;
    }

    public final CharSequence HISPj7KHQ7(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        return TextUtils.isEmpty(listPreference.OooO()) ? listPreference.HISPj7KHQ7().getString(R.string.not_set) : listPreference.OooO();
    }
}
