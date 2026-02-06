package com.airbnb.lottie.parser.moshi;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oo.C3212BsUTWEAMAI;

final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new OyIbF7L6XB(14);
    Comparator<? super K> comparator;
    private eyd3OXAZgV entrySet;
    final C3212BsUTWEAMAI header;
    private DxDJysLV5r keySet;
    int modCount;
    int size;
    C3212BsUTWEAMAI[] table;
    int threshold;

    public LinkedHashTreeMap() {
        this((Comparator) null);
    }

    private void doubleCapacity() {
        C3212BsUTWEAMAI[] doubleCapacity = doubleCapacity(this.table);
        this.table = doubleCapacity;
        this.threshold = (doubleCapacity.length / 4) + (doubleCapacity.length / 2);
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(C3212BsUTWEAMAI bsUTWEAMAI, boolean z) {
        while (bsUTWEAMAI != null) {
            C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI.o0000OO;
            C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.o0000OOO;
            int i = 0;
            int i2 = bsUTWEAMAI2 != null ? bsUTWEAMAI2.o0000o0O : 0;
            int i3 = bsUTWEAMAI3 != null ? bsUTWEAMAI3.o0000o0O : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI3.o0000OO;
                C3212BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI3.o0000OOO;
                int i5 = bsUTWEAMAI5 != null ? bsUTWEAMAI5.o0000o0O : 0;
                if (bsUTWEAMAI4 != null) {
                    i = bsUTWEAMAI4.o0000o0O;
                }
                int i6 = i - i5;
                if (i6 == -1 || (i6 == 0 && !z)) {
                    rotateLeft(bsUTWEAMAI);
                } else {
                    rotateRight(bsUTWEAMAI3);
                    rotateLeft(bsUTWEAMAI);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                C3212BsUTWEAMAI bsUTWEAMAI6 = bsUTWEAMAI2.o0000OO;
                C3212BsUTWEAMAI bsUTWEAMAI7 = bsUTWEAMAI2.o0000OOO;
                int i7 = bsUTWEAMAI7 != null ? bsUTWEAMAI7.o0000o0O : 0;
                if (bsUTWEAMAI6 != null) {
                    i = bsUTWEAMAI6.o0000o0O;
                }
                int i8 = i - i7;
                if (i8 == 1 || (i8 == 0 && !z)) {
                    rotateRight(bsUTWEAMAI);
                } else {
                    rotateLeft(bsUTWEAMAI2);
                    rotateRight(bsUTWEAMAI);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                bsUTWEAMAI.o0000o0O = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                bsUTWEAMAI.o0000o0O = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            bsUTWEAMAI = bsUTWEAMAI.o0000OO0;
        }
    }

    private void replaceInParent(C3212BsUTWEAMAI bsUTWEAMAI, C3212BsUTWEAMAI bsUTWEAMAI2) {
        C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.o0000OO0;
        bsUTWEAMAI.o0000OO0 = null;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.o0000OO0 = bsUTWEAMAI3;
        }
        if (bsUTWEAMAI3 == null) {
            C3212BsUTWEAMAI[] bsUTWEAMAIArr = this.table;
            bsUTWEAMAIArr[bsUTWEAMAI.o0000OoO & (bsUTWEAMAIArr.length - 1)] = bsUTWEAMAI2;
        } else if (bsUTWEAMAI3.o0000OO == bsUTWEAMAI) {
            bsUTWEAMAI3.o0000OO = bsUTWEAMAI2;
        } else {
            bsUTWEAMAI3.o0000OOO = bsUTWEAMAI2;
        }
    }

    private void rotateLeft(C3212BsUTWEAMAI bsUTWEAMAI) {
        C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI.o0000OO;
        C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.o0000OOO;
        C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI3.o0000OO;
        C3212BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI3.o0000OOO;
        bsUTWEAMAI.o0000OOO = bsUTWEAMAI4;
        if (bsUTWEAMAI4 != null) {
            bsUTWEAMAI4.o0000OO0 = bsUTWEAMAI;
        }
        replaceInParent(bsUTWEAMAI, bsUTWEAMAI3);
        bsUTWEAMAI3.o0000OO = bsUTWEAMAI;
        bsUTWEAMAI.o0000OO0 = bsUTWEAMAI3;
        int i = 0;
        int max = Math.max(bsUTWEAMAI2 != null ? bsUTWEAMAI2.o0000o0O : 0, bsUTWEAMAI4 != null ? bsUTWEAMAI4.o0000o0O : 0) + 1;
        bsUTWEAMAI.o0000o0O = max;
        if (bsUTWEAMAI5 != null) {
            i = bsUTWEAMAI5.o0000o0O;
        }
        bsUTWEAMAI3.o0000o0O = Math.max(max, i) + 1;
    }

    private void rotateRight(C3212BsUTWEAMAI bsUTWEAMAI) {
        C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI.o0000OO;
        C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.o0000OOO;
        C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI2.o0000OO;
        C3212BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI2.o0000OOO;
        bsUTWEAMAI.o0000OO = bsUTWEAMAI5;
        if (bsUTWEAMAI5 != null) {
            bsUTWEAMAI5.o0000OO0 = bsUTWEAMAI;
        }
        replaceInParent(bsUTWEAMAI, bsUTWEAMAI2);
        bsUTWEAMAI2.o0000OOO = bsUTWEAMAI;
        bsUTWEAMAI.o0000OO0 = bsUTWEAMAI2;
        int i = 0;
        int max = Math.max(bsUTWEAMAI3 != null ? bsUTWEAMAI3.o0000o0O : 0, bsUTWEAMAI5 != null ? bsUTWEAMAI5.o0000o0O : 0) + 1;
        bsUTWEAMAI.o0000o0O = max;
        if (bsUTWEAMAI4 != null) {
            i = bsUTWEAMAI4.o0000o0O;
        }
        bsUTWEAMAI2.o0000o0O = Math.max(max, i) + 1;
    }

    private static int secondaryHash(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        C3212BsUTWEAMAI bsUTWEAMAI = this.header;
        C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI.o0000OOo;
        while (bsUTWEAMAI2 != bsUTWEAMAI) {
            C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI2.o0000OOo;
            bsUTWEAMAI2.o0000Oo0 = null;
            bsUTWEAMAI2.o0000OOo = null;
            bsUTWEAMAI2 = bsUTWEAMAI3;
        }
        bsUTWEAMAI.o0000Oo0 = bsUTWEAMAI;
        bsUTWEAMAI.o0000OOo = bsUTWEAMAI;
    }

    public boolean containsKey(Object obj) {
        return findByObject(obj) != null;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        eyd3OXAZgV eyd3oxazgv = this.entrySet;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this);
        this.entrySet = eyd3oxazgv2;
        return eyd3oxazgv2;
    }

    public C3212BsUTWEAMAI find(K k, boolean z) {
        int i;
        C3212BsUTWEAMAI bsUTWEAMAI;
        Comparator<? super K> comparator2 = this.comparator;
        C3212BsUTWEAMAI[] bsUTWEAMAIArr = this.table;
        int secondaryHash = secondaryHash(k.hashCode());
        int length = (bsUTWEAMAIArr.length - 1) & secondaryHash;
        C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAIArr[length];
        if (bsUTWEAMAI2 != null) {
            Comparable comparable = comparator2 == NATURAL_ORDER ? (Comparable) k : null;
            while (true) {
                Object obj = bsUTWEAMAI2.o0000Oo;
                i = comparable != null ? comparable.compareTo(obj) : comparator2.compare(k, obj);
                if (i == 0) {
                    return bsUTWEAMAI2;
                }
                C3212BsUTWEAMAI bsUTWEAMAI3 = i < 0 ? bsUTWEAMAI2.o0000OO : bsUTWEAMAI2.o0000OOO;
                if (bsUTWEAMAI3 == null) {
                    break;
                }
                bsUTWEAMAI2 = bsUTWEAMAI3;
            }
        } else {
            i = 0;
        }
        C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI2;
        int i2 = i;
        if (!z) {
            return null;
        }
        C3212BsUTWEAMAI bsUTWEAMAI5 = this.header;
        if (bsUTWEAMAI4 != null) {
            bsUTWEAMAI = new C3212BsUTWEAMAI(bsUTWEAMAI4, k, secondaryHash, bsUTWEAMAI5, bsUTWEAMAI5.o0000Oo0);
            if (i2 < 0) {
                bsUTWEAMAI4.o0000OO = bsUTWEAMAI;
            } else {
                bsUTWEAMAI4.o0000OOO = bsUTWEAMAI;
            }
            rebalance(bsUTWEAMAI4, true);
        } else if (comparator2 != NATURAL_ORDER || (k instanceof Comparable)) {
            bsUTWEAMAI = new C3212BsUTWEAMAI(bsUTWEAMAI4, k, secondaryHash, bsUTWEAMAI5, bsUTWEAMAI5.o0000Oo0);
            bsUTWEAMAIArr[length] = bsUTWEAMAI;
        } else {
            throw new ClassCastException(k.getClass().getName().concat(" is not Comparable"));
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return bsUTWEAMAI;
    }

    public C3212BsUTWEAMAI findByEntry(Map.Entry<?, ?> entry) {
        C3212BsUTWEAMAI findByObject = findByObject(entry.getKey());
        if (findByObject == null || !equal(findByObject.o0000o0, entry.getValue())) {
            return null;
        }
        return findByObject;
    }

    public C3212BsUTWEAMAI findByObject(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return find(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public V get(Object obj) {
        C3212BsUTWEAMAI findByObject = findByObject(obj);
        if (findByObject != null) {
            return findByObject.o0000o0;
        }
        return null;
    }

    public Set<K> keySet() {
        DxDJysLV5r dxDJysLV5r = this.keySet;
        if (dxDJysLV5r != null) {
            return dxDJysLV5r;
        }
        DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(this);
        this.keySet = dxDJysLV5r2;
        return dxDJysLV5r2;
    }

    public V put(K k, V v) {
        if (k != null) {
            C3212BsUTWEAMAI find = find(k, true);
            V v2 = find.o0000o0;
            find.o0000o0 = v;
            return v2;
        }
        throw new NullPointerException("key == null");
    }

    public V remove(Object obj) {
        C3212BsUTWEAMAI removeInternalByKey = removeInternalByKey(obj);
        if (removeInternalByKey != null) {
            return removeInternalByKey.o0000o0;
        }
        return null;
    }

    public void removeInternal(C3212BsUTWEAMAI bsUTWEAMAI, boolean z) {
        C3212BsUTWEAMAI bsUTWEAMAI2;
        int i;
        C3212BsUTWEAMAI bsUTWEAMAI3;
        if (z) {
            C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI.o0000Oo0;
            bsUTWEAMAI4.o0000OOo = bsUTWEAMAI.o0000OOo;
            bsUTWEAMAI.o0000OOo.o0000Oo0 = bsUTWEAMAI4;
            bsUTWEAMAI.o0000Oo0 = null;
            bsUTWEAMAI.o0000OOo = null;
        }
        C3212BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI.o0000OO;
        C3212BsUTWEAMAI bsUTWEAMAI6 = bsUTWEAMAI.o0000OOO;
        C3212BsUTWEAMAI bsUTWEAMAI7 = bsUTWEAMAI.o0000OO0;
        int i2 = 0;
        if (bsUTWEAMAI5 == null || bsUTWEAMAI6 == null) {
            if (bsUTWEAMAI5 != null) {
                replaceInParent(bsUTWEAMAI, bsUTWEAMAI5);
                bsUTWEAMAI.o0000OO = null;
            } else if (bsUTWEAMAI6 != null) {
                replaceInParent(bsUTWEAMAI, bsUTWEAMAI6);
                bsUTWEAMAI.o0000OOO = null;
            } else {
                replaceInParent(bsUTWEAMAI, (C3212BsUTWEAMAI) null);
            }
            rebalance(bsUTWEAMAI7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (bsUTWEAMAI5.o0000o0O > bsUTWEAMAI6.o0000o0O) {
            C3212BsUTWEAMAI bsUTWEAMAI8 = bsUTWEAMAI5.o0000OOO;
            while (true) {
                C3212BsUTWEAMAI bsUTWEAMAI9 = bsUTWEAMAI8;
                bsUTWEAMAI2 = bsUTWEAMAI5;
                bsUTWEAMAI5 = bsUTWEAMAI9;
                if (bsUTWEAMAI5 == null) {
                    break;
                }
                bsUTWEAMAI8 = bsUTWEAMAI5.o0000OOO;
            }
        } else {
            C3212BsUTWEAMAI bsUTWEAMAI10 = bsUTWEAMAI6.o0000OO;
            while (true) {
                C3212BsUTWEAMAI bsUTWEAMAI11 = bsUTWEAMAI6;
                bsUTWEAMAI6 = bsUTWEAMAI10;
                bsUTWEAMAI3 = bsUTWEAMAI11;
                if (bsUTWEAMAI6 == null) {
                    break;
                }
                bsUTWEAMAI10 = bsUTWEAMAI6.o0000OO;
            }
            bsUTWEAMAI2 = bsUTWEAMAI3;
        }
        removeInternal(bsUTWEAMAI2, false);
        C3212BsUTWEAMAI bsUTWEAMAI12 = bsUTWEAMAI.o0000OO;
        if (bsUTWEAMAI12 != null) {
            i = bsUTWEAMAI12.o0000o0O;
            bsUTWEAMAI2.o0000OO = bsUTWEAMAI12;
            bsUTWEAMAI12.o0000OO0 = bsUTWEAMAI2;
            bsUTWEAMAI.o0000OO = null;
        } else {
            i = 0;
        }
        C3212BsUTWEAMAI bsUTWEAMAI13 = bsUTWEAMAI.o0000OOO;
        if (bsUTWEAMAI13 != null) {
            i2 = bsUTWEAMAI13.o0000o0O;
            bsUTWEAMAI2.o0000OOO = bsUTWEAMAI13;
            bsUTWEAMAI13.o0000OO0 = bsUTWEAMAI2;
            bsUTWEAMAI.o0000OOO = null;
        }
        bsUTWEAMAI2.o0000o0O = Math.max(i, i2) + 1;
        replaceInParent(bsUTWEAMAI, bsUTWEAMAI2);
    }

    public C3212BsUTWEAMAI removeInternalByKey(Object obj) {
        C3212BsUTWEAMAI findByObject = findByObject(obj);
        if (findByObject != null) {
            removeInternal(findByObject, true);
        }
        return findByObject;
    }

    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator2) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator2 == null ? NATURAL_ORDER : comparator2;
        this.header = new C3212BsUTWEAMAI();
        C3212BsUTWEAMAI[] bsUTWEAMAIArr = new C3212BsUTWEAMAI[16];
        this.table = bsUTWEAMAIArr;
        this.threshold = (bsUTWEAMAIArr.length / 4) + (bsUTWEAMAIArr.length / 2);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, oOOO0O0O.o00oo.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.o00oo.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v0, types: [oOOO0O0O.o00oo.Wja3o2vx62, java.lang.Object] */
    public static <K, V> C3212BsUTWEAMAI[] doubleCapacity(C3212BsUTWEAMAI[] bsUTWEAMAIArr) {
        int length = bsUTWEAMAIArr.length;
        C3212BsUTWEAMAI[] bsUTWEAMAIArr2 = new C3212BsUTWEAMAI[(length * 2)];
        ? obj = new Object();
        ? obj2 = new Object();
        ? obj3 = new Object();
        for (int i = 0; i < length; i++) {
            C3212BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAIArr[i];
            if (bsUTWEAMAI != null) {
                obj.Wja3o2vx62(bsUTWEAMAI);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    C3212BsUTWEAMAI HISPj7KHQ7 = obj.HISPj7KHQ7();
                    if (HISPj7KHQ7 == null) {
                        break;
                    } else if ((HISPj7KHQ7.o0000OoO & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                obj2.Wja3o2vx62(i2);
                obj3.Wja3o2vx62(i3);
                obj.Wja3o2vx62(bsUTWEAMAI);
                while (true) {
                    C3212BsUTWEAMAI HISPj7KHQ72 = obj.HISPj7KHQ7();
                    if (HISPj7KHQ72 == null) {
                        break;
                    } else if ((HISPj7KHQ72.o0000OoO & length) == 0) {
                        obj2.HISPj7KHQ7(HISPj7KHQ72);
                    } else {
                        obj3.HISPj7KHQ7(HISPj7KHQ72);
                    }
                }
                C3212BsUTWEAMAI bsUTWEAMAI2 = null;
                bsUTWEAMAIArr2[i] = i2 > 0 ? obj2.eyd3OXAZgV() : null;
                int i4 = i + length;
                if (i3 > 0) {
                    bsUTWEAMAI2 = obj3.eyd3OXAZgV();
                }
                bsUTWEAMAIArr2[i4] = bsUTWEAMAI2;
            }
        }
        return bsUTWEAMAIArr2;
    }
}
