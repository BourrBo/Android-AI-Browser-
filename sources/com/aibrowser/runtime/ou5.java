package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ou5 implements Iterator {
    public static final ou5 l = new ou5(0);
    public final /* synthetic */ byte k;

    public /* synthetic */ ou5(byte b) {
        this.k = b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.k) {
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.k) {
            case 0:
                throw new NoSuchElementException();
            default:
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
