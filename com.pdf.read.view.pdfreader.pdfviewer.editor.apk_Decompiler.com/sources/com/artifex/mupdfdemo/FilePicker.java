package com.artifex.mupdfdemo;

import android.net.Uri;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class FilePicker {
    @NotNull
    private final FilePickerSupport support;

    public interface FilePickerSupport {
        void performPickFor(@Nullable FilePicker filePicker);
    }

    public FilePicker(@NotNull FilePickerSupport filePickerSupport) {
        C8255OooO0o0.OooOOO0(filePickerSupport, "support");
        this.support = filePickerSupport;
    }

    public abstract void onPick(@Nullable Uri uri);

    public final void pick() {
        this.support.performPickFor(this);
    }
}
