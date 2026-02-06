package com.pdf.read.view.pdfreader.pdfviewer.editor.base.database;

import androidx.room.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import org.jetbrains.annotations.Nullable;

public abstract class RoomAppSingleton extends BsUTWEAMAI {
    /* access modifiers changed from: private */
    @Nullable
    public static RoomAppSingleton mInstance;

    public abstract DocumentsDao OooOoO0();
}
