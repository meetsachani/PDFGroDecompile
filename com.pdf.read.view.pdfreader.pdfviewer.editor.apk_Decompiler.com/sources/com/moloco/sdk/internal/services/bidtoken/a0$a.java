package com.moloco.sdk.internal.services.bidtoken;

import android.os.Build;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.http.a$a;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.service_locator.BsUTWEAMAI;
import io.ktor.client.HISPj7KHQ7;
import io.ktor.client.eyd3OXAZgV;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import org.jetbrains.annotations.NotNull;

public final class a0$a extends Lambda implements Function0<OooOO0> {
    public static final a0$a a = new a0$a();

    public a0$a() {
        super(0);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, com.moloco.sdk.internal.services.bidtoken.SJowARcXwM] */
    /* JADX WARNING: type inference failed for: r4v10, types: [java.lang.Object, com.moloco.sdk.internal.services.OooO0o] */
    @NotNull
    /* renamed from: a */
    public final OooOO0 invoke() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenService", "Creating BidTokenService instance", (Throwable) null, false, 12, (Object) null);
        HISPj7KHQ7 HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(new a$a(BsUTWEAMAI.HISPj7KHQ7().HISPj7KHQ7(), BsUTWEAMAI.Wja3o2vx62().HISPj7KHQ7()));
        ? obj = new Object();
        String language = Locale.getDefault().getLanguage();
        C8255OooO0o0.OooOO0o(language, "getDefault().language");
        String str = Build.VERSION.RELEASE;
        C8255OooO0o0.OooOO0o(str, "RELEASE");
        String str2 = Build.MANUFACTURER;
        String str3 = str2 == null ? "" : str2;
        String str4 = Build.MODEL;
        String str5 = str4 == null ? "" : str4;
        String str6 = Build.HARDWARE;
        return new OooOO0(new Wja3o2vx62(HISPj7KHQ7, obj, new BsUTWEAMAI(language, str, str3, str5, str6 == null ? "" : str6)), C6887OooO0oo.HISPj7KHQ7(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(C8374OooOooO.Wja3o2vx62(), OooO0O0.HISPj7KHQ7())), new OooO(new com.moloco.sdk.acm.db.HISPj7KHQ7(3), new Object()));
    }
}
