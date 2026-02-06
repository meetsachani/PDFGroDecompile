package oOOO0O0O.o00OOoo;

import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o00OOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2341eyd3OXAZgV implements C2336OyIbF7L6XB {
    private static C2341eyd3OXAZgV sSimpleSummaryProvider;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.o00OOoo.eyd3OXAZgV] */
    public static C2341eyd3OXAZgV Wja3o2vx62() {
        if (sSimpleSummaryProvider == null) {
            sSimpleSummaryProvider = new Object();
        }
        return sSimpleSummaryProvider;
    }

    public final CharSequence HISPj7KHQ7(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        return TextUtils.isEmpty(editTextPreference.OooO0oo()) ? editTextPreference.HISPj7KHQ7().getString(R.string.not_set) : editTextPreference.OooO0oo();
    }
}
