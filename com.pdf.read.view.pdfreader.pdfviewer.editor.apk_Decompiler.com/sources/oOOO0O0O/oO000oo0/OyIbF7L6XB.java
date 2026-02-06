package oOOO0O0O.oO000oo0;

import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.util.Comparator;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oOo00Oo0.C9861o0ooOoO;

public final class OyIbF7L6XB implements Comparator {
    public final /* synthetic */ Comparator o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OyIbF7L6XB(Comparator comparator, int i) {
        this.o0000OO0 = i;
        this.o0000OO = comparator;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                int compare = this.o0000OO.compare(obj, obj2);
                return compare != 0 ? compare : eyd3OXAZgV.OooO0o0(((AppLanguageModel) obj).getLanguageName(), ((AppLanguageModel) obj2).getLanguageName());
            default:
                return this.o0000OO.compare(((C9861o0ooOoO) obj).HISPj7KHQ7(), ((C9861o0ooOoO) obj2).HISPj7KHQ7());
        }
    }
}
