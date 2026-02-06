package androidx.activity.result;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.random.HISPj7KHQ7;

final class ActivityResultRegistry$generateRandomNumber$1 extends Lambda implements Function0<Integer> {
    public static final ActivityResultRegistry$generateRandomNumber$1 INSTANCE = new ActivityResultRegistry$generateRandomNumber$1();

    public ActivityResultRegistry$generateRandomNumber$1() {
        super(0);
    }

    public final Integer invoke() {
        return Integer.valueOf(HISPj7KHQ7.Default.nextInt(2147418112) + 65536);
    }
}
