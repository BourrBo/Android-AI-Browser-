package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tq5 implements ux3 {
    public final /* synthetic */ xq5 k;
    public final /* synthetic */ k82 l;

    public tq5(xq5 xq5Var, k82 k82Var) {
        this.k = xq5Var;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.ux3
    public final long A0(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        ac acVar = this.k.c;
        float fE = acVar.e(Float.intBitsToFloat((int) (4294967295L & j2)));
        di4 di4Var = acVar.i;
        float fG = Float.isNaN(di4Var.g()) ? 0.0f : di4Var.g();
        di4Var.h(fE);
        return a(fE - fG);
    }

    @Override // com.aibrowser.runtime.ux3
    public final Object Q(long j, g11 g11Var) {
        float fE = sq6.e(j);
        xq5 xq5Var = this.k;
        float f = xq5Var.c.f();
        float fC = xq5Var.c.d().c();
        if (fE >= 0.0f || f <= fC) {
            j = 0;
        } else {
            this.l.A(new Float(fE));
        }
        return new sq6(j);
    }

    public final long a(float f) {
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // com.aibrowser.runtime.ux3
    public final long d0(long j, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        ac acVar = this.k.c;
        float fE = acVar.e(fIntBitsToFloat);
        di4 di4Var = acVar.i;
        float fG = Float.isNaN(di4Var.g()) ? 0.0f : di4Var.g();
        di4Var.h(fE);
        return a(fE - fG);
    }

    @Override // com.aibrowser.runtime.ux3
    public final Object k0(long j, long j2, g11 g11Var) {
        this.l.A(new Float(sq6.e(j2)));
        return new sq6(j2);
    }
}
