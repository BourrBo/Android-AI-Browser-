package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class am8 extends qn8 {
    public final transient int m;
    public final transient int n;
    public final /* synthetic */ qn8 o;

    public am8(qn8 qn8Var, int i, int i2) {
        this.o = qn8Var;
        this.m = i;
        this.n = i2;
    }

    @Override // com.aibrowser.runtime.te8
    public final int b() {
        return this.o.c() + this.m + this.n;
    }

    @Override // com.aibrowser.runtime.te8
    public final int c() {
        return this.o.c() + this.m;
    }

    @Override // com.aibrowser.runtime.te8
    public final Object[] e() {
        return this.o.e();
    }

    @Override // com.aibrowser.runtime.qn8, java.util.List
    /* JADX INFO: renamed from: f */
    public final qn8 subList(int i, int i2) {
        pd8.d(i, i2, this.n);
        int i3 = this.m;
        return this.o.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        pd8.c(i, this.n);
        return this.o.get(i + this.m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
