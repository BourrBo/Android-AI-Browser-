package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface ty4 extends Closeable {
    long getPosition();

    byte[] h(int i);

    boolean i();

    long length();

    int peek();

    int read();

    int read(byte[] bArr);

    int read(byte[] bArr, int i, int i2);

    void seek(long j);

    void y(int i);
}
