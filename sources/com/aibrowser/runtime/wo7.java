package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wo7 extends jj7 implements Set {
    public transient vm7 n;
    public final /* synthetic */ byte o;
    public final transient ep7 p;
    public final transient Serializable q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo7(ep7 ep7Var, Serializable serializable, byte b) {
        super((byte) 1);
        this.o = b;
        this.p = ep7Var;
        this.q = serializable;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int a(Object[] objArr) {
        switch (this.o) {
            case 0:
                vm7 to7Var = this.n;
                if (to7Var == null) {
                    to7Var = new to7(this);
                    this.n = to7Var;
                }
                return to7Var.a(objArr);
            default:
                return ((bp7) this.q).a(objArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        ep7 ep7Var = this.p;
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
        switch (this.o) {
            case 0:
                vm7 to7Var = this.n;
                if (to7Var == null) {
                    to7Var = new to7(this);
                    this.n = to7Var;
                }
                return to7Var.listIterator(0);
            default:
                return ((bp7) this.q).listIterator(0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.o) {
        }
        return 1;
    }
}
