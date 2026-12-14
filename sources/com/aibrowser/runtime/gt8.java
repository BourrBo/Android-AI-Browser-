package com.aibrowser.runtime;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gt8 extends rn8 {
    public final /* synthetic */ ot8 m;

    public gt8(ot8 ot8Var) {
        this.m = ot8Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        fo2.J(i, 1);
        Object[] objArr = (Object[]) this.m.o;
        int i2 = i + i;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
