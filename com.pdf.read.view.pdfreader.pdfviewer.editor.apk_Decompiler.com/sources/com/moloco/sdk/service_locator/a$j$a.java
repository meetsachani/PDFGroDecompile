package com.moloco.sdk.service_locator;

import android.content.Context;
import android.content.SharedPreferences;
import com.moloco.sdk.internal.services.SJowARcXwM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$j$a extends Lambda implements Function0<SJowARcXwM> {
    public static final a$j$a a = new a$j$a();

    public a$j$a() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final SJowARcXwM invoke() {
        SharedPreferences sharedPreferences = DxDJysLV5r.eyd3OXAZgV((Context) null).getSharedPreferences("moloco_sdk_preferences", 0);
        C8255OooO0o0.OooOO0o(sharedPreferences, "sharedPreferences");
        return new SJowARcXwM(sharedPreferences);
    }
}
