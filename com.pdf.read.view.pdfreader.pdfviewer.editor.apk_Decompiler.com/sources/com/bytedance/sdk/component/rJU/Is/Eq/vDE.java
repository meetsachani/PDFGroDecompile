package com.bytedance.sdk.component.rJU.Is.Eq;

import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.eV;
import java.util.concurrent.atomic.AtomicLong;

public class vDE {
    public static void Is(AtomicLong atomicLong, int i) {
        eV YWK = Da.bTR().YWK();
        if (YWK != null && YWK.bTR() && atomicLong != null) {
            atomicLong.getAndAdd((long) i);
        }
    }
}
