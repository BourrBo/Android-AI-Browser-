package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ys7 {
    public static final le5 a(z92 z92Var) {
        Object[] objArr = new Object[0];
        boolean zD = z92Var.d(0);
        Object objK = z92Var.K();
        if (zD || objK == dx0.a) {
            objK = new nq4((byte) 15);
            z92Var.g0(objK);
        }
        return (le5) ip2.D(objArr, le5.k, (z72) objK, z92Var, 0);
    }

    public static lq3 b(lq3 lq3Var, le5 le5Var, boolean z) {
        c74 c74Var = c74.k;
        c74 c74Var2 = z ? c74Var : c74.l;
        gt3 gt3Var = le5Var.e;
        iq3 iq3Var = iq3.k;
        return lq3Var.y0(c74Var2 == c74Var ? he.o(iq3Var, mr6.b) : he.o(iq3Var, mg2.a)).y0(new me5(null, null, null, gt3Var, c74Var2, le5Var, true, true)).y0(new cf5(le5Var, z));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(bf5 bf5Var, float f, h11 h11Var) {
        zd5 zd5Var;
        j15 j15Var;
        if (h11Var instanceof zd5) {
            zd5Var = (zd5) h11Var;
            int i = zd5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd5Var.m = i - Integer.MIN_VALUE;
            } else {
                zd5Var = new zd5(h11Var);
            }
        } else {
            zd5Var = new zd5(h11Var);
        }
        Object obj = zd5Var.l;
        int i2 = zd5Var.m;
        if (i2 == 0) {
            et2.M(obj);
            j15 j15Var2 = new j15();
            o82 ae5Var = new ae5(j15Var2, f, null);
            zd5Var.k = j15Var2;
            zd5Var.m = 1;
            Object objE = bf5Var.e(qu3.k, ae5Var, zd5Var);
            Object obj2 = e31.k;
            if (objE == obj2) {
                return obj2;
            }
            j15Var = j15Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j15Var = zd5Var.k;
            et2.M(obj);
        }
        return new Float(j15Var.k);
    }
}
