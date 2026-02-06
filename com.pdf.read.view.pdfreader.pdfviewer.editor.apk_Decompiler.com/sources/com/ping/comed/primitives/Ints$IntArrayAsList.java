package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;

class Ints$IntArrayAsList extends AbstractList<Integer> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final int[] array;
    final int end;
    final int start;

    public Ints$IntArrayAsList(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.array;
            int intValue = ((Integer) obj).intValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7318Wja3o2vx62.HISPj7KHQ7;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (iArr[i] == intValue) {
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
        if (!(obj instanceof Ints$IntArrayAsList)) {
            return super.equals(obj);
        }
        Ints$IntArrayAsList ints$IntArrayAsList = (Ints$IntArrayAsList) obj;
        int size = size();
        if (ints$IntArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != ints$IntArrayAsList.array[ints$IntArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public Integer get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Integer.valueOf(this.array[this.start + i]);
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            int i3 = this.array[i2];
            int i4 = C7318Wja3o2vx62.HISPj7KHQ7;
            i = (i * 31) + i3;
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.array;
            int intValue = ((Integer) obj).intValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7318Wja3o2vx62.HISPj7KHQ7;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (iArr[i] == intValue) {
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
        if (obj instanceof Integer) {
            int[] iArr = this.array;
            int intValue = ((Integer) obj).intValue();
            int i = this.start;
            int i2 = this.end;
            int i3 = C7318Wja3o2vx62.HISPj7KHQ7;
            while (true) {
                i2--;
                if (i2 >= i) {
                    if (iArr[i2] == intValue) {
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

    public Integer set(int i, Integer num) {
        C6887OooO0oo.OooOOO0(i, size());
        int[] iArr = this.array;
        int i2 = this.start + i;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Integer> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        int[] iArr = this.array;
        int i3 = this.start;
        return new Ints$IntArrayAsList(iArr, i + i3, i3 + i2);
    }

    public int[] toIntArray() {
        int size = size();
        int[] iArr = new int[size];
        System.arraycopy(this.array, this.start, iArr, 0, size);
        return iArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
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

    public Ints$IntArrayAsList(int[] iArr, int i, int i2) {
        this.array = iArr;
        this.start = i;
        this.end = i2;
    }
}
