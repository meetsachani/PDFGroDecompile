package com.zendesk.logger;

public enum Logger$Priority {
    VERBOSE(2),
    DEBUG(3),
    INFO(4),
    WARN(5),
    ERROR(6);
    
    /* access modifiers changed from: private */
    public final int priority;

    private Logger$Priority(int i) {
        this.priority = i;
    }
}
