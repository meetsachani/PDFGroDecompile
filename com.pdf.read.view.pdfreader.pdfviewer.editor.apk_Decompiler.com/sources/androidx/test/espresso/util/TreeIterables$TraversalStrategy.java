package androidx.test.espresso.util;

import java.util.Collection;
import java.util.LinkedList;

enum TreeIterables$TraversalStrategy {
    BREADTH_FIRST {
        public <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection) {
            linkedList.addAll(collection);
        }
    },
    DEPTH_FIRST {
        public <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection) {
            linkedList.addAll(0, collection);
        }
    };

    public abstract <T> void combineNewChildren(LinkedList<T> linkedList, Collection<T> collection);

    public <T> T next(LinkedList<T> linkedList) {
        return linkedList.removeFirst();
    }
}
