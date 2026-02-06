package oOOO0O0O.oOOOOoo;

import android.content.SharedPreferences;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.OooooOo  reason: case insensitive filesystem */
public final class C9375OooooOo implements C9325OooO0o0 {
    private final C9369OoooOoO serializer;
    private final SharedPreferences sharedPreferences;

    public C9375OooooOo(SharedPreferences sharedPreferences2, C9369OoooOoO ooooOoO) {
        this.sharedPreferences = sharedPreferences2;
        this.serializer = ooooOoO;
    }

    public final long BsUTWEAMAI() {
        return this.sharedPreferences.getLong("user_id", 0);
    }

    public final Object DxDJysLV5r(Class cls, String str) {
        return this.serializer.HISPj7KHQ7(cls, eyd3OXAZgV(str));
    }

    public final void HISPj7KHQ7(String str, String str2) {
        if (C7545DxDJysLV5r.HISPj7KHQ7(str)) {
            this.sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    public final void Wja3o2vx62(Object obj, String str) {
        if (C7545DxDJysLV5r.HISPj7KHQ7(str)) {
            HISPj7KHQ7(str, obj != null ? this.serializer.serialize(obj) : null);
        }
    }

    public final void clear() {
        this.sharedPreferences.edit().clear().apply();
    }

    public final String eyd3OXAZgV(String str) {
        return this.sharedPreferences.getString(str, (String) null);
    }

    public final void remove(String str) {
        if (C7545DxDJysLV5r.HISPj7KHQ7(str)) {
            this.sharedPreferences.edit().remove(str).apply();
        }
    }
}
