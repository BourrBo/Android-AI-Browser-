package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu2 extends pj6 {
    public final t0 o0;
    public final lr0 p0;

    public bu2(t0 t0Var, nt2 nt2Var) {
        this.o0 = t0Var;
        this.p0 = nt2Var.b;
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final short B() {
        vl6 vl6Var;
        t0 t0Var = this.o0;
        String strL = t0Var.l();
        try {
            strL.getClass();
            kl6 kl6VarB = aa8.b(strL);
            if (kl6VarB != null) {
                int i = kl6VarB.k;
                vl6Var = Integer.compareUnsigned(i, 65535) > 0 ? null : new vl6((short) i);
            }
            if (vl6Var != null) {
                return vl6Var.k;
            }
            q06.W(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final int h() {
        t0 t0Var = this.o0;
        String strL = t0Var.l();
        try {
            strL.getClass();
            kl6 kl6VarB = aa8.b(strL);
            if (kl6VarB != null) {
                return kl6VarB.k;
            }
            q06.W(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.kx0
    public final lr0 i() {
        return this.p0;
    }

    @Override // com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        nn5Var.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final long p() {
        t0 t0Var = this.o0;
        String strL = t0Var.l();
        try {
            strL.getClass();
            pl6 pl6VarC = aa8.c(strL);
            if (pl6VarC != null) {
                return pl6VarC.k;
            }
            q06.W(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.pj6, com.aibrowser.runtime.t91
    public final byte z() {
        el6 el6Var;
        t0 t0Var = this.o0;
        String strL = t0Var.l();
        try {
            strL.getClass();
            kl6 kl6VarB = aa8.b(strL);
            if (kl6VarB != null) {
                int i = kl6VarB.k;
                el6Var = Integer.compareUnsigned(i, 255) > 0 ? null : new el6((byte) i);
            }
            if (el6Var != null) {
                return el6Var.k;
            }
            q06.W(strL);
            throw null;
        } catch (IllegalArgumentException unused) {
            t0.p(t0Var, ps4.f('\'', "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }
}
