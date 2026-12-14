package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cd implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ m15 l;

    public /* synthetic */ cd(m15 m15Var, byte b) {
        this.k = b;
        this.l = m15Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean z;
        byte b = this.k;
        m15 m15Var = this.l;
        switch (b) {
            case 0:
                m15Var.k = (w32) obj;
                return Boolean.TRUE;
            case 1:
                cb2 cb2Var = (cb2) obj;
                if (qp2.o(cb2Var.R(), "waiting")) {
                    m15Var.k = cb2Var;
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                qg2 qg2Var = (qg2) obj;
                Object obj2 = m15Var.k;
                if (obj2 == null && qg2Var.A) {
                    m15Var.k = qg2Var;
                } else if (obj2 != null) {
                    qg2Var.getClass();
                }
                return Boolean.TRUE;
            case 3:
                ((ej1) obj).getClass();
                return new ze(m15Var, (byte) 11);
            default:
                dh6 dh6Var = (dh6) obj;
                dh6Var.getClass();
                ka3 ka3Var = ((fh6) dh6Var).y;
                List listY = (List) m15Var.k;
                if (listY != null) {
                    listY.add(ka3Var);
                } else {
                    listY = qp2.Y(ka3Var);
                }
                m15Var.k = listY;
                return ch6.l;
        }
    }
}
