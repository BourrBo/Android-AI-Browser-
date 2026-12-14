package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rt8 extends qn8 {
    public final transient Object[] m;
    public final transient boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public rt8(int i, Object[] objArr) {
        this.m = objArr;
        this.n = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pd8.c(i, 1);
        Object obj = this.m[i + i + (this.n ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
