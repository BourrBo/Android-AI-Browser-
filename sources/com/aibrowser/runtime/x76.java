package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x76 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ d86 l;

    public /* synthetic */ x76(d86 d86Var, byte b) {
        this.k = b;
        this.l = d86Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        byte b2 = 1;
        nm6 nm6Var = nm6.a;
        d86 d86Var = this.l;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean z = d86Var.E;
                if (zBooleanValue) {
                    if (((im2) ((km2) ((jm2) t60.s(d86Var, ay0.m))).a.getValue()).a != 1) {
                        d86Var.C.x(false);
                    }
                    if (z) {
                        d86Var.m1(false);
                    }
                } else {
                    d86Var.h1();
                    bg6 bg6Var = d86Var.A;
                    yt0 yt0Var = bg6Var.a;
                    o oVar = bg6Var.b;
                    ((k76) yt0Var.c).a().y();
                    k76 k76Var = (k76) yt0Var.c;
                    k76Var.f(null);
                    bg6Var.l(k76Var);
                    yt0Var.b(oVar, true, i86.k);
                    yt0Var.i(true);
                    yt0Var.h(((k76) yt0Var.c).n);
                    d86Var.A.a();
                }
                fo2.z(d86Var, new w76(d86Var, b2));
                return nm6Var;
            case 1:
                ms7.a(d86Var);
                return nm6Var;
            case 2:
                bl1 bl1Var = new bl1();
                d86Var.I.b(bl1Var);
                d86Var.N = bl1Var;
                ms7.a(d86Var);
                return nm6Var;
            case 3:
                rb6 rb6Var = d86Var.B;
                long jH = ((c34) obj).a;
                o53 o53VarB = rb6Var.b();
                if (o53VarB != null && o53VarB.s()) {
                    jH = o53VarB.H(jH);
                }
                int iD = d86Var.B.d(jH, true);
                if (iD >= 0) {
                    d86Var.A.j(fo2.d(iD, iD));
                }
                d86Var.C.C(kd2.k, jH);
                return nm6Var;
            case 4:
                d86Var.i1();
                d86Var.C.b();
                ms7.a(d86Var);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                d86Var.i1();
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                List list = (List) obj;
                pb6 pb6VarC = d86Var.B.c();
                return Boolean.valueOf(pb6VarC != null ? list.add(pb6VarC) : false);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                d86Var.C.l.setValue(bool);
                return nm6Var;
        }
    }
}
