package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Booleans$BooleanArrayAsList extends AbstractList<Boolean> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final boolean[] array;
    final int end;
    final int start;

    public Booleans$BooleanArrayAsList(boolean[] zArr) {
        this(zArr, 0, zArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Boolean) {
            boolean[] zArr = this.array;
            boolean booleanValue = ((Boolean) obj).booleanValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (zArr[i] == booleanValue) {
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
        if (!(obj instanceof Booleans$BooleanArrayAsList)) {
            return super.equals(obj);
        }
        Booleans$BooleanArrayAsList booleans$BooleanArrayAsList = (Booleans$BooleanArrayAsList) obj;
        int size = size();
        if (booleans$BooleanArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != booleans$BooleanArrayAsList.array[booleans$BooleanArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public Boolean get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Boolean.valueOf(this.array[this.start + i]);
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            i = (i * 31) + (this.array[i2] ? 1231 : 1237);
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Boolean) {
            boolean[] zArr = this.array;
            boolean booleanValue = ((Boolean) obj).booleanValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (zArr[i] == booleanValue) {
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
        if (obj instanceof Boolean) {
            boolean[] zArr = this.array;
            boolean booleanValue = ((Boolean) obj).booleanValue();
            int i = this.start;
            int i2 = this.end - 1;
            while (true) {
                if (i2 < i) {
                    i2 = -1;
                    break;
                } else if (zArr[i2] == booleanValue) {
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

    public Boolean set(int i, Boolean bool) {
        C6887OooO0oo.OooOOO0(i, size());
        boolean[] zArr = this.array;
        int i2 = this.start + i;
        boolean z = zArr[i2];
        bool.getClass();
        zArr[i2] = bool.booleanValue();
        return Boolean.valueOf(z);
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Boolean> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        boolean[] zArr = this.array;
        int i3 = this.start;
        return new Booleans$BooleanArrayAsList(zArr, i + i3, i3 + i2);
    }

    public boolean[] toBooleanArray() {
        int size = size();
        boolean[] zArr = new boolean[size];
        System.arraycopy(this.array, this.start, zArr, 0, size);
        return zArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 7);
        sb.append(this.array[this.start] ? "[true" : "[false");
        int i = this.start;
        while (true) {
            i++;
            if (i < this.end) {
                sb.append(this.array[i] ? ", true" : ", false");
            } else {
                sb.append(']');
                return sb.toString();
            }
        }
    }

    public Booleans$BooleanArrayAsList(boolean[] zArr, int i, int i2) {
        this.array = zArr;
        this.start = i;
        this.end = i2;
    }
}
