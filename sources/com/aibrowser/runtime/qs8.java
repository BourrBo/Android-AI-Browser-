package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qs8 extends rn8 {
    public static final qs8 o = new qs8(0, new Object[0]);
    public final transient Object[] m;
    public final transient int n;

    public qs8(int i, Object[] objArr) {
        this.m = objArr;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.rn8, com.aibrowser.runtime.ue8
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.m;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // com.aibrowser.runtime.ue8
    public final int b() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.ue8
    public final int c() {
        return 0;
    }

    @Override // com.aibrowser.runtime.ue8
    public final Object[] e() {
        return this.m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fo2.J(i, this.n);
        Object obj = this.m[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
