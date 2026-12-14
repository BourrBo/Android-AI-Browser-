package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements z72 {
    public final lc k;
    public final ix4 l;
    public final d1 m;
    public final int n;
    public final int o;

    public p(lc lcVar, ix4 ix4Var, d1 d1Var, int i, int i2) {
        this.k = lcVar;
        this.l = ix4Var;
        this.m = d1Var;
        this.n = i;
        this.o = i2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        int size;
        d1 d1Var = this.m;
        boolean z = d1Var instanceof zv4;
        int i = 0;
        if (z) {
            size = ((zv4) d1Var).y.size();
        } else {
            size = d1Var instanceof gw4 ? ((gw4) d1Var).y.size() : 0;
        }
        ix4 ix4Var = this.l;
        if (z) {
            int i2 = ((zv4) d1Var).m;
            if ((i2 & 32) == 32 || (i2 & 64) == 64) {
                i = 1;
            }
        } else if (d1Var instanceof gw4) {
            int i3 = ((gw4) d1Var).m;
            if ((i3 & 32) == 32 || (i3 & 64) == 64) {
                i = 1;
            }
        } else {
            if (!(d1Var instanceof mv4)) {
                b35.c("Unsupported message: ", d1Var.getClass());
                return null;
            }
            gx4 gx4Var = (gx4) ix4Var;
            if (gx4Var.g == iv4.ENUM_CLASS) {
                i = 2;
            } else if (gx4Var.h) {
                i = 1;
            }
        }
        return this.k.D(ix4Var, d1Var, this.n, size + i + this.o);
    }
}
