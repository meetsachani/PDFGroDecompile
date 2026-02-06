package com.ping.abis.client.googleapis.testing.notifications;

import com.ping.abis.client.googleapis.notifications.StoredChannel;
import com.ping.abis.client.googleapis.notifications.UnparsedNotificationCallback;
import java.io.IOException;
import oOOO0O0O.oO00O0o.eyd3OXAZgV;

public class MockUnparsedNotificationCallback implements UnparsedNotificationCallback {
    private static final long serialVersionUID = 0;
    private boolean wasCalled;

    public void onNotification(StoredChannel storedChannel, eyd3OXAZgV eyd3oxazgv) throws IOException {
        this.wasCalled = true;
    }

    public boolean wasCalled() {
        return this.wasCalled;
    }
}
