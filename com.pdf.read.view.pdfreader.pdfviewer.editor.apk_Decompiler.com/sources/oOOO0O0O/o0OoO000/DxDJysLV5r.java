package oOOO0O0O.o0OOo000;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.inmobi.commons.core.configs.CrashConfig;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo00.BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class DxDJysLV5r implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 clockProvider;

    public DxDJysLV5r(C4217eyd3OXAZgV eyd3oxazgv) {
        this.clockProvider = eyd3oxazgv;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, oOOO0O0O.o0OOo00.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object, oOOO0O0O.o0OOo00.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Object, oOOO0O0O.o0OOo00.Wja3o2vx62] */
    public final Object get() {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
        Priority priority = Priority.DEFAULT;
        ? obj = new Object();
        obj.eyd3OXAZgV(Collections.emptySet());
        obj.Wja3o2vx62(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        obj.DxDJysLV5r();
        bsUTWEAMAI.HISPj7KHQ7(priority, obj.HISPj7KHQ7());
        Priority priority2 = Priority.HIGHEST;
        ? obj2 = new Object();
        obj2.eyd3OXAZgV(Collections.emptySet());
        obj2.Wja3o2vx62(1000);
        obj2.DxDJysLV5r();
        bsUTWEAMAI.HISPj7KHQ7(priority2, obj2.HISPj7KHQ7());
        Priority priority3 = Priority.VERY_LOW;
        ? obj3 = new Object();
        obj3.eyd3OXAZgV(Collections.emptySet());
        obj3.Wja3o2vx62(SignalManager.TWENTY_FOUR_HOURS_MILLIS);
        obj3.DxDJysLV5r();
        obj3.eyd3OXAZgV(Collections.unmodifiableSet(new HashSet(Arrays.asList(new SchedulerConfig$Flag[]{SchedulerConfig$Flag.DEVICE_IDLE}))));
        bsUTWEAMAI.HISPj7KHQ7(priority3, obj3.HISPj7KHQ7());
        bsUTWEAMAI.eyd3OXAZgV((C4214HISPj7KHQ7) this.clockProvider.get());
        return bsUTWEAMAI.Wja3o2vx62();
    }
}
