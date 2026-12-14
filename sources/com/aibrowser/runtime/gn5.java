package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn5 implements Iterator, g11, az2 {
    public byte k;
    public Object l;
    public g11 m;

    public final RuntimeException a() {
        byte b = this.k;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.k));
    }

    public final void b(g11 g11Var) {
        this.m = g11Var;
    }

    public final void c(Object obj, z55 z55Var) {
        this.l = obj;
        this.k = (byte) 3;
        this.m = z55Var;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return iq1.k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.k;
            if (b != 0) {
                break;
            }
            this.k = (byte) 5;
            g11 g11Var = this.m;
            g11Var.getClass();
            this.m = null;
            g11Var.resumeWith(nm6.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.k;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            zu3.r();
            return null;
        }
        if (b == 2) {
            this.k = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw a();
        }
        this.k = (byte) 0;
        Object obj = this.l;
        this.l = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        et2.M(obj);
        this.k = (byte) 4;
    }
}
