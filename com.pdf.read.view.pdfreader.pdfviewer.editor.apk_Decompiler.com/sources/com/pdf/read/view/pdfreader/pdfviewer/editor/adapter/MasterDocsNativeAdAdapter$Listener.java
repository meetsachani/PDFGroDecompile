package com.pdf.read.view.pdfreader.pdfviewer.editor.adapter;

import android.view.View;
import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

@Keep
public interface MasterDocsNativeAdAdapter$Listener {
    void nativeAdStatus(boolean z);

    void onPurchaseStripClick(@NotNull View view);
}
