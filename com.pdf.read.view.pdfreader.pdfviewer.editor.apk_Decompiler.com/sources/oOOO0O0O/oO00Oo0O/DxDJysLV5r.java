package oOOO0O0O.oO00Oo0o;

import android.content.Context;
import java.util.UUID;
import oOOO0O0O.oO00Oo0.eyd3OXAZgV;
import org.json.JSONObject;

public abstract class DxDJysLV5r {
    private static final String TAG = "oOOO0O0O.oO00Oo0o.DxDJysLV5r";
    private static final eyd3OXAZgV logger = new eyd3OXAZgV(DxDJysLV5r.class.getName(), eyd3OXAZgV.Wja3o2vx62());

    public static JSONObject HISPj7KHQ7(Long l) {
        try {
            return new JSONObject().put("ts", l);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static String Wja3o2vx62(Context context, boolean z) {
        C7343Wja3o2vx62 wja3o2vx62 = new C7343Wja3o2vx62(context);
        String HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        if (HISPj7KHQ7 != null && !z) {
            return HISPj7KHQ7;
        }
        String uuid = UUID.randomUUID().toString();
        wja3o2vx62.Wja3o2vx62(uuid);
        logger.Wja3o2vx62("AnonymousId reset to ".concat(uuid), new Object[0]);
        return uuid;
    }
}
