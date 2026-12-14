package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ s l;

    public /* synthetic */ r(s sVar, byte b) {
        this.k = b;
        this.l = sVar;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        s sVar = this.l;
        switch (b) {
            case 0:
                um3 um3VarR0 = sVar.r0();
                m mVar = new m(this, (byte) 1);
                tu1 tu1Var = lk6.a;
                if (xu1.f(sVar)) {
                    return xu1.c(vu1.u, sVar.toString());
                }
                zi6 zi6VarM = sVar.m();
                if (zi6VarM == null) {
                    lk6.a(12);
                    throw null;
                }
                if (um3VarR0 == null) {
                    lk6.a(13);
                    throw null;
                }
                List listD = lk6.d(zi6VarM.g());
                ui6.l.getClass();
                return yo8.e(ui6.m, zi6VarM, listD, false, um3VarR0, mVar);
            case 1:
                return new yl2(sVar.r0());
            default:
                return new e73(sVar);
        }
    }
}
