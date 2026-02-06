package com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums;

import androidx.annotation.Keep;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

@Keep
public enum DocumentType {
    EXCEL,
    WORD,
    POWER_POINT,
    PDF,
    OTHER;

    static {
        DocumentType[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }
}
