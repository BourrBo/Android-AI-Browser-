package com.aibrowser.runtime;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ri8 {
    public static IOException a(File file, IOException iOException) {
        file.getClass();
        if (!file.exists()) {
            return c(file, iOException);
        }
        if (file.isFile()) {
            if (file.canRead()) {
                return file.canWrite() ? c(file, iOException) : c(file, iOException);
            }
            return file.canWrite() ? c(file, iOException) : c(file, iOException);
        }
        if (file.canRead()) {
            return file.canWrite() ? c(file, iOException) : c(file, iOException);
        }
        return file.canWrite() ? c(file, iOException) : c(file, iOException);
    }

    public static IOException b(File file, IOException iOException) {
        StringBuilder sb = new StringBuilder("Inoperable file:");
        try {
            sb.append(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + ']');
        } catch (IOException unused) {
            sb.append(" failed to attach additional metadata");
        }
        return new IOException(sb.toString(), iOException);
    }

    public static IOException c(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return b(file, iOException);
        }
        if (!parentFile.exists()) {
            return b(file, iOException);
        }
        if (parentFile.isFile()) {
            if (parentFile.canRead()) {
                return parentFile.canWrite() ? b(file, iOException) : b(file, iOException);
            }
            return parentFile.canWrite() ? b(file, iOException) : b(file, iOException);
        }
        if (parentFile.canRead()) {
            return parentFile.canWrite() ? b(file, iOException) : b(file, iOException);
        }
        return parentFile.canWrite() ? b(file, iOException) : b(file, iOException);
    }
}
