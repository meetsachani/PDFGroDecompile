package com.facebook;

import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface FacebookDialog<CONTENT, RESULT> {
    boolean canShow(CONTENT content);

    @NotNull
    C0613Wja3o2vx62 createActivityResultContractForShowingDialog(@Nullable CallbackManager callbackManager);

    void registerCallback(@NotNull CallbackManager callbackManager, @NotNull FacebookCallback<RESULT> facebookCallback);

    void registerCallback(@NotNull CallbackManager callbackManager, @NotNull FacebookCallback<RESULT> facebookCallback, int i);

    void show(CONTENT content);
}
