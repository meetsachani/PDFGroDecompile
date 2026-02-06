package com.facebook;

import org.jetbrains.annotations.NotNull;

public final class WebDialog {
    @NotNull
    public static final WebDialog INSTANCE = new Object();

    public static final int getWebDialogTheme() {
        return com.facebook.internal.WebDialog.Companion.getWebDialogTheme();
    }

    public static final void setWebDialogTheme(int i) {
        com.facebook.internal.WebDialog.Companion.setWebDialogTheme(i);
    }
}
