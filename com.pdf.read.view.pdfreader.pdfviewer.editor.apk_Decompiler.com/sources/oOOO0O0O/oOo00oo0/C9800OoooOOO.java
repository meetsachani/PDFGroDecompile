package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6996OoooOOO;
import com.ping.comed.collect.HashBiMap;
import com.ping.comed.collect.OooOo;
import java.util.Iterator;
import java.util.Map;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooOOO  reason: case insensitive filesystem */
public final class C9800OoooOOO extends C6996OoooOOO {
    public final /* synthetic */ HashBiMap o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9800OoooOOO(HashBiMap hashBiMap) {
        super((Map) hashBiMap);
        this.o0000OOo = hashBiMap;
    }

    public final Iterator iterator() {
        return new OooOo(this.o0000OOo, 1);
    }

    public final boolean remove(Object obj) {
        int access$300 = HashBiMap.hash(obj);
        HashBiMap hashBiMap = this.o0000OOo;
        HashBiMap.BiEntry access$400 = hashBiMap.seekByKey(obj, access$300);
        if (access$400 == null) {
            return false;
        }
        hashBiMap.delete(access$400);
        return true;
    }
}
