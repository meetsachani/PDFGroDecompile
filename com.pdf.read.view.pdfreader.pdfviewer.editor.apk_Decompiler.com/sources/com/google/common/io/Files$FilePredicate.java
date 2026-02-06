package com.google.common.io;

import java.io.File;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

enum Files$FilePredicate implements C5380OooOOo0 {
    IS_DIRECTORY {
        public String toString() {
            return "Files.isDirectory()";
        }

        public boolean apply(File file) {
            return file.isDirectory();
        }
    },
    IS_FILE {
        public String toString() {
            return "Files.isFile()";
        }

        public boolean apply(File file) {
            return file.isFile();
        }
    }
}
