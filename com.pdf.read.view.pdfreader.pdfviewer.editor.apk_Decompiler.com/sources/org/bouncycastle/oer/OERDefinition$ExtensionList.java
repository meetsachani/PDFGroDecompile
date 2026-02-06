package org.bouncycastle.oer;

import java.util.ArrayList;
import java.util.List;

class OERDefinition$ExtensionList extends ArrayList<Object> {
    protected final int block;

    public OERDefinition$ExtensionList(int i, List<Object> list) {
        this.block = i;
        addAll(list);
    }
}
