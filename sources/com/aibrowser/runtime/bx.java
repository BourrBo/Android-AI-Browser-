package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bx implements Iterable, az2 {
    public int a() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(int i, zn znVar) {
        throw new IllegalStateException();
    }

    public Object get(int i) {
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new dq1();
    }
}
