package oOOO0O0O.oO00Oo0O;

import android.content.Context;
import android.os.Build;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.MBridgeConstans;
import oOOO0O0O.oO00Oo0.eyd3OXAZgV;
import oOOO0O0O.oO00Oo0o.C7342HISPj7KHQ7;
import oOOO0O0O.oO00Oo0o.DxDJysLV5r;
import org.json.JSONObject;

public abstract class Wja3o2vx62 {
    private static final String TAG = "oOOO0O0O.oO00Oo0O.Wja3o2vx62";
    private static JSONObject basePayloadCache;
    private static JSONObject contextForApiCache;
    private static JSONObject healthBasePayloadCache;

    public static void HISPj7KHQ7() {
        JSONObject jSONObject = healthBasePayloadCache;
        if (jSONObject == null) {
            new JSONObject();
            JSONObject jSONObject2 = contextForApiCache;
            if (jSONObject2 != null) {
                try {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("device");
                    int i = C7342HISPj7KHQ7.HISPj7KHQ7;
                    jSONObject3.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, Build.VERSION.SDK_INT + "");
                    jSONObject3.remove("os_version");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                new JSONObject(contextForApiCache.getJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP).toString());
                int i2 = C7342HISPj7KHQ7.HISPj7KHQ7;
                throw null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            try {
                eyd3OXAZgV.HISPj7KHQ7();
                DxDJysLV5r.HISPj7KHQ7(Long.valueOf(currentTimeMillis));
                throw null;
            } catch (Exception unused) {
                new JSONObject();
                int i3 = eyd3OXAZgV.HISPj7KHQ7;
                int i4 = C7342HISPj7KHQ7.HISPj7KHQ7;
                throw null;
            }
        } else {
            new JSONObject(jSONObject.getJSONObject("device").toString());
            int i5 = eyd3OXAZgV.HISPj7KHQ7;
            DxDJysLV5r.Wja3o2vx62((Context) null, false);
            throw null;
        }
    }
}
