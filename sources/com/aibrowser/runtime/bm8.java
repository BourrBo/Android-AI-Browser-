package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bm8 extends rn8 {
    public final transient int m;
    public final transient int n;
    public final /* synthetic */ rn8 o;

    public bm8(rn8 rn8Var, int i, int i2) {
        this.o = rn8Var;
        this.m = i;
        this.n = i2;
    }

    @Override // com.aibrowser.runtime.ue8
    public final int b() {
        return this.o.c() + this.m + this.n;
    }

    @Override // com.aibrowser.runtime.ue8
    public final int c() {
        return this.o.c() + this.m;
    }

    @Override // com.aibrowser.runtime.ue8
    public final Object[] e() {
        return this.o.e();
    }

    @Override // com.aibrowser.runtime.rn8, java.util.List
    /* JADX INFO: renamed from: f */
    public final rn8 subList(int i, int i2) {
        fo2.K(i, i2, this.n);
        int i3 = this.m;
        return this.o.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        fo2.J(i, this.n);
        return this.o.get(i + this.m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
