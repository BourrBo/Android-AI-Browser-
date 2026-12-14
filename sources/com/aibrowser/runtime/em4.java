package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class em4 implements Iterator, az2 {
    public final /* synthetic */ byte k = 2;
    public final Iterator l;

    public em4(yl4 yl4Var) {
        kh6[] kh6VarArr = new kh6[8];
        for (int i = 0; i < 8; i++) {
            kh6VarArr[i] = new nh6(this);
        }
        this.l = new cm4(yl4Var, kh6VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        Iterator it = this.l;
        switch (b) {
            case 0:
                return ((cm4) it).m;
            case 1:
                return ((x0) it).hasNext();
            default:
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Iterator it = this.l;
        switch (b) {
            case 0:
                return (Map.Entry) ((cm4) it).next();
            case 1:
                return ((x0) it).next();
            default:
                return (eq6) it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                ((cm4) this.l).remove();
                return;
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public em4(Object[] objArr) {
        objArr.getClass();
        this.l = new x0(objArr);
    }

    public em4(cq6 cq6Var) {
        this.l = cq6Var.t.iterator();
    }
}
