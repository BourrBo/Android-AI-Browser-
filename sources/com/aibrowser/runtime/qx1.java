package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qx1 implements Map.Entry, az2 {
    public final nd3 k;
    public final qd3 l;
    public qx1 m;
    public qx1 n;
    public boolean o;

    public qx1(nd3 nd3Var, qd3 qd3Var) {
        this.k = nd3Var;
        this.l = qd3Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qx1) {
            qx1 qx1Var = (qx1) obj;
            return this.k.equals(qx1Var.k) && this.l == qx1Var.l;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.l;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.l.hashCode() + (this.k.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.k + ", value=" + this.l + ")";
    }
}
