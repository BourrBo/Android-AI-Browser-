package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uu1 implements zi6 {
    public final vu1 k;
    public final String[] l;
    public final String m;

    public uu1(vu1 vu1Var, String... strArr) {
        vu1Var.getClass();
        this.k = vu1Var;
        this.l = strArr;
        String str = vu1Var.k;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.m = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        xu1.a.getClass();
        return xu1.c;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.zi6
    public final Collection d() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        return (z91) z91.f.getValue();
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return lq1.k;
    }

    public final String toString() {
        return this.m;
    }
}
