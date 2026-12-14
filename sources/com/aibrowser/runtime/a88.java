package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a88 {
    public static Drawable a(Context context, int i) {
        return m55.c().d(context, i);
    }

    public static final Object b(de6 de6Var, o82 o82Var) {
        et2.D(de6Var, new jj1(he.Y(de6Var.o.getContext()).w(de6Var.p, de6Var, de6Var.n)));
        return hq2.L(de6Var, false, de6Var, o82Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(long j, o82 o82Var, h11 h11Var) {
        ee6 ee6Var;
        m15 m15Var;
        if (h11Var instanceof ee6) {
            ee6Var = (ee6) h11Var;
            int i = ee6Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                ee6Var.m = i - Integer.MIN_VALUE;
            } else {
                ee6Var = new ee6(h11Var);
            }
        } else {
            ee6Var = new ee6(h11Var);
        }
        Object obj = ee6Var.l;
        int i2 = ee6Var.m;
        if (i2 == 0) {
            et2.M(obj);
            if (j > 0) {
                m15 m15Var2 = new m15();
                try {
                    ee6Var.k = m15Var2;
                    ee6Var.m = 1;
                    de6 de6Var = new de6(j, ee6Var);
                    m15Var2.k = de6Var;
                    Object objB = b(de6Var, o82Var);
                    e31 e31Var = e31.k;
                    return objB == e31Var ? e31Var : objB;
                } catch (ce6 e) {
                    e = e;
                    m15Var = m15Var2;
                }
            }
            return null;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        m15Var = ee6Var.k;
        try {
            et2.M(obj);
            return obj;
        } catch (ce6 e2) {
            e = e2;
        }
        if (e.k != m15Var.k) {
            throw e;
        }
        return null;
    }
}
