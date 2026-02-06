package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b0  reason: case insensitive filesystem */
public final class C5745b0 extends Lambda implements Function1 {
    public final /* synthetic */ C5760c0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdQualityResult f4462b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5745b0(C5760c0 c0Var, AdQualityResult adQualityResult) {
        super(1);
        this.a = c0Var;
        this.f4462b = adQualityResult;
    }

    public final Object invoke(Object obj) {
        La la;
        La la2;
        C5859i9 i9Var = (C5859i9) obj;
        if (C5764c4.d.equals(i9Var)) {
            Log.i("AdQualityBeaconExecutor", "no network... skipping cleanup");
        } else {
            Log.i("AdQualityBeaconExecutor", "beacon hit completed... cleaning up");
            if (i9Var == null) {
                WeakReference weakReference = (WeakReference) this.a.d.get(this.f4462b.getBeaconUrl());
                if (!(weakReference == null || (la2 = (La) weakReference.get()) == null)) {
                    la2.a.b("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) this.a.d.get(this.f4462b.getBeaconUrl());
                if (!(weakReference2 == null || (la = (La) weakReference2.get()) == null)) {
                    la.a.b("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            C5760c0 c0Var = this.a;
            AdQualityResult adQualityResult = this.f4462b;
            c0Var.getClass();
            C8255OooO0o0.OooOOO0(adQualityResult, "result");
            try {
                ScheduledExecutorService scheduledExecutorService = C5790e0.a;
                C5805f0 f0Var = (C5805f0) Db.a.getValue();
                f0Var.getClass();
                Log.i("AdQualityDao", "de-queueing");
                f0Var.a("image_location=?", new String[]{adQualityResult.getImageLocation()});
                if (f0Var.f4490b != null) {
                    Log.i("AdQualityDao", "sending callback - dequeue");
                }
                if (adQualityResult.getImageLocation().length() == 0) {
                    Log.i("AdQualityBeaconExecutor", "no image to clear. clean up done.");
                } else {
                    File file = new File(adQualityResult.getImageLocation());
                    Log.i("AdQualityBeaconExecutor", "deleting file");
                    String str = "delete file result - " + file.delete();
                    C8255OooO0o0.OooOOO0(str, "message");
                    Log.i("AdQualityBeaconExecutor", str);
                }
            } catch (Exception e) {
                Log.e("AdQualityBeaconExecutor", "exception while cleanup", e);
            }
        }
        return Unit.INSTANCE;
    }
}
