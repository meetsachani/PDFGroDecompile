package com.artifex.mupdf.fitz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class RectI {
    public int x0;
    public int x1;
    public int y0;
    public int y1;

    public RectI() {
        this.y1 = 0;
        this.x1 = 0;
        this.y0 = 0;
        this.x0 = 0;
    }

    public boolean contains(int i, int i2) {
        return !isEmpty() && i >= this.x0 && i < this.x1 && i2 >= this.y0 && i2 < this.y1;
    }

    public boolean isEmpty() {
        return this.x0 == this.x1 || this.y0 == this.y1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(d9.i.d);
        sb.append(this.x0);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(this.y0);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(this.x1);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return C2371HISPj7KHQ7.OooO0o0(sb, this.y1, d9.i.e);
    }

    public RectI transform(Matrix matrix) {
        int i = this.x0;
        float f = matrix.a;
        float f2 = ((float) i) * f;
        int i2 = this.x1;
        float f3 = ((float) i2) * f;
        if (f2 > f3) {
            float f4 = f3;
            f3 = f2;
            f2 = f4;
        }
        int i3 = this.y0;
        float f5 = matrix.c;
        float f6 = ((float) i3) * f5;
        int i4 = this.y1;
        float f7 = ((float) i4) * f5;
        if (f6 > f7) {
            float f8 = f7;
            f7 = f6;
            f6 = f8;
        }
        float f9 = matrix.e;
        float f10 = matrix.f3615b;
        float f11 = ((float) i) * f10;
        float f12 = ((float) i2) * f10;
        if (f11 > f12) {
            float f13 = f12;
            f12 = f11;
            f11 = f13;
        }
        float f14 = matrix.d;
        float f15 = ((float) i3) * f14;
        float f16 = ((float) i4) * f14;
        if (f15 > f16) {
            float f17 = f16;
            f16 = f15;
            f15 = f17;
        }
        float f18 = matrix.f;
        this.x0 = (int) Math.floor((double) (f6 + f9 + f2));
        this.x1 = (int) Math.ceil((double) (f7 + f9 + f3));
        this.y0 = (int) Math.floor((double) (f15 + f18 + f11));
        this.y1 = (int) Math.ceil((double) (f16 + f18 + f12));
        return this;
    }

    public void union(RectI rectI) {
        int i;
        if (isEmpty()) {
            this.x0 = rectI.x0;
            this.y0 = rectI.y0;
            this.x1 = rectI.x1;
            i = rectI.y1;
        } else {
            int i2 = rectI.x0;
            if (i2 < this.x0) {
                this.x0 = i2;
            }
            int i3 = rectI.y0;
            if (i3 < this.y0) {
                this.y0 = i3;
            }
            int i4 = rectI.x1;
            if (i4 > this.x1) {
                this.x1 = i4;
            }
            i = rectI.y1;
            if (i <= this.y1) {
                return;
            }
        }
        this.y1 = i;
    }

    public RectI(int i, int i2, int i3, int i4) {
        this.x0 = i;
        this.y0 = i2;
        this.x1 = i3;
        this.y1 = i4;
    }

    public boolean contains(Rect rect) {
        return !isEmpty() && !rect.isEmpty() && rect.x0 >= ((float) this.x0) && rect.x1 <= ((float) this.x1) && rect.y0 >= ((float) this.y0) && rect.y1 <= ((float) this.y1);
    }

    public RectI(Rect rect) {
        this.x0 = (int) Math.floor((double) rect.x0);
        this.y0 = (int) Math.ceil((double) rect.y0);
        this.x1 = (int) Math.floor((double) rect.x1);
        this.y1 = (int) Math.ceil((double) rect.y1);
    }

    public RectI(RectI rectI) {
        this(rectI.x0, rectI.y0, rectI.x1, rectI.y1);
    }
}
