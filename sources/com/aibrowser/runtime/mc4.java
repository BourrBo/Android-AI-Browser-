package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class mc4 implements Iterator {
    public final /* synthetic */ byte k;
    public final Object l;
    public Collection m;
    public final /* synthetic */ Object n;

    public mc4(fk7 fk7Var) {
        this.k = (byte) 2;
        this.n = fk7Var;
        Collection collection = fk7Var.l;
        this.m = collection;
        this.l = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a(vh0 vh0Var) {
        HashSet hashSet = (HashSet) this.m;
        if (!nc4.g(vh0Var)) {
            ci0 ci0Var = ci0.L3;
            ci0 ci0Var2 = ci0.Z4;
            if (ci0Var.equals(vh0Var.j0(ci0Var2))) {
                ((ArrayDeque) this.l).add(vh0Var);
                return;
            }
            Log.e("PdfBox-Android", "Page skipped due to an invalid or missing type " + vh0Var.j0(ci0Var2));
            return;
        }
        for (vh0 vh0Var2 : nc4.f(vh0Var)) {
            if (hashSet.contains(vh0Var2)) {
                Log.e("PdfBox-Android", "This page tree node has already been visited");
            } else {
                if (vh0Var2.k.containsKey(ci0.F2)) {
                    hashSet.add(vh0Var2);
                }
                a(vh0Var2);
            }
        }
    }

    public void b() {
        fk7 fk7Var = (fk7) this.n;
        fk7Var.b();
        if (fk7Var.l == this.m) {
            return;
        }
        lw.c();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
            case 0:
                return !((ArrayDeque) this.l).isEmpty();
            case 1:
                return ((Iterator) this.l).hasNext();
            default:
                b();
                return ((Iterator) this.l).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.n;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    zu3.r();
                    return null;
                }
                vh0 vh0Var = (vh0) ((ArrayDeque) obj2).poll();
                nc4.h(vh0Var);
                return new kc4(vh0Var, ((nc4) obj).l.p);
            case 1:
                Map.Entry entry = (Map.Entry) ((Iterator) obj2).next();
                this.m = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                nk7 nk7Var = ((nj7) obj).n;
                List list = (List) collection;
                return new km7(key, list instanceof RandomAccess ? new vj7(nk7Var, key, list, null) : new fk7(nk7Var, key, list, null));
            default:
                b();
                return ((Iterator) obj2).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                if (!(this.m != null)) {
                    lw.r("no calls to next() since the last call to remove()");
                    return;
                }
                ((Iterator) obj).remove();
                this.m.size();
                this.m.clear();
                this.m = null;
                return;
            default:
                ((Iterator) obj).remove();
                ((fk7) this.n).c();
                return;
        }
    }

    public mc4(nj7 nj7Var) {
        this.k = (byte) 1;
        this.n = nj7Var;
        this.l = nj7Var.m.entrySet().iterator();
    }

    public mc4(fk7 fk7Var, ListIterator listIterator) {
        this.k = (byte) 2;
        this.n = fk7Var;
        this.m = fk7Var.l;
        this.l = listIterator;
    }

    public mc4(nc4 nc4Var, vh0 vh0Var) {
        this.k = (byte) 0;
        this.n = nc4Var;
        this.l = new ArrayDeque();
        this.m = new HashSet();
        a(vh0Var);
        this.m = null;
    }
}
