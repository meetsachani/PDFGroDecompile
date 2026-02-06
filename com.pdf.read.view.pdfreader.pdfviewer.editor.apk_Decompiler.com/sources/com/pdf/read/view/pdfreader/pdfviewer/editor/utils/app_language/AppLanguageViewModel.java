package com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel.BaseViewModel;
import java.util.ArrayList;
import oOOO0O0O.oO000oo0.SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class AppLanguageViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public MutableLiveData<ArrayList<AppLanguageModel>> _languageMutableLiveData;
    /* access modifiers changed from: private */
    @NotNull
    public final SJowARcXwM appLanguageRepository;
    @NotNull
    private final LiveData<ArrayList<AppLanguageModel>> languageLiveData;

    public AppLanguageViewModel(SJowARcXwM sJowARcXwM) {
        this.appLanguageRepository = sJowARcXwM;
        MutableLiveData<ArrayList<AppLanguageModel>> mutableLiveData = new MutableLiveData<>(null);
        this._languageMutableLiveData = mutableLiveData;
        this.languageLiveData = mutableLiveData;
    }

    public final LiveData R7N8DF4OVS() {
        return this.languageLiveData;
    }
}
