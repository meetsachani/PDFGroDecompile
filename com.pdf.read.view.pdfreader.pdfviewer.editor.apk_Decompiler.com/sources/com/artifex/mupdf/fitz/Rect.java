package com.artifex.mupdf.fitz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;

public class Rect {
    public float x0;
    public float x1;
    public float y0;
    public float y1;

    static {
        Context.init();
    }

    public Rect() {
        this.y1 = 0.0f;
        this.x1 = 0.0f;
        this.y0 = 0.0f;
        this.x0 = 0.0f;
    }

    public native void adjustForStroke(StrokeState strokeState, Matrix matrix);

    public boolean contains(float f, float f2) {
        return !isEmpty() && f >= this.x0 && f < this.x1 && f2 >= this.y0 && f2 < this.y1;
    }

    public boolean isEmpty() {
        return this.x0 == this.x1 || this.y0 == this.y1;
    }

    public String toString() {
        return d9.i.d + this.x0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.y0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.x1 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.y1 + d9.i.e;
    }

    public Rect transform(Matrix matrix) {
        float f = this.x0;
        float f2 = matrix.a;
        float f3 = f * f2;
        float f4 = this.x1;
        float f5 = f2 * f4;
        if (f3 > f5) {
            float f6 = f3;
            f3 = f5;
            f5 = f6;
        }
        float f7 = this.y0;
        float f8 = matrix.c;
        float f9 = f7 * f8;
        float f10 = this.y1;
        float f11 = f8 * f10;
        if (f9 > f11) {
            float f12 = f9;
            f9 = f11;
            f11 = f12;
        }
        float f13 = matrix.e;
        float f14 = matrix.f3615b;
        float f15 = f * f14;
        float f16 = f4 * f14;
        if (f15 > f16) {
            float f17 = f16;
            f16 = f15;
            f15 = f17;
        }
        float f18 = matrix.d;
        float f19 = f7 * f18;
        float f20 = f10 * f18;
        if (f19 > f20) {
            float f21 = f20;
            f20 = f19;
            f19 = f21;
        }
        float f22 = matrix.f;
        this.x0 = f9 + f13 + f3;
        this.x1 = f11 + f13 + f5;
        this.y0 = f19 + f22 + f15;
        this.y1 = f20 + f22 + f16;
        return this;
    }

    public void union(Rect rect) {
        float f;
        if (isEmpty()) {
            this.x0 = rect.x0;
            this.y0 = rect.y0;
            this.x1 = rect.x1;
            f = rect.y1;
        } else {
            float f2 = rect.x0;
            if (f2 < this.x0) {
                this.x0 = f2;
            }
            float f3 = rect.y0;
            if (f3 < this.y0) {
                this.y0 = f3;
            }
            float f4 = rect.x1;
            if (f4 > this.x1) {
                this.x1 = f4;
            }
            f = rect.y1;
            if (f <= this.y1) {
                return;
            }
        }
        this.y1 = f;
    }

    public Rect(float f, float f2, float f3, float f4) {
        this.x0 = f;
        this.y0 = f2;
        this.x1 = f3;
        this.y1 = f4;
    }

    public boolean contains(Rect rect) {
        return !isEmpty() && !rect.isEmpty() && rect.x0 >= this.x0 && rect.x1 <= this.x1 && rect.y0 >= this.y0 && rect.y1 <= this.y1;
    }

    public Rect(Quad quad) {
        this.x0 = quad.ll_x;
        this.y0 = quad.ll_y;
        this.x1 = quad.ur_x;
        this.y1 = quad.ur_y;
    }

    public Rect(Rect rect) {
        this(rect.x0, rect.y0, rect.x1, rect.y1);
    }

    public Rect(RectI rectI) {
        this((float) rectI.x0, (float) rectI.y0, (float) rectI.x1, (float) rectI.y1);
    }
}
