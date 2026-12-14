package com.aibrowser.runtime;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ec7 extends ac7 {
    public static final ec7 o = new ec7(0, new Object[0]);
    public final transient Object[] m;
    public final transient int n;

    public ec7(int i, Object[] objArr) {
        this.m = objArr;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.ac7, com.aibrowser.runtime.wb7
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.m;
        int i = this.n;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // com.aibrowser.runtime.wb7
    public final int b() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.wb7
    public final Object[] e() {
        return this.m;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xc8.b0(i, this.n);
        Object obj = this.m[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
