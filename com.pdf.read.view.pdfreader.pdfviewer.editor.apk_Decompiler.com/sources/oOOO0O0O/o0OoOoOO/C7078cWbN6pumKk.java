package oOOO0O0O.o0oooOoO;

import android.app.Activity;
import androidx.core.content.FileProvider;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o0oooOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final /* synthetic */ class C7078cWbN6pumKk implements Function1 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7078cWbN6pumKk(Activity activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
    }

    public final Object invoke(Object obj) {
        Activity activity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                long longValue = ((Long) obj).longValue();
                int i = ChooseFileActivity.o0000OOO;
                activity.runOnUiThread(new C2013OooO(activity, longValue, 6));
                return Unit.INSTANCE;
            case 1:
                File file = (File) obj;
                int i2 = ChooseFileActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(file, "documentFile");
                if (file.exists() && file.canRead()) {
                    String packageName = activity.getPackageName();
                    C8258OooOO0.OooOo(activity, FileProvider.getUriForFile(activity, packageName + ".provider", file));
                }
                return Unit.INSTANCE;
            default:
                String str = (String) obj;
                C8255OooO0o0.OooOOO0(str, "it");
                if (str.length() > 0) {
                    C8255OooO0o0.OooooOO(activity, 0, str);
                }
                return Unit.INSTANCE;
        }
    }
}
