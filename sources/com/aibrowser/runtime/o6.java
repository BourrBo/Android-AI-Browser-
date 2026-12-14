package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o6 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lw3 l;

    public /* synthetic */ o6(lw3 lw3Var, byte b) {
        this.k = b;
        this.l = lw3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        int i;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        lw3 lw3Var = this.l;
        switch (b) {
            case 0:
                lw3.a(lw3Var, oo5.INSTANCE);
                return nm6Var;
            case 1:
                v00 v00Var = lw3Var.f;
                boolean z = false;
                if (lw3Var.g) {
                    uw uwVar = lw3Var.b.f;
                    if (uwVar == null || !uwVar.isEmpty()) {
                        Iterator it = uwVar.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((pv3) it.next()).l instanceof fw3) && (i = i + 1) < 0) {
                                qp2.k0();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z = true;
                    }
                }
                v00Var.f(z);
                return nm6Var;
            default:
                return new ww3(lw3Var.a, lw3Var.b.s);
        }
    }
}
