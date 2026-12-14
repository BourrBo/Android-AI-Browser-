package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze3 implements Map.Entry {
    public ze3 k;
    public ze3 l;
    public ze3 m;
    public ze3 n;
    public ze3 o;
    public final Object p;
    public Object q;
    public int r;

    public ze3(ze3 ze3Var, Object obj, ze3 ze3Var2, ze3 ze3Var3) {
        this.k = ze3Var;
        this.p = obj;
        this.r = 1;
        this.n = ze3Var2;
        this.o = ze3Var3;
        ze3Var3.n = this;
        ze3Var2.o = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.p;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.q;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.p;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.q;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.p;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.q;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null) {
            zu3.f("value == null");
            return null;
        }
        Object obj2 = this.q;
        this.q = obj;
        return obj2;
    }

    public final String toString() {
        return this.p + "=" + this.q;
    }

    public ze3() {
        this.p = null;
        this.o = this;
        this.n = this;
    }
}
