package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 implements vl3 {
    public final /* synthetic */ byte k;
    public final vl3 l;
    public final Enum m;
    public final Enum n;

    public /* synthetic */ pa1(vl3 vl3Var, Enum r2, Enum r3, byte b) {
        this.k = b;
        this.l = vl3Var;
        this.m = r2;
        this.n = r3;
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        byte b = this.k;
        Enum r1 = this.m;
        Enum r2 = this.n;
        vl3 vl3Var = this.l;
        switch (b) {
            case 0:
                np2 np2Var = (np2) r2;
                kp2 kp2Var = (kp2) r1;
                kp2 kp2Var2 = kp2.l;
                if (np2Var == np2.k) {
                    return new qz1(kp2Var == kp2Var2 ? vl3Var.w(tz0.g(j)) : vl3Var.q(tz0.g(j)), tz0.c(j) ? tz0.g(j) : 32767, (byte) 0);
                }
                return new qz1(tz0.d(j) ? tz0.h(j) : 32767, kp2Var == kp2Var2 ? vl3Var.b(tz0.h(j)) : vl3Var.V(tz0.h(j)), (byte) 0);
            default:
                uz3 uz3Var = (uz3) r2;
                tz3 tz3Var = (tz3) r1;
                tz3 tz3Var2 = tz3.l;
                if (uz3Var == uz3.k) {
                    return new qz1(tz3Var == tz3Var2 ? vl3Var.w(tz0.g(j)) : vl3Var.q(tz0.g(j)), tz0.c(j) ? tz0.g(j) : 32767, (byte) 1);
                }
                return new qz1(tz0.d(j) ? tz0.h(j) : 32767, tz3Var == tz3Var2 ? vl3Var.b(tz0.h(j)) : vl3Var.V(tz0.h(j)), (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.vl3
    public final Object J() {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.J();
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.V(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.b(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.q(i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        switch (this.k) {
            case 0:
                break;
        }
        return this.l.w(i);
    }
}
