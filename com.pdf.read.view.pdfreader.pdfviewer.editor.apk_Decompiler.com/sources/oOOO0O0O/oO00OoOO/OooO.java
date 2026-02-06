package oOOO0O0O.oO00OOOo;

public interface OooO {
    long getAccessTime();

    int getHash();

    Object getKey();

    OooO getNext();

    OooO getNextInAccessQueue();

    OooO getNextInWriteQueue();

    OooO getPreviousInAccessQueue();

    OooO getPreviousInWriteQueue();

    OooOOOO getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(OooO oooO);

    void setNextInWriteQueue(OooO oooO);

    void setPreviousInAccessQueue(OooO oooO);

    void setPreviousInWriteQueue(OooO oooO);

    void setValueReference(OooOOOO oooOOOO);

    void setWriteTime(long j);
}
