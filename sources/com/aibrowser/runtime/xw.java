package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xw implements Iterator, az2 {
    public int k;
    public int l;
    public boolean m;
    public final /* synthetic */ byte n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xw(cx cxVar, byte b) {
        this(cxVar.m);
        this.n = b;
        switch (b) {
            case 1:
                this.o = cxVar;
                this(cxVar.m);
                break;
            default:
                this.o = cxVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l < this.k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        int i = this.l;
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                objE = ((cx) obj).e(i);
                break;
            case 1:
                objE = ((cx) obj).h(i);
                break;
            default:
                objE = ((gx) obj).l[i];
                break;
        }
        this.l++;
        this.m = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.m) {
            lw.r("Call next() before removing an element.");
            return;
        }
        int i = this.l - 1;
        this.l = i;
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                ((cx) obj).f(i);
                break;
            case 1:
                ((cx) obj).f(i);
                break;
            default:
                ((gx) obj).a(i);
                break;
        }
        this.k--;
        this.m = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xw(gx gxVar) {
        this(gxVar.m);
        this.n = (byte) 2;
        this.o = gxVar;
    }

    public xw(int i) {
        this.k = i;
    }
}
