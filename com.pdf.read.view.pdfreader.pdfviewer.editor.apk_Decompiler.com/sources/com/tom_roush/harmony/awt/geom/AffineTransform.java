package com.tom_roush.harmony.awt.geom;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class AffineTransform implements Cloneable, Serializable {
    public static final int TYPE_FLIP = 64;
    public static final int TYPE_GENERAL_ROTATION = 16;
    public static final int TYPE_GENERAL_SCALE = 4;
    public static final int TYPE_GENERAL_TRANSFORM = 32;
    public static final int TYPE_IDENTITY = 0;
    public static final int TYPE_MASK_ROTATION = 24;
    public static final int TYPE_MASK_SCALE = 6;
    public static final int TYPE_QUADRANT_ROTATION = 8;
    public static final int TYPE_TRANSLATION = 1;
    public static final int TYPE_UNIFORM_SCALE = 2;
    static final int TYPE_UNKNOWN = -1;
    static final double ZERO = 1.0E-10d;
    private static final long serialVersionUID = 1330973210523860834L;
    double m00;
    double m01;
    double m02;
    double m10;
    double m11;
    double m12;
    transient int type;

    public class NoninvertibleTransformException extends Exception {
        private static final long serialVersionUID = 6137225240503990466L;

        public NoninvertibleTransformException(String str) {
            super(str);
        }
    }

    public AffineTransform() {
        this.type = 0;
        this.m11 = 1.0d;
        this.m00 = 1.0d;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.m01 = 0.0d;
        this.m10 = 0.0d;
    }

    public static AffineTransform getRotateInstance(double d) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d);
        return affineTransform;
    }

    public static AffineTransform getScaleInstance(double d, double d2) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToScale(d, d2);
        return affineTransform;
    }

    public static AffineTransform getShearInstance(double d, double d2) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToShear(d, d2);
        return affineTransform;
    }

    public static AffineTransform getTranslateInstance(double d, double d2) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToTranslation(d, d2);
        return affineTransform;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.type = -1;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public void concatenate(AffineTransform affineTransform) {
        setTransform(multiply(affineTransform, this));
    }

    public AffineTransform createInverse() throws NoninvertibleTransformException {
        double determinant = getDeterminant();
        if (Math.abs(determinant) >= ZERO) {
            double d = this.m11;
            double d2 = this.m10;
            double d3 = this.m01;
            double d4 = (-d3) / determinant;
            double d5 = this.m00;
            double d6 = d5 / determinant;
            double d7 = (-d2) / determinant;
            double d8 = this.m12;
            double d9 = d / determinant;
            double d10 = this.m02;
            return new AffineTransform(d9, d7, d4, d6, ((d3 * d8) - (d * d10)) / determinant, ((d2 * d10) - (d5 * d8)) / determinant);
        }
        throw new NoninvertibleTransformException("Determinant is zero");
    }

    public PointF deltaTransform(PointF pointF, PointF pointF2) {
        if (pointF2 == null) {
            pointF2 = new PointF();
        }
        float f = pointF.x;
        double d = ((double) f) * this.m00;
        float f2 = pointF.y;
        pointF2.set((float) ((((double) f2) * this.m01) + d), (float) ((((double) f2) * this.m11) + (((double) f) * this.m10)));
        return pointF2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AffineTransform)) {
            return false;
        }
        AffineTransform affineTransform = (AffineTransform) obj;
        return this.m00 == affineTransform.m00 && this.m01 == affineTransform.m01 && this.m02 == affineTransform.m02 && this.m10 == affineTransform.m10 && this.m11 == affineTransform.m11 && this.m12 == affineTransform.m12;
    }

    public double getDeterminant() {
        return (this.m00 * this.m11) - (this.m01 * this.m10);
    }

    public void getMatrix(double[] dArr) {
        dArr[0] = this.m00;
        dArr[1] = this.m10;
        dArr[2] = this.m01;
        dArr[3] = this.m11;
        if (dArr.length > 4) {
            dArr[4] = this.m02;
            dArr[5] = this.m12;
        }
    }

    public double getScaleX() {
        return this.m00;
    }

    public double getScaleY() {
        return this.m11;
    }

    public double getShearX() {
        return this.m01;
    }

    public double getShearY() {
        return this.m10;
    }

    public double getTranslateX() {
        return this.m02;
    }

    public double getTranslateY() {
        return this.m12;
    }

    public int getType() {
        int i;
        int i2 = this.type;
        if (i2 != -1) {
            return i2;
        }
        double d = this.m00;
        double d2 = this.m01;
        double d3 = this.m10;
        double d4 = this.m11;
        if ((d3 * d4) + (d * d2) != 0.0d) {
            return 32;
        }
        if (this.m02 == 0.0d && this.m12 == 0.0d) {
            i = 0;
            if (d == 1.0d && d4 == 1.0d && d2 == 0.0d && d3 == 0.0d) {
                return 0;
            }
        } else {
            i = 1;
        }
        if ((d * d4) - (d2 * d3) < 0.0d) {
            i |= 64;
        }
        double d5 = (d3 * d3) + (d * d);
        if (d5 != (d4 * d4) + (d2 * d2)) {
            i |= 4;
        } else if (d5 != 1.0d) {
            i |= 2;
        }
        return ((d == 0.0d && d4 == 0.0d) || (d3 == 0.0d && d2 == 0.0d && (d < 0.0d || d4 < 0.0d))) ? i | 8 : (d2 == 0.0d && d3 == 0.0d) ? i : i | 16;
    }

    public PointF inverseTransform(PointF pointF, PointF pointF2) throws NoninvertibleTransformException {
        double determinant = getDeterminant();
        if (Math.abs(determinant) >= ZERO) {
            if (pointF2 == null) {
                pointF2 = new PointF();
            }
            double d = (double) ((float) (((double) pointF.x) - this.m02));
            double d2 = (double) ((float) (((double) pointF.y) - this.m12));
            pointF2.set((float) (((this.m11 * d) - (this.m01 * d2)) / determinant), (float) (((d2 * this.m00) - (d * this.m10)) / determinant));
            return pointF2;
        }
        throw new NoninvertibleTransformException("Determinant is zero");
    }

    public boolean isIdentity() {
        return getType() == 0;
    }

    public AffineTransform multiply(AffineTransform affineTransform, AffineTransform affineTransform2) {
        AffineTransform affineTransform3 = affineTransform;
        AffineTransform affineTransform4 = affineTransform2;
        double d = affineTransform3.m00;
        double d2 = affineTransform4.m00;
        double d3 = affineTransform3.m10;
        double d4 = affineTransform4.m01;
        double d5 = affineTransform4.m10;
        double d6 = (d * d2) + (d3 * d4);
        double d7 = affineTransform4.m11;
        double d8 = (d3 * d7) + (d * d5);
        double d9 = affineTransform3.m01;
        double d10 = d8;
        double d11 = affineTransform3.m11;
        double d12 = (d11 * d4) + (d9 * d2);
        double d13 = (d11 * d7) + (d9 * d5);
        double d14 = affineTransform3.m02;
        double d15 = d13;
        double d16 = affineTransform3.m12;
        return new AffineTransform(d6, d10, d12, d15, (d4 * d16) + (d2 * d14) + affineTransform4.m02, (d16 * d7) + (d14 * d5) + affineTransform4.m12);
    }

    public void preConcatenate(AffineTransform affineTransform) {
        setTransform(multiply(this, affineTransform));
    }

    public void rotate(double d) {
        concatenate(getRotateInstance(d));
    }

    public void scale(double d, double d2) {
        concatenate(getScaleInstance(d, d2));
    }

    public void setToIdentity() {
        this.type = 0;
        this.m11 = 1.0d;
        this.m00 = 1.0d;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.m01 = 0.0d;
        this.m10 = 0.0d;
    }

    public void setToRotation(double d) {
        double sin = Math.sin(d);
        double cos = Math.cos(d);
        if (Math.abs(cos) < ZERO) {
            sin = sin > 0.0d ? 1.0d : -1.0d;
            cos = 0.0d;
        } else if (Math.abs(sin) < ZERO) {
            cos = cos > 0.0d ? 1.0d : -1.0d;
            sin = 0.0d;
        }
        this.m11 = cos;
        this.m00 = cos;
        this.m01 = -sin;
        this.m10 = sin;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.type = -1;
    }

    public void setToScale(double d, double d2) {
        this.m00 = d;
        this.m11 = d2;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.m01 = 0.0d;
        this.m10 = 0.0d;
        if (d == 1.0d && d2 == 1.0d) {
            this.type = 0;
        } else {
            this.type = -1;
        }
    }

    public void setToShear(double d, double d2) {
        this.m11 = 1.0d;
        this.m00 = 1.0d;
        this.m12 = 0.0d;
        this.m02 = 0.0d;
        this.m01 = d;
        this.m10 = d2;
        if (d == 0.0d && d2 == 0.0d) {
            this.type = 0;
        } else {
            this.type = -1;
        }
    }

    public void setToTranslation(double d, double d2) {
        this.m11 = 1.0d;
        this.m00 = 1.0d;
        this.m10 = 0.0d;
        this.m01 = 0.0d;
        this.m02 = d;
        this.m12 = d2;
        if (d == 0.0d && d2 == 0.0d) {
            this.type = 0;
        } else {
            this.type = 1;
        }
    }

    public void setTransform(double d, double d2, double d3, double d4, double d5, double d6) {
        this.type = -1;
        this.m00 = d;
        this.m10 = d2;
        this.m01 = d3;
        this.m11 = d4;
        this.m02 = d5;
        this.m12 = d6;
    }

    public void shear(double d, double d2) {
        concatenate(getShearInstance(d, d2));
    }

    public Matrix toMatrix() {
        Matrix matrix = new Matrix();
        matrix.setValues(new float[]{(float) this.m00, (float) this.m01, (float) this.m02, (float) this.m10, (float) this.m11, (float) this.m12, 0.0f, 0.0f, 1.0f});
        return matrix;
    }

    public String toString() {
        return getClass().getName() + "[[" + this.m00 + ", " + this.m01 + ", " + this.m02 + "], [" + this.m10 + ", " + this.m11 + ", " + this.m12 + "]]";
    }

    public PointF transform(PointF pointF, PointF pointF2) {
        float f = pointF.x;
        double d = ((double) f) * this.m00;
        float f2 = pointF.y;
        pointF2.set((float) ((((double) f2) * this.m01) + d + this.m02), (float) ((((double) f2) * this.m11) + (((double) f) * this.m10) + this.m12));
        return pointF2;
    }

    public void translate(double d, double d2) {
        concatenate(getTranslateInstance(d, d2));
    }

    public void rotate(double d, double d2, double d3) {
        concatenate(getRotateInstance(d, d2, d3));
    }

    public void transform(PointF[] pointFArr, int i, PointF[] pointFArr2, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 >= 0) {
                int i4 = i + 1;
                PointF pointF = pointFArr[i];
                PointF pointF2 = pointFArr2[i2];
                if (pointF2 == null) {
                    pointF2 = new PointF();
                }
                float f = pointF.x;
                double d = ((double) f) * this.m00;
                float f2 = pointF.y;
                pointF2.set((float) ((((double) f2) * this.m01) + d + this.m02), (float) ((((double) f2) * this.m11) + (((double) f) * this.m10) + this.m12));
                pointFArr2[i2] = pointF2;
                i2++;
                i = i4;
            } else {
                return;
            }
        }
    }

    public static AffineTransform getRotateInstance(double d, double d2, double d3) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d, d2, d3);
        return affineTransform;
    }

    public void deltaTransform(double[] dArr, int i, double[] dArr2, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 >= 0) {
                int i4 = i + 1;
                double d = dArr[i];
                i += 2;
                double d2 = dArr[i4];
                int i5 = i2 + 1;
                dArr2[i2] = (this.m01 * d2) + (this.m00 * d);
                i2 += 2;
                dArr2[i5] = (d2 * this.m11) + (d * this.m10);
            } else {
                return;
            }
        }
    }

    public AffineTransform(AffineTransform affineTransform) {
        this.type = affineTransform.type;
        this.m00 = affineTransform.m00;
        this.m10 = affineTransform.m10;
        this.m01 = affineTransform.m01;
        this.m11 = affineTransform.m11;
        this.m02 = affineTransform.m02;
        this.m12 = affineTransform.m12;
    }

    public void transform(double[] dArr, int i, double[] dArr2, int i2, int i3) {
        int i4;
        int i5;
        int i6 = 2;
        if (dArr == dArr2 && i < i2 && i2 < (i5 = i + i4)) {
            i = i5 - 2;
            i2 = (i2 + (i4 = i3 * 2)) - 2;
            i6 = -2;
        }
        while (true) {
            i3--;
            if (i3 >= 0) {
                double d = dArr[i];
                double d2 = dArr[i + 1];
                dArr2[i2] = (this.m01 * d2) + (this.m00 * d) + this.m02;
                dArr2[i2 + 1] = (d2 * this.m11) + (d * this.m10) + this.m12;
                i += i6;
                i2 += i6;
            } else {
                return;
            }
        }
    }

    public void inverseTransform(double[] dArr, int i, double[] dArr2, int i2, int i3) throws NoninvertibleTransformException {
        double determinant = getDeterminant();
        if (Math.abs(determinant) >= ZERO) {
            int i4 = i;
            int i5 = i2;
            int i6 = i3;
            while (true) {
                i6--;
                if (i6 >= 0) {
                    int i7 = i4 + 1;
                    double d = dArr[i4] - this.m02;
                    i4 += 2;
                    double d2 = dArr[i7] - this.m12;
                    int i8 = i5 + 1;
                    dArr2[i5] = ((this.m11 * d) - (this.m01 * d2)) / determinant;
                    i5 += 2;
                    dArr2[i8] = ((d2 * this.m00) - (d * this.m10)) / determinant;
                } else {
                    return;
                }
            }
        } else {
            throw new NoninvertibleTransformException("Determinant is zero");
        }
    }

    public void setTransform(AffineTransform affineTransform) {
        this.type = affineTransform.type;
        setTransform(affineTransform.m00, affineTransform.m10, affineTransform.m01, affineTransform.m11, affineTransform.m02, affineTransform.m12);
    }

    public void setToRotation(double d, double d2, double d3) {
        setToRotation(d);
        double d4 = this.m00;
        double d5 = this.m10;
        this.m02 = (d3 * d5) + ((1.0d - d4) * d2);
        this.m12 = ((1.0d - d4) * d3) - (d2 * d5);
        this.type = -1;
    }

    public void transform(float[] fArr, int i, float[] fArr2, int i2, int i3) {
        int i4;
        int i5;
        int i6 = 2;
        if (fArr == fArr2 && i < i2 && i2 < (i5 = i + i4)) {
            i = i5 - 2;
            i2 = (i2 + (i4 = i3 * 2)) - 2;
            i6 = -2;
        }
        while (true) {
            i3--;
            if (i3 >= 0) {
                double d = (double) fArr[i];
                double d2 = (double) fArr[i + 1];
                fArr2[i2] = (float) ((this.m01 * d2) + (this.m00 * d) + this.m02);
                fArr2[i2 + 1] = (float) ((d2 * this.m11) + (d * this.m10) + this.m12);
                i += i6;
                i2 += i6;
            } else {
                return;
            }
        }
    }

    public AffineTransform(float f, float f2, float f3, float f4, float f5, float f6) {
        this.type = -1;
        this.m00 = (double) f;
        this.m10 = (double) f2;
        this.m01 = (double) f3;
        this.m11 = (double) f4;
        this.m02 = (double) f5;
        this.m12 = (double) f6;
    }

    public void transform(float[] fArr, int i, double[] dArr, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 >= 0) {
                int i4 = i + 1;
                float f = fArr[i];
                i += 2;
                int i5 = i2 + 1;
                double d = (double) f;
                double d2 = (double) fArr[i4];
                dArr[i2] = (this.m01 * d2) + (this.m00 * d) + this.m02;
                i2 += 2;
                dArr[i5] = (d2 * this.m11) + (d * this.m10) + this.m12;
            } else {
                return;
            }
        }
    }

    public void transform(double[] dArr, int i, float[] fArr, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 >= 0) {
                int i4 = i + 1;
                double d = dArr[i];
                i += 2;
                double d2 = dArr[i4];
                int i5 = i2 + 1;
                fArr[i2] = (float) ((this.m01 * d2) + (this.m00 * d) + this.m02);
                i2 += 2;
                fArr[i5] = (float) ((d2 * this.m11) + (d * this.m10) + this.m12);
            } else {
                return;
            }
        }
    }

    public AffineTransform(double d, double d2, double d3, double d4, double d5, double d6) {
        this.type = -1;
        this.m00 = d;
        this.m10 = d2;
        this.m01 = d3;
        this.m11 = d4;
        this.m02 = d5;
        this.m12 = d6;
    }

    public AffineTransform(float[] fArr) {
        this.type = -1;
        this.m00 = (double) fArr[0];
        this.m10 = (double) fArr[1];
        this.m01 = (double) fArr[2];
        this.m11 = (double) fArr[3];
        if (fArr.length > 4) {
            this.m02 = (double) fArr[4];
            this.m12 = (double) fArr[5];
        }
    }

    public AffineTransform(double[] dArr) {
        this.type = -1;
        this.m00 = dArr[0];
        this.m10 = dArr[1];
        this.m01 = dArr[2];
        this.m11 = dArr[3];
        if (dArr.length > 4) {
            this.m02 = dArr[4];
            this.m12 = dArr[5];
        }
    }

    public AffineTransform(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        this.m00 = (double) fArr[0];
        this.m01 = (double) fArr[1];
        this.m02 = (double) fArr[2];
        this.m10 = (double) fArr[3];
        this.m11 = (double) fArr[4];
        this.m12 = (double) fArr[5];
    }
}
