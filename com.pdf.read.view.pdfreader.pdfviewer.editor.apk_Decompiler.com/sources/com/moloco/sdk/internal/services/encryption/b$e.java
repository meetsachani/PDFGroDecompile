package com.moloco.sdk.internal.services.encryption;

import android.util.Base64;
import com.moloco.sdk.BuildConfig;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class b$e extends Lambda implements Function0<IvParameterSpec> {
    public static final b$e a = new b$e();

    public b$e() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final IvParameterSpec invoke() {
        return new IvParameterSpec(Base64.decode(BuildConfig.MOLOCO_SDK_BIDTOKEN_SALT, 0));
    }
}
