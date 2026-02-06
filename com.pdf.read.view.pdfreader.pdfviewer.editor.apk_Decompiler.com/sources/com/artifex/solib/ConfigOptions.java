package com.artifex.solib;

import android.util.Log;
import android.view.View;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class ConfigOptions {
    private static ConfigOptions C;
    private boolean A = false;
    private boolean B = false;
    public a a;

    /* renamed from: b  reason: collision with root package name */
    private String f3641b = "ConfigOptions";
    private boolean c = true;
    private boolean d = true;
    private boolean e = true;
    private boolean f = true;
    private boolean g = true;
    private boolean h = true;
    private boolean i = true;
    private boolean j = true;
    private boolean k = true;
    private boolean l = true;
    private boolean m = true;
    private boolean n = true;
    private boolean o = true;
    private boolean p = true;
    private boolean q = false;
    private boolean r = true;
    private boolean s = true;
    private boolean t = false;
    private int u = 30;
    private boolean v = true;
    private boolean w = false;
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;

    public interface a {
        void a(View view);
    }

    private ConfigOptions() {
    }

    public static ConfigOptions a() {
        if (C == null) {
            synchronized (ConfigOptions.class) {
                try {
                    C = new ConfigOptions();
                } catch (Throwable th) {
                    Class<ConfigOptions> cls = ConfigOptions.class;
                    throw th;
                }
            }
        }
        return C;
    }

    public boolean A() {
        return this.B;
    }

    public void b(boolean z2) {
        this.g = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mSaveAsEnabled set to "), this.g);
    }

    public void c(boolean z2) {
        this.h = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mSaveAsPdfEnabled set to "), this.h);
    }

    public void d(boolean z2) {
        this.i = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mOpenInEnabled set to "), this.i);
    }

    public void e(boolean z2) {
        this.j = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("OpenPdfInEnabled set to "), this.j);
    }

    public void f(boolean z2) {
        this.k = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mShareEnabled set to "), this.k);
    }

    public void g(boolean z2) {
        this.l = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mExtClipboardInEnabled set to "), this.l);
    }

    public void h(boolean z2) {
        this.m = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mExtClipboardOutEnabled set to "), this.m);
    }

    public void i(boolean z2) {
        this.n = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mImageInsertEnabled set to "), this.n);
    }

    public void j(boolean z2) {
        this.o = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mPhotoInsertEnabled set to "), this.o);
    }

    public void k(boolean z2) {
        this.p = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mPrintingEnabled set to "), this.p);
    }

    public void l(boolean z2) {
        this.q = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mSecurePrintingEnabled set to "), this.q);
    }

    public void m(boolean z2) {
        this.r = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mLaunchUrlEnabled set to "), this.r);
    }

    public void n(boolean z2) {
        this.v = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mSaveEnabled set to "), this.v);
    }

    public void o(boolean z2) {
        this.w = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mSaveEnabled set to "), this.w);
    }

    public void p(boolean z2) {
        this.d = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mUsePersistentFileState set to "), this.d);
    }

    public void q(boolean z2) {
        this.e = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mAllowAutoOpen set to "), this.e);
    }

    public void r(boolean z2) {
        this.s = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mDocAuthEntryEnabled set to "), this.s);
    }

    public void s(boolean z2) {
        this.t = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mAppAuthEnabled set to "), this.t);
    }

    public void t(boolean z2) {
        this.x = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mTrackChangesFeatureEnabled set to "), this.x);
    }

    public void u(boolean z2) {
        this.y = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mFormFillingEnabled set to "), this.y);
    }

    public int v() {
        return this.u;
    }

    public void w(boolean z2) {
        this.A = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mRedactionsEnabled set to "), this.A);
    }

    public void x(boolean z2) {
        this.B = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mFullscreenEnabled set to "), this.B);
    }

    public boolean y() {
        return this.z;
    }

    public boolean z() {
        return this.A;
    }

    public void a(int i2) {
        this.u = i2;
        String str = this.f3641b;
        Log.i(str, "mAppAuthTimeout set to " + String.valueOf(this.u));
    }

    public void v(boolean z2) {
        this.z = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mFormSigningFeatureEnabled set to "), this.z);
    }

    public void a(boolean z2) {
        this.f = z2;
        C0810OooO0o.OooOOo(this.f3641b, new StringBuilder("mEditingEnabled set to "), this.f);
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.f;
    }

    public boolean d() {
        return this.g;
    }

    public boolean e() {
        return this.h;
    }

    public boolean f() {
        return this.i;
    }

    public boolean g() {
        return this.j;
    }

    public boolean h() {
        return this.k;
    }

    public boolean i() {
        return this.l;
    }

    public boolean j() {
        return this.m;
    }

    public boolean k() {
        return this.n;
    }

    public boolean l() {
        return this.o;
    }

    public boolean m() {
        return this.p;
    }

    public boolean n() {
        return this.q;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.v;
    }

    public boolean q() {
        return this.w;
    }

    public boolean r() {
        return this.d;
    }

    public boolean s() {
        return this.e;
    }

    public boolean t() {
        return this.s;
    }

    public boolean u() {
        return this.t;
    }

    public boolean w() {
        return this.x;
    }

    public boolean x() {
        return this.y;
    }
}
