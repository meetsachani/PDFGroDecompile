package com.artifex.solib.animation;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class SOAnimationSetVisibilityCommand extends SOAnimationImmediateCommand {
    public boolean c;

    public SOAnimationSetVisibilityCommand(int i, float f, boolean z) {
        super(i, f);
        this.c = z;
    }

    public String toString() {
        String sOAnimationImmediateCommand = super.toString();
        boolean z = this.c;
        return "SOAnimationSetVisibilityCommand(" + sOAnimationImmediateCommand + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + z + ")";
    }
}
