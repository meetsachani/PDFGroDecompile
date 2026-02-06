package com.inmobi.media;

import com.ironsource.sv;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Sa implements C6052w {
    public final /* synthetic */ Ya a;

    public Sa(Ya ya) {
        this.a = ya;
    }

    public final void a() {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onAdScreenDisplayFailed");
        }
        this.a.getListener().c();
    }

    public final void b(Object obj) {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, sv.m);
        }
        if ("Default".equals(this.a.getViewState())) {
            this.a.setAndUpdateViewState(C8024DxDJysLV5r.o0000oO0);
        }
        this.a.w();
    }

    public final void a(Object obj) {
        C5810f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$cp(...)");
            ((C5825g5) f5Var).a(str, "onAdScreenDisplayed");
        }
        Ya ya = this.a;
        if (ya.f4447b == 0) {
            ya.G = false;
        }
        ya.getListener().e(this.a);
    }
}
