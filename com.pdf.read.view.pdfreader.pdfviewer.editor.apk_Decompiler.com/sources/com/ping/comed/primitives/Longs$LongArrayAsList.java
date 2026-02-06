package com.ping.comed.primitives;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

class Longs$LongArrayAsList extends AbstractList<Long> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final long[] array;
    final int end;
    final int start;

    public Longs$LongArrayAsList(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    public boolean contains(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long longValue = ((Long) obj).longValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (jArr[i] == longValue) {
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
        if (!(obj instanceof Longs$LongArrayAsList)) {
            return super.equals(obj);
        }
        Longs$LongArrayAsList longs$LongArrayAsList = (Longs$LongArrayAsList) obj;
        int size = size();
        if (longs$LongArrayAsList.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.array[this.start + i] != longs$LongArrayAsList.array[longs$LongArrayAsList.start + i]) {
                return false;
            }
        }
        return true;
    }

    public Long get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Long.valueOf(this.array[this.start + i]);
    }

    public int hashCode() {
        int i = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            long j = this.array[i2];
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long longValue = ((Long) obj).longValue();
            int i = this.start;
            int i2 = this.end;
            while (true) {
                if (i >= i2) {
                    i = -1;
                    break;
                } else if (jArr[i] == longValue) {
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
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long longValue = ((Long) obj).longValue();
            int i = this.start;
            int i2 = this.end - 1;
            while (true) {
                if (i2 < i) {
                    i2 = -1;
                    break;
                } else if (jArr[i2] == longValue) {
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

    public Long set(int i, Long l) {
        C6887OooO0oo.OooOOO0(i, size());
        long[] jArr = this.array;
        int i2 = this.start + i;
        long j = jArr[i2];
        l.getClass();
        jArr[i2] = l.longValue();
        return Long.valueOf(j);
    }

    public int size() {
        return this.end - this.start;
    }

    public List<Long> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        if (i == i2) {
            return Collections.emptyList();
        }
        long[] jArr = this.array;
        int i3 = this.start;
        return new Longs$LongArrayAsList(jArr, i + i3, i3 + i2);
    }

    public long[] toLongArray() {
        int size = size();
        long[] jArr = new long[size];
        System.arraycopy(this.array, this.start, jArr, 0, size);
        return jArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 10);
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

    public Longs$LongArrayAsList(long[] jArr, int i, int i2) {
        this.array = jArr;
        this.start = i;
        this.end = i2;
    }
}
