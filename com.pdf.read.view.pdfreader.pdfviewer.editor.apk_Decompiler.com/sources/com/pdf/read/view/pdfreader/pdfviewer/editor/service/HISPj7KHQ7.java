package com.pdf.read.view.pdfreader.pdfviewer.editor.service;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 extends ContentObserver {
    public final /* synthetic */ AppMonitorService HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(AppMonitorService appMonitorService, Handler handler) {
        super(handler);
        this.HISPj7KHQ7 = appMonitorService;
    }

    public final void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        Log.d("AppMonitorService_FileMonitor", "MediaStore change detected: " + uri);
        AppMonitorService appMonitorService = this.HISPj7KHQ7;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(appMonitorService.fileMonitorScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new AppMonitorService$startMediaStoreObserver$1$onChange$1(appMonitorService, (C9872eyd3OXAZgV<? super AppMonitorService$startMediaStoreObserver$1$onChange$1>) null), 3);
    }
}
