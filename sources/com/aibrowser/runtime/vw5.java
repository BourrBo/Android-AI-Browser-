package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vw5 implements AutoCloseable {
    public final wd0 k;

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vw5) {
            return this.k.equals(((vw5) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        return "SourceResponseBody(source=" + this.k + ")";
    }
}
