package com.google.common.collect;

import java.util.Comparator;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o0000oO {
    /* access modifiers changed from: private */
    public int distinctElements;
    private final Object elem;
    /* access modifiers changed from: private */
    public int elemCount;
    private int height;
    /* access modifiers changed from: private */
    public o0000oO left;
    /* access modifiers changed from: private */
    public o0000oO pred;
    /* access modifiers changed from: private */
    public o0000oO right;
    /* access modifiers changed from: private */
    public o0000oO succ;
    /* access modifiers changed from: private */
    public long totalCount;

    public o0000oO(Object obj, int i) {
        C5505OooOOO0.Oooo0o(i > 0);
        this.elem = obj;
        this.elemCount = i;
        this.totalCount = (long) i;
        this.distinctElements = 1;
        this.height = 1;
        this.left = null;
        this.right = null;
    }

    public static o0000oO HISPj7KHQ7(o0000oO o0000oo) {
        o0000oO o0000oo2 = o0000oo.pred;
        Objects.requireNonNull(o0000oo2);
        return o0000oo2;
    }

    public static o0000oO OooO00o(o0000oO o0000oo) {
        o0000oO o0000oo2 = o0000oo.succ;
        Objects.requireNonNull(o0000oo2);
        return o0000oo2;
    }

    public final o0000oO OooO() {
        int i = this.elemCount;
        this.elemCount = 0;
        o0000oO o0000oo = this.pred;
        Objects.requireNonNull(o0000oo);
        o0000oO o0000oo2 = this.succ;
        Objects.requireNonNull(o0000oo2);
        TreeMultiset.successor(o0000oo, o0000oo2);
        o0000oO o0000oo3 = this.left;
        if (o0000oo3 == null) {
            return this.right;
        }
        o0000oO o0000oo4 = this.right;
        if (o0000oo4 == null) {
            return o0000oo3;
        }
        if (o0000oo3.height >= o0000oo4.height) {
            o0000oO o0000oo5 = this.pred;
            Objects.requireNonNull(o0000oo5);
            o0000oo5.left = this.left.OooOOo0(o0000oo5);
            o0000oo5.right = this.right;
            o0000oo5.distinctElements = this.distinctElements - 1;
            o0000oo5.totalCount = this.totalCount - ((long) i);
            return o0000oo5.OooOOO0();
        }
        o0000oO o0000oo6 = this.succ;
        Objects.requireNonNull(o0000oo6);
        o0000oo6.right = this.right.OooOOo(o0000oo6);
        o0000oo6.left = this.left;
        o0000oo6.distinctElements = this.distinctElements - 1;
        o0000oo6.totalCount = this.totalCount - ((long) i);
        return o0000oo6.OooOOO0();
    }

    public final o0000oO OooO0Oo(Comparator comparator, Object obj, int i, int[] iArr) {
        int compare = comparator.compare(obj, this.elem);
        boolean z = true;
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            if (o0000oo == null) {
                iArr[0] = 0;
                OooO0o0(i, obj);
                return this;
            }
            int i2 = o0000oo.height;
            o0000oO OooO0Oo = o0000oo.OooO0Oo(comparator, obj, i, iArr);
            this.left = OooO0Oo;
            if (iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) i;
            return OooO0Oo.height == i2 ? this : OooOOO0();
        } else if (compare > 0) {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                iArr[0] = 0;
                OooO0o(i, obj);
                return this;
            }
            int i3 = o0000oo2.height;
            o0000oO OooO0Oo2 = o0000oo2.OooO0Oo(comparator, obj, i, iArr);
            this.right = OooO0Oo2;
            if (iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) i;
            return OooO0Oo2.height == i3 ? this : OooOOO0();
        } else {
            int i4 = this.elemCount;
            iArr[0] = i4;
            long j = (long) i;
            if (((long) i4) + j > 2147483647L) {
                z = false;
            }
            C5505OooOOO0.Oooo0o(z);
            this.elemCount += i;
            this.totalCount += j;
            return this;
        }
    }

    public final void OooO0o(int i, Object obj) {
        o0000oO o0000oo = new o0000oO(obj, i);
        this.right = o0000oo;
        o0000oO o0000oo2 = this.succ;
        Objects.requireNonNull(o0000oo2);
        TreeMultiset.successor(this, o0000oo, o0000oo2);
        this.height = Math.max(2, this.height);
        this.distinctElements++;
        this.totalCount += (long) i;
    }

    public final void OooO0o0(int i, Object obj) {
        this.left = new o0000oO(obj, i);
        o0000oO o0000oo = this.pred;
        Objects.requireNonNull(o0000oo);
        TreeMultiset.successor(o0000oo, this.left, this);
        this.height = Math.max(2, this.height);
        this.distinctElements++;
        this.totalCount += (long) i;
    }

    public final o0000oO OooO0oO(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            return o0000oo == null ? this : (o0000oO) C3595DxDJysLV5r.OooOo(o0000oo.OooO0oO(comparator, obj), this);
        } else if (compare == 0) {
            return this;
        } else {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                return null;
            }
            return o0000oo2.OooO0oO(comparator, obj);
        }
    }

    public final int OooO0oo(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            if (o0000oo == null) {
                return 0;
            }
            return o0000oo.OooO0oo(comparator, obj);
        } else if (compare <= 0) {
            return this.elemCount;
        } else {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                return 0;
            }
            return o0000oo2.OooO0oo(comparator, obj);
        }
    }

    public final o0000oO OooOO0(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare > 0) {
            o0000oO o0000oo = this.right;
            return o0000oo == null ? this : (o0000oO) C3595DxDJysLV5r.OooOo(o0000oo.OooOO0(comparator, obj), this);
        } else if (compare == 0) {
            return this;
        } else {
            o0000oO o0000oo2 = this.left;
            if (o0000oo2 == null) {
                return null;
            }
            return o0000oo2.OooOO0(comparator, obj);
        }
    }

    public final int OooOO0O() {
        return this.elemCount;
    }

    public final Object OooOO0o() {
        return this.elem;
    }

    public final void OooOOO() {
        this.distinctElements = TreeMultiset.distinctElements(this.right) + TreeMultiset.distinctElements(this.left) + 1;
        long j = (long) this.elemCount;
        o0000oO o0000oo = this.left;
        long j2 = 0;
        long j3 = (o0000oo == null ? 0 : o0000oo.totalCount) + j;
        o0000oO o0000oo2 = this.right;
        if (o0000oo2 != null) {
            j2 = o0000oo2.totalCount;
        }
        this.totalCount = j2 + j3;
        OooOOOO();
    }

    public final o0000oO OooOOO0() {
        o0000oO o0000oo = this.left;
        int i = 0;
        int i2 = o0000oo == null ? 0 : o0000oo.height;
        o0000oO o0000oo2 = this.right;
        int i3 = i2 - (o0000oo2 == null ? 0 : o0000oo2.height);
        if (i3 == -2) {
            Objects.requireNonNull(o0000oo2);
            o0000oO o0000oo3 = this.right;
            o0000oO o0000oo4 = o0000oo3.left;
            int i4 = o0000oo4 == null ? 0 : o0000oo4.height;
            o0000oO o0000oo5 = o0000oo3.right;
            if (o0000oo5 != null) {
                i = o0000oo5.height;
            }
            if (i4 - i > 0) {
                this.right = o0000oo3.OooOo00();
            }
            return OooOOoo();
        } else if (i3 != 2) {
            OooOOOO();
            return this;
        } else {
            Objects.requireNonNull(o0000oo);
            o0000oO o0000oo6 = this.left;
            o0000oO o0000oo7 = o0000oo6.left;
            int i5 = o0000oo7 == null ? 0 : o0000oo7.height;
            o0000oO o0000oo8 = o0000oo6.right;
            if (o0000oo8 != null) {
                i = o0000oo8.height;
            }
            if (i5 - i < 0) {
                this.left = o0000oo6.OooOOoo();
            }
            return OooOo00();
        }
    }

    public final void OooOOOO() {
        o0000oO o0000oo = this.left;
        int i = 0;
        int i2 = o0000oo == null ? 0 : o0000oo.height;
        o0000oO o0000oo2 = this.right;
        if (o0000oo2 != null) {
            i = o0000oo2.height;
        }
        this.height = Math.max(i2, i) + 1;
    }

    public final o0000oO OooOOOo(Comparator comparator, Object obj, int i, int[] iArr) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            if (o0000oo == null) {
                iArr[0] = 0;
                return this;
            }
            this.left = o0000oo.OooOOOo(comparator, obj, i, iArr);
            int i2 = iArr[0];
            if (i2 > 0) {
                if (i >= i2) {
                    this.distinctElements--;
                    this.totalCount -= (long) i2;
                } else {
                    this.totalCount -= (long) i;
                }
            }
            return i2 == 0 ? this : OooOOO0();
        } else if (compare > 0) {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.right = o0000oo2.OooOOOo(comparator, obj, i, iArr);
            int i3 = iArr[0];
            if (i3 > 0) {
                if (i >= i3) {
                    this.distinctElements--;
                    this.totalCount -= (long) i3;
                } else {
                    this.totalCount -= (long) i;
                }
            }
            return OooOOO0();
        } else {
            int i4 = this.elemCount;
            iArr[0] = i4;
            if (i >= i4) {
                return OooO();
            }
            this.elemCount = i4 - i;
            this.totalCount -= (long) i;
            return this;
        }
    }

    public final o0000oO OooOOo(o0000oO o0000oo) {
        o0000oO o0000oo2 = this.left;
        if (o0000oo2 == null) {
            return this.right;
        }
        this.left = o0000oo2.OooOOo(o0000oo);
        this.distinctElements--;
        this.totalCount -= (long) o0000oo.elemCount;
        return OooOOO0();
    }

    public final o0000oO OooOOo0(o0000oO o0000oo) {
        o0000oO o0000oo2 = this.right;
        if (o0000oo2 == null) {
            return this.left;
        }
        this.right = o0000oo2.OooOOo0(o0000oo);
        this.distinctElements--;
        this.totalCount -= (long) o0000oo.elemCount;
        return OooOOO0();
    }

    public final o0000oO OooOOoo() {
        C5505OooOOO0.OoooOo0(this.right != null);
        o0000oO o0000oo = this.right;
        this.right = o0000oo.left;
        o0000oo.left = this;
        o0000oo.totalCount = this.totalCount;
        o0000oo.distinctElements = this.distinctElements;
        OooOOO();
        o0000oo.OooOOOO();
        return o0000oo;
    }

    public final o0000oO OooOo0(Comparator comparator, Object obj, int i, int i2, int[] iArr) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            if (o0000oo == null) {
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    OooO0o0(i2, obj);
                }
                return this;
            }
            this.left = o0000oo.OooOo0(comparator, obj, i, i2, iArr);
            int i3 = iArr[0];
            if (i3 == i) {
                if (i2 == 0 && i3 != 0) {
                    this.distinctElements--;
                } else if (i2 > 0 && i3 == 0) {
                    this.distinctElements++;
                }
                this.totalCount += (long) (i2 - i3);
            }
            return OooOOO0();
        } else if (compare > 0) {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    OooO0o(i2, obj);
                }
                return this;
            }
            this.right = o0000oo2.OooOo0(comparator, obj, i, i2, iArr);
            int i4 = iArr[0];
            if (i4 == i) {
                if (i2 == 0 && i4 != 0) {
                    this.distinctElements--;
                } else if (i2 > 0 && i4 == 0) {
                    this.distinctElements++;
                }
                this.totalCount += (long) (i2 - i4);
            }
            return OooOOO0();
        } else {
            int i5 = this.elemCount;
            iArr[0] = i5;
            if (i == i5) {
                if (i2 == 0) {
                    return OooO();
                }
                this.totalCount += (long) (i2 - i5);
                this.elemCount = i2;
            }
            return this;
        }
    }

    public final o0000oO OooOo00() {
        C5505OooOOO0.OoooOo0(this.left != null);
        o0000oO o0000oo = this.left;
        this.left = o0000oo.right;
        o0000oo.right = this;
        o0000oo.totalCount = this.totalCount;
        o0000oo.distinctElements = this.distinctElements;
        OooOOO();
        o0000oo.OooOOOO();
        return o0000oo;
    }

    public final o0000oO OooOo0O(Comparator comparator, Object obj, int i, int[] iArr) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0000oO o0000oo = this.left;
            if (o0000oo == null) {
                iArr[0] = 0;
                if (i > 0) {
                    OooO0o0(i, obj);
                }
                return this;
            }
            this.left = o0000oo.OooOo0O(comparator, obj, i, iArr);
            if (i == 0 && iArr[0] != 0) {
                this.distinctElements--;
            } else if (i > 0 && iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) (i - iArr[0]);
            return OooOOO0();
        } else if (compare > 0) {
            o0000oO o0000oo2 = this.right;
            if (o0000oo2 == null) {
                iArr[0] = 0;
                if (i > 0) {
                    OooO0o(i, obj);
                }
                return this;
            }
            this.right = o0000oo2.OooOo0O(comparator, obj, i, iArr);
            if (i == 0 && iArr[0] != 0) {
                this.distinctElements--;
            } else if (i > 0 && iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) (i - iArr[0]);
            return OooOOO0();
        } else {
            int i2 = this.elemCount;
            iArr[0] = i2;
            if (i == 0) {
                return OooO();
            }
            this.totalCount += (long) (i - i2);
            this.elemCount = i;
            return this;
        }
    }

    public final String toString() {
        return new Multisets$ImmutableEntry(this.elem, this.elemCount).toString();
    }

    public o0000oO() {
        this.elem = null;
        this.elemCount = 1;
    }
}
