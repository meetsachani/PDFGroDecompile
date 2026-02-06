package io.grpc.okhttp;

enum OkHttpFrameLogger$SettingParams {
    HEADER_TABLE_SIZE(1),
    ENABLE_PUSH(2),
    MAX_CONCURRENT_STREAMS(4),
    MAX_FRAME_SIZE(5),
    MAX_HEADER_LIST_SIZE(6),
    INITIAL_WINDOW_SIZE(7);
    
    private final int bit;

    private OkHttpFrameLogger$SettingParams(int i) {
        this.bit = i;
    }

    public int getBit() {
        return this.bit;
    }
}
