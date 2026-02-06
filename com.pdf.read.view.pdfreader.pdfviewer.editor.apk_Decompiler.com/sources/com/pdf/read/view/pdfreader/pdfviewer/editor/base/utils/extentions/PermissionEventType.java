package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import androidx.annotation.Keep;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

@Keep
public enum PermissionEventType {
    NOTIFICATION("notification"),
    PHONE_CALL("phone_call"),
    DISPLAY_OVERLAY("display_overlay"),
    MANAGE_EXTERNAL_STORAGE("manage_external_storage"),
    WRITE_EXTERNAL_STORAGE("write_external_storage");
    
    @NotNull
    private final String perm;

    static {
        PermissionEventType[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    private PermissionEventType(String str) {
        this.perm = str;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getPerm() {
        return this.perm;
    }
}
