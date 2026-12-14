package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wq2 {
    public static final cv3 a = cv3.e("message");
    public static final cv3 b = cv3.e("allowedTargets");
    public static final cv3 c = cv3.e("value");
    public static final Map d = il3.U(new gh4(dy5.t, sv2.c), new gh4(dy5.w, sv2.d), new gh4(dy5.x, sv2.f));

    public static nr4 a(c62 c62Var, xq2 xq2Var, o oVar) {
        q15 q15VarA;
        c62Var.getClass();
        xq2Var.getClass();
        oVar.getClass();
        if (c62Var.equals(dy5.m)) {
            c62 c62Var2 = sv2.e;
            c62Var2.getClass();
            q15 q15VarA2 = xq2Var.a(c62Var2);
            if (q15VarA2 != null) {
                return new er2(q15VarA2, oVar);
            }
        }
        c62 c62Var3 = (c62) d.get(c62Var);
        if (c62Var3 == null || (q15VarA = xq2Var.a(c62Var3)) == null) {
            return null;
        }
        return b(oVar, q15VarA, false);
    }

    public static nr4 b(o oVar, q15 q15Var, boolean z) {
        oVar.getClass();
        aq0 aq0VarA = p15.a(hw2.m(hw2.j(q15Var.a)));
        c62 c62Var = sv2.c;
        c62Var.getClass();
        if (aq0VarA.equals(new aq0(c62Var.b(), c62Var.a.g()))) {
            return new ms2(q15Var, oVar);
        }
        c62 c62Var2 = sv2.d;
        c62Var2.getClass();
        if (aq0VarA.equals(new aq0(c62Var2.b(), c62Var2.a.g()))) {
            return new js2(q15Var, oVar);
        }
        c62 c62Var3 = sv2.f;
        c62Var3.getClass();
        if (aq0VarA.equals(new aq0(c62Var3.b(), c62Var3.a.g()))) {
            return new vq2(oVar, q15Var, dy5.x);
        }
        c62 c62Var4 = sv2.e;
        c62Var4.getClass();
        if (aq0VarA.equals(new aq0(c62Var4.b(), c62Var4.a.g()))) {
            return null;
        }
        return new j83(oVar, q15Var, z);
    }
}
