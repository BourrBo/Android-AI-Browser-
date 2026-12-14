package com.aibrowser.runtime;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z64 extends a1 implements RandomAccess {
    public final xf0[] k;
    public final int[] l;

    public z64(xf0[] xf0VarArr, int[] iArr) {
        this.k = xf0VarArr;
        this.l = iArr;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.length;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof xf0) {
            return super.contains((xf0) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.k[i];
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof xf0) {
            return super.indexOf((xf0) obj);
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof xf0) {
            return super.lastIndexOf((xf0) obj);
        }
        return -1;
    }
}
