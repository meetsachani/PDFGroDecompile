package oOOO0O0O.oO00o0Oo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.oO00o0Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7422R7N8DF4OVS implements Map {
    /* access modifiers changed from: private */
    public Object[] mapArr;

    public final int DxDJysLV5r(Object obj) {
        if (!isEmpty() && obj != null) {
            int i = 0;
            while (true) {
                Object[] objArr = this.mapArr;
                if (i >= objArr.length) {
                    break;
                } else if (obj.equals(objArr[i])) {
                    return i;
                } else {
                    i += 2;
                }
            }
        }
        return -1;
    }

    public final void clear() {
        this.mapArr = null;
    }

    public final boolean containsKey(Object obj) {
        return DxDJysLV5r(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        int i = -1;
        if (!isEmpty() && obj != null) {
            int i2 = 1;
            while (true) {
                Object[] objArr = this.mapArr;
                if (i2 >= objArr.length) {
                    break;
                } else if (obj.equals(objArr[i2])) {
                    i = i2;
                    break;
                } else {
                    i2 += 2;
                }
            }
        }
        return i >= 0;
    }

    public final Set entrySet() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < this.mapArr.length; i += 2) {
            linkedHashSet.add(new C7419BsUTWEAMAI(this, i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public final Object get(Object obj) {
        int DxDJysLV5r = DxDJysLV5r(obj);
        if (DxDJysLV5r < 0) {
            return null;
        }
        return this.mapArr[DxDJysLV5r + 1];
    }

    public final boolean isEmpty() {
        Object[] objArr = this.mapArr;
        return objArr == null || objArr.length == 0;
    }

    public final Set keySet() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (true) {
            Object[] objArr = this.mapArr;
            if (i >= objArr.length) {
                return Collections.unmodifiableSet(linkedHashSet);
            }
            linkedHashSet.add(objArr[i]);
            i += 2;
        }
    }

    public final Object put(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw new NullPointerException("Key or value must not be null.");
        } else if (this.mapArr == null) {
            this.mapArr = new Object[]{obj, obj2};
            return null;
        } else {
            int DxDJysLV5r = DxDJysLV5r(obj);
            if (DxDJysLV5r < 0) {
                Object[] objArr = this.mapArr;
                int length = objArr.length;
                Object[] objArr2 = new Object[(length + 2)];
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr2[length] = obj;
                objArr2[length + 1] = obj2;
                this.mapArr = objArr2;
                return null;
            }
            Object[] objArr3 = this.mapArr;
            int i = DxDJysLV5r + 1;
            Object obj3 = objArr3[i];
            objArr3[i] = obj2;
            return obj3;
        }
    }

    public final void putAll(Map map) {
        Object[] objArr = this.mapArr;
        int i = 0;
        if (objArr == null || objArr.length == 0) {
            this.mapArr = new Object[(map.size() << 1)];
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new NullPointerException("Key or value must not be null.");
                }
                int i2 = i + 1;
                this.mapArr[i] = entry.getKey();
                i += 2;
                this.mapArr[i2] = entry.getValue();
            }
            return;
        }
        int length = objArr.length;
        int size = (map.size() << 1) + length;
        Object[] objArr2 = new Object[size];
        System.arraycopy(this.mapArr, 0, objArr2, 0, length);
        for (Map.Entry entry2 : map.entrySet()) {
            if (entry2.getKey() == null || entry2.getValue() == null) {
                throw new NullPointerException("Key or value must not be null.");
            }
            int DxDJysLV5r = DxDJysLV5r(entry2.getKey());
            if (DxDJysLV5r >= 0) {
                objArr2[DxDJysLV5r + 1] = entry2.getValue();
            } else {
                int i3 = length + 1;
                objArr2[length] = entry2.getKey();
                length += 2;
                objArr2[i3] = entry2.getValue();
            }
        }
        if (length < size) {
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr2 = objArr3;
        }
        this.mapArr = objArr2;
    }

    public final Object remove(Object obj) {
        int DxDJysLV5r = DxDJysLV5r(obj);
        if (DxDJysLV5r < 0) {
            return null;
        }
        Object[] objArr = this.mapArr;
        Object obj2 = objArr[DxDJysLV5r + 1];
        int length = objArr.length;
        if (length == 2) {
            this.mapArr = null;
        } else {
            Object[] objArr2 = new Object[(length - 2)];
            System.arraycopy(objArr, 0, objArr2, 0, DxDJysLV5r);
            System.arraycopy(this.mapArr, DxDJysLV5r + 2, objArr2, DxDJysLV5r, (length - DxDJysLV5r) - 2);
            this.mapArr = objArr2;
        }
        return obj2;
    }

    public final int size() {
        Object[] objArr = this.mapArr;
        if (objArr == null) {
            return 0;
        }
        return objArr.length >> 1;
    }

    public final Collection values() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        int i = 1;
        ArrayList arrayList = new ArrayList(this.mapArr.length >> 1);
        while (true) {
            Object[] objArr = this.mapArr;
            if (i >= objArr.length) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add(objArr[i]);
            i += 2;
        }
    }
}
