package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class go5 extends s64 {
    public final /* synthetic */ byte b;

    @Override // com.aibrowser.runtime.s64
    public String b() {
        switch (this.b) {
            case 0:
                return "sc";
            default:
                return "SC";
        }
    }

    @Override // com.aibrowser.runtime.s64
    public void c(p64 p64Var, List list) throws gp3 {
        x94 x94Var;
        byte b = this.b;
        switch (b) {
            case 0:
                x94Var = this.a.g().r;
                break;
            default:
                x94Var = this.a.g().q;
                break;
        }
        if (list.size() < x94Var.g()) {
            bv1.h(p64Var, list);
            return;
        }
        if (s64.a(list)) {
            rh0 rh0Var = new rh0();
            rh0Var.k.addAll(list);
            w94 w94Var = new w94(rh0Var, x94Var);
            switch (b) {
                case 0:
                    this.a.g().p = w94Var;
                    break;
                default:
                    this.a.g().o = w94Var;
                    break;
            }
        }
    }
}
