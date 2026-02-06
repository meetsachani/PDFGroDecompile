package oOOO0O0O.o00ooO0O;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooO0O.OooOO0o  reason: case insensitive filesystem */
public final class C3339OooOO0o {
    private final List zza;

    public C3339OooOO0o(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new OooOO0O(optJSONObject));
                }
            }
        }
        this.zza = arrayList;
    }

    public final List HISPj7KHQ7() {
        return this.zza;
    }
}
