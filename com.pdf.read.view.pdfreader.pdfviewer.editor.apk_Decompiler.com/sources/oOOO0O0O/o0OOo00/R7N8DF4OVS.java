package oOOO0O0O.o0OOo00;

import com.google.android.datatransport.Priority;
import java.util.Map;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

public abstract class R7N8DF4OVS {
    private static final long BACKOFF_LOG_BASE = 10000;
    private static final long ONE_SECOND = 1000;
    private static final long THIRTY_SECONDS = 30000;
    private static final long TWENTY_FOUR_HOURS = 86400000;

    public abstract C4214HISPj7KHQ7 HISPj7KHQ7();

    public final long Wja3o2vx62(Priority priority, long j, int i) {
        long time = j - HISPj7KHQ7().getTime();
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) eyd3OXAZgV().get(priority);
        long HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, (double) i2) * ((double) HISPj7KHQ7) * Math.max(1.0d, Math.log(10000.0d) / Math.log((double) ((HISPj7KHQ7 > 1 ? HISPj7KHQ7 : 2) * ((long) i2))))), time), eyd3oxazgv.eyd3OXAZgV());
    }

    public abstract Map eyd3OXAZgV();
}
