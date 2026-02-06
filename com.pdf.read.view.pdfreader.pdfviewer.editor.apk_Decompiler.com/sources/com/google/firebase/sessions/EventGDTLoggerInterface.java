package com.google.firebase.sessions;

import org.jetbrains.annotations.NotNull;

public interface EventGDTLoggerInterface {
    void log(@NotNull SessionEvent sessionEvent);
}
