package com.inmobi.media;

import android.content.ContentValues;
import com.inmobi.commons.core.configs.Config;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final class M2 extends R1 {
    public M2() {
        super("config_db", "(account_id TEXT NOT NULL,config_value TEXT NOT NULL,config_type TEXT NOT NULL,update_ts INTEGER DEFAULT 0,UNIQUE(account_id,config_type))");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("config_value");
        if (asString == null) {
            return null;
        }
        String asString2 = contentValues.getAsString("account_id");
        Long asLong = contentValues.getAsLong("update_ts");
        C2 c2 = Config.Companion;
        String asString3 = contentValues.getAsString("config_type");
        C8255OooO0o0.OooOO0o(asString3, "getAsString(...)");
        JSONObject jSONObject = new JSONObject(asString);
        C8255OooO0o0.OooOO0(asLong);
        long longValue = asLong.longValue();
        c2.getClass();
        return C2.a(asString3, jSONObject, asString2, longValue);
    }

    public final ContentValues b(Object obj) {
        Config config = (Config) obj;
        C8255OooO0o0.OooOOO0(config, "config");
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_id", config.getAccountId$media_release());
        contentValues.put("config_value", config.toJson().toString());
        contentValues.put("config_type", config.getType());
        contentValues.put("update_ts", Long.valueOf(config.getLastUpdateTimeStamp()));
        return contentValues;
    }

    public final boolean b(String str, String str2) {
        boolean z;
        C8255OooO0o0.OooOOO0(str, "type");
        C8255OooO0o0.OooOOO0(str2, "accountId");
        try {
            z = !C6042v3.b(this.a, (String[]) null, "account_id=? AND config_type=?", new String[]{str2, str}, (String) null, (String) null, (String) null, (String) null).isEmpty();
        } catch (Exception unused) {
            z = false;
        }
        return !z;
    }

    public final long a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "type");
        String[] strArr = {str2, str};
        L2 l2 = L2.a;
        C8255OooO0o0.OooOOO0(l2, "transform");
        Object obj = null;
        try {
            List<ContentValues> b2 = C6042v3.b(this.a, (String[]) null, "account_id=? AND config_type=?", strArr, (String) null, (String) null, (String) null, (String) null);
            if (!b2.isEmpty()) {
                obj = l2.invoke(b2.get(0));
            }
        } catch (Exception unused) {
        }
        Long l = (Long) obj;
        if (l != null) {
            return l.longValue();
        }
        return 0;
    }
}
