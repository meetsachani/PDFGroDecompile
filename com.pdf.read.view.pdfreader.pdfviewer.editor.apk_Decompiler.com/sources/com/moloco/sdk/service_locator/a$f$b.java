package com.moloco.sdk.service_locator;

import android.content.Context;
import android.content.SharedPreferences;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.services.init.SJowARcXwM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import org.jetbrains.annotations.NotNull;

public final class a$f$b extends Lambda implements Function0<SJowARcXwM> {
    public static final a$f$b a = new a$f$b();

    public a$f$b() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final SJowARcXwM invoke() {
        SharedPreferences sharedPreferences = DxDJysLV5r.eyd3OXAZgV((Context) null).getSharedPreferences("moloco_sdk_init_cache", 0);
        C8255OooO0o0.OooOO0o(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        eyd3OXAZgV Wja3o2vx62 = C8374OooOooO.Wja3o2vx62();
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        return new SJowARcXwM((com.moloco.sdk.internal.services.init.eyd3OXAZgV) R7N8DF4OVS.DxDJysLV5r.getValue(), new com.moloco.sdk.internal.services.init.DxDJysLV5r(sharedPreferences, Wja3o2vx62), C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62().plus(OooO0O0.HISPj7KHQ7())));
    }
}
