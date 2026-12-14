package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m20 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;

    public /* synthetic */ m20(ra6 ra6Var, byte b) {
        this.k = b;
        this.l = ra6Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        o53 o53VarR;
        c15 c15Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ra6 ra6Var = this.l;
        switch (b) {
            case 0:
                return ra6Var.q(true, false);
            case 1:
                return ra6Var.q(false, false);
            case 2:
                return Boolean.valueOf(ra6Var.j(false).a);
            case 3:
                hi4 hi4Var = ra6Var.t;
                bg6 bg6Var = ra6Var.a;
                boolean zD = zb6.d(bg6Var.d().n);
                if (((zD && ((nc6) hi4Var.getValue()) == nc6.l) || (!zD && ((nc6) hi4Var.getValue()) == nc6.m)) && ra6Var.m() == null && ra6Var.s() && (o53VarR = ra6Var.r()) != null) {
                    c15 c15VarD = ht7.d(o53VarR);
                    c15 c15VarC = fo2.c(o53VarR.R(c15VarD.f()), c15VarD.e());
                    o53 o53VarR2 = ra6Var.r();
                    if (o53VarR2 != null) {
                        long j = bg6Var.d().n;
                        if (zb6.d(j)) {
                            c15 c15VarK = ra6Var.k();
                            c15Var = fo2.c(o53VarR2.R(c15VarK.f()), c15VarK.e());
                        } else {
                            long jR = o53VarR2.R(ra6Var.p(true));
                            long jR2 = o53VarR2.R(ra6Var.p(false));
                            pb6 pb6VarC = ra6Var.b.c();
                            if (pb6VarC == null) {
                                c15Var = c15.e;
                            } else {
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (o53VarR2.R((((long) Float.floatToRawIntBits(pb6VarC.c((int) (j >> 32)).b)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & 4294967295L));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (o53VarR2.R((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(pb6VarC.c((int) (j & 4294967295L)).b)) & 4294967295L)) & 4294967295L));
                                int i = (int) (jR >> 32);
                                int i2 = (int) (jR2 >> 32);
                                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                                float fMax = Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                                if (fMin == fMax) {
                                    fMax += 1.0f;
                                }
                                c15Var = new c15(fMin, Math.min(fIntBitsToFloat, fIntBitsToFloat2), fMax, Math.max(Float.intBitsToFloat((int) (jR & 4294967295L)), Float.intBitsToFloat((int) (jR2 & 4294967295L))));
                            }
                        }
                        if (c15Var.i(c15VarC)) {
                            return c15Var.g(c15VarC);
                        }
                    } else {
                        ul2.d("textLayoutCoordinates should not be null.");
                        bv1.t();
                    }
                }
                return null;
            case 4:
                return (c15) ra6Var.y.getValue();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ra6Var.a.d();
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ra6Var.b();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(!((Boolean) ra6Var.u.getValue()).booleanValue());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                bg6 bg6Var2 = ra6Var.a;
                yt0 yt0Var = bg6Var2.a;
                o oVar = bg6Var2.b;
                ((k76) yt0Var.c).a().y();
                k76 k76Var = (k76) yt0Var.c;
                i68.c(k76Var, 0, k76Var.l.length());
                yt0Var.b(oVar, true, i86.k);
                yt0Var.i(true);
                yt0Var.h(((k76) yt0Var.c).n);
                return nm6Var;
            default:
                z72 z72Var = ra6Var.m;
                if (z72Var != null) {
                    z72Var.a();
                }
                return nm6Var;
        }
    }
}
