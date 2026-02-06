package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavDeepLinkBuilder$activity$2 extends Lambda implements Function1<Context, Activity> {
    public static final NavDeepLinkBuilder$activity$2 INSTANCE = new NavDeepLinkBuilder$activity$2();

    public NavDeepLinkBuilder$activity$2() {
        super(1);
    }

    public final Activity invoke(Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }
}
