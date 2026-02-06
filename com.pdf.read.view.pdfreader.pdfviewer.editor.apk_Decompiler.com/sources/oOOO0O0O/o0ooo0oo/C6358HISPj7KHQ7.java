package oOOO0O0O.o0oOo0Oo;

import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oo0OOO.C6521OooO0O0;
import oOOO0O0O.oO000o0.C7237OooO0Oo;
import oOOO0O0O.oO000oo0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6358HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C6358HISPj7KHQ7(int i, C7237OooO0Oo oooO0Oo) {
        this.o0000OO0 = 3;
        this.o0000OO = i;
        this.o0000OOO = oooO0Oo;
    }

    public final Object invoke(Object obj) {
        int i = this.o0000OO;
        Object obj2 = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                C6362eyd3OXAZgV eyd3oxazgv = (C6362eyd3OXAZgV) obj2;
                int Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
                eyd3oxazgv.DxDJysLV5r(i);
                eyd3oxazgv.HISPj7KHQ7().invoke(Boolean.valueOf(Wja3o2vx62 != i));
                eyd3oxazgv.notifyItemChanged(Wja3o2vx62);
                eyd3oxazgv.notifyItemChanged(eyd3oxazgv.Wja3o2vx62());
                return Unit.INSTANCE;
            case 1:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                ((C6361cWbN6pumKk) obj2).Wja3o2vx62().invoke(Integer.valueOf(i));
                return Unit.INSTANCE;
            case 2:
                long longValue = ((Long) obj).longValue();
                int i2 = ChooseFileActivity.o0000OOO;
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) obj2;
                chooseFileActivity.runOnUiThread(new C6521OooO0O0(chooseFileActivity, longValue, this.o0000OO, 1));
                return Unit.INSTANCE;
            case 3:
                return C7237OooO0Oo.OooO(i, (C7237OooO0Oo) obj2, (View) obj);
            default:
                C8255OooO0o0.OooOOO0((View) obj, "it");
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj2;
                cwbn6pumkk.BsUTWEAMAI((AppLanguageModel) cwbn6pumkk.eyd3OXAZgV().get(i));
                cwbn6pumkk.notifyDataSetChanged();
                cwbn6pumkk.mCallback.invoke(String.valueOf(((AppLanguageModel) cwbn6pumkk.eyd3OXAZgV().get(i)).getLanguageCode()));
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C6358HISPj7KHQ7(Object obj, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OO = i;
    }
}
