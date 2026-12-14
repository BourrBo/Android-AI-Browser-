package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ex extends bx {
    public Object[] k;
    public int l;

    @Override // com.aibrowser.runtime.bx
    public final int a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.bx
    public final void b(int i, zn znVar) {
        Object[] objArrCopyOf = this.k;
        if (objArrCopyOf.length <= i) {
            int length = objArrCopyOf.length;
            do {
                length *= 2;
            } while (length <= i);
            objArrCopyOf = Arrays.copyOf(this.k, length);
            this.k = objArrCopyOf;
        }
        if (objArrCopyOf[i] == null) {
            this.l++;
        }
        objArrCopyOf[i] = znVar;
    }

    @Override // com.aibrowser.runtime.bx
    public final Object get(int i) {
        return ix.O0(i, this.k);
    }

    @Override // com.aibrowser.runtime.bx, java.lang.Iterable
    public final Iterator iterator() {
        return new dx(this);
    }
}
