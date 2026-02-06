package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Floats$FloatArrayAsList extends AbstractList<Float> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final float[] array;
    final int end;
    final int start;

    public Floats$FloatArrayAsList(float[] fArr) {
        this(fArr, 0, fArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float floatValue = ((Float) obj).floatValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (fArr[i] == floatValue) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Floats$FloatArrayAsList)) {
            return super.equals(obj);
        }
        Floats$FloatArrayAsList floats$FloatArrayAsList = (Floats$FloatArrayAsList) obj;
        int size = size();
        if (floats$FloatArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != floats$FloatArrayAsList.array[floats$FloatArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public Float get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Float.valueOf(this.array[this.start + i]);
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            i = (i * 31) + Float.valueOf(this.array[i2]).hashCode();
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float floatValue = ((Float) obj).floatValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (fArr[i] == floatValue) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                return i - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return false;
    }

    public int lastIndexOf(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float floatValue = ((Float) obj).floatValue();
            int i = this.start;
            int i2 = this.end - 1;
            while (true) {
                if (i2 < i) {
                    i2 = -1;
                    break;
                } else if (fArr[i2] == floatValue) {
                    break;
                } else {
                    i2--;
                }
            }
            if (i2 >= 0) {
                return i2 - this.start;
            }
        }
        return -1;
    }

    public Float set(int i, Float f) {
        C6887OooO0oo.OooOOO0(i, size());
        float[] fArr = this.array;
        int i2 = this.start + i;
        float f2 = fArr[i2];
        f.getClass();
        fArr[i2] = f.floatValue();
        return Float.valueOf(f2);
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Float> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        float[] fArr = this.array;
        int i3 = this.start;
        return new Floats$FloatArrayAsList(fArr, i + i3, i3 + i2);
    }

    public float[] toFloatArray() {
        int size = size();
        float[] fArr = new float[size];
        System.arraycopy(this.array, this.start, fArr, 0, size);
        return fArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 12);
        sb.append('[');
        sb.append(this.array[this.start]);
        int i = this.start;
        while (true) {
            i++;
            if (i < this.end) {
                sb.append(", ");
                sb.append(this.array[i]);
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public Floats$FloatArrayAsList(float[] fArr, int i, int i2) {
        this.array = fArr;
        this.start = i;
        this.end = i2;
    }
}
