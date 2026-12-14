package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xn2 extends rn2 {
    public final int k;
    public final int l;
    public boolean m;
    public int n;

    public xn2(int i, int i2, int i3) {
        this.k = i3;
        this.l = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.m = z;
        this.n = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.rn2
    public final int nextInt() {
        int i = this.n;
        if (i != this.l) {
            this.n = this.k + i;
            return i;
        }
        if (this.m) {
            this.m = false;
            return i;
        }
        zu3.r();
        return 0;
    }
}
