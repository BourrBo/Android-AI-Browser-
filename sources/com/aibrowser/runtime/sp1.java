package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp1 implements rp1 {
    public final int k;
    public int l = -1;
    public int m = -1;

    public sp1(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.rp1
    public final boolean a(CharSequence charSequence, int i, int i2, rk6 rk6Var) {
        int i3 = this.k;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.l = i;
        this.m = i2;
        return false;
    }

    @Override // com.aibrowser.runtime.rp1
    public final Object c() {
        return this;
    }
}
