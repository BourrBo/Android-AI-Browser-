package com.aibrowser.runtime;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fn2 {
    public static Context a;
    public static Boolean b;
    public static final w1 c = new w1((byte) 21);

    public static final void a(final k82 k82Var, lq3 lq3Var, k82 k82Var2, z92 z92Var, int i) {
        int i2;
        Object obj;
        z92Var.X(-180024211);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(k82Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        int i4 = i & 3072;
        Object obj2 = c;
        if (i4 == 0) {
            i3 |= z92Var.h(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.h(k82Var2) ? 16384 : 8192;
        }
        if (z92Var.N(i3 & 1, (i3 & 9363) != 9362)) {
            int iHashCode = Long.hashCode(z92Var.T);
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var.y0(z22.k).y0(v32.k).y0(x32.k).y0(t32.k));
            wc1 wc1Var = (wc1) z92Var.j(ay0.h);
            p53 p53Var = (p53) z92Var.j(ay0.n);
            zl4 zl4VarL = z92Var.l();
            od3 od3Var = (od3) z92Var.j(ch3.a);
            jc5 jc5Var = (jc5) z92Var.j(gh3.a);
            z92Var.W(1314774735);
            int i5 = i3 & 14;
            final int iHashCode2 = Long.hashCode(z92Var.T);
            final Context context = (Context) z92Var.j(ie.b);
            final x92 x92VarJ = y75.J(z92Var);
            final ub5 ub5Var = (ub5) z92Var.j(wb5.a);
            final View view = (View) z92Var.j(ie.f);
            boolean zH = z92Var.h(context) | ((((i5 & 14) ^ 6) > 4 && z92Var.f(k82Var)) || (i5 & 6) == 4) | z92Var.h(x92VarJ) | z92Var.h(ub5Var) | z92Var.d(iHashCode2) | z92Var.h(view);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                obj = new z72() { // from class: com.aibrowser.runtime.ik
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        KeyEvent.Callback callback = view;
                        callback.getClass();
                        return new bs6(context, k82Var, x92VarJ, ub5Var, iHashCode2, (q84) callback).getLayoutNode();
                    }
                };
                z92Var.g0(obj);
            } else {
                obj = objK;
            }
            z72 z72Var = (z72) obj;
            z92Var.R(125, 1, null, null);
            z92Var.r = true;
            if (z92Var.S) {
                z92Var.k(z72Var);
            } else {
                z92Var.j0();
            }
            xw0.c.getClass();
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(new gk((byte) 3), z92Var, lq3VarD0);
            qu2.M(new gk((byte) 4), z92Var, wc1Var);
            qu2.M(new gk((byte) 5), z92Var, od3Var);
            qu2.M(new gk((byte) 6), z92Var, jc5Var);
            qu2.M(new gk((byte) 0), z92Var, p53Var);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.M(new gk((byte) 1), z92Var, k82Var2);
            qu2.M(new gk((byte) 2), z92Var, obj2);
            z92Var.p(true);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 2, i, k82Var, lq3Var, k82Var2);
        }
    }

    public static final void b(k82 k82Var, lq3 lq3Var, k82 k82Var2, z92 z92Var, int i, int i2) {
        int i3;
        z92Var.X(-1783766393);
        int i4 = (z92Var.h(k82Var) ? 4 : 2) | i;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (z92Var.h(k82Var2) ? 256 : 128);
        }
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            if (i5 != 0) {
                k82Var2 = c;
            }
            a(k82Var, lq3Var, k82Var2, z92Var, ((i3 << 6) & 57344) | (i3 & 14) | 3120);
        } else {
            z92Var.Q();
        }
        k82 k82Var3 = k82Var2;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new hk(k82Var, lq3Var, k82Var3, i, i2, (byte) 0);
        }
    }

    public static final bs6 c(i63 i63Var) {
        bs6 bs6Var = i63Var.y;
        if (bs6Var != null) {
            return bs6Var;
        }
        rl2.c("Required value was null.");
        bv1.t();
        return null;
    }

    public static final Collection d(Collection collection, k82 k82Var) {
        collection.getClass();
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        ru5 ru5Var = new ru5();
        while (!linkedList.isEmpty()) {
            Object objD0 = is0.D0(linkedList);
            ru5 ru5Var2 = new ru5();
            ArrayList arrayListG = y74.g(objD0, linkedList, k82Var, new m(ru5Var2, (byte) 25));
            if (arrayListG.size() == 1 && ru5Var2.isEmpty()) {
                Object objY0 = is0.Y0(arrayListG);
                objY0.getClass();
                ru5Var.add(objY0);
            } else {
                Object objS = y74.s(arrayListG, k82Var);
                ak0 ak0Var = (ak0) k82Var.A(objS);
                for (Object obj : arrayListG) {
                    obj.getClass();
                    if (!y74.k(ak0Var, (ak0) k82Var.A(obj))) {
                        ru5Var2.add(obj);
                    }
                }
                if (!ru5Var2.isEmpty()) {
                    ru5Var.addAll(ru5Var2);
                }
                ru5Var.add(objS);
            }
        }
        return ru5Var;
    }
}
