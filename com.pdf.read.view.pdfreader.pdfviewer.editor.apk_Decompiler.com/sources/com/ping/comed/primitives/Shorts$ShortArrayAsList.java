package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Shorts$ShortArrayAsList extends AbstractList<Short> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final short[] array;
    final int end;
    final int start;

    public Shorts$ShortArrayAsList(short[] sArr) {
        this(sArr, 0, sArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short shortValue = ((Short) obj).shortValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (sArr[i] == shortValue) {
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
        if (!(obj instanceof Shorts$ShortArrayAsList)) {
            return super.equals(obj);
        }
        Shorts$ShortArrayAsList shorts$ShortArrayAsList = (Shorts$ShortArrayAsList) obj;
        int size = size();
        if (shorts$ShortArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != shorts$ShortArrayAsList.array[shorts$ShortArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short shortValue = ((Short) obj).shortValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (sArr[i] == shortValue) {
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
        if (obj instanceof Short) {
            short[] sArr = this.array;
            short shortValue = ((Short) obj).shortValue();
            int i = this.start;
            int i2 = this.end - 1;
            while (true) {
                if (i2 < i) {
                    i2 = -1;
                    break;
                } else if (sArr[i2] == shortValue) {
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

    public int size() {
        return this.end - this.start;
    }

    public List<Short> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        short[] sArr = this.array;
        int i3 = this.start;
        return new Shorts$ShortArrayAsList(sArr, i + i3, i3 + i2);
    }

    public short[] toShortArray() {
        int size = size();
        short[] sArr = new short[size];
        System.arraycopy(this.array, this.start, sArr, 0, size);
        return sArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 6);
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

    public Shorts$ShortArrayAsList(short[] sArr, int i, int i2) {
        this.array = sArr;
        this.start = i;
        this.end = i2;
    }

    public Short get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Short.valueOf(this.array[this.start + i]);
    }

    public Short set(int i, Short sh) {
        C6887OooO0oo.OooOOO0(i, size());
        short[] sArr = this.array;
        int i2 = this.start + i;
        short s = sArr[i2];
        sh.getClass();
        sArr[i2] = sh.shortValue();
        return Short.valueOf(s);
    }
}
