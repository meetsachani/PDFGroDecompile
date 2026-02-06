package oOOO0O0O.o0O0O00;

public final class R7N8DF4OVS {
    private final long[] keys;
    private final int size;
    private final Object[] values;

    public R7N8DF4OVS(int i, long[] jArr, Object[] objArr) {
        this.size = i;
        this.keys = jArr;
        this.values = objArr;
    }

    public final boolean DxDJysLV5r(long j, Object obj) {
        int HISPj7KHQ7 = HISPj7KHQ7(j);
        if (HISPj7KHQ7 < 0) {
            return false;
        }
        this.values[HISPj7KHQ7] = obj;
        return true;
    }

    public final int HISPj7KHQ7(long j) {
        int i = this.size - 1;
        if (i == -1) {
            return -1;
        }
        int i2 = 0;
        if (i != 0) {
            while (i2 <= i) {
                int i3 = (i2 + i) >>> 1;
                int i4 = ((this.keys[i3] - j) > 0 ? 1 : ((this.keys[i3] - j) == 0 ? 0 : -1));
                if (i4 < 0) {
                    i2 = i3 + 1;
                } else if (i4 <= 0) {
                    return i3;
                } else {
                    i = i3 - 1;
                }
            }
            return -(i2 + 1);
        }
        long j2 = this.keys[0];
        if (j2 == j) {
            return 0;
        }
        return j2 > j ? -2 : -1;
    }

    public final Object Wja3o2vx62(long j) {
        int HISPj7KHQ7 = HISPj7KHQ7(j);
        if (HISPj7KHQ7 >= 0) {
            return this.values[HISPj7KHQ7];
        }
        return null;
    }

    public final R7N8DF4OVS eyd3OXAZgV(long j, Object obj) {
        int i = this.size;
        int i2 = 0;
        int i3 = 0;
        for (Object obj2 : this.values) {
            if (obj2 != null) {
                i3++;
            }
        }
        int i4 = i3 + 1;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        if (i4 > 1) {
            int i5 = 0;
            while (true) {
                if (i2 >= i4 || i5 >= i) {
                    break;
                }
                long j2 = this.keys[i5];
                Object obj3 = this.values[i5];
                if (j2 > j) {
                    jArr[i2] = j;
                    objArr[i2] = obj;
                    i2++;
                    break;
                }
                if (obj3 != null) {
                    jArr[i2] = j2;
                    objArr[i2] = obj3;
                    i2++;
                }
                i5++;
            }
            if (i5 == i) {
                jArr[i3] = j;
                objArr[i3] = obj;
            } else {
                while (i2 < i4) {
                    long j3 = this.keys[i5];
                    Object obj4 = this.values[i5];
                    if (obj4 != null) {
                        jArr[i2] = j3;
                        objArr[i2] = obj4;
                        i2++;
                    }
                    i5++;
                }
            }
        } else {
            jArr[0] = j;
            objArr[0] = obj;
        }
        return new R7N8DF4OVS(i4, jArr, objArr);
    }
}
