package oOOO0O0O.o00OoOOo;

import com.facebook.appevents.UserDataStore;
import java.util.Locale;
import oOOO0O0O.o00Ooo0O.C2619HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o00OoOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2509HISPj7KHQ7 implements C2619HISPj7KHQ7 {
    private final C2628Wja3o2vx62 db;

    public C2509HISPj7KHQ7(C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        this.db = wja3o2vx62;
    }

    public final C2628Wja3o2vx62 Wja3o2vx62() {
        return this.db;
    }

    public final void close() {
        this.db.close();
    }

    /* renamed from: eyd3OXAZgV */
    public final C2511SJowARcXwM o0000(String str) {
        C8255OooO0o0.OooOOO0(str, "sql");
        C2628Wja3o2vx62 wja3o2vx62 = this.db;
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        String obj = OooOO0.o0000ooO(str).toString();
        if (obj.length() >= 3) {
            String substring = obj.substring(0, 3);
            C8255OooO0o0.OooOO0o(substring, "substring(...)");
            String upperCase = substring.toUpperCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(upperCase, "toUpperCase(...)");
            int hashCode = upperCase.hashCode();
            if (hashCode == 79487 ? upperCase.equals("PRA") : !(hashCode == 81978 ? !upperCase.equals("SEL") : !(hashCode == 85954 && upperCase.equals("WIT")))) {
                return new C2510R7N8DF4OVS(wja3o2vx62, str);
            }
        }
        return new C2513cWbN6pumKk(wja3o2vx62, str);
    }
}
