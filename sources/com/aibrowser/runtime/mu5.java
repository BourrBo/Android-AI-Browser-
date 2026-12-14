package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mu5 implements Map.Entry, Comparable {
    public final Comparable k;
    public Object l;
    public final /* synthetic */ ju5 m;

    public mu5(ju5 ju5Var, Map.Entry entry) {
        this(ju5Var, (Comparable) entry.getKey(), entry.getValue());
    }

    public final Comparable a() {
        return this.k;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.k.compareTo(((mu5) obj).k);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.k;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.l;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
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
        Comparable comparable = this.k;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.l;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.m.b();
        Object obj2 = this.l;
        this.l = obj;
        return obj2;
    }

    public final String toString() {
        return this.k + "=" + this.l;
    }

    public mu5(ju5 ju5Var, Comparable comparable, Object obj) {
        this.m = ju5Var;
        this.k = comparable;
        this.l = obj;
    }
}
