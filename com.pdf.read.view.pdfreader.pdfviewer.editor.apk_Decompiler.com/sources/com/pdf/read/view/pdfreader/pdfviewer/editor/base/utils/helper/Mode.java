package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum Mode {
    ALWAYS_ON("Always ON"),
    ALWAYS_OFF("Always OFF");
    
    @NotNull
    private final String value;

    static {
        Mode[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    private Mode(String str) {
        this.value = str;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
