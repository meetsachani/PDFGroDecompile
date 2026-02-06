package oOOO0O0O.oOOOOooO;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;

public final class OooOOO implements C9486OooOoo0 {
    private SharedPreferences legacyRequestStorage;

    public OooOOO(SharedPreferences sharedPreferences) {
        this.legacyRequestStorage = sharedPreferences;
    }

    public final void HISPj7KHQ7() {
        this.legacyRequestStorage.edit().clear().apply();
    }

    public final List Wja3o2vx62() {
        List eyd3OXAZgV;
        String string = this.legacyRequestStorage.getString("stored_requests", (String) null);
        if (C7545DxDJysLV5r.eyd3OXAZgV(string)) {
            return Collections.emptyList();
        }
        C7543eyd3OXAZgV.Wja3o2vx62("LegacyRequestMigrator", "Migrating legacy request IDs.", new Object[0]);
        if (C7545DxDJysLV5r.HISPj7KHQ7(string)) {
            String[] split = string.split(",");
            ArrayList arrayList = new ArrayList();
            for (String str : split) {
                if (C7545DxDJysLV5r.HISPj7KHQ7(str)) {
                    arrayList.add(str);
                }
            }
            eyd3OXAZgV = C7546HISPj7KHQ7.eyd3OXAZgV(arrayList);
        } else {
            eyd3OXAZgV = C7546HISPj7KHQ7.eyd3OXAZgV(new ArrayList(0));
        }
        List<String> unmodifiableList = Collections.unmodifiableList(eyd3OXAZgV);
        ArrayList arrayList2 = new ArrayList(unmodifiableList.size());
        for (String str2 : unmodifiableList) {
            Locale locale = Locale.US;
            int i = this.legacyRequestStorage.getInt(C0810OooO0o.OooO0o("request-id-cc-", str2), -1);
            arrayList2.add(i > -1 ? new C9482OooOoO(str2, i) : new C9482OooOoO(str2, 0));
        }
        return arrayList2;
    }
}
