package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import oOOO0O0O.oO00OOoO.C7316HISPj7KHQ7;

class Doubles$DoubleArrayAsList extends AbstractList<Double> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final double[] array;
    final int end;
    final int start;

    public Doubles$DoubleArrayAsList(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double doubleValue = ((Double) obj).doubleValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7316HISPj7KHQ7.HISPj7KHQ7;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (dArr[i] == doubleValue) {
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
        if (!(obj instanceof Doubles$DoubleArrayAsList)) {
            return super.equals(obj);
        }
        Doubles$DoubleArrayAsList doubles$DoubleArrayAsList = (Doubles$DoubleArrayAsList) obj;
        int size = size();
        if (doubles$DoubleArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != doubles$DoubleArrayAsList.array[doubles$DoubleArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public Double get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Double.valueOf(this.array[this.start + i]);
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            double d = this.array[i2];
            int i3 = C7316HISPj7KHQ7.HISPj7KHQ7;
            i = (i * 31) + Double.valueOf(d).hashCode();
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double doubleValue = ((Double) obj).doubleValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7316HISPj7KHQ7.HISPj7KHQ7;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (dArr[i] == doubleValue) {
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
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double doubleValue = ((Double) obj).doubleValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7316HISPj7KHQ7.HISPj7KHQ7;
            while (true) {
                i2--;
                if (i2 >= i) {
                    if (dArr[i2] == doubleValue) {
                        break;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 >= 0) {
                return i2 - this.start;
            }
        }
        return -1;
    }

    public Double set(int i, Double d) {
        C6887OooO0oo.OooOOO0(i, size());
        double[] dArr = this.array;
        int i2 = this.start + i;
        double d2 = dArr[i2];
        d.getClass();
        dArr[i2] = d.doubleValue();
        return Double.valueOf(d2);
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Double> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        double[] dArr = this.array;
        int i3 = this.start;
        return new Doubles$DoubleArrayAsList(dArr, i + i3, i3 + i2);
    }

    public double[] toDoubleArray() {
        int size = size();
        double[] dArr = new double[size];
        System.arraycopy(this.array, this.start, dArr, 0, size);
        return dArr;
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

    public Doubles$DoubleArrayAsList(double[] dArr, int i, int i2) {
        this.array = dArr;
        this.start = i;
        this.end = i2;
    }
}
