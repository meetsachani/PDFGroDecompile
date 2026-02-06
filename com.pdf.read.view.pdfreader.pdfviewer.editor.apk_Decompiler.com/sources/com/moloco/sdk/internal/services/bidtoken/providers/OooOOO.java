package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Moloco;

public final class OooOOO implements OooO00o {
    public boolean HISPj7KHQ7;

    public final void a() {
        this.HISPj7KHQ7 = Moloco.isInitialized();
    }

    public final boolean b() {
        StringBuilder sb;
        boolean z = this.HISPj7KHQ7;
        boolean isInitialized = Moloco.isInitialized();
        boolean z2 = z != isInitialized;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        if (z2) {
            sb.append(z);
            sb.append(" to ");
            sb.append(isInitialized);
        } else {
            sb = new StringBuilder("[CBT] sdkInitialized didn't change (before: ");
            sb.append(z);
            sb.append(", after: ");
            sb.append(isInitialized);
            sb.append(')');
        }
        MolocoLogger.debugBuildLog$default(molocoLogger, "SDKInitStateSignalProvider", sb.toString(), false, 4, (Object) null);
        return z2;
    }

    public final String c() {
        return "SDKInitStateSignalProvider";
    }
}
