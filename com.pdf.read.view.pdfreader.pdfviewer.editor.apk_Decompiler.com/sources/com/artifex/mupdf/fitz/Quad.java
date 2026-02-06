package com.artifex.mupdf.fitz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class Quad {
    public float ll_x;
    public float ll_y;
    public float lr_x;
    public float lr_y;
    public float ul_x;
    public float ul_y;
    public float ur_x;
    public float ur_y;

    public Quad(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.ul_x = f;
        this.ul_y = f2;
        this.ur_x = f3;
        this.ur_y = f4;
        this.ll_x = f5;
        this.ll_y = f6;
        this.lr_x = f7;
        this.lr_y = f8;
    }

    public Rect toRect() {
        return new Rect(Math.min(Math.min(this.ul_x, this.ur_x), Math.min(this.ll_x, this.lr_x)), Math.min(Math.min(this.ul_y, this.ur_y), Math.min(this.ll_y, this.lr_y)), Math.max(Math.max(this.ul_x, this.ur_x), Math.max(this.ll_x, this.lr_x)), Math.max(Math.max(this.ul_y, this.ur_y), Math.max(this.ll_y, this.lr_y)));
    }

    public String toString() {
        return d9.i.d + this.ul_x + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.ul_y + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.ur_x + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.ur_y + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.ll_x + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.ll_y + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.lr_x + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.lr_y + d9.i.e;
    }

    public Quad transform(Matrix matrix) {
        float f = this.ul_x;
        float f2 = matrix.a;
        float f3 = this.ul_y;
        float f4 = matrix.c;
        float f5 = matrix.e;
        float f6 = matrix.f3615b;
        float f7 = matrix.d;
        float f8 = matrix.f;
        float f9 = this.ur_x;
        float f10 = this.ur_y;
        float f11 = this.ll_x;
        float f12 = this.ll_y;
        float f13 = this.lr_x;
        float f14 = this.lr_y;
        this.ul_x = C3038OoooO.HISPj7KHQ7(f3, f4, f * f2, f5);
        this.ul_y = C3038OoooO.HISPj7KHQ7(f3, f7, f * f6, f8);
        this.ur_x = C3038OoooO.HISPj7KHQ7(f10, f4, f9 * f2, f5);
        this.ur_y = C3038OoooO.HISPj7KHQ7(f10, f7, f9 * f6, f8);
        this.ll_x = C3038OoooO.HISPj7KHQ7(f12, f4, f11 * f2, f5);
        this.ll_y = C3038OoooO.HISPj7KHQ7(f12, f7, f11 * f6, f8);
        this.lr_x = C3038OoooO.HISPj7KHQ7(f14, f4, f2 * f13, f5);
        this.lr_y = C3038OoooO.HISPj7KHQ7(f7, f14, f13 * f6, f8);
        return this;
    }

    public Quad transformed(Matrix matrix) {
        Matrix matrix2 = matrix;
        float f = this.ul_x;
        float f2 = matrix2.a;
        float f3 = this.ul_y;
        float f4 = matrix2.c;
        float f5 = matrix2.e;
        float f6 = matrix2.f3615b;
        float f7 = matrix2.d;
        float f8 = matrix2.f;
        float f9 = this.ur_x;
        float f10 = this.ur_y;
        float f11 = this.ll_x;
        float f12 = this.ll_y;
        float f13 = this.lr_x;
        float f14 = this.lr_y;
        return new Quad(C3038OoooO.HISPj7KHQ7(f3, f4, f * f2, f5), C3038OoooO.HISPj7KHQ7(f3, f7, f * f6, f8), C3038OoooO.HISPj7KHQ7(f10, f4, f9 * f2, f5), C3038OoooO.HISPj7KHQ7(f10, f7, f9 * f6, f8), C3038OoooO.HISPj7KHQ7(f12, f4, f11 * f2, f5), C3038OoooO.HISPj7KHQ7(f12, f7, f11 * f6, f8), C3038OoooO.HISPj7KHQ7(f14, f4, f2 * f13, f5), C3038OoooO.HISPj7KHQ7(f14, f7, f13 * f6, f8));
    }
}
