package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class to7 extends vm7 {
    public final /* synthetic */ wo7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to7(wo7 wo7Var) {
        super((byte) 1);
        this.o = wo7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        vp2.D(i, 1);
        Object[] objArr = (Object[]) this.o.q;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 1;
    }
}
