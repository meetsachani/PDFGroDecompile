package oOOO0O0O.o00O00o;

import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.appevents.ml.Model;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.login.BsUTWEAMAI;
import java.io.File;
import java.util.List;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0OO.C4218DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00O00o.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C1955R7N8DF4OVS implements C1908OooO0Oo, FileDownloadTask.Callback, OooOO0O {
    public final /* synthetic */ List o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1955R7N8DF4OVS(Object obj, List list, int i) {
        this.o0000OO0 = i;
        this.o0000OO = list;
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((C1936DxDJysLV5r) obj).getClass();
                return;
            case 1:
                ((C1889Oooo0OO) obj).onCues(this.o0000OO);
                return;
            case 3:
                ((C4207o00oO0o) obj).onCues(this.o0000OO);
                return;
            default:
                ((C4218DxDJysLV5r) obj).getClass();
                return;
        }
    }

    public void onComplete(File file) {
        List<ModelManager.TaskHandler> list = this.o0000OO;
        C8255OooO0o0.OooOOO0(list, "$slaves");
        C8255OooO0o0.OooOOO0(file, "file");
        Model build = Model.Companion.build(file);
        if (build != null) {
            for (ModelManager.TaskHandler taskHandler : list) {
                ModelManager.TaskHandler.Companion companion = ModelManager.TaskHandler.Companion;
                String ruleUri = taskHandler.getRuleUri();
                BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(13, taskHandler, build);
                companion.getClass();
                ModelManager.TaskHandler.Companion.HISPj7KHQ7(ruleUri, taskHandler.getUseCase() + '_' + taskHandler.getVersionId() + "_rule", bsUTWEAMAI);
            }
        }
    }

    public /* synthetic */ C1955R7N8DF4OVS(List list, int i) {
        this.o0000OO0 = i;
        this.o0000OO = list;
    }
}
