package oOOO0O0O.o0oooOoO;

import android.app.Activity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C7036BsUTWEAMAI implements Function3 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7036BsUTWEAMAI(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                Activity activity = (Activity) obj;
                String str = (String) obj2;
                String str2 = (String) obj3;
                int i = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activity, "activity");
                C8255OooO0o0.OooOOO0(str, "path");
                C8255OooO0o0.OooOOO0(str2, "password");
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) obj4;
                chooseFileActivity.OooOOOo(false, new C7075R7N8DF4OVS(chooseFileActivity, activity, str, str2, 0));
                return Unit.INSTANCE;
            case 1:
                ((Boolean) obj3).getClass();
                return HISPj7KHQ7.Wja3o2vx62((HISPj7KHQ7) obj4, ((Integer) obj).intValue(), (MasterDocsEntity.AdContent) obj2);
            default:
                return MasterDocsFragment.OyIbF7L6XB((MasterDocsFragment) obj4, ((Integer) obj).intValue(), (MasterDocsEntity.AdContent) obj2, ((Boolean) obj3).booleanValue());
        }
    }
}
