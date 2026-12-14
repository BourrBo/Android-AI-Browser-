package com.aibrowser.runtime;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dl7 extends AbstractSet {
    public final /* synthetic */ byte k;
    public final /* synthetic */ xl7 l;

    public /* synthetic */ dl7(xl7 xl7Var, byte b) {
        this.k = b;
        this.l = xl7Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.k;
        xl7 xl7Var = this.l;
        switch (b) {
            case 0:
                xl7Var.clear();
                break;
            default:
                xl7Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.k;
        xl7 xl7Var = this.l;
        switch (b) {
            case 0:
                Map mapD = xl7Var.d();
                if (mapD != null) {
                    return mapD.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = xl7Var.h(entry.getKey());
                    if (iH != -1 && yd8.c(xl7Var.c()[iH], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return xl7Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.k;
        xl7 xl7Var = this.l;
        switch (b) {
            case 0:
                Map mapD = xl7Var.d();
                return mapD != null ? mapD.entrySet().iterator() : new wk7(xl7Var, (byte) 1);
            default:
                Map mapD2 = xl7Var.d();
                return mapD2 != null ? mapD2.keySet().iterator() : new wk7(xl7Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.k;
        xl7 xl7Var = this.l;
        switch (b) {
            case 0:
                Map mapD = xl7Var.d();
                if (mapD != null) {
                    return mapD.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!xl7Var.f()) {
                        int iG = xl7Var.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = xl7Var.k;
                        Objects.requireNonNull(obj2);
                        int iC = jd8.c(key, value, iG, obj2, xl7Var.a(), xl7Var.b(), xl7Var.c());
                        if (iC != -1) {
                            xl7Var.e(iC, iG);
                            xl7Var.p--;
                            xl7Var.o += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map mapD2 = xl7Var.d();
                if (mapD2 != null) {
                    return mapD2.keySet().remove(obj);
                }
                return xl7Var.j(obj) != xl7.t;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.k;
        xl7 xl7Var = this.l;
        switch (b) {
            case 0:
                break;
        }
        return xl7Var.size();
    }
}
