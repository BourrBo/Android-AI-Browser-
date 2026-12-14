package com.aibrowser.runtime;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu0 implements vj0 {
    public final /* synthetic */ byte k;
    public final Type l;

    public /* synthetic */ fu0(Type type, byte b) {
        this.k = b;
        this.l = type;
    }

    @Override // com.aibrowser.runtime.vj0
    public final Type a() {
        byte b = this.k;
        return this.l;
    }

    @Override // com.aibrowser.runtime.vj0
    public final Object j(p34 p34Var) {
        switch (this.k) {
            case 0:
                gu0 gu0Var = new gu0(p34Var);
                p34Var.j(new eu0(gu0Var, (byte) 0));
                return gu0Var;
            default:
                gu0 gu0Var2 = new gu0(p34Var);
                p34Var.j(new eu0(gu0Var2, (byte) 1));
                return gu0Var2;
        }
    }
}
