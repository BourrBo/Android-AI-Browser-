package com.aibrowser.runtime;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sk3 implements Map.Entry, az2 {
    public final vk3 k;
    public final int l;
    public final int m;

    public sk3(vk3 vk3Var, int i) {
        this.k = vk3Var;
        this.l = i;
        this.m = vk3Var.r;
    }

    public final void a() {
        if (this.k.r != this.m) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return qp2.o(entry.getKey(), getKey()) && qp2.o(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.k.k[this.l];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.k.l;
        objArr.getClass();
        return objArr[this.l];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        vk3 vk3Var = this.k;
        vk3Var.c();
        Object[] objArr = vk3Var.l;
        if (objArr == null) {
            int length = vk3Var.k.length;
            if (length < 0) {
                lw.n("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            vk3Var.l = objArr;
        }
        int i = this.l;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
