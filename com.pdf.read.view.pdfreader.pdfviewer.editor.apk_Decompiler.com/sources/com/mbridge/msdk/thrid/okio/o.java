package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

final class o {
    final byte[] a;

    /* renamed from: b  reason: collision with root package name */
    int f5999b;
    int c;
    boolean d;
    boolean e;
    o f;
    o g;

    public o() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final o a(o oVar) {
        oVar.g = this;
        oVar.f = this.f;
        this.f.g = oVar;
        this.f = oVar;
        return oVar;
    }

    @Nullable
    public final o b() {
        o oVar = this.f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.g;
        oVar3.f = oVar;
        this.f.g = oVar3;
        this.f = null;
        this.g = null;
        return oVar2;
    }

    public final o c() {
        this.d = true;
        return new o(this.a, this.f5999b, this.c, true, false);
    }

    public o(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.f5999b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final o a(int i) {
        o oVar;
        if (i <= 0 || i > this.c - this.f5999b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            oVar = c();
        } else {
            oVar = p.a();
            System.arraycopy(this.a, this.f5999b, oVar.a, 0, i);
        }
        oVar.c = oVar.f5999b + i;
        this.f5999b += i;
        this.g.a(oVar);
        return oVar;
    }

    public final void a() {
        o oVar = this.g;
        if (oVar == this) {
            throw new IllegalStateException();
        } else if (oVar.e) {
            int i = this.c - this.f5999b;
            if (i <= (8192 - oVar.c) + (oVar.d ? 0 : oVar.f5999b)) {
                a(oVar, i);
                b();
                p.a(this);
            }
        }
    }

    public final void a(o oVar, int i) {
        if (oVar.e) {
            int i2 = oVar.c;
            int i3 = i2 + i;
            if (i3 > 8192) {
                if (!oVar.d) {
                    int i4 = oVar.f5999b;
                    if (i3 - i4 <= 8192) {
                        byte[] bArr = oVar.a;
                        System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
                        oVar.c -= oVar.f5999b;
                        oVar.f5999b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.a, this.f5999b, oVar.a, oVar.c, i);
            oVar.c += i;
            this.f5999b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
