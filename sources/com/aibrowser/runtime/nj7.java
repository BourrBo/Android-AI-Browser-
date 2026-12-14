package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nj7 extends AbstractMap {
    public transient ij7 k;
    public transient pl7 l;
    public final transient Map m;
    public final /* synthetic */ nk7 n;

    public nj7(nk7 nk7Var, Map map) {
        this.n = nk7Var;
        this.m = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        xl7 xl7Var = this.n.m;
        if (this.m == xl7Var) {
            Iterator it = xl7Var.values().iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).clear();
            }
            xl7Var.clear();
            return;
        }
        mc4 mc4Var = new mc4(this);
        while (mc4Var.hasNext()) {
            mc4Var.next();
            mc4Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.m;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ij7 ij7Var = this.k;
        if (ij7Var != null) {
            return ij7Var;
        }
        ij7 ij7Var2 = new ij7(this);
        this.k = ij7Var2;
        return ij7Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.m.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.m;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        nk7 nk7Var = this.n;
        return z ? new vj7(nk7Var, obj, list, null) : new fk7(nk7Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        nk7 nk7Var = this.n;
        ij7 ij7Var = nk7Var.k;
        if (ij7Var != null) {
            return ij7Var;
        }
        ij7 ij7Var2 = new ij7(nk7Var, nk7Var.m);
        nk7Var.k = ij7Var2;
        return ij7Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.m.remove(obj);
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.m.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.m.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        pl7 pl7Var = this.l;
        if (pl7Var != null) {
            return pl7Var;
        }
        pl7 pl7Var2 = new pl7(this);
        this.l = pl7Var2;
        return pl7Var2;
    }
}
