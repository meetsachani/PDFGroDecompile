package oOOO0O0O.oO0Ooo0o;

import android.os.FileObserver;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService;
import java.io.File;
import oOOO0O0O.oO000O0O.OooOO0O;

/* renamed from: oOOO0O0O.oO0Ooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8010HISPj7KHQ7 extends FileObserver {
    public final /* synthetic */ File HISPj7KHQ7;
    public final /* synthetic */ AppMonitorService Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8010HISPj7KHQ7(File file, AppMonitorService appMonitorService, String str) {
        super(str, 384);
        this.HISPj7KHQ7 = file;
        this.Wja3o2vx62 = appMonitorService;
    }

    public final void onEvent(int i, String str) {
        if (str != null) {
            File file = new File(this.HISPj7KHQ7, str);
            AppMonitorService appMonitorService = this.Wja3o2vx62;
            if (AppMonitorService.BsUTWEAMAI(appMonitorService, file)) {
                appMonitorService.mainHandler.post(new OooOO0O(5, appMonitorService, file));
            }
        }
    }
}
