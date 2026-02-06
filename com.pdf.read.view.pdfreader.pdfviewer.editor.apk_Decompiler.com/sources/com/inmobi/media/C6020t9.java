package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: com.inmobi.media.t9  reason: case insensitive filesystem */
public final class C6020t9 {
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4571b;
    public final String c;
    public final boolean d;
    public final SignalsConfig.NovatiqConfig e;

    public C6020t9(Context context, C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.a = context;
        this.f4571b = f5Var;
        String str = "";
        this.c = str;
        LinkedHashMap linkedHashMap = K2.a;
        String str2 = null;
        SignalsConfig.NovatiqConfig novatiqConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", (J2) null)).getNovatiqConfig();
        this.e = novatiqConfig;
        if (novatiqConfig.isNovatiqEnabled()) {
            Object systemService = context.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            str2 = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : str2;
            str = str2 != null ? str2 : str;
            List<String> carrierNames = novatiqConfig.getCarrierNames();
            if (!(carrierNames instanceof Collection) || !carrierNames.isEmpty()) {
                for (String o0Oo0oo : carrierNames) {
                    if (OooOO0.o0Oo0oo(str, o0Oo0oo, true)) {
                        try {
                            Context context2 = this.a;
                            C8255OooO0o0.OooOOO0(context2, "context");
                            String obj = context2.getPackageManager().getApplicationLabel(context2.getApplicationInfo()).toString();
                            String str3 = C8337OooOOo0.o00oO0O(obj, ' ', '_') + "_app";
                            this.d = true;
                            StringBuilder sb = new StringBuilder();
                            Random random = new Random();
                            for (int i = 0; i < 40; i++) {
                                char charAt = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(i);
                                if (charAt == 'x') {
                                    sb.append(Character.forDigit(random.nextInt(16), 16));
                                } else {
                                    sb.append(charAt);
                                }
                            }
                            String sb2 = sb.toString();
                            C8255OooO0o0.OooOO0o(sb2, "toString(...)");
                            this.c = sb2;
                            new C6048v9(new C6034u9(sb2, str3, this.e), this.f4571b).a((Function1) new C6006s9(this));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }
        }
        C5810f5 f5Var2 = this.f4571b;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("NovatiqDataHandler", "Novatiq disabled.. skipping");
        }
    }
}
