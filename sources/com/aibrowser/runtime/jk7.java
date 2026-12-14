package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jk7 extends ck7 {
    public final transient sk7 o;
    public final transient Object[] p;
    public final transient int q;

    public jk7(sk7 sk7Var, Object[] objArr, int i) {
        super((byte) 0);
        this.o = sk7Var;
        this.p = objArr;
        this.q = i;
    }

    @Override // com.aibrowser.runtime.jj7
    public final int a(Object[] objArr) {
        rj7 ik7Var = this.n;
        if (ik7Var == null) {
            ik7Var = new ik7(this);
            this.n = ik7Var;
        }
        return ik7Var.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.o.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        rj7 ik7Var = this.n;
        if (ik7Var == null) {
            ik7Var = new ik7(this);
            this.n = ik7Var;
        }
        return ik7Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.q;
    }
}
