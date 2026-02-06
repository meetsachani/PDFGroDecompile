package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class kq extends u7 {
    @NotNull
    public static final kq P;

    public static final class a {
        public final void a() {
            new hk().b(ContextProvider.getInstance().getApplicationContext());
            kq.P.a(new zb(ac.INIT_DEFERRED_DATA, new vi().a()));
        }
    }

    static {
        kq kqVar = new kq();
        P = kqVar;
        kqVar.H = "outcome";
        kqVar.G = 0;
        kqVar.I = IronSourceConstants.PIXEL_EVENT_TYPE;
        kqVar.e();
    }

    private kq() {
    }

    public void a(@Nullable ArrayList<zb> arrayList) {
    }

    public int c(@Nullable zb zbVar) {
        return 1;
    }

    public void d() {
    }

    @NotNull
    public String e(int i) {
        return "";
    }

    public void f(@Nullable zb zbVar) {
    }

    public boolean g(@Nullable zb zbVar) {
        return false;
    }

    public boolean h(@Nullable zb zbVar) {
        return false;
    }

    public boolean j(@Nullable zb zbVar) {
        return false;
    }

    public boolean d(@Nullable zb zbVar) {
        return true;
    }
}
