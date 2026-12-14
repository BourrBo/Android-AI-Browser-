package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ea3 implements uy5 {
    public final byte k;
    public final short l;
    public final hi4 m;
    public int n;

    /* JADX WARN: Multi-variable type inference failed */
    public ea3(int i, int i2, int i3) {
        this.k = i2;
        this.l = i3;
        int i4 = (i / i2) * i2;
        this.m = new hi4(et2.R(Math.max(i4 - i3, 0), i4 + i2 + i3), hq3.q);
        this.n = i;
    }

    public final void a(int i) {
        if (i != this.n) {
            this.n = i;
            byte b = this.k;
            int i2 = (i / b) * b;
            short s = this.l;
            this.m.setValue(et2.R(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // com.aibrowser.runtime.uy5
    public final Object getValue() {
        return (yn2) this.m.getValue();
    }
}
