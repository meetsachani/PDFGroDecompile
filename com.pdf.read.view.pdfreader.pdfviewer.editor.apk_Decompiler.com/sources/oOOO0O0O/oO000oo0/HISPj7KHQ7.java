package oOOO0O0O.oO000oO0;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ MasterDocsFragment o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(MasterDocsFragment masterDocsFragment, int i) {
        this.o0000OO0 = i;
        this.o0000OO = masterDocsFragment;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return MasterDocsFragment.R7N8DF4OVS(this.o0000OO, (MasterDocsEntity) obj);
            case 1:
                C8255OooO0o0.OooOOO0((ArrayList) obj, "it");
                this.o0000OO.OooOOoo(false);
                return Unit.INSTANCE;
            default:
                return MasterDocsFragment.SJowARcXwM(this.o0000OO, (View) obj);
        }
    }
}
