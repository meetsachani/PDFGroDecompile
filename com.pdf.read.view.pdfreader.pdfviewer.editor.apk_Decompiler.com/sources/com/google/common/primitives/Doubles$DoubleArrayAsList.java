package com.google.common.primitives;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import oOOO0O0O.o0OoooOO.C5479HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class Doubles$DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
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
            int i3 = C5479HISPj7KHQ7.HISPj7KHQ7;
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

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            double d = this.array[i2];
            int i3 = C5479HISPj7KHQ7.HISPj7KHQ7;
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
            int i3 = C5479HISPj7KHQ7.HISPj7KHQ7;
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
            int i3 = C5479HISPj7KHQ7.HISPj7KHQ7;
            int i4 = i2 - 1;
            while (true) {
                if (i4 < i) {
                    i4 = -1;
                    break;
                } else if (dArr[i4] == doubleValue) {
                    break;
                } else {
                    i4--;
                }
            }
            if (i4 >= 0) {
                return i4 - this.start;
            }
        }
        return -1;
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Double> subList(int i, int i2) {
        C5505OooOOO0.OoooOO0(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        double[] dArr = this.array;
        int i3 = this.start;
        return new Doubles$DoubleArrayAsList(dArr, i + i3, i3 + i2);
    }

    public double[] toDoubleArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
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

    public Double get(int i) {
        C5505OooOOO0.OoooO0(i, size());
        return Double.valueOf(this.array[this.start + i]);
    }

    public Double set(int i, Double d) {
        C5505OooOOO0.OoooO0(i, size());
        double[] dArr = this.array;
        int i2 = this.start + i;
        double d2 = dArr[i2];
        d.getClass();
        dArr[i2] = d.doubleValue();
        return Double.valueOf(d2);
    }
}
