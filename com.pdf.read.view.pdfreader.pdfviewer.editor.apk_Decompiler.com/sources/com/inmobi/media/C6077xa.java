package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.xa  reason: case insensitive filesystem */
public final class C6077xa implements C5940o0 {
    public final AdQualityResult a;

    public C6077xa(AdQualityResult adQualityResult) {
        C8255OooO0o0.OooOOO0(adQualityResult, "result");
        this.a = adQualityResult;
    }

    public final Object a() {
        boolean z;
        try {
            ScheduledExecutorService scheduledExecutorService = C5790e0.a;
            ((C5805f0) Db.a.getValue()).a(this.a);
            z = true;
        } catch (SQLiteException e) {
            Log.e("QueueProcess", "failed to queue the result", e);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
