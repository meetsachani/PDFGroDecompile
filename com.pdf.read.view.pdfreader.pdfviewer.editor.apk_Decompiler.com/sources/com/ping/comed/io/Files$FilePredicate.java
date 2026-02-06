package com.ping.comed.io;

import java.io.File;
import oOOO0O0O.oO00OOO.OooOO0O;

enum Files$FilePredicate implements OooOO0O {
    IS_DIRECTORY {
        public boolean apply(File file) {
            return file.isDirectory();
        }

        public String toString() {
            return "Files.isDirectory()";
        }
    },
    IS_FILE {
        public boolean apply(File file) {
            return file.isFile();
        }

        public String toString() {
            return "Files.isFile()";
        }
    }
}
