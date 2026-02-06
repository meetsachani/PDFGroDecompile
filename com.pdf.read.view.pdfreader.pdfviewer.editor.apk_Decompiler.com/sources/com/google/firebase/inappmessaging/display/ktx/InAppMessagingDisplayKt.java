package com.google.firebase.inappmessaging.display.ktx;

import com.google.firebase.inappmessaging.display.FirebaseInAppMessagingDisplay;
import com.google.firebase.ktx.Firebase;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InAppMessagingDisplayKt {
    @NotNull
    public static final FirebaseInAppMessagingDisplay getInAppMessagingDisplay(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseInAppMessagingDisplay instance = FirebaseInAppMessagingDisplay.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }
}
