package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ik7 extends rj7 {
    public final /* synthetic */ jk7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik7(jk7 jk7Var) {
        super((byte) 0);
        this.o = jk7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        jk7 jk7Var = this.o;
        ip2.K(i, jk7Var.q);
        Object[] objArr = jk7Var.p;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o.q;
    }
}
