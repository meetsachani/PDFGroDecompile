package com.artifex.mupdf.fitz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class Matrix {
    public float a;

    /* renamed from: b  reason: collision with root package name */
    public float f3615b;
    public float c;
    public float d;
    public float e;
    public float f;

    public Matrix() {
        this(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
    }

    public static Matrix Identity() {
        return new Matrix(1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f);
    }

    public static Matrix Rotate(float f2) {
        float f3;
        float f4;
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        while (f2 >= 360.0f) {
            f2 -= 360.0f;
        }
        float f5 = 1.0f;
        if (((double) Math.abs(0.0f - f2)) >= 1.0E-4d) {
            if (((double) Math.abs(90.0f - f2)) >= 1.0E-4d) {
                f5 = -1.0f;
                if (((double) Math.abs(180.0f - f2)) >= 1.0E-4d) {
                    if (((double) Math.abs(270.0f - f2)) >= 1.0E-4d) {
                        double d2 = (double) f2;
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        Double.isNaN(d2);
                        double d3 = (d2 * 3.141592653589793d) / 180.0d;
                        f4 = (float) Math.sin(d3);
                        f3 = (float) Math.cos(d3);
                        return new Matrix(f3, f4, -f4, f3, 0.0f, 0.0f);
                    }
                }
            }
            f3 = 0.0f;
            f4 = f5;
            return new Matrix(f3, f4, -f4, f3, 0.0f, 0.0f);
        }
        f4 = 0.0f;
        f3 = f5;
        return new Matrix(f3, f4, -f4, f3, 0.0f, 0.0f);
    }

    public static Matrix Scale(float f2) {
        return new Matrix(f2, 0.0f, 0.0f, f2, 0.0f, 0.0f);
    }

    public static Matrix Translate(float f2, float f3) {
        return new Matrix(1.0f, 0.0f, 0.0f, 1.0f, f2, f3);
    }

    public Matrix concat(Matrix matrix) {
        float f2 = this.a;
        float f3 = matrix.a;
        float f4 = this.f3615b;
        float f5 = matrix.c;
        float f6 = matrix.f3615b;
        float f7 = matrix.d;
        float f8 = this.c;
        float f9 = this.d;
        float f10 = this.e;
        float f11 = this.f;
        float f12 = matrix.e;
        this.f = (f11 * f7) + (f10 * f6) + matrix.f;
        this.a = (f4 * f5) + (f2 * f3);
        this.f3615b = (f4 * f7) + (f2 * f6);
        this.c = (f9 * f5) + (f8 * f3);
        this.d = (f9 * f7) + (f8 * f6);
        this.e = C3038OoooO.HISPj7KHQ7(f5, f11, f3 * f10, f12);
        return this;
    }

    public Matrix rotate(float f2) {
        float f3;
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        while (f2 >= 360.0f) {
            f2 -= 360.0f;
        }
        if (((double) Math.abs(0.0f - f2)) >= 1.0E-4d) {
            if (((double) Math.abs(90.0f - f2)) < 1.0E-4d) {
                float f4 = this.a;
                float f5 = this.f3615b;
                this.a = this.c;
                this.f3615b = this.d;
                this.c = -f4;
                f3 = -f5;
            } else if (((double) Math.abs(180.0f - f2)) < 1.0E-4d) {
                this.a = -this.a;
                this.f3615b = -this.f3615b;
                this.c = -this.c;
                f3 = -this.d;
            } else if (((double) Math.abs(270.0f - f2)) < 1.0E-4d) {
                float f6 = this.a;
                float f7 = this.f3615b;
                this.a = -this.c;
                this.f3615b = -this.d;
                this.c = f6;
                this.d = f7;
            } else {
                double d2 = (double) f2;
                Double.isNaN(d2);
                Double.isNaN(d2);
                Double.isNaN(d2);
                double d3 = (d2 * 3.141592653589793d) / 180.0d;
                float sin = (float) Math.sin(d3);
                float cos = (float) Math.cos(d3);
                float f8 = this.a;
                float f9 = this.f3615b;
                float f10 = this.c;
                this.a = (sin * f10) + (cos * f8);
                float f11 = this.d;
                this.f3615b = (sin * f11) + (cos * f9);
                float f12 = -sin;
                this.c = (f10 * cos) + (f8 * f12);
                f3 = (f12 * f9) + (cos * f11);
            }
            this.d = f3;
        }
        return this;
    }

    public Matrix scale(float f2) {
        return scale(f2, f2);
    }

    public String toString() {
        return d9.i.d + this.a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f3615b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.e + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f + d9.i.e;
    }

    public Matrix translate(float f2, float f3) {
        float f4 = this.e;
        this.e = C3038OoooO.HISPj7KHQ7(this.c, f3, this.a * f2, f4);
        float f5 = this.f;
        this.f = C3038OoooO.HISPj7KHQ7(f3, this.d, f2 * this.f3615b, f5);
        return this;
    }

    public Matrix(float f2) {
        this(f2, 0.0f, 0.0f, f2, 0.0f, 0.0f);
    }

    public static Matrix Scale(float f2, float f3) {
        return new Matrix(f2, 0.0f, 0.0f, f3, 0.0f, 0.0f);
    }

    public Matrix scale(float f2, float f3) {
        this.a *= f2;
        this.f3615b *= f2;
        this.c *= f3;
        this.d *= f3;
        return this;
    }

    public Matrix(float f2, float f3) {
        this(f2, 0.0f, 0.0f, f3, 0.0f, 0.0f);
    }

    public Matrix(float f2, float f3, float f4, float f5) {
        this(f2, f3, f4, f5, 0.0f, 0.0f);
    }

    public Matrix(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a = f2;
        this.f3615b = f3;
        this.c = f4;
        this.d = f5;
        this.e = f6;
        this.f = f7;
    }

    public Matrix(Matrix matrix) {
        this(matrix.a, matrix.f3615b, matrix.c, matrix.d, matrix.e, matrix.f);
    }

    public Matrix(Matrix matrix, Matrix matrix2) {
        float f2 = matrix.a;
        float f3 = matrix2.a;
        float f4 = matrix.f3615b;
        float f5 = matrix2.c;
        this.a = (f4 * f5) + (f2 * f3);
        float f6 = matrix.a;
        float f7 = matrix2.f3615b;
        float f8 = matrix2.d;
        this.f3615b = (f4 * f8) + (f6 * f7);
        float f9 = matrix.c;
        float f10 = matrix2.a;
        float f11 = matrix.d;
        this.c = (f5 * f11) + (f9 * f10);
        float f12 = matrix.c;
        float f13 = matrix2.f3615b;
        this.d = (f11 * f8) + (f12 * f13);
        float f14 = matrix.e;
        float f15 = matrix.f;
        this.e = (matrix2.c * f15) + (f14 * f10) + matrix2.e;
        this.f = (f15 * matrix2.d) + (matrix.e * f13) + matrix2.f;
    }
}
