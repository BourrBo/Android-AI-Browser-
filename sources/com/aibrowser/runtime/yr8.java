package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yr8 extends qn8 {
    public static final yr8 o = new yr8(0, new Object[0]);
    public final transient Object[] m;
    public final transient int n;

    public yr8(int i, Object[] objArr) {
        this.m = objArr;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.qn8, com.aibrowser.runtime.te8
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.m;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // com.aibrowser.runtime.te8
    public final int b() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.te8
    public final int c() {
        return 0;
    }

    @Override // com.aibrowser.runtime.te8
    public final Object[] e() {
        return this.m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        pd8.c(i, this.n);
        Object obj = this.m[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
