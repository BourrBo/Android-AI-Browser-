package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pn1 implements fn5, qn1 {
    public final fn5 a;
    public final int b;

    public pn1(fn5 fn5Var, int i) {
        fn5Var.getClass();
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
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new u46(this, i) : new a16(this.a, i2, i3);
    }

    @Override // com.aibrowser.runtime.qn1
    public final fn5 b(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new pn1(this, i) : new pn1(this.a, i2);
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new on1(this);
    }
}
