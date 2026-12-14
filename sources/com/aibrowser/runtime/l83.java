package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class l83 implements z72 {
    public final /* synthetic */ byte k;
    public final m83 l;

    public /* synthetic */ l83(m83 m83Var, byte b) {
        this.k = b;
        this.l = m83Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        m83 m83Var = this.l;
        switch (b) {
            case 0:
                if (tf1.f(m83Var) == null) {
                    return null;
                }
                Object obj = m83Var.q.l;
                return null;
            case 1:
                a25 a25Var = m83Var.r;
                ArrayList<o25> typeParameters = a25Var.getTypeParameters();
                ArrayList arrayList = new ArrayList(js0.p0(typeParameters, 10));
                for (o25 o25Var : typeParameters) {
                    tj6 tj6VarU = ((wj6) m83Var.t.m).U(o25Var);
                    if (tj6VarU == null) {
                        throw new AssertionError("Parameter " + o25Var + " surely belongs to class " + a25Var + ", so it must be resolved");
                    }
                    arrayList.add(tj6VarU);
                }
                return arrayList;
            default:
                return o98.c(m83Var);
        }
    }
}
