package com.ping.abis.client.googleapis.notifications;

import java.io.IOException;
import oOOO0O0O.oO00O.C7266OooO0oO;
import oOOO0O0O.oO00O0o.HISPj7KHQ7;
import oOOO0O0O.oO00O0o.Wja3o2vx62;
import oOOO0O0O.oO00O0o.eyd3OXAZgV;

public abstract class TypedNotificationCallback<T> implements UnparsedNotificationCallback {
    private static final long serialVersionUID = 1;

    public abstract Class<T> getDataClass() throws IOException;

    public abstract C7266OooO0oO getObjectParser() throws IOException;

    public abstract void onNotification(StoredChannel storedChannel, Wja3o2vx62 wja3o2vx62) throws IOException;

    public final void onNotification(StoredChannel storedChannel, eyd3OXAZgV eyd3oxazgv) throws IOException {
        new HISPj7KHQ7(eyd3oxazgv);
        throw null;
    }
}
