package com.itextpdf.awt.geom;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import oOOO0O0O.o0oo0oo.C6619BsUTWEAMAI;
import oOOO0O0O.o0oo0oo.C6620DxDJysLV5r;
import oOOO0O0O.o0oo0oo.C6624OooO0OO;
import oOOO0O0O.o0oo0oo.C6628Wja3o2vx62;
import oOOO0O0O.o0oo0oo.C6629cWbN6pumKk;
import oOOO0O0O.o0oo0ooO.C6633HISPj7KHQ7;
import oOOO0O0O.o0oo0ooO.C6634Wja3o2vx62;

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
        throw new NoninvertibleTransformException(C6634Wja3o2vx62.HISPj7KHQ7("awt.204"));
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0oo0oo.Wja3o2vx62, java.lang.Object, oOOO0O0O.o0oo0oo.OooO0OO] */
    public C6624OooO0OO createTransformedShape(C6624OooO0OO oooO0OO) {
        int i;
        if (oooO0OO == null) {
            return null;
        }
        if (oooO0OO instanceof C6628Wja3o2vx62) {
            C6628Wja3o2vx62 wja3o2vx62 = (C6628Wja3o2vx62) ((C6628Wja3o2vx62) oooO0OO).clone();
            float[] fArr = wja3o2vx62.o0000OO;
            transform(fArr, 0, fArr, 0, wja3o2vx62.o0000OOo / 2);
            return wja3o2vx62;
        }
        C6620DxDJysLV5r pathIterator = oooO0OO.getPathIterator(this);
        int HISPj7KHQ7 = pathIterator.HISPj7KHQ7();
        ? obj = new Object();
        if (HISPj7KHQ7 == 0 || HISPj7KHQ7 == 1) {
            obj.o0000Oo0 = HISPj7KHQ7;
            obj.o0000OO0 = new byte[10];
            obj.o0000OO = new float[20];
            while (!pathIterator.isDone()) {
                float[] fArr2 = new float[6];
                int Wja3o2vx62 = pathIterator.Wja3o2vx62(fArr2);
                if (Wja3o2vx62 == 0) {
                    float f = fArr2[0];
                    float f2 = fArr2[1];
                    int i2 = obj.o0000OOO;
                    if (i2 <= 0 || obj.o0000OO0[i2 - 1] != 0) {
                        obj.HISPj7KHQ7(2, false);
                        byte[] bArr = obj.o0000OO0;
                        int i3 = obj.o0000OOO;
                        obj.o0000OOO = i3 + 1;
                        bArr[i3] = 0;
                        float[] fArr3 = obj.o0000OO;
                        int i4 = obj.o0000OOo;
                        int i5 = i4 + 1;
                        obj.o0000OOo = i5;
                        fArr3[i4] = f;
                        obj.o0000OOo = i4 + 2;
                        fArr3[i5] = f2;
                    } else {
                        float[] fArr4 = obj.o0000OO;
                        int i6 = obj.o0000OOo;
                        fArr4[i6 - 2] = f;
                        fArr4[i6 - 1] = f2;
                    }
                } else if (Wja3o2vx62 == 1) {
                    float f3 = fArr2[0];
                    float f4 = fArr2[1];
                    obj.HISPj7KHQ7(2, true);
                    byte[] bArr2 = obj.o0000OO0;
                    int i7 = obj.o0000OOO;
                    obj.o0000OOO = i7 + 1;
                    bArr2[i7] = 1;
                    float[] fArr5 = obj.o0000OO;
                    int i8 = obj.o0000OOo;
                    int i9 = i8 + 1;
                    obj.o0000OOo = i9;
                    fArr5[i8] = f3;
                    obj.o0000OOo = i8 + 2;
                    fArr5[i9] = f4;
                } else if (Wja3o2vx62 == 2) {
                    float f5 = fArr2[0];
                    float f6 = fArr2[1];
                    float f7 = fArr2[2];
                    float f8 = fArr2[3];
                    obj.HISPj7KHQ7(4, true);
                    byte[] bArr3 = obj.o0000OO0;
                    int i10 = obj.o0000OOO;
                    obj.o0000OOO = i10 + 1;
                    bArr3[i10] = 2;
                    float[] fArr6 = obj.o0000OO;
                    int i11 = obj.o0000OOo;
                    int i12 = i11 + 1;
                    obj.o0000OOo = i12;
                    fArr6[i11] = f5;
                    int i13 = i11 + 2;
                    obj.o0000OOo = i13;
                    fArr6[i12] = f6;
                    int i14 = i11 + 3;
                    obj.o0000OOo = i14;
                    fArr6[i13] = f7;
                    obj.o0000OOo = i11 + 4;
                    fArr6[i14] = f8;
                } else if (Wja3o2vx62 == 3) {
                    float f9 = fArr2[0];
                    float f10 = fArr2[1];
                    float f11 = fArr2[2];
                    float f12 = fArr2[3];
                    float f13 = fArr2[4];
                    float f14 = fArr2[5];
                    obj.HISPj7KHQ7(6, true);
                    byte[] bArr4 = obj.o0000OO0;
                    int i15 = obj.o0000OOO;
                    obj.o0000OOO = i15 + 1;
                    bArr4[i15] = 3;
                    float[] fArr7 = obj.o0000OO;
                    int i16 = obj.o0000OOo;
                    int i17 = i16 + 1;
                    obj.o0000OOo = i17;
                    fArr7[i16] = f9;
                    int i18 = i16 + 2;
                    obj.o0000OOo = i18;
                    fArr7[i17] = f10;
                    int i19 = i16 + 3;
                    obj.o0000OOo = i19;
                    fArr7[i18] = f11;
                    int i20 = i16 + 4;
                    obj.o0000OOo = i20;
                    fArr7[i19] = f12;
                    int i21 = i16 + 5;
                    obj.o0000OOo = i21;
                    fArr7[i20] = f13;
                    obj.o0000OOo = i16 + 6;
                    fArr7[i21] = f14;
                } else if (Wja3o2vx62 == 4 && ((i = obj.o0000OOO) == 0 || obj.o0000OO0[i - 1] != 4)) {
                    obj.HISPj7KHQ7(0, true);
                    byte[] bArr5 = obj.o0000OO0;
                    int i22 = obj.o0000OOO;
                    obj.o0000OOO = i22 + 1;
                    bArr5[i22] = 4;
                }
                pathIterator.next();
            }
            return obj;
        }
        throw new IllegalArgumentException(C6634Wja3o2vx62.HISPj7KHQ7("awt.209"));
    }

    public C6629cWbN6pumKk deltaTransform(C6629cWbN6pumKk cwbn6pumkk, C6629cWbN6pumKk cwbn6pumkk2) {
        if (cwbn6pumkk2 == null) {
            if (cwbn6pumkk instanceof C6619BsUTWEAMAI) {
                cwbn6pumkk2 = new C6629cWbN6pumKk();
            } else {
                cwbn6pumkk2 = new C6629cWbN6pumKk();
            }
        }
        double x = cwbn6pumkk.getX();
        double y = cwbn6pumkk.getY();
        cwbn6pumkk2.setLocation((this.m01 * y) + (this.m00 * x), (y * this.m11) + (x * this.m10));
        return cwbn6pumkk2;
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

    public int hashCode() {
        C6633HISPj7KHQ7 hISPj7KHQ7 = new C6633HISPj7KHQ7();
        hISPj7KHQ7.HISPj7KHQ7(this.m00);
        hISPj7KHQ7.HISPj7KHQ7(this.m01);
        hISPj7KHQ7.HISPj7KHQ7(this.m02);
        hISPj7KHQ7.HISPj7KHQ7(this.m10);
        hISPj7KHQ7.HISPj7KHQ7(this.m11);
        hISPj7KHQ7.HISPj7KHQ7(this.m12);
        return hISPj7KHQ7.hashCode();
    }

    public C6629cWbN6pumKk inverseTransform(C6629cWbN6pumKk cwbn6pumkk, C6629cWbN6pumKk cwbn6pumkk2) throws NoninvertibleTransformException {
        double determinant = getDeterminant();
        if (Math.abs(determinant) >= ZERO) {
            if (cwbn6pumkk2 == null) {
                if (cwbn6pumkk instanceof C6619BsUTWEAMAI) {
                    cwbn6pumkk2 = new C6629cWbN6pumKk();
                } else {
                    cwbn6pumkk2 = new C6629cWbN6pumKk();
                }
            }
            double x = cwbn6pumkk.getX() - this.m02;
            double y = cwbn6pumkk.getY() - this.m12;
            cwbn6pumkk2.setLocation(((this.m11 * x) - (this.m01 * y)) / determinant, ((y * this.m00) - (x * this.m10)) / determinant);
            return cwbn6pumkk2;
        }
        throw new NoninvertibleTransformException(C6634Wja3o2vx62.HISPj7KHQ7("awt.204"));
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

    public String toString() {
        return getClass().getName() + "[[" + this.m00 + ", " + this.m01 + ", " + this.m02 + "], [" + this.m10 + ", " + this.m11 + ", " + this.m12 + "]]";
    }

    public C6629cWbN6pumKk transform(C6629cWbN6pumKk cwbn6pumkk, C6629cWbN6pumKk cwbn6pumkk2) {
        if (cwbn6pumkk2 == null) {
            if (cwbn6pumkk instanceof C6619BsUTWEAMAI) {
                cwbn6pumkk2 = new C6629cWbN6pumKk();
            } else {
                cwbn6pumkk2 = new C6629cWbN6pumKk();
            }
        }
        double x = cwbn6pumkk.getX();
        double y = cwbn6pumkk.getY();
        cwbn6pumkk2.setLocation((this.m01 * y) + (this.m00 * x) + this.m02, (y * this.m11) + (x * this.m10) + this.m12);
        return cwbn6pumkk2;
    }

    public void translate(double d, double d2) {
        concatenate(getTranslateInstance(d, d2));
    }

    public void rotate(double d, double d2, double d3) {
        concatenate(getRotateInstance(d, d2, d3));
    }

    public static AffineTransform getRotateInstance(double d, double d2, double d3) {
        AffineTransform affineTransform = new AffineTransform();
        affineTransform.setToRotation(d, d2, d3);
        return affineTransform;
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

    public void setTransform(AffineTransform affineTransform) {
        this.type = affineTransform.type;
        setTransform(affineTransform.m00, affineTransform.m10, affineTransform.m01, affineTransform.m11, affineTransform.m02, affineTransform.m12);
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

    public void transform(C6629cWbN6pumKk[] cwbn6pumkkArr, int i, C6629cWbN6pumKk[] cwbn6pumkkArr2, int i2, int i3) {
        while (true) {
            i3--;
            if (i3 >= 0) {
                int i4 = i + 1;
                C6629cWbN6pumKk cwbn6pumkk = cwbn6pumkkArr[i];
                double x = cwbn6pumkk.getX();
                double y = cwbn6pumkk.getY();
                C6629cWbN6pumKk cwbn6pumkk2 = cwbn6pumkkArr2[i2];
                if (cwbn6pumkk2 == null) {
                    if (cwbn6pumkk instanceof C6619BsUTWEAMAI) {
                        cwbn6pumkk2 = new C6629cWbN6pumKk();
                    } else {
                        cwbn6pumkk2 = new C6629cWbN6pumKk();
                    }
                }
                cwbn6pumkk2.setLocation((this.m01 * y) + (this.m00 * x) + this.m02, (y * this.m11) + (x * this.m10) + this.m12);
                cwbn6pumkkArr2[i2] = cwbn6pumkk2;
                i2++;
                i = i4;
            } else {
                return;
            }
        }
    }

    public void setToRotation(double d, double d2, double d3) {
        setToRotation(d);
        double d4 = this.m00;
        double d5 = this.m10;
        this.m02 = (d3 * d5) + ((1.0d - d4) * d2);
        this.m12 = ((1.0d - d4) * d3) - (d2 * d5);
        this.type = -1;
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
            throw new NoninvertibleTransformException(C6634Wja3o2vx62.HISPj7KHQ7("awt.204"));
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

    public void inverseTransform(float[] fArr, int i, float[] fArr2, int i2, int i3) throws NoninvertibleTransformException {
        float determinant = (float) getDeterminant();
        if (((double) Math.abs(determinant)) >= ZERO) {
            while (true) {
                i3--;
                if (i3 >= 0) {
                    int i4 = i + 1;
                    float f = fArr[i] - ((float) this.m02);
                    i += 2;
                    float f2 = fArr[i4] - ((float) this.m12);
                    int i5 = i2 + 1;
                    fArr2[i2] = ((((float) this.m11) * f) - (((float) this.m01) * f2)) / determinant;
                    i2 += 2;
                    fArr2[i5] = ((f2 * ((float) this.m00)) - (f * ((float) this.m10))) / determinant;
                } else {
                    return;
                }
            }
        } else {
            throw new NoninvertibleTransformException(C6634Wja3o2vx62.HISPj7KHQ7("awt.204"));
        }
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

    public AffineTransform(double d, double d2, double d3, double d4, double d5, double d6) {
        this.type = -1;
        this.m00 = d;
        this.m10 = d2;
        this.m01 = d3;
        this.m11 = d4;
        this.m02 = d5;
        this.m12 = d6;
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
}
