package com.aibrowser.runtime;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wt3 implements Iterator, az2 {
    public final /* synthetic */ byte k;
    public int l;
    public Object m;
    public final Object n;

    public wt3(gu3 gu3Var) {
        this.k = (byte) 1;
        this.n = gu3Var;
        this.l = -1;
        this.m = vp2.p(new fu3(gu3Var, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                return ((gn5) this.m).hasNext();
            case 1:
                return ((gn5) this.m).hasNext();
            case 2:
                return this.l < ((Map) obj).size();
            case 3:
                a16 a16Var = (a16) obj;
                Iterator it = (Iterator) this.m;
                while (this.l < a16Var.b && it.hasNext()) {
                    it.next();
                    this.l++;
                }
                return this.l < a16Var.c && it.hasNext();
            default:
                return ((Iterator) this.m).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = null;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return ((gn5) this.m).next();
            case 1:
                return ((gn5) this.m).next();
            case 2:
                if (hasNext()) {
                    obj = this.m;
                    this.l++;
                    Object obj3 = ((Map) obj2).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                    }
                    this.m = ((bf3) obj3).b;
                } else {
                    zu3.r();
                }
                return obj;
            case 3:
                a16 a16Var = (a16) obj2;
                Iterator it = (Iterator) this.m;
                while (this.l < a16Var.b && it.hasNext()) {
                    it.next();
                    this.l++;
                }
                int i = this.l;
                if (i < a16Var.c) {
                    this.l = i + 1;
                    return it.next();
                }
                zu3.r();
                return null;
            default:
                o82 o82Var = (o82) ((nj1) obj2).c;
                int i2 = this.l;
                this.l = i2 + 1;
                if (i2 >= 0) {
                    return o82Var.invoke(Integer.valueOf(i2), ((Iterator) this.m).next());
                }
                qp2.l0();
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                int i = this.l;
                if (i != -1) {
                    ((xt3) obj).l.i(i);
                    this.l = -1;
                    return;
                }
                return;
            case 1:
                int i2 = this.l;
                if (i2 != -1) {
                    ((gu3) obj).l.m(i2);
                    this.l = -1;
                    return;
                }
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public wt3(nj1 nj1Var) {
        this.k = (byte) 4;
        this.n = nj1Var;
        this.m = nj1Var.b.iterator();
    }

    public wt3(a16 a16Var) {
        this.k = (byte) 3;
        this.n = a16Var;
        this.m = a16Var.a.iterator();
    }

    public wt3(Object obj, Map map) {
        this.k = (byte) 2;
        this.m = obj;
        this.n = map;
    }

    public wt3(xt3 xt3Var) {
        this.k = (byte) 0;
        this.n = xt3Var;
        this.l = -1;
        this.m = vp2.p(new vt3(xt3Var, this, null));
    }
}
