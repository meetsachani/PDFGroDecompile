package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate;

import androidx.annotation.Keep;

@Keep
public class InAppUpdateConstants {
    public static final int UPDATE_ERROR_START_APP_UPDATE_FLEXIBLE = 100;
    public static final int UPDATE_ERROR_START_APP_UPDATE_IMMEDIATE = 101;

    @Keep
    public enum UpdateMode {
        FLEXIBLE,
        IMMEDIATE
    }
}
