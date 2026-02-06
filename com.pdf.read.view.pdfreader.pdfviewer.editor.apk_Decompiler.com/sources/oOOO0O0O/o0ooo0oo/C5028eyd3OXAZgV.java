package oOOO0O0O.o0OoO0oO;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7588Oooo0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.junit.experimental.max.MaxHistory;
import org.junit.runner.Description;

/* renamed from: oOOO0O0O.o0OoO0oO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5028eyd3OXAZgV implements Comparator {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5028eyd3OXAZgV(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final int compare(Object obj, Object obj2) {
        String str;
        switch (this.o0000OO0) {
            case 0:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (compareTo2 != 0) {
                    return compareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.o0000OO;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 1:
                String languageCode = ((AppLanguageModel) obj).getLanguageCode();
                String str2 = null;
                if (languageCode != null) {
                    str = languageCode.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
                } else {
                    str = null;
                }
                List list = (List) this.o0000OO;
                int o0000oo = OooOO0.o0000oo(str, list);
                int valueOf = o0000oo >= 0 ? Integer.valueOf(o0000oo) : Integer.MAX_VALUE;
                String languageCode2 = ((AppLanguageModel) obj2).getLanguageCode();
                if (languageCode2 != null) {
                    str2 = languageCode2.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str2, "toLowerCase(...)");
                }
                int o0000oo2 = OooOO0.o0000oo(str2, list);
                return eyd3OXAZgV.OooO0o0(valueOf, o0000oo2 >= 0 ? Integer.valueOf(o0000oo2) : Integer.MAX_VALUE);
            case 2:
                C7588Oooo0o oooo0o = (C7588Oooo0o) this.o0000OO;
                int Wja3o2vx62 = oooo0o.Wja3o2vx62(obj) - oooo0o.Wja3o2vx62(obj2);
                return Wja3o2vx62 != 0 ? Wja3o2vx62 : obj.getClass().getName().compareTo(obj2.getClass().getName());
            default:
                Description description = (Description) obj;
                Description description2 = (Description) obj2;
                MaxHistory maxHistory = (MaxHistory) this.o0000OO;
                if (maxHistory.isNewTest(description)) {
                    return -1;
                }
                if (maxHistory.isNewTest(description2)) {
                    return 1;
                }
                Long failureTimestamp = maxHistory.getFailureTimestamp(description2);
                if (failureTimestamp == null) {
                    failureTimestamp = 0L;
                }
                long failureTimestamp2 = maxHistory.getFailureTimestamp(description);
                if (failureTimestamp2 == null) {
                    failureTimestamp2 = 0L;
                }
                int compareTo3 = failureTimestamp.compareTo(failureTimestamp2);
                return compareTo3 != 0 ? compareTo3 : maxHistory.getTestDuration(description).compareTo(maxHistory.getTestDuration(description2));
        }
    }
}
