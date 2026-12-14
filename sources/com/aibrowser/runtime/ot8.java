package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ot8 extends ue8 implements Set {
    public transient rn8 l;
    public final /* synthetic */ byte m;
    public final transient ep7 n;
    public final transient Serializable o;

    public /* synthetic */ ot8(ep7 ep7Var, Serializable serializable, byte b) {
        this.m = b;
        this.n = ep7Var;
        this.o = serializable;
    }

    @Override // com.aibrowser.runtime.ue8
    public final int a(Object[] objArr) {
        switch (this.m) {
            case 0:
                rn8 gt8Var = this.l;
                if (gt8Var == null) {
                    gt8Var = new gt8(this);
                    this.l = gt8Var;
                }
                return gt8Var.a(objArr);
            default:
                return ((st8) this.o).a(objArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.m;
        ep7 ep7Var = this.n;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                return value != null && value.equals(ep7Var.get(key));
            default:
                return ep7Var.get(obj) != null;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.m) {
            case 0:
                rn8 gt8Var = this.l;
                if (gt8Var == null) {
                    gt8Var = new gt8(this);
                    this.l = gt8Var;
                }
                return gt8Var.listIterator(0);
            default:
                return ((st8) this.o).listIterator(0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.m) {
        }
        return 1;
    }
}
