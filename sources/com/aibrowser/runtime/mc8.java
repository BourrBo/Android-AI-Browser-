package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mc8 {
    public static final f12 a(f12 f12Var, u21 u21Var) {
        return ((f12Var instanceof en5) || (f12Var instanceof i04)) ? f12Var : new rb(f12Var, u21Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(u21 u21Var, Object obj, Object obj2, o82 o82Var, g11 g11Var) throws Throwable {
        in0 in0Var;
        Object objQ;
        Object objInvoke;
        if (g11Var instanceof in0) {
            in0Var = (in0) g11Var;
            int i = in0Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                in0Var.o = i - Integer.MIN_VALUE;
            } else {
                in0Var = new in0(g11Var);
            }
        } else {
            in0Var = new in0(g11Var);
        }
        Object obj3 = in0Var.n;
        int i2 = in0Var.o;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = in0Var.m;
            u21 u21Var2 = in0Var.l;
            try {
                et2.M(obj3);
                objQ = obj4;
                u21Var = u21Var2;
                y75.K(u21Var, objQ);
                return obj3;
            } catch (Throwable th) {
                objQ = obj4;
                u21Var = u21Var2;
                th = th;
                y75.K(u21Var, objQ);
                throw th;
            }
        }
        et2.M(obj3);
        objQ = y75.Q(u21Var, obj2);
        try {
            in0Var.k = obj;
            in0Var.l = u21Var;
            in0Var.m = objQ;
            in0Var.o = 1;
            rx5 rx5Var = new rx5(in0Var, u21Var);
            if (o82Var == null) {
                objInvoke = vp2.C(o82Var, obj, rx5Var);
            } else {
                pj6.S(2, o82Var);
                objInvoke = o82Var.invoke(obj, rx5Var);
            }
            obj3 = objInvoke;
            Object obj5 = e31.k;
            if (obj3 == obj5) {
                return obj5;
            }
            y75.K(u21Var, objQ);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            y75.K(u21Var, objQ);
            throw th;
        }
    }

    public abstract void b(IOException iOException);
}
