package oOOO0O0O.oOOO0OO;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.greenrobot.eventbus.ThreadMode;

@Retention(RetentionPolicy.RUNTIME)
/* renamed from: oOOO0O0O.oOOO0OO.OooO0o0  reason: case insensitive filesystem */
public @interface C9210OooO0o0 {
    int priority() default 0;

    boolean sticky() default false;

    ThreadMode threadMode() default ThreadMode.POSTING;
}
