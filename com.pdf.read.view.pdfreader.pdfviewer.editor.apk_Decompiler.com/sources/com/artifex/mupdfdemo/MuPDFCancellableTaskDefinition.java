package com.artifex.mupdfdemo;

import com.artifex.mupdfdemo.MuPDFCore;
import java.util.Objects;

public abstract class MuPDFCancellableTaskDefinition<Params, Result> implements CancellableTaskDefinition<Params, Result> {
    private MuPDFCore.Cookie cookie;

    public MuPDFCancellableTaskDefinition(MuPDFCore muPDFCore) {
        Objects.requireNonNull(muPDFCore);
        this.cookie = new MuPDFCore.Cookie();
    }

    public void doCancel() {
        MuPDFCore.Cookie cookie2 = this.cookie;
        if (cookie2 != null) {
            cookie2.abort();
        }
    }

    public void doCleanup() {
        MuPDFCore.Cookie cookie2 = this.cookie;
        if (cookie2 != null) {
            cookie2.destroy();
            this.cookie = null;
        }
    }

    public abstract Result doInBackground(MuPDFCore.Cookie cookie2, Params... paramsArr);

    public final Result doInBackground(Params... paramsArr) {
        return doInBackground(this.cookie, paramsArr);
    }
}
