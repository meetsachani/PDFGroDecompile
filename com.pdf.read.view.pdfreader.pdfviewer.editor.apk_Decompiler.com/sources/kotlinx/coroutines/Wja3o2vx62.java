package kotlinx.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o000OOo;
import oOOO0O0O.oO0oOoO0.o0O0O00;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class Wja3o2vx62 {
    @NotNull
    private static final String DEBUG_THREAD_NAME_SEPARATOR = " @";

    public static final o0O0O00 DxDJysLV5r(C9872eyd3OXAZgV eyd3oxazgv, C9869SJowARcXwM sJowARcXwM, Object obj) {
        o0O0O00 o0o0o00 = null;
        if (!(eyd3oxazgv instanceof C8240Wja3o2vx62)) {
            return null;
        }
        if (sJowARcXwM.get(o000OOo.o0000OO0) != null) {
            C8240Wja3o2vx62 wja3o2vx62 = (C8240Wja3o2vx62) eyd3oxazgv;
            while (true) {
                if (!(wja3o2vx62 instanceof BsUTWEAMAI) && (wja3o2vx62 = wja3o2vx62.getCallerFrame()) != null) {
                    if (wja3o2vx62 instanceof o0O0O00) {
                        o0o0o00 = (o0O0O00) wja3o2vx62;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (o0o0o00 != null) {
                o0o0o00.o00O0O(sJowARcXwM, obj);
            }
        }
        return o0o0o00;
    }

    public static final C9869SJowARcXwM HISPj7KHQ7(C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, boolean z) {
        Boolean bool = Boolean.FALSE;
        CoroutineContextKt$hasCopyableElements$1 coroutineContextKt$hasCopyableElements$1 = CoroutineContextKt$hasCopyableElements$1.INSTANCE;
        boolean booleanValue = ((Boolean) sJowARcXwM.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        boolean booleanValue2 = ((Boolean) sJowARcXwM2.fold(bool, coroutineContextKt$hasCopyableElements$1)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return sJowARcXwM.plus(sJowARcXwM2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = sJowARcXwM2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        C9869SJowARcXwM sJowARcXwM3 = (C9869SJowARcXwM) sJowARcXwM.fold(emptyCoroutineContext, new CoroutineContextKt$foldCopies$folded$1(ref$ObjectRef, z));
        if (booleanValue2) {
            ref$ObjectRef.element = ((C9869SJowARcXwM) ref$ObjectRef.element).fold(emptyCoroutineContext, CoroutineContextKt$foldCopies$1.INSTANCE);
        }
        return sJowARcXwM3.plus((C9869SJowARcXwM) ref$ObjectRef.element);
    }

    public static final C9869SJowARcXwM Wja3o2vx62(C8365OooOo0 oooOo0, C9869SJowARcXwM sJowARcXwM) {
        C9869SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7(oooOo0.getCoroutineContext(), sJowARcXwM, true);
        return (HISPj7KHQ7 == C8374OooOooO.HISPj7KHQ7() || HISPj7KHQ7.get(C9864DxDJysLV5r.o0000OO0) != null) ? HISPj7KHQ7 : HISPj7KHQ7.plus(C8374OooOooO.HISPj7KHQ7());
    }

    public static final C9869SJowARcXwM eyd3OXAZgV(C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2) {
        return !((Boolean) sJowARcXwM2.fold(Boolean.FALSE, CoroutineContextKt$hasCopyableElements$1.INSTANCE)).booleanValue() ? sJowARcXwM.plus(sJowARcXwM2) : HISPj7KHQ7(sJowARcXwM, sJowARcXwM2, false);
    }
}
