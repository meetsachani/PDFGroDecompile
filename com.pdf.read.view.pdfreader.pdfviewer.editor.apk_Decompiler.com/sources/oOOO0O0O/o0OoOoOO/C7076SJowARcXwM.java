package oOOO0O0O.o0oooOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.SJowARcXwM  reason: case insensitive filesystem */
public final /* synthetic */ class C7076SJowARcXwM implements Function1 {
    public final /* synthetic */ ChooseFileActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7076SJowARcXwM(ChooseFileActivity chooseFileActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = chooseFileActivity;
    }

    public final Object invoke(Object obj) {
        ChooseFileActivity chooseFileActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return ChooseFileActivity.OooO0o(chooseFileActivity, (ArrayList) obj);
            case 1:
                return ChooseFileActivity.OooO0oO(chooseFileActivity, (ArrayList) obj);
            case 2:
                int i = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                chooseFileActivity.OooOOOo(true, new Oooo000(chooseFileActivity, 6));
                return Unit.INSTANCE;
            default:
                return ChooseFileActivity.OooO0o0(chooseFileActivity, (ArrayList) obj);
        }
    }
}
