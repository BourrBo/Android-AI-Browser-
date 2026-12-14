package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface mn5 extends Closeable {
    void K(int i);

    void V(byte[] bArr);

    long getPosition();

    byte[] h(int i);

    boolean i();

    void o(int i, byte[] bArr);

    int peek();

    int read();

    int read(byte[] bArr);

    int read(byte[] bArr, int i, int i2);
}
