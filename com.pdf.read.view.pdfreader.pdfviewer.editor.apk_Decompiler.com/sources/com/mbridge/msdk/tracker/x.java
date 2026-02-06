package com.mbridge.msdk.tracker;

import android.util.Log;

public class x {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6040b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final p g;
    public final d h;
    public final w i;
    public final f j;

    public static final class b {
        /* access modifiers changed from: private */
        public int a = 50;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f6041b = 15000;
        /* access modifiers changed from: private */
        public int c = 1;
        /* access modifiers changed from: private */
        public p d;
        /* access modifiers changed from: private */
        public int e = 2;
        /* access modifiers changed from: private */
        public int f = 50;
        /* access modifiers changed from: private */
        public int g = 604800000;
        /* access modifiers changed from: private */
        public d h;
        /* access modifiers changed from: private */
        public w i;
        /* access modifiers changed from: private */
        public f j;

        public b a(int i2, p pVar) {
            this.c = i2;
            this.d = pVar;
            return this;
        }

        public b b(int i2) {
            if (i2 <= 0) {
                this.a = 50;
            } else {
                this.a = i2;
            }
            return this;
        }

        public b c(int i2) {
            if (i2 < 0) {
                this.f6041b = 15000;
            } else {
                this.f6041b = i2;
            }
            return this;
        }

        public b d(int i2) {
            if (i2 < 0) {
                this.f = 50;
            } else {
                this.f = i2;
            }
            return this;
        }

        public b e(int i2) {
            if (i2 <= 0) {
                this.e = 2;
            } else {
                this.e = i2;
            }
            return this;
        }

        public b a(int i2) {
            if (i2 < 0) {
                this.g = 604800000;
            } else {
                this.g = i2;
            }
            return this;
        }

        public b a(d dVar) {
            this.h = dVar;
            return this;
        }

        public b a(w wVar) {
            this.i = wVar;
            return this;
        }

        public b a(f fVar) {
            this.j = fVar;
            return this;
        }

        public x a() {
            if (y.b((Object) this.h) && a.a) {
                Log.e("TrackManager", "decorate can not be null");
            }
            if (y.b((Object) this.i) && a.a) {
                Log.e("TrackManager", "responseHandler can not be null");
            }
            if ((y.b((Object) this.d) || y.b((Object) this.d.b())) && a.a) {
                Log.e("TrackManager", "networkStackConfig or stack can not be null");
            }
            return new x(this);
        }
    }

    private x(b bVar) {
        this.a = bVar.a;
        this.f6040b = bVar.f6041b;
        this.c = bVar.c;
        this.d = bVar.e;
        this.e = bVar.f;
        this.f = bVar.g;
        this.g = bVar.d;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
    }
}
