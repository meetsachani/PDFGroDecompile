package com.google.firebase.messaging.ktx;

import com.google.firebase.ktx.Firebase;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import com.ironsource.d9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class MessagingKt {
    @NotNull
    public static final FirebaseMessaging getMessaging(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseMessaging instance = FirebaseMessaging.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final RemoteMessage remoteMessage(@NotNull String str, @NotNull Function1<? super RemoteMessage.Builder, Unit> function1) {
        C8255OooO0o0.OooOOO0(str, "to");
        C8255OooO0o0.OooOOO0(function1, d9.a.f);
        RemoteMessage.Builder builder = new RemoteMessage.Builder(str);
        function1.invoke(builder);
        RemoteMessage build = builder.build();
        C8255OooO0o0.OooOO0o(build, "builder.build()");
        return build;
    }
}
