package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z44 extends bx {
    public final zn k;
    public final int l;

    public z44(int i, zn znVar) {
        this.k = znVar;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.bx
    public final int a() {
        return 1;
    }

    @Override // com.aibrowser.runtime.bx
    public final void b(int i, zn znVar) {
        throw new IllegalStateException();
    }

    @Override // com.aibrowser.runtime.bx
    public final Object get(int i) {
        if (i == this.l) {
            return this.k;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.bx, java.lang.Iterable
    public final Iterator iterator() {
        return new jn5(this, (byte) 2);
    }
}
