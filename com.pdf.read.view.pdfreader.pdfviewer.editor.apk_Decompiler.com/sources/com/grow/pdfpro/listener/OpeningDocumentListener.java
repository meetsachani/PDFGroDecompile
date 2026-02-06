package com.grow.pdfpro.listener;

import androidx.annotation.Keep;
import org.jetbrains.annotations.Nullable;

@Keep
public interface OpeningDocumentListener {
    void onException(@Nullable Throwable th);

    void onIntroduceCompleted();
}
