package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sm7 extends vm7 {
    public final transient int o;
    public final transient int p;
    public final /* synthetic */ vm7 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm7(vm7 vm7Var, int i, int i2) {
        super((byte) 1);
        this.q = vm7Var;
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

    @Override // com.aibrowser.runtime.vm7, java.util.List
    /* JADX INFO: renamed from: f */
    public final vm7 subList(int i, int i2) {
        vp2.E(i, i2, this.p);
        int i3 = this.o;
        return this.q.subList(i + i3, i2 + i3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        vp2.D(i, this.p);
        return this.q.get(i + this.o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }
}
