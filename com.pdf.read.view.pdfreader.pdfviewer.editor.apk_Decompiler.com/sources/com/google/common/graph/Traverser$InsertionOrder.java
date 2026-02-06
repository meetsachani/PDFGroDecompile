package com.google.common.graph;

import java.util.Deque;

enum Traverser$InsertionOrder {
    FRONT {
        public <T> void insertInto(Deque<T> deque, T t) {
            deque.addFirst(t);
        }
    },
    BACK {
        public <T> void insertInto(Deque<T> deque, T t) {
            deque.addLast(t);
        }
    };

    public abstract <T> void insertInto(Deque<T> deque, T t);
}
