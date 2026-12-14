package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 implements Iterator, az2 {
    public byte k;
    public Object l;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.k;
        if (b == 0) {
            this.k = (byte) 3;
            a();
            return this.k == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        lw.n("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        if (b == 1) {
            this.k = (byte) 0;
            return this.l;
        }
        if (b != 2) {
            this.k = (byte) 3;
            a();
            if (this.k == 1) {
                this.k = (byte) 0;
                return this.l;
            }
        }
        zu3.r();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
