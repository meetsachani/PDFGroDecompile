package org.bouncycastle.util;

import java.util.ArrayList;
import oOOO0O0O.oOOO00oO.OyIbF7L6XB;

class Strings$StringListImpl extends ArrayList<String> implements Iterable {
    private Strings$StringListImpl() {
    }

    public /* bridge */ /* synthetic */ String get(int i) {
        return (String) super.get(i);
    }

    public String[] toStringArray() {
        int size = size();
        String[] strArr = new String[size];
        for (int i = 0; i != size; i++) {
            strArr[i] = (String) get(i);
        }
        return strArr;
    }

    public /* synthetic */ Strings$StringListImpl(OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    public void add(int i, String str) {
        super.add(i, str);
    }

    public String set(int i, String str) {
        return (String) super.set(i, str);
    }

    public String[] toStringArray(int i, int i2) {
        String[] strArr = new String[(i2 - i)];
        int i3 = i;
        while (i3 != size() && i3 != i2) {
            strArr[i3 - i] = (String) get(i3);
            i3++;
        }
        return strArr;
    }

    public boolean add(String str) {
        return super.add(str);
    }
}
