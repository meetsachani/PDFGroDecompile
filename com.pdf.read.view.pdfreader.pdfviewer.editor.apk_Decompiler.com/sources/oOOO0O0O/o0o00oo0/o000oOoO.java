package oOOO0O0O.o0o00oo0;

import com.moloco.sdk.C4949OooO0oO;
import java.util.AbstractList;
import java.util.List;

public final class o000oOoO extends AbstractList {
    private final C6145OoooOO0 converter;
    private final List<Object> fromList;

    public o000oOoO(List<Object> list, C6145OoooOO0 ooooOO0) {
        this.fromList = list;
        this.converter = ooooOO0;
    }

    public Object get(int i) {
        return ((C4949OooO0oO) this.converter).convert(this.fromList.get(i));
    }

    public int size() {
        return this.fromList.size();
    }
}
