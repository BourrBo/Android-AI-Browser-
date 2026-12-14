package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a16 implements fn5, qn1 {
    public final fn5 a;
    public final int b;
    public final int c;

    public a16(fn5 fn5Var, int i, int i2) {
        fn5Var.getClass();
        this.a = fn5Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            lw.e(ps4.h(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            lw.e(ps4.h(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        lw.e(ps4.g(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // com.aibrowser.runtime.qn1
    public final fn5 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new a16(this.a, i3, i + i3);
    }

    @Override // com.aibrowser.runtime.qn1
    public final fn5 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? rq1.a : new a16(this.a, i3 + i, i2);
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new wt3(this);
    }
}
