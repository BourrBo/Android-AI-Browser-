package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rq0 {
    public static final rq0 b = new rq0(0);
    public static final rq0 c = new rq0(1);
    public static final rq0 d = new rq0(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ rq0(byte b2) {
        this.a = b2;
    }

    public static String a(pq0 pq0Var) {
        String strA;
        cv3 name = pq0Var.getName();
        name.getClass();
        String strB = nr8.b(name);
        if (!(pq0Var instanceof tj6)) {
            f91 f91VarQ = pq0Var.q();
            f91VarQ.getClass();
            if (f91VarQ instanceof uq3) {
                strA = a((pq0) f91VarQ);
            } else {
                strA = f91VarQ instanceof ie4 ? nr8.a(((je4) ((ie4) f91VarQ)).o.a) : null;
            }
            if (strA != null && !strA.equals("")) {
                return strA + '.' + strB;
            }
        }
        return strB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.aibrowser.runtime.f91, com.aibrowser.runtime.pq0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aibrowser.runtime.f91] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aibrowser.runtime.f91] */
    public final String b(pq0 pq0Var, mf1 mf1Var) {
        switch (this.a) {
            case 0:
                if (pq0Var instanceof tj6) {
                    cv3 name = ((tj6) pq0Var).getName();
                    name.getClass();
                    return mf1Var.F(name, false);
                }
                d62 d62VarF = rf1.f(pq0Var);
                d62VarF.getClass();
                return mf1Var.l(jn7.c(d62.f(d62VarF)));
            case 1:
                if (pq0Var instanceof tj6) {
                    cv3 name2 = ((tj6) pq0Var).getName();
                    name2.getClass();
                    return mf1Var.F(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(pq0Var.getName());
                    pq0Var = pq0Var.q();
                } while (pq0Var instanceof uq3);
                return jn7.c(new s65(arrayList));
            default:
                return a(pq0Var);
        }
    }
}
