package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb2 extends cs8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ hb2 b;

    public gb2(ArrayList arrayList, hb2 hb2Var) {
        this.a = arrayList;
        this.b = hb2Var;
    }

    @Override // com.aibrowser.runtime.cs8
    public final void a(ck0 ck0Var) {
        ck0Var.getClass();
        y74.r(ck0Var, null);
        this.a.add(ck0Var);
    }

    @Override // com.aibrowser.runtime.cs8
    public final void b(ck0 ck0Var, ck0 ck0Var2) {
        throw new IllegalStateException(("Conflict in scope of " + this.b.b + ": " + ck0Var + " vs " + ck0Var2).toString());
    }
}
