package com.aibrowser.runtime;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bp7 extends vm7 {
    public final transient Object[] o;
    public final transient boolean p;

    /* JADX WARN: Multi-variable type inference failed */
    public bp7(int i, Object[] objArr) {
        super((byte) 1);
        this.o = objArr;
        this.p = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vp2.D(i, 1);
        Object obj = this.o[i + i + (this.p ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
