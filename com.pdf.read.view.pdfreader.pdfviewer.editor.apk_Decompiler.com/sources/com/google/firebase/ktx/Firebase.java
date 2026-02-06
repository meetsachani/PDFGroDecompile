package com.google.firebase.ktx;

import org.jetbrains.annotations.NotNull;

public final class Firebase {
    @NotNull
    public static final Firebase INSTANCE = new Firebase();

    private Firebase() {
    }
}
