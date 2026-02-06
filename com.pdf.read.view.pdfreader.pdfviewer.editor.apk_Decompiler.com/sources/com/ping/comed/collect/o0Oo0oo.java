package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Comparator;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9847o000OoO;

public final class o0Oo0oo extends C9847o000OoO {
    /* access modifiers changed from: private */
    public int distinctElements;
    /* access modifiers changed from: private */
    public final Object elem;
    /* access modifiers changed from: private */
    public int elemCount;
    private int height;
    /* access modifiers changed from: private */
    public o0Oo0oo left;
    /* access modifiers changed from: private */
    public o0Oo0oo pred;
    /* access modifiers changed from: private */
    public o0Oo0oo right;
    /* access modifiers changed from: private */
    public o0Oo0oo succ;
    /* access modifiers changed from: private */
    public long totalCount;

    public o0Oo0oo(Object obj, int i) {
        C6887OooO0oo.OooO(i > 0);
        this.elem = obj;
        this.elemCount = i;
        this.totalCount = (long) i;
        this.distinctElements = 1;
        this.height = 1;
        this.left = null;
        this.right = null;
    }

    public final o0Oo0oo OooO() {
        o0Oo0oo o0oo0oo = this.left;
        int i = 0;
        int i2 = o0oo0oo == null ? 0 : o0oo0oo.height;
        o0Oo0oo o0oo0oo2 = this.right;
        int i3 = i2 - (o0oo0oo2 == null ? 0 : o0oo0oo2.height);
        if (i3 == -2) {
            o0Oo0oo o0oo0oo3 = o0oo0oo2.left;
            int i4 = o0oo0oo3 == null ? 0 : o0oo0oo3.height;
            o0Oo0oo o0oo0oo4 = o0oo0oo2.right;
            if (o0oo0oo4 != null) {
                i = o0oo0oo4.height;
            }
            if (i4 - i > 0) {
                this.right = o0oo0oo2.OooOOOo();
            }
            return OooOOOO();
        } else if (i3 != 2) {
            OooOO0O();
            return this;
        } else {
            o0Oo0oo o0oo0oo5 = o0oo0oo.left;
            int i5 = o0oo0oo5 == null ? 0 : o0oo0oo5.height;
            o0Oo0oo o0oo0oo6 = o0oo0oo.right;
            if (o0oo0oo6 != null) {
                i = o0oo0oo6.height;
            }
            if (i5 - i < 0) {
                this.left = o0oo0oo.OooOOOO();
            }
            return OooOOOo();
        }
    }

    public final o0Oo0oo OooO0O0(Comparator comparator, Object obj, int i, int[] iArr) {
        int compare = comparator.compare(obj, this.elem);
        boolean z = false;
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            if (o0oo0oo == null) {
                iArr[0] = 0;
                OooO0OO(i, obj);
                return this;
            }
            int i2 = o0oo0oo.height;
            o0Oo0oo OooO0O0 = o0oo0oo.OooO0O0(comparator, obj, i, iArr);
            this.left = OooO0O0;
            if (iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) i;
            return OooO0O0.height == i2 ? this : OooO();
        } else if (compare > 0) {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                iArr[0] = 0;
                OooO0Oo(i, obj);
                return this;
            }
            int i3 = o0oo0oo2.height;
            o0Oo0oo OooO0O02 = o0oo0oo2.OooO0O0(comparator, obj, i, iArr);
            this.right = OooO0O02;
            if (iArr[0] == 0) {
                this.distinctElements++;
            }
            this.totalCount += (long) i;
            return OooO0O02.height == i3 ? this : OooO();
        } else {
            int i4 = this.elemCount;
            iArr[0] = i4;
            long j = (long) i;
            if (((long) i4) + j <= 2147483647L) {
                z = true;
            }
            C6887OooO0oo.OooO(z);
            this.elemCount += i;
            this.totalCount += j;
            return this;
        }
    }

    public final void OooO0OO(int i, Object obj) {
        o0Oo0oo o0oo0oo = new o0Oo0oo(obj, i);
        this.left = o0oo0oo;
        TreeMultiset.successor(this.pred, o0oo0oo, this);
        this.height = Math.max(2, this.height);
        this.distinctElements++;
        this.totalCount += (long) i;
    }

    public final void OooO0Oo(int i, Object obj) {
        o0Oo0oo o0oo0oo = new o0Oo0oo(obj, i);
        this.right = o0oo0oo;
        TreeMultiset.successor(this, o0oo0oo, this.succ);
        this.height = Math.max(2, this.height);
        this.distinctElements++;
        this.totalCount += (long) i;
    }

    public final int OooO0o(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            if (o0oo0oo == null) {
                return 0;
            }
            return o0oo0oo.OooO0o(comparator, obj);
        } else if (compare <= 0) {
            return this.elemCount;
        } else {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                return 0;
            }
            return o0oo0oo2.OooO0o(comparator, obj);
        }
    }

    public final o0Oo0oo OooO0o0(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            return o0oo0oo == null ? this : (o0Oo0oo) C9591OooOO0o.OooOO0O(o0oo0oo.OooO0o0(comparator, obj), this);
        } else if (compare == 0) {
            return this;
        } else {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                return null;
            }
            return o0oo0oo2.OooO0o0(comparator, obj);
        }
    }

    public final o0Oo0oo OooO0oO() {
        int i = this.elemCount;
        this.elemCount = 0;
        TreeMultiset.successor(this.pred, this.succ);
        o0Oo0oo o0oo0oo = this.left;
        if (o0oo0oo == null) {
            return this.right;
        }
        o0Oo0oo o0oo0oo2 = this.right;
        if (o0oo0oo2 == null) {
            return o0oo0oo;
        }
        if (o0oo0oo.height >= o0oo0oo2.height) {
            o0Oo0oo o0oo0oo3 = this.pred;
            o0oo0oo3.left = o0oo0oo.OooOOO0(o0oo0oo3);
            o0oo0oo3.right = this.right;
            o0oo0oo3.distinctElements = this.distinctElements - 1;
            o0oo0oo3.totalCount = this.totalCount - ((long) i);
            return o0oo0oo3.OooO();
        }
        o0Oo0oo o0oo0oo4 = this.succ;
        o0oo0oo4.right = o0oo0oo2.OooOOO(o0oo0oo4);
        o0oo0oo4.left = this.left;
        o0oo0oo4.distinctElements = this.distinctElements - 1;
        o0oo0oo4.totalCount = this.totalCount - ((long) i);
        return o0oo0oo4.OooO();
    }

    public final o0Oo0oo OooO0oo(Comparator comparator, Object obj) {
        int compare = comparator.compare(obj, this.elem);
        if (compare > 0) {
            o0Oo0oo o0oo0oo = this.right;
            return o0oo0oo == null ? this : (o0Oo0oo) C9591OooOO0o.OooOO0O(o0oo0oo.OooO0oo(comparator, obj), this);
        } else if (compare == 0) {
            return this;
        } else {
            o0Oo0oo o0oo0oo2 = this.left;
            if (o0oo0oo2 == null) {
                return null;
            }
            return o0oo0oo2.OooO0oo(comparator, obj);
        }
    }

    public final void OooOO0() {
        this.distinctElements = TreeMultiset.distinctElements(this.right) + TreeMultiset.distinctElements(this.left) + 1;
        long j = (long) this.elemCount;
        o0Oo0oo o0oo0oo = this.left;
        long j2 = 0;
        long j3 = (o0oo0oo == null ? 0 : o0oo0oo.totalCount) + j;
        o0Oo0oo o0oo0oo2 = this.right;
        if (o0oo0oo2 != null) {
            j2 = o0oo0oo2.totalCount;
        }
        this.totalCount = j2 + j3;
        OooOO0O();
    }

    public final void OooOO0O() {
        o0Oo0oo o0oo0oo = this.left;
        int i = 0;
        int i2 = o0oo0oo == null ? 0 : o0oo0oo.height;
        o0Oo0oo o0oo0oo2 = this.right;
        if (o0oo0oo2 != null) {
            i = o0oo0oo2.height;
        }
        this.height = Math.max(i2, i) + 1;
    }

    public final o0Oo0oo OooOO0o(Comparator comparator, Object obj, int i, int[] iArr) {
        long j;
        int i2;
        long j2;
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            if (o0oo0oo == null) {
                iArr[0] = 0;
                return this;
            }
            this.left = o0oo0oo.OooOO0o(comparator, obj, i, iArr);
            int i3 = iArr[0];
            if (i3 > 0) {
                if (i >= i3) {
                    this.distinctElements--;
                    j2 = this.totalCount;
                    i2 = i3;
                } else {
                    i2 = i;
                    j2 = this.totalCount;
                }
                this.totalCount = j2 - ((long) i2);
            }
            return i3 == 0 ? this : OooO();
        } else if (compare > 0) {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.right = o0oo0oo2.OooOO0o(comparator, obj, i, iArr);
            int i4 = iArr[0];
            if (i4 > 0) {
                if (i >= i4) {
                    this.distinctElements--;
                    j = this.totalCount;
                } else {
                    i4 = i;
                    j = this.totalCount;
                }
                this.totalCount = j - ((long) i4);
            }
            return OooO();
        } else {
            int i5 = this.elemCount;
            iArr[0] = i5;
            if (i >= i5) {
                return OooO0oO();
            }
            this.elemCount = i5 - i;
            this.totalCount -= (long) i;
            return this;
        }
    }

    public final o0Oo0oo OooOOO(o0Oo0oo o0oo0oo) {
        o0Oo0oo o0oo0oo2 = this.left;
        if (o0oo0oo2 == null) {
            return this.right;
        }
        this.left = o0oo0oo2.OooOOO(o0oo0oo);
        this.distinctElements--;
        this.totalCount -= (long) o0oo0oo.elemCount;
        return OooO();
    }

    public final o0Oo0oo OooOOO0(o0Oo0oo o0oo0oo) {
        o0Oo0oo o0oo0oo2 = this.right;
        if (o0oo0oo2 == null) {
            return this.left;
        }
        this.right = o0oo0oo2.OooOOO0(o0oo0oo);
        this.distinctElements--;
        this.totalCount -= (long) o0oo0oo.elemCount;
        return OooO();
    }

    public final o0Oo0oo OooOOOO() {
        C6887OooO0oo.OooOOo0(this.right != null);
        o0Oo0oo o0oo0oo = this.right;
        this.right = o0oo0oo.left;
        o0oo0oo.left = this;
        o0oo0oo.totalCount = this.totalCount;
        o0oo0oo.distinctElements = this.distinctElements;
        OooOO0();
        o0oo0oo.OooOO0O();
        return o0oo0oo;
    }

    public final o0Oo0oo OooOOOo() {
        C6887OooO0oo.OooOOo0(this.left != null);
        o0Oo0oo o0oo0oo = this.left;
        this.left = o0oo0oo.right;
        o0oo0oo.right = this;
        o0oo0oo.totalCount = this.totalCount;
        o0oo0oo.distinctElements = this.distinctElements;
        OooOO0();
        o0oo0oo.OooOO0O();
        return o0oo0oo;
    }

    public final o0Oo0oo OooOOo(Comparator comparator, Object obj, int i, int[] iArr) {
        int i2;
        long j;
        int i3;
        int i4;
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            if (o0oo0oo == null) {
                iArr[0] = 0;
                if (i > 0) {
                    OooO0OO(i, obj);
                }
                return this;
            }
            this.left = o0oo0oo.OooOOo(comparator, obj, i, iArr);
            if (i != 0 || iArr[0] == 0) {
                if (i > 0 && iArr[0] == 0) {
                    i4 = this.distinctElements + 1;
                }
                j = this.totalCount;
                i2 = iArr[0];
            } else {
                i4 = this.distinctElements - 1;
            }
            this.distinctElements = i4;
            j = this.totalCount;
            i2 = iArr[0];
        } else if (compare > 0) {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                iArr[0] = 0;
                if (i > 0) {
                    OooO0Oo(i, obj);
                }
                return this;
            }
            this.right = o0oo0oo2.OooOOo(comparator, obj, i, iArr);
            if (i != 0 || iArr[0] == 0) {
                if (i > 0 && iArr[0] == 0) {
                    i3 = this.distinctElements + 1;
                }
                j = this.totalCount;
                i2 = iArr[0];
            } else {
                i3 = this.distinctElements - 1;
            }
            this.distinctElements = i3;
            j = this.totalCount;
            i2 = iArr[0];
        } else {
            int i5 = this.elemCount;
            iArr[0] = i5;
            if (i == 0) {
                return OooO0oO();
            }
            this.totalCount += (long) (i - i5);
            this.elemCount = i;
            return this;
        }
        this.totalCount = j + ((long) (i - i2));
        return OooO();
    }

    public final o0Oo0oo OooOOo0(Comparator comparator, Object obj, int i, int i2, int[] iArr) {
        int i3;
        int i4;
        int compare = comparator.compare(obj, this.elem);
        if (compare < 0) {
            o0Oo0oo o0oo0oo = this.left;
            if (o0oo0oo == null) {
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    OooO0OO(i2, obj);
                }
                return this;
            }
            this.left = o0oo0oo.OooOOo0(comparator, obj, i, i2, iArr);
            int i5 = iArr[0];
            if (i5 == i) {
                if (i2 != 0 || i5 == 0) {
                    if (i2 > 0 && i5 == 0) {
                        i4 = this.distinctElements + 1;
                    }
                    this.totalCount += (long) (i2 - i5);
                } else {
                    i4 = this.distinctElements - 1;
                }
                this.distinctElements = i4;
                this.totalCount += (long) (i2 - i5);
            }
            return OooO();
        } else if (compare > 0) {
            o0Oo0oo o0oo0oo2 = this.right;
            if (o0oo0oo2 == null) {
                iArr[0] = 0;
                if (i == 0 && i2 > 0) {
                    OooO0Oo(i2, obj);
                }
                return this;
            }
            this.right = o0oo0oo2.OooOOo0(comparator, obj, i, i2, iArr);
            int i6 = iArr[0];
            if (i6 == i) {
                if (i2 != 0 || i6 == 0) {
                    if (i2 > 0 && i6 == 0) {
                        i3 = this.distinctElements + 1;
                    }
                    this.totalCount += (long) (i2 - i6);
                } else {
                    i3 = this.distinctElements - 1;
                }
                this.distinctElements = i3;
                this.totalCount += (long) (i2 - i6);
            }
            return OooO();
        } else {
            int i7 = this.elemCount;
            iArr[0] = i7;
            if (i == i7) {
                if (i2 == 0) {
                    return OooO0oO();
                }
                this.totalCount += (long) (i2 - i7);
                this.elemCount = i2;
            }
            return this;
        }
    }

    public final int getCount() {
        return this.elemCount;
    }

    public final Object getElement() {
        return this.elem;
    }

    public final String toString() {
        Object obj = this.elem;
        int i = this.elemCount;
        int i2 = C7001Ooooo00.HISPj7KHQ7;
        return new Multisets$ImmutableEntry(obj, i).toString();
    }
}
