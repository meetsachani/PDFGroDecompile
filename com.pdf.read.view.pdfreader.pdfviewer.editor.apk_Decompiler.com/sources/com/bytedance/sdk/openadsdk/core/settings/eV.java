package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.ySz;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public interface eV {
    public static final vDE<JSONObject> Is = new vDE<JSONObject>() {
        /* renamed from: Is */
        public JSONObject vDE(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                ySz.Is("ISettingsDataRepository", "", e);
                return null;
            }
        }
    };
    public static final vDE<Set<String>> vDE = new vDE<Set<String>>() {
        /* renamed from: Is */
        public Set<String> vDE(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArray.getString(i));
                }
            } catch (Exception e) {
                ySz.Is("ISettingsDataRepository", "", e);
            }
            return hashSet;
        }
    };

    public interface Is {
        Is Is(String str);

        Is Is(String str, float f);

        Is Is(String str, int i);

        Is Is(String str, long j);

        Is Is(String str, String str2);

        Is Is(String str, boolean z);

        void Is();
    }

    public interface vDE<T> {
        T vDE(String str);
    }

    void Is(JSONObject jSONObject);
}
