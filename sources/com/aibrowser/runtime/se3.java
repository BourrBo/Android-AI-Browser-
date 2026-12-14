package com.aibrowser.runtime;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class se3 implements Iterator, az2 {
    public String k;
    public boolean l;
    public final /* synthetic */ lx m;

    public se3(lx lxVar) {
        this.m = lxVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        String line = this.k;
        if (line == null && !this.l) {
            line = ((BufferedReader) this.m.b).readLine();
            this.k = line;
            if (line == null) {
                this.l = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        String str = this.k;
        this.k = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
