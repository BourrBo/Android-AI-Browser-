package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c21 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y96 l;

    public /* synthetic */ c21(y96 y96Var, byte b) {
        this.k = b;
        this.l = y96Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        c15 c15Var;
        o53 o53VarC;
        char c;
        float fIntBitsToFloat;
        o53 o53VarC2;
        o53 o53VarC3;
        o53 o53VarC4;
        o53 o53VarC5;
        byte b = this.k;
        y96 y96Var = this.l;
        switch (b) {
            case 0:
                return new dj(y96Var, (byte) 2);
            default:
                o53 o53Var = (o53) obj;
                uc3 uc3Var = y96Var.d;
                if (uc3Var == null) {
                    c15Var = c15.e;
                } else {
                    if (uc3Var.p) {
                        uc3Var = null;
                    }
                    if (uc3Var != null) {
                        k34 k34Var = y96Var.b;
                        long j = y96Var.l().b;
                        int i = zb6.c;
                        int i2 = k34Var.i((int) (j >> 32));
                        int i3 = y96Var.b.i((int) (y96Var.l().b & 4294967295L));
                        uc3 uc3Var2 = y96Var.d;
                        long jR = 0;
                        long jR2 = (uc3Var2 == null || (o53VarC5 = uc3Var2.c()) == null) ? 0L : o53VarC5.R(y96Var.j(true));
                        uc3 uc3Var3 = y96Var.d;
                        if (uc3Var3 != null && (o53VarC4 = uc3Var3.c()) != null) {
                            jR = o53VarC4.R(y96Var.j(false));
                        }
                        uc3 uc3Var4 = y96Var.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (uc3Var4 == null || (o53VarC3 = uc3Var4.c()) == null) {
                            c = ' ';
                            fIntBitsToFloat = 0.0f;
                        } else {
                            qb6 qb6VarD = uc3Var.d();
                            c = ' ';
                            fIntBitsToFloat = Float.intBitsToFloat((int) (o53VarC3.R((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(qb6VarD != null ? qb6VarD.a.c(i2).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        uc3 uc3Var5 = y96Var.d;
                        if (uc3Var5 != null && (o53VarC2 = uc3Var5.c()) != null) {
                            qb6 qb6VarD2 = uc3Var.d();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (o53VarC2.R((((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(qb6VarD2 != null ? qb6VarD2.a.c(i3).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        int i4 = (int) (jR2 >> c);
                        int i5 = (int) (jR >> c);
                        c15Var = new c15(Math.min(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5)), (uc3Var.a.d.a() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jR2 & 4294967295L)), Float.intBitsToFloat((int) (jR & 4294967295L))));
                    } else {
                        c15Var = c15.e;
                    }
                }
                uc3 uc3Var6 = y96Var.d;
                if (uc3Var6 == null || (o53VarC = uc3Var6.c()) == null) {
                    return null;
                }
                return rl3.a0(c15Var, o53VarC, o53Var);
        }
    }
}
