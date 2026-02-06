package com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public class BaseViewModel extends ViewModel implements C8365OooOo0 {
    @NotNull
    private MutableLiveData<Throwable> errorStreamLiveData = new MutableLiveData<>(null);
    @NotNull
    private final MutableLiveData<Throwable> exceptionLiveData = new MutableLiveData<>();
    @NotNull
    private C8355OooOO0O job = SJowARcXwM.eyd3OXAZgV();
    @NotNull
    private final MutableLiveData<Integer> showErrorLiveData = new MutableLiveData<>();
    private int tokenGenerateCount;

    public final MutableLiveData Wja3o2vx62() {
        return this.exceptionLiveData;
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return C8374OooOooO.Wja3o2vx62().plus(this.job);
    }

    public final void onCleared() {
        super.onCleared();
        ((OyIbF7L6XB) this.job).Wja3o2vx62((CancellationException) null);
    }
}
