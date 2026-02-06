package com.google.protobuf;

import java.io.IOException;

enum WireFormat$Utf8Validation {
    LOOSE {
        public Object readString(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return oyIbF7L6XB.readString();
        }
    },
    STRICT {
        public Object readString(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return oyIbF7L6XB.readStringRequireUtf8();
        }
    },
    LAZY {
        public Object readString(OyIbF7L6XB oyIbF7L6XB) throws IOException {
            return oyIbF7L6XB.readBytes();
        }
    };

    public abstract Object readString(OyIbF7L6XB oyIbF7L6XB) throws IOException;
}
