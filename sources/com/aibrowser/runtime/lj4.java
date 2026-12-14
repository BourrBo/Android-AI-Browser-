package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lj4 extends x26 implements q82 {
    public /* synthetic */ boolean k;
    public /* synthetic */ List l;
    public /* synthetic */ String m;
    public final /* synthetic */ mj4 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj4(mj4 mj4Var, g11 g11Var) {
        super(4, g11Var);
        this.n = mj4Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        lj4 lj4Var = new lj4(this.n, (g11) obj4);
        lj4Var.k = zBooleanValue;
        lj4Var.l = (List) obj2;
        lj4Var.m = (String) obj3;
        return lj4Var.invokeSuspend(nm6.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        ?? arrayList;
        Object a65Var;
        boolean z = this.k;
        List<sr1> list = this.l;
        String str = this.m;
        et2.M(obj);
        if (z) {
            mj4 mj4Var = this.n;
            arrayList = new ArrayList();
            for (sr1 sr1Var : list) {
                try {
                    char[] cArrA = mj4Var.c.a(sr1Var.d, sr1Var.e);
                    try {
                        a65Var = new yb5(sr1Var.a, sr1Var.b, sr1Var.c, new String(cArrA));
                        Arrays.fill(cArrA, 0, cArrA.length, (char) 0);
                    } catch (Throwable th) {
                        Arrays.fill(cArrA, 0, cArrA.length, (char) 0);
                        throw th;
                    }
                } catch (Throwable th2) {
                    a65Var = new a65(th2);
                }
                if (a65Var instanceof a65) {
                    a65Var = null;
                }
                yb5 yb5Var = (yb5) a65Var;
                if (yb5Var != null) {
                    arrayList.add(yb5Var);
                }
            }
        } else {
            arrayList = lq1.k;
        }
        return new jj4(z, arrayList, str);
    }
}
