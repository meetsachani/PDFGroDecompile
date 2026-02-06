package com.google.common.cache;

import oOOO0O0O.o0Ooo0oo.C5417OooOOo0;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;

enum LocalCache$NullEntry implements C5426OooOoOO {
    INSTANCE;

    public long getAccessTime() {
        return 0;
    }

    public int getHash() {
        return 0;
    }

    public Object getKey() {
        return null;
    }

    public C5426OooOoOO getNext() {
        return null;
    }

    public C5426OooOoOO getNextInAccessQueue() {
        return this;
    }

    public C5426OooOoOO getNextInWriteQueue() {
        return this;
    }

    public C5426OooOoOO getPreviousInAccessQueue() {
        return this;
    }

    public C5426OooOoOO getPreviousInWriteQueue() {
        return this;
    }

    public C5417OooOOo0 getValueReference() {
        return null;
    }

    public long getWriteTime() {
        return 0;
    }

    public void setAccessTime(long j) {
    }

    public void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
    }

    public void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
    }

    public void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
    }

    public void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
    }

    public void setValueReference(C5417OooOOo0 oooOOo0) {
    }

    public void setWriteTime(long j) {
    }
}
