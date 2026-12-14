package com.aibrowser.runtime;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mj1 extends s0 {
    public final Iterator m;
    public final HashSet n;

    public mj1(Iterator it, uc5 uc5Var) {
        it.getClass();
        this.m = it;
        this.n = new HashSet();
    }

    @Override // com.aibrowser.runtime.s0
    public final void a() {
        Object next;
        do {
            Iterator it = this.m;
            if (!it.hasNext()) {
                this.k = (byte) 2;
                return;
            }
            next = it.next();
        } while (!this.n.add(next));
        this.l = next;
        this.k = (byte) 1;
    }
}
