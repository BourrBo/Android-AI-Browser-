package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u46 implements fn5, qn1 {
    public final fn5 a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public u46(fn5 fn5Var, int i) {
        this.a = fn5Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        lw.d(i, "count must be non-negative, but was ", 46);
        throw null;
    }

    @Override // com.aibrowser.runtime.qn1
    public final fn5 a(int i) {
        return i >= this.b ? this : new u46(this.a, i);
    }

    @Override // com.aibrowser.runtime.qn1
    public final fn5 b(int i) {
        byte b = this.b;
        return i >= b ? rq1.a : new a16(this.a, i, b);
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new on1(this);
    }
}
