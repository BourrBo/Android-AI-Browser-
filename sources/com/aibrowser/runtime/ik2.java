package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ik2 extends ek6 {
    public final tj6[] b;
    public final zj6[] c;
    public final boolean d;

    public ik2(tj6[] tj6VarArr, zj6[] zj6VarArr, boolean z) {
        tj6VarArr.getClass();
        zj6VarArr.getClass();
        this.b = tj6VarArr;
        this.c = zj6VarArr;
        this.d = z;
    }

    @Override // com.aibrowser.runtime.ek6
    public final boolean b() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.ek6
    public final zj6 d(s43 s43Var) {
        pq0 pq0VarA = s43Var.o0().A();
        tj6 tj6Var = pq0VarA instanceof tj6 ? (tj6) pq0VarA : null;
        if (tj6Var != null) {
            int index = tj6Var.getIndex();
            tj6[] tj6VarArr = this.b;
            if (index < tj6VarArr.length && qp2.o(tj6VarArr[index].m(), tj6Var.m())) {
                return this.c[index];
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ek6
    public final boolean e() {
        return this.c.length == 0;
    }
}
