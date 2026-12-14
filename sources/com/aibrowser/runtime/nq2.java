package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nq2 extends a1 {
    public final int k;
    public final int l;
    public final ArrayList m;

    public nq2(ArrayList arrayList, int i, int i2) {
        this.k = i;
        this.l = i2;
        this.m = arrayList;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.m.size() + this.k + this.l;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.k;
        if (i < 0 || i >= i2) {
            ArrayList arrayList = this.m;
            if (i < arrayList.size() + i2 && i2 <= i) {
                return arrayList.get(i - i2);
            }
            int size = arrayList.size() + i2;
            if (i >= a() || size > i) {
                bv1.g(a(), ps4.p("Illegal attempt to access index ", i, " in ItemSnapshotList of size "));
                return null;
            }
        }
        return null;
    }
}
