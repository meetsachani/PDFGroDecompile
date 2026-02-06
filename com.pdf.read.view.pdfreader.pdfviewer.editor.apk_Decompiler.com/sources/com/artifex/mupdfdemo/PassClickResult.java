package com.artifex.mupdfdemo;

class PassClickResult {
    public final boolean changed;

    public PassClickResult(boolean z) {
        this.changed = z;
    }

    public void acceptVisitor(PassClickResultVisitor passClickResultVisitor) {
    }
}
