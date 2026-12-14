package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zw implements Iterator, Map.Entry {
    public int k;
    public int l = -1;
    public boolean m;
    public final /* synthetic */ cx n;

    public zw(cx cxVar) {
        this.n = cxVar;
        this.k = cxVar.m - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.m) {
            lw.r("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.l;
            cx cxVar = this.n;
            if (qp2.o(key, cxVar.e(i)) && qp2.o(entry.getValue(), cxVar.h(this.l))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.m) {
            return this.n.e(this.l);
        }
        lw.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.m) {
            return this.n.h(this.l);
        }
        lw.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l < this.k;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.m) {
            lw.r("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.l;
        cx cxVar = this.n;
        Object objE = cxVar.e(i);
        Object objH = cxVar.h(this.l);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            zu3.r();
            return null;
        }
        this.l++;
        this.m = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.m) {
            throw new IllegalStateException();
        }
        this.n.f(this.l);
        this.l--;
        this.k--;
        this.m = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.m) {
            return this.n.g(this.l, obj);
        }
        lw.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
