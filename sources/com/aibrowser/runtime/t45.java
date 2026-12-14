package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t45 {
    public final zh2 a;
    public final String b;
    public final he2 c;
    public final w45 d;
    public final j58 e;
    public si0 f;

    public t45(rr rrVar) {
        zh2 zh2Var = (zh2) rrVar.l;
        if (zh2Var == null) {
            lw.r("url == null");
            throw null;
        }
        this.a = zh2Var;
        this.b = (String) rrVar.m;
        fe2 fe2Var = (fe2) rrVar.n;
        fe2Var.getClass();
        this.c = ki6.b(fe2Var);
        this.d = (w45) rrVar.o;
        this.e = (j58) rrVar.p;
    }

    public final rr a() {
        rr rrVar = new rr(false);
        rrVar.l = this.a;
        rrVar.m = this.b;
        rrVar.o = this.d;
        rrVar.p = this.e;
        rrVar.n = ki6.d(this.c);
        return rrVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        he2 he2Var = this.c;
        if (he2Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = he2Var.iterator();
            int i = 0;
            while (true) {
                x0 x0Var = (x0) it;
                if (!x0Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = x0Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    qp2.l0();
                    throw null;
                }
                gh4 gh4Var = (gh4) next;
                String str = (String) gh4Var.k;
                String str2 = (String) gh4Var.l;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                if (kz6.m(str)) {
                    str2 = "██";
                }
                sb.append(str2);
                i = i2;
            }
        }
        tq1 tq1Var = tq1.a;
        j58 j58Var = this.e;
        if (!qp2.o(j58Var, tq1Var)) {
            sb.append(", tags=");
            sb.append(j58Var);
        }
        sb.append('}');
        return sb.toString();
    }
}
