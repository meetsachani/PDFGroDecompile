package oOOO0O0O.oOOOOoo;

import android.content.Context;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;
import oOOO0O0O.oOo000Oo.C9736BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOoo.o000Oo0O  reason: case insensitive filesystem */
public final class C9416o000Oo0O implements C9367OoooOOo, C9373OooooO0 {
    /* access modifiers changed from: private */
    public final C9384cWbN6pumKk actionHandlerRegistry;
    private final String applicationId;
    private final Context context;
    /* access modifiers changed from: private */
    public final C9347OooOoo0 coreSettingsStorage;
    /* access modifiers changed from: private */
    public final C9369OoooOoO serializer;
    private final C9368OoooOo0 settingsService;
    /* access modifiers changed from: private */
    public final C9374OooooOO settingsStorage;
    private final C9390o00000oo zendeskLocaleConverter;

    public C9416o000Oo0O(C9368OoooOo0 ooooOo0, C9374OooooOO oooooOO, C9347OooOoo0 oooOoo0, C9384cWbN6pumKk cwbn6pumkk, C9369OoooOoO ooooOoO, C9390o00000oo o00000oo, String str, Context context2) {
        this.settingsService = ooooOo0;
        this.settingsStorage = oooooOO;
        this.coreSettingsStorage = oooOoo0;
        this.actionHandlerRegistry = cwbn6pumkk;
        this.serializer = ooooOoO;
        this.zendeskLocaleConverter = o00000oo;
        this.applicationId = str;
        this.context = context2;
    }

    public final C9345OooOoOO BsUTWEAMAI(Map map) {
        C9345OooOoOO oooOoOO = (C9345OooOoOO) this.serializer.HISPj7KHQ7(C9345OooOoOO.class, map == null ? null : (JsonElement) map.get("core"));
        return oooOoOO != null ? oooOoOO : o00000OO.Wja3o2vx62;
    }

    public final C9345OooOoOO R7N8DF4OVS() {
        HashMap hashMap;
        if (((C9417o000Oo0o) this.settingsStorage).HISPj7KHQ7(TimeUnit.HOURS)) {
            return ((o00000OO) this.coreSettingsStorage).Wja3o2vx62();
        }
        Locale HISPj7KHQ7 = C9349OooOooo.HISPj7KHQ7(this.context);
        try {
            C9368OoooOo0 ooooOo0 = this.settingsService;
            this.zendeskLocaleConverter.getClass();
            C9290Oooo0oO execute = ooooOo0.HISPj7KHQ7(C9390o00000oo.HISPj7KHQ7(HISPj7KHQ7), this.applicationId).execute();
            hashMap = execute.HISPj7KHQ7() != null ? new HashMap((Map) execute.HISPj7KHQ7()) : new HashMap(0);
        } catch (IOException unused) {
            C7543eyd3OXAZgV.DxDJysLV5r("ZendeskSdkSettingsProvi", "Settings retrieval failed, returning empty map.", new Object[0]);
            hashMap = new HashMap(0);
        }
        if (hashMap.isEmpty()) {
            return new C9345OooOoOO(new Date(0));
        }
        ((C9449o00o0O) this.actionHandlerRegistry).DxDJysLV5r(hashMap);
        ((C9417o000Oo0o) this.settingsStorage).BsUTWEAMAI(hashMap);
        return BsUTWEAMAI(hashMap);
    }

    public final void cWbN6pumKk(String str, Class cls, C9741cWbN6pumKk cwbn6pumkk) {
        if (((C9417o000Oo0o) this.settingsStorage).HISPj7KHQ7(TimeUnit.HOURS)) {
            cwbn6pumkk.Wja3o2vx62(new C9372Ooooo0o(((o00000OO) this.coreSettingsStorage).Wja3o2vx62(), (C9371Ooooo00) ((C9417o000Oo0o) this.settingsStorage).eyd3OXAZgV(cls, str)));
            return;
        }
        Locale HISPj7KHQ7 = C9349OooOooo.HISPj7KHQ7(this.context);
        C9736BsUTWEAMAI bsUTWEAMAI = new C9736BsUTWEAMAI(new C9415o000Oo00(this, cwbn6pumkk, str, cls));
        this.zendeskLocaleConverter.getClass();
        this.settingsService.HISPj7KHQ7(C9390o00000oo.HISPj7KHQ7(HISPj7KHQ7), this.applicationId).Oooo000(bsUTWEAMAI);
    }
}
