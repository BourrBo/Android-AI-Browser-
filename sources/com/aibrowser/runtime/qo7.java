package com.aibrowser.runtime;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qo7 extends vm7 {
    public static final qo7 q = new qo7(0, new Object[0]);
    public final transient Object[] o;
    public final transient int p;

    public qo7(int i, Object[] objArr) {
        super((byte) 1);
        this.o = objArr;
        this.p = i;
    }

    @Override // com.aibrowser.runtime.vm7, com.aibrowser.runtime.jj7
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.o;
        int i = this.p;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int b() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int c() {
        return 0;
    }

    @Override // com.aibrowser.runtime.jj7
    public final Object[] e() {
        return this.o;
    }

    @Override // java.util.List
    public final Object get(int i) {
        vp2.D(i, this.p);
        Object obj = this.o[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.p;
    }
}
