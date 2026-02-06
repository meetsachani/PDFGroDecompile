package com.pdf.read.view.pdfreader.pdfviewer.editor.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import org.jetbrains.annotations.NotNull;

public final class SearchViewModel extends ViewModel {
    @NotNull
    private final MutableLiveData<String> query = new MutableLiveData<>();
}
