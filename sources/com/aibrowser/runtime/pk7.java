package com.aibrowser.runtime;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pk7 extends rj7 {
    public final transient Object[] o;
    public final transient boolean p;
    public final transient int q;

    /* JADX WARN: Multi-variable type inference failed */
    public pk7(Object[] objArr, int i, int i2) {
        super((byte) 0);
        this.o = objArr;
        this.p = i;
        this.q = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ip2.K(i, this.q);
        Object obj = this.o[i + i + (this.p ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }
}
