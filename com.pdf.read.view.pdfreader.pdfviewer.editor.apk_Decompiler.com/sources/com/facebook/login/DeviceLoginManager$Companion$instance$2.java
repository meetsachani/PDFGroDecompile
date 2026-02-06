package com.facebook.login;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class DeviceLoginManager$Companion$instance$2 extends Lambda implements Function0<DeviceLoginManager> {
    public static final DeviceLoginManager$Companion$instance$2 INSTANCE = new DeviceLoginManager$Companion$instance$2();

    public DeviceLoginManager$Companion$instance$2() {
        super(0);
    }

    @NotNull
    public final DeviceLoginManager invoke() {
        return new DeviceLoginManager();
    }
}
