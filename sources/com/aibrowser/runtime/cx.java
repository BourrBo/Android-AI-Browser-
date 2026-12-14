package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cx extends tr5 implements Map {
    public ww n;
    public yw o;
    public ax p;

    @Override // java.util.Map
    public final Set entrySet() {
        ww wwVar = this.n;
        if (wwVar != null) {
            return wwVar;
        }
        ww wwVar2 = new ww(this, (byte) 0);
        this.n = wwVar2;
        return wwVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.m;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.m;
    }

    @Override // java.util.Map
    public final Set keySet() {
        yw ywVar = this.o;
        if (ywVar != null) {
            return ywVar;
        }
        yw ywVar2 = new yw(this);
        this.o = ywVar2;
        return ywVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.m;
        int i = this.m;
        int[] iArr = this.k;
        if (iArr.length < size) {
            this.k = Arrays.copyOf(iArr, size);
            this.l = Arrays.copyOf(this.l, size * 2);
        }
        if (this.m != i) {
            lw.c();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        ax axVar = this.p;
        if (axVar != null) {
            return axVar;
        }
        ax axVar2 = new ax(this);
        this.p = axVar2;
        return axVar2;
    }
}
