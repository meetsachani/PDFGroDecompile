package com.inmobi.media;

import android.content.ContentValues;
import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f0  reason: case insensitive filesystem */
public final class C5805f0 extends R1 {

    /* renamed from: b  reason: collision with root package name */
    public C5760c0 f4490b;

    public C5805f0() {
        super("ad_quality_db", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, image_location TEXT NOT NULL, sdk_model_result TEXT, beacon_url TEXT NOT NULL, extras TEXT)");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("image_location");
        String asString2 = contentValues.getAsString("beacon_url");
        String asString3 = contentValues.getAsString("sdk_model_result");
        String asString4 = contentValues.getAsString("extras");
        if ((asString2 == null || asString2.length() == 0) && (asString == null || asString.length() == 0)) {
            String asString5 = contentValues.getAsString("id");
            C8255OooO0o0.OooOO0o(asString5, "getAsString(...)");
            a("id=?", new String[]{asString5});
            return null;
        }
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asString2);
        return new AdQualityResult(asString, asString3, asString2, asString4);
    }

    public final ContentValues b(Object obj) {
        AdQualityResult adQualityResult = (AdQualityResult) obj;
        C8255OooO0o0.OooOOO0(adQualityResult, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_location", adQualityResult.getImageLocation());
        String sdkModelResult = adQualityResult.getSdkModelResult();
        if (sdkModelResult == null) {
            sdkModelResult = "";
        }
        contentValues.put("sdk_model_result", sdkModelResult);
        contentValues.put("beacon_url", adQualityResult.getBeaconUrl());
        contentValues.put("extras", adQualityResult.getExtras());
        return contentValues;
    }

    public final void a(AdQualityResult adQualityResult) {
        C8255OooO0o0.OooOOO0(adQualityResult, "result");
        Log.i("AdQualityDao", "queueing");
        a((Object) adQualityResult);
        C5760c0 c0Var = this.f4490b;
        if (c0Var != null) {
            Log.i("AdQualityDao", "sending callback - queued");
            Log.i("AdQualityBeaconExecutor", "item update callback received");
            if (c0Var.c.get()) {
                Log.i("AdQualityBeaconExecutor", "resume executor");
                c0Var.c.set(false);
                C5730a0 a0Var = new C5730a0(c0Var);
                ScheduledExecutorService scheduledExecutorService = C5790e0.a;
                C5790e0.a(new C5759c(a0Var));
            }
        }
    }
}
