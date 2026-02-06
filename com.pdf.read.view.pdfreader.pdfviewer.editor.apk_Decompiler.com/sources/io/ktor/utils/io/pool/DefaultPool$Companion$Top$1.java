package io.ktor.utils.io.pool;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class DefaultPool$Companion$Top$1 extends MutablePropertyReference1Impl {
    public static final DefaultPool$Companion$Top$1 INSTANCE = new DefaultPool$Companion$Top$1();

    public DefaultPool$Companion$Top$1() {
        super(HISPj7KHQ7.class, ViewHierarchyConstants.DIMENSION_TOP_KEY, "getTop()J", 0);
    }

    @Nullable
    public Object get(@Nullable Object obj) {
        return Long.valueOf(((HISPj7KHQ7) obj).top);
    }

    public void set(@Nullable Object obj, @Nullable Object obj2) {
        ((HISPj7KHQ7) obj).top = ((Number) obj2).longValue();
    }
}
