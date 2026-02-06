package com.moloco.sdk.internal.unity_bridge;

import com.moloco.sdk.internal.unity_bridge.internal.BsUTWEAMAI;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class MolocoUnityPlugin$adManager$2 extends Lambda implements Function0<BsUTWEAMAI> {
    public static final MolocoUnityPlugin$adManager$2 INSTANCE = new MolocoUnityPlugin$adManager$2();

    public MolocoUnityPlugin$adManager$2() {
        super(0);
    }

    @NotNull
    public final BsUTWEAMAI invoke() {
        return new BsUTWEAMAI();
    }
}
