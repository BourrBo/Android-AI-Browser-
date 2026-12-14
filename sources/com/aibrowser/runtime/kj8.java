package com.aibrowser.runtime;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kj8 extends g83 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj8(byte b) {
        super((byte) 0);
        this.b = b;
    }

    @Override // com.aibrowser.runtime.g83
    public final Object c(Object obj) {
        switch (this.b) {
            case 0:
                ip3 ip3VarC = ip3.c();
                return new si8(ip3VarC.b(), (oq5) ip3VarC.a(oq5.class), new hi8(ip3.c().b(), (vh8) obj));
            case 1:
                ip3 ip3VarC2 = ip3.c();
                return new yl8(ip3VarC2.b(), (oq5) ip3VarC2.a(oq5.class), new ul8(ip3.c().b(), (ol8) obj));
            case 2:
                ip3 ip3VarC3 = ip3.c();
                Context contextB = ip3.c().b();
                ArrayList arrayList = new ArrayList();
                ((uq8) obj).getClass();
                pw5 pw5Var = new pw5((byte) 7);
                cg0 cg0Var = cg0.e;
                bh6.b(contextB);
                bh6.a().c(cg0Var);
                cg0.d.contains(new cr1("json"));
                arrayList.add(pw5Var);
                return new er8(ip3VarC3.b(), (oq5) ip3VarC3.a(oq5.class));
            default:
                ns8 ns8Var = (ns8) obj;
                ip3 ip3VarC4 = ip3.c();
                return new ws8(ip3VarC4.b(), (oq5) ip3VarC4.a(oq5.class), new ps8(ip3.c().b(), ns8Var), ns8Var.a);
        }
    }
}
