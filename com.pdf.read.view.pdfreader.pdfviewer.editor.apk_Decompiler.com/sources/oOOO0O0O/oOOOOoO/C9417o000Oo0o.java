package oOOO0O0O.oOOOOoo;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.o000Oo0o  reason: case insensitive filesystem */
public final class C9417o000Oo0o implements C9374OooooOO {
    private final C9325OooO0o0 settingsStorage;

    public C9417o000Oo0o(C9325OooO0o0 oooO0o0) {
        this.settingsStorage = oooO0o0;
    }

    public final void BsUTWEAMAI(Map map) {
        synchronized (this.settingsStorage) {
            try {
                this.settingsStorage.Wja3o2vx62(Long.valueOf(System.currentTimeMillis()), "last_settings_update");
                for (Map.Entry entry : map.entrySet()) {
                    this.settingsStorage.Wja3o2vx62(entry.getValue(), (String) entry.getKey());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean DxDJysLV5r() {
        boolean HISPj7KHQ7;
        synchronized (this.settingsStorage) {
            HISPj7KHQ7 = C7545DxDJysLV5r.HISPj7KHQ7(this.settingsStorage.eyd3OXAZgV("last_settings_update"));
        }
        return HISPj7KHQ7;
    }

    public final boolean HISPj7KHQ7(TimeUnit timeUnit) {
        Long l;
        synchronized (this.settingsStorage) {
            l = (Long) this.settingsStorage.DxDJysLV5r(Long.class, "last_settings_update");
        }
        if (!(l == null || l.longValue() == -1)) {
            if (System.currentTimeMillis() - l.longValue() < TimeUnit.MILLISECONDS.convert(1, timeUnit)) {
                return true;
            }
        }
        return false;
    }

    public final void Wja3o2vx62() {
        synchronized (this.settingsStorage) {
            this.settingsStorage.clear();
        }
    }

    public final Object eyd3OXAZgV(Class cls, String str) {
        Object DxDJysLV5r;
        synchronized (this.settingsStorage) {
            DxDJysLV5r = this.settingsStorage.DxDJysLV5r(cls, str);
        }
        return DxDJysLV5r;
    }
}
