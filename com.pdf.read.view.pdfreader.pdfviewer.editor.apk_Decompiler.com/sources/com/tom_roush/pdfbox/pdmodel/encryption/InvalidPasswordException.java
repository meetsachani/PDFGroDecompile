package com.tom_roush.pdfbox.pdmodel.encryption;

import java.io.IOException;

public class InvalidPasswordException extends IOException {
    public InvalidPasswordException(String str) {
        super(str);
    }
}
