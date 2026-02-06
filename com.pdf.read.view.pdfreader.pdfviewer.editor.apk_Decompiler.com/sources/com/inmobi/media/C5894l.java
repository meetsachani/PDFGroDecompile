package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.l  reason: case insensitive filesystem */
public abstract class C5894l {
    public static String a(C5864j jVar, File file, long j, long j2) {
        C8255OooO0o0.OooOOO0(jVar, "asset");
        C8255OooO0o0.OooOOO0(file, "file");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", jVar.f4515b);
            jSONObject.put("saved_url", Uri.fromFile(file));
            jSONObject.put("size_in_bytes", file.length());
            jSONObject.put("download_started_at", j);
            jSONObject.put("download_ended_at", j2);
        } catch (JSONException e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
        String jSONObject2 = jSONObject.toString();
        C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
        return C8337OooOOo0.o00oO0o(jSONObject2, "\"", "\\\"", false);
    }
}
