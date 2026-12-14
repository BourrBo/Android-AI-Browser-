package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jn5 implements Iterator, az2 {
    public final /* synthetic */ byte k;
    public final Object l;
    public boolean m = true;

    public /* synthetic */ jn5(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                if (this.m) {
                    this.m = false;
                    return obj;
                }
                zu3.r();
                return null;
            case 1:
                if (this.m) {
                    this.m = false;
                    return obj;
                }
                zu3.r();
                return null;
            default:
                if (this.m) {
                    this.m = false;
                    return ((z44) obj).k;
                }
                zu3.r();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
