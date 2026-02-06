package oOOO0O0O.o0o00oo0;

import com.google.protobuf.C5704OooOoo0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oO  reason: case insensitive filesystem */
public final class C6178o0000oO extends C6171o0000Oo0 {
    public C6178o0000oO(int i) {
        super(i, (C6178o0000oO) null);
    }

    public void makeImmutable() {
        if (!isImmutable()) {
            for (int i = 0; i < getNumArrayEntries(); i++) {
                Map.Entry<Comparable<Object>, Object> arrayEntryAt = getArrayEntryAt(i);
                if (((C5704OooOoo0) ((C6133Oooo00O) arrayEntryAt.getKey())).isRepeated()) {
                    arrayEntryAt.setValue(Collections.unmodifiableList((List) arrayEntryAt.getValue()));
                }
            }
            for (Map.Entry next : getOverflowEntries()) {
                if (((C5704OooOoo0) ((C6133Oooo00O) next.getKey())).isRepeated()) {
                    next.setValue(Collections.unmodifiableList((List) next.getValue()));
                }
            }
        }
        super.makeImmutable();
    }

    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return super.put((Comparable<Object>) (Comparable) obj, obj2);
    }
}
