package oOOO0O0O.oOOOOooO;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9325OooO0o0;
import oOOO0O0O.oOOOOoo.C9357Oooo0o;
import oOOO0O0O.oOOOOoo.o0000;

public final class o0000O implements Oooo000 {
    private static final SimpleDateFormat HOURS_MINUTES_FORMAT = new SimpleDateFormat("mm:ss", Locale.ENGLISH);
    private static final long HOUR_IN_MILLIS = TimeUnit.HOURS.toMillis(1);
    private final Object lock = new Object();
    private final C9357Oooo0o memoryCache;
    private final C9486OooOoo0 requestMigrator;
    private final C9325OooO0o0 storage;

    public o0000O(C9325OooO0o0 oooO0o0, C9486OooOoo0 oooOoo0, C9357Oooo0o oooo0o) {
        this.storage = oooO0o0;
        this.requestMigrator = oooOoo0;
        this.memoryCache = oooo0o;
    }

    public static ArrayList BsUTWEAMAI(ArrayList arrayList, List list) {
        HashMap hashMap = new HashMap(list.size() + arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C9482OooOoO oooOoO = (C9482OooOoO) it2.next();
            hashMap.put(oooOoO.HISPj7KHQ7(), oooOoO);
        }
        Iterator it3 = list.iterator();
        if (!it3.hasNext()) {
            return new ArrayList(hashMap.values());
        }
        C2371HISPj7KHQ7.OooOo00(it3.next());
        throw null;
    }

    public final void DxDJysLV5r(List list) {
        synchronized (this.lock) {
            eyd3OXAZgV(BsUTWEAMAI(HISPj7KHQ7(), list));
        }
    }

    public final ArrayList HISPj7KHQ7() {
        C9484OooOoOO oooOoOO;
        C9357Oooo0o oooo0o = this.memoryCache;
        Object obj = Boolean.FALSE;
        Object HISPj7KHQ7 = ((o0000) oooo0o).HISPj7KHQ7("zendesk_request_storage_memory_cache_migrated_flag");
        if (HISPj7KHQ7 != null) {
            obj = HISPj7KHQ7;
        }
        if (!((Boolean) obj).booleanValue()) {
            List Wja3o2vx62 = ((OooOOO) this.requestMigrator).Wja3o2vx62();
            if (C7546HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx62)) {
                eyd3OXAZgV(Wja3o2vx62);
                ((OooOOO) this.requestMigrator).HISPj7KHQ7();
                ((o0000) this.memoryCache).Wja3o2vx62(Boolean.TRUE, "zendesk_request_storage_memory_cache_migrated_flag");
            }
        }
        synchronized (this.lock) {
            oooOoOO = (C9484OooOoOO) this.storage.DxDJysLV5r(C9484OooOoOO.class, "zendesk_request_storage_request_data_list");
        }
        return oooOoOO != null ? oooOoOO.HISPj7KHQ7 : new ArrayList(0);
    }

    public final boolean Wja3o2vx62() {
        String eyd3OXAZgV;
        synchronized (this.lock) {
            eyd3OXAZgV = this.storage.eyd3OXAZgV("zendesk_request_storage_requests_data_cache_time");
        }
        long parseLong = eyd3OXAZgV == null ? 0 : Long.parseLong(eyd3OXAZgV);
        boolean z = Math.abs(System.currentTimeMillis() - parseLong) > HOUR_IN_MILLIS;
        if (!z) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskRequestStorage", "Returning Read Requests from cache. Cached Read Requests will expire in %s", HOURS_MINUTES_FORMAT.format(Long.valueOf(parseLong)));
        }
        return z;
    }

    public final void eyd3OXAZgV(List list) {
        if (list != null) {
            synchronized (this.lock) {
                this.storage.Wja3o2vx62(new C9484OooOoOO(list), "zendesk_request_storage_request_data_list");
                this.storage.HISPj7KHQ7("zendesk_request_storage_requests_data_cache_time", Long.toString(System.currentTimeMillis()));
            }
        }
    }
}
