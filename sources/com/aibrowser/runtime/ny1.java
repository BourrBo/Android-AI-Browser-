package com.aibrowser.runtime;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ny1 implements mr0 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public ny1(File file) {
        this.a = file;
    }

    @Override // com.aibrowser.runtime.mr0
    public final void close() {
        this.b.set(true);
    }
}
