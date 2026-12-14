package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface xs5 extends Closeable, Flushable {
    void N(id0 id0Var, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    be6 e();

    void flush();
}
