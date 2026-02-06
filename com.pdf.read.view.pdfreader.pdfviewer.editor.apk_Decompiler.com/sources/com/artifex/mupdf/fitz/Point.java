package com.artifex.mupdf.fitz;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;

public class Point {
    public float x;
    public float y;

    public Point(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public String toString() {
        return d9.i.d + this.x + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.y + d9.i.e;
    }

    public Point transform(Matrix matrix) {
        float f = this.x;
        float f2 = this.y;
        this.x = (matrix.c * f2) + (matrix.a * f) + matrix.e;
        this.y = (f2 * matrix.d) + (f * matrix.f3615b) + matrix.f;
        return this;
    }

    public Point(Point point) {
        this.x = point.x;
        this.y = point.y;
    }
}
