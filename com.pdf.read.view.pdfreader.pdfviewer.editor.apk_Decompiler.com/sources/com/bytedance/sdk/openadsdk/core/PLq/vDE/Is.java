package com.bytedance.sdk.openadsdk.core.PLq.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import org.json.JSONException;
import org.json.JSONObject;

public class Is extends Eq implements Comparable<Is> {
    public long Is;

    /* renamed from: com.bytedance.sdk.openadsdk.core.PLq.vDE.Is$Is  reason: collision with other inner class name */
    public static class C0077Is {
        private boolean EM = false;
        private Eq.C0076Eq Eq = Eq.C0076Eq.TRACKING_URL;
        private final String Is;
        private final long vDE;

        public C0077Is(String str, long j) {
            this.Is = str;
            this.vDE = j;
        }

        public Is Is() {
            return new Is(this.vDE, this.Is, this.Eq, Boolean.valueOf(this.EM));
        }
    }

    public Is(long j, String str, Eq.C0076Eq eq, Boolean bool) {
        super(str, eq, bool);
        this.Is = j;
    }

    public static int Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            try {
                return (int) ((Float.parseFloat(split[2]) * 1000.0f) + ((float) ((Integer.parseInt(split[1]) * 60000) + (Integer.parseInt(split[0]) * 3600000))));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public boolean Is(long j) {
        return this.Is <= j && !eV();
    }

    /* renamed from: Is */
    public int compareTo(Is is) {
        if (is == null) {
            return 1;
        }
        long j = this.Is;
        long j2 = is.Is;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }

    public JSONObject Is() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", Eq());
        jSONObject.put("trackingMilliseconds", this.Is);
        return jSONObject;
    }
}
