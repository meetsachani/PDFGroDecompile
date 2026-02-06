package com.artifex.mupdfdemo;

import android.graphics.RectF;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Annotation extends RectF {
    @Nullable
    public final Type type;

    public enum Type {
        TEXT,
        LINK,
        FREETEXT,
        LINE,
        SQUARE,
        CIRCLE,
        POLYGON,
        POLYLINE,
        HIGHLIGHT,
        UNDERLINE,
        SQUIGGLY,
        STRIKEOUT,
        STAMP,
        CARET,
        INK,
        POPUP,
        FILEATTACHMENT,
        SOUND,
        MOVIE,
        WIDGET,
        SCREEN,
        PRINTERMARK,
        TRAPNET,
        WATERMARK,
        A3D,
        UNKNOWN;

        static {
            Type[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public Annotation(float f, float f2, float f3, float f4, int i) {
        super(f, f2, f3, f4);
        this.type = i == -1 ? Type.UNKNOWN : (Type) Type.getEntries().get(i);
    }
}
