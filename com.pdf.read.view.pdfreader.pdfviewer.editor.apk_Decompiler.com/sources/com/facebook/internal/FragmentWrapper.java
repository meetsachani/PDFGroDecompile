package com.facebook.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FragmentWrapper {
    @Nullable
    private Fragment nativeFragment;
    @Nullable
    private androidx.fragment.app.Fragment supportFragment;

    public FragmentWrapper(@NotNull androidx.fragment.app.Fragment fragment) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        this.supportFragment = fragment;
    }

    @Nullable
    public final Activity getActivity() {
        androidx.fragment.app.Fragment fragment = this.supportFragment;
        if (fragment == null) {
            Fragment fragment2 = this.nativeFragment;
            if (fragment2 != null) {
                return fragment2.getActivity();
            }
            return null;
        } else if (fragment != null) {
            return fragment.getActivity();
        } else {
            return null;
        }
    }

    @Nullable
    public final Fragment getNativeFragment() {
        return this.nativeFragment;
    }

    @Nullable
    public final androidx.fragment.app.Fragment getSupportFragment() {
        return this.supportFragment;
    }

    public final void startActivityForResult(@Nullable Intent intent, int i) {
        androidx.fragment.app.Fragment fragment = this.supportFragment;
        if (fragment == null) {
            Fragment fragment2 = this.nativeFragment;
            if (fragment2 != null) {
                fragment2.startActivityForResult(intent, i);
            }
        } else if (fragment != null) {
            fragment.startActivityForResult(intent, i);
        }
    }

    public FragmentWrapper(@NotNull Fragment fragment) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        this.nativeFragment = fragment;
    }
}
