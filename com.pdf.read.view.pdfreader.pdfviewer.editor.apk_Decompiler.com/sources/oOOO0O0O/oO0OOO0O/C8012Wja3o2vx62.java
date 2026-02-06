package oOOO0O0O.oO0Ooo0o;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0O00000.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0Ooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C8012Wja3o2vx62 implements OnInitializationCompleteListener {
    public final /* synthetic */ Function0 DxDJysLV5r;
    public final /* synthetic */ C8013eyd3OXAZgV HISPj7KHQ7;
    public final /* synthetic */ Context Wja3o2vx62;
    public final /* synthetic */ long eyd3OXAZgV;

    public /* synthetic */ C8012Wja3o2vx62(C8013eyd3OXAZgV eyd3oxazgv, Context context, long j, HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = context;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = hISPj7KHQ7;
    }

    public final void onInitializationComplete(InitializationStatus initializationStatus) {
        C8255OooO0o0.OooOOO0(initializationStatus, "initializationStatus");
        Map<String, AdapterStatus> adapterStatusMap = initializationStatus.getAdapterStatusMap();
        C8255OooO0o0.OooOO0o(adapterStatusMap, "getAdapterStatusMap(...)");
        if (!adapterStatusMap.isEmpty()) {
            this.HISPj7KHQ7.getClass();
            BaseApplication.Companion.getClass();
            BaseApplication access$getBaseInstance$cp = BaseApplication.baseInstance;
            if (access$getBaseInstance$cp != null) {
                access$getBaseInstance$cp.initializeAdmobMediation();
            }
        }
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.eyd3OXAZgV);
        Bundle bundle = new Bundle();
        bundle.putLong("value", millis);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(bundle, "caller_ads_init_time");
        Function0 function0 = this.DxDJysLV5r;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
