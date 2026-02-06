package com.ironsource;

import com.facebook.internal.ServerProtocol;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class vw implements yc {
    @NotNull
    private final gq a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5305b;

    public vw(@NotNull gq gqVar, @NotNull String str) {
        C8255OooO0o0.OooOOO0(gqVar, "folderRootUrl");
        C8255OooO0o0.OooOOO0(str, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
        this.a = gqVar;
        this.f5305b = str;
    }

    @NotNull
    public final String a() {
        return this.f5305b;
    }

    @NotNull
    public String value() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.a());
        sb.append("/versions/");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f5305b, "/mobileController.html");
    }
}
