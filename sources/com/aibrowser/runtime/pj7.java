package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pj7 extends rj7 {
    public final transient int o;
    public final transient int p;
    public final /* synthetic */ rj7 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj7(rj7 rj7Var, int i, int i2) {
        super((byte) 0);
        this.q = rj7Var;
        this.o = i;
        this.p = i2;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int b() {
        return this.q.c() + this.o + this.p;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int c() {
        return this.q.c() + this.o;
    }

    @Override // com.aibrowser.runtime.jj7
    public final Object[] e() {
        return this.q.e();
    }

    @Override // com.aibrowser.runtime.rj7, java.util.List
    /* JADX INFO: renamed from: f */
    public final rj7 subList(int i, int i2) {
        ip2.M(i, i2, this.p);
        int i3 = this.o;
        return this.q.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ip2.K(i, this.p);
        return this.q.get(i + this.o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }
}
