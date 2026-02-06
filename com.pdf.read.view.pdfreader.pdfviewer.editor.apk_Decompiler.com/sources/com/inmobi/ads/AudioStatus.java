package com.inmobi.ads;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum AudioStatus {
    PLAYING,
    PAUSED,
    COMPLETED;
    
    @NotNull
    public static final Companion Companion = null;

    public static final class Companion {
        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        public /* bridge */ /* synthetic */ Object from(Object obj) {
            return from(((Number) obj).intValue());
        }

        private Companion() {
        }

        @NotNull
        public AudioStatus from(int i) {
            if (i == 0) {
                return AudioStatus.PLAYING;
            }
            if (i != 1) {
                return AudioStatus.COMPLETED;
            }
            return AudioStatus.PAUSED;
        }

        @NotNull
        public Integer to(@NotNull AudioStatus audioStatus) {
            C8255OooO0o0.OooOOO0(audioStatus, "item");
            return Integer.valueOf(audioStatus.ordinal());
        }
    }

    static {
        AudioStatus[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        Companion = new Companion((C8263OyIbF7L6XB) null);
    }

    @NotNull
    public static AudioStatus from(int i) {
        return Companion.from(i);
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public static int to(@NotNull AudioStatus audioStatus) {
        return Companion.to(audioStatus).intValue();
    }
}
