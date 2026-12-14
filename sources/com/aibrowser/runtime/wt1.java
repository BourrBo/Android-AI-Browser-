package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wt1 extends a1 implements ut1, RandomAccess, Serializable {
    public final Enum[] k;

    public wt1(Enum[] enumArr) {
        enumArr.getClass();
        this.k = enumArr;
    }

    @Override // com.aibrowser.runtime.g0
    public final int a() {
        return this.k.length;
    }

    @Override // com.aibrowser.runtime.g0, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) ix.O0(r3.ordinal(), this.k)) == r3;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Enum[] enumArr = this.k;
        int length = enumArr.length;
        if (i >= 0 && i < length) {
            return enumArr[i];
        }
        lw.f(ps4.g(i, length, "index: ", ", size: "));
        return null;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ix.O0(iOrdinal, this.k)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // com.aibrowser.runtime.a1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) ix.O0(iOrdinal, this.k)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
