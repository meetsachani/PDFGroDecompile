package com.bytedance.sdk.openadsdk.HO;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

public class vDE {
    private final String Eq;
    private SharedPreferences Is;
    private final Context vDE;

    public vDE(Context context, String str) {
        this.vDE = context;
        this.Eq = str;
    }

    private SharedPreferences vDE() {
        Context context;
        SharedPreferences sharedPreferences = this.Is;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.Eq) || (context = this.vDE) == null) {
            return null;
        }
        try {
            this.Is = context.getSharedPreferences(this.Eq, 0);
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
        return this.Is;
    }

    public void Is(JSONObject jSONObject) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                SharedPreferences.Editor edit = vDE2.edit();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof Integer) {
                            edit.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            edit.putLong(next, ((Long) obj).longValue());
                        } else if (obj instanceof String) {
                            edit.putString(next, (String) obj);
                        } else if (obj instanceof Boolean) {
                            edit.putBoolean(next, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Float) {
                            edit.putFloat(next, ((Float) obj).floatValue());
                        } else if (obj instanceof Double) {
                            Double d = (Double) obj;
                            d.doubleValue();
                            edit.putFloat(next, d.floatValue());
                        }
                    }
                }
                edit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public long vDE(String str, long j) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                if (vDE2.contains(str)) {
                    return vDE2.getLong(str, j);
                }
            }
            return j;
        } catch (Throwable th) {
            Log.i("SPUnit", this.Eq + th.getMessage());
            return j;
        }
    }

    public void Is(String str, long j) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                SharedPreferences.Editor edit = vDE2.edit();
                edit.putLong(str, j);
                edit.apply();
            }
        } catch (Throwable th) {
            Log.e("SPUnit", th.getMessage());
        }
    }

    public int Is(String str, int i) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                if (vDE2.contains(str)) {
                    return vDE2.getInt(str, i);
                }
            }
            return i;
        } catch (Throwable th) {
            Log.i("SPUnit", this.Eq + th.getMessage());
            return i;
        }
    }

    public String Is(String str, String str2) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                if (vDE2.contains(str)) {
                    return vDE2.getString(str, str2);
                }
            }
            return str2;
        } catch (Throwable th) {
            Log.i("SPUnit", this.Eq + th.getMessage());
            return str2;
        }
    }

    public boolean Is(String str, boolean z) {
        try {
            SharedPreferences vDE2 = vDE();
            if (vDE2 != null) {
                if (vDE2.contains(str)) {
                    return vDE2.getBoolean(str, z);
                }
            }
            return z;
        } catch (Throwable th) {
            Log.i("SPUnit", this.Eq + th.getMessage());
            return z;
        }
    }

    public void Is() {
        SharedPreferences vDE2 = vDE();
        if (vDE2 != null) {
            SharedPreferences.Editor edit = vDE2.edit();
            edit.clear();
            edit.commit();
        }
    }
}
