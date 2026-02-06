package com.ping.comed.util.concurrent;

import java.util.concurrent.locks.ReentrantLock;

class Striped$PaddedLock extends ReentrantLock {
    long q1;
    long q2;
    long q3;

    public Striped$PaddedLock() {
        super(false);
    }
}
