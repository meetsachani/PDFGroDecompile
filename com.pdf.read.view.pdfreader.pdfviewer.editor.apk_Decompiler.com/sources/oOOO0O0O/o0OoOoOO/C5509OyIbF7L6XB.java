package oOOO0O0O.o0OoooOo;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: oOOO0O0O.o0OoooOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5509OyIbF7L6XB extends C5493OooO00o {
    public final /* synthetic */ TypeVariable Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5509OyIbF7L6XB(AtomicInteger atomicInteger, TypeVariable typeVariable) {
        super(atomicInteger);
        this.Wja3o2vx62 = typeVariable;
    }

    public final TypeVariable Wja3o2vx62(Type[] typeArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
        linkedHashSet.addAll(Arrays.asList(this.Wja3o2vx62.getBounds()));
        if (linkedHashSet.size() > 1) {
            linkedHashSet.remove(Object.class);
        }
        return super.Wja3o2vx62((Type[]) linkedHashSet.toArray(new Type[0]));
    }
}
