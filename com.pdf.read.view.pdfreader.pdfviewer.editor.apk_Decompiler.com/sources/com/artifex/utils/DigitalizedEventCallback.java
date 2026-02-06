package com.artifex.utils;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface DigitalizedEventCallback {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    @NotNull
    public static final String ERROR_OUTSIDE_HORIZONTAL = "ERROR_OUTSIDE_HORIZONTAL";
    @NotNull
    public static final String ERROR_OUTSIDE_VERTICAL = "ERROR_OUTSIDE_VERTICAL";

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        @NotNull
        public static final String ERROR_OUTSIDE_HORIZONTAL = "ERROR_OUTSIDE_HORIZONTAL";
        @NotNull
        public static final String ERROR_OUTSIDE_VERTICAL = "ERROR_OUTSIDE_VERTICAL";

        private Companion() {
        }
    }

    void doubleTapOnPdfPosition(int i, float f, float f2, float f3, float f4);

    void error(@Nullable String str);

    void longPressOnPdfPosition(int i, float f, float f2, float f3, float f4);

    void pageChanged(int i);

    void singleTapOnPdfPosition(int i, float f, float f2, float f3, float f4);
}
