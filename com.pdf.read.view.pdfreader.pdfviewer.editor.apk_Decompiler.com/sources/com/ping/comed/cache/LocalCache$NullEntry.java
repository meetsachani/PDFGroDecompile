package com.ping.comed.cache;

import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooOOOO;

enum LocalCache$NullEntry implements OooO {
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

    public OooO getNext() {
        return null;
    }

    public OooO getNextInAccessQueue() {
        return this;
    }

    public OooO getNextInWriteQueue() {
        return this;
    }

    public OooO getPreviousInAccessQueue() {
        return this;
    }

    public OooO getPreviousInWriteQueue() {
        return this;
    }

    public OooOOOO getValueReference() {
        return null;
    }

    public long getWriteTime() {
        return 0;
    }

    public void setAccessTime(long j) {
    }

    public void setNextInAccessQueue(OooO oooO) {
    }

    public void setNextInWriteQueue(OooO oooO) {
    }

    public void setPreviousInAccessQueue(OooO oooO) {
    }

    public void setPreviousInWriteQueue(OooO oooO) {
    }

    public void setValueReference(OooOOOO oooOOOO) {
    }

    public void setWriteTime(long j) {
    }
}
