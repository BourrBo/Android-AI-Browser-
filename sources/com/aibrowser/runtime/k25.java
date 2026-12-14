package com.aibrowser.runtime;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k25 extends e25 implements xq2 {
    public final c62 a;

    public k25(c62 c62Var) {
        c62Var.getClass();
        this.a = c62Var;
    }

    @Override // com.aibrowser.runtime.xq2
    public final q15 a(c62 c62Var) {
        c62Var.getClass();
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k25) {
            return qp2.o(this.a, ((k25) obj).a);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xq2
    public final Collection getAnnotations() {
        return lq1.k;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return k25.class.getName() + ": " + this.a;
    }
}
