package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yl extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl(Object obj, byte b) {
        super(1);
        this.l = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                tm4 tm4Var = (tm4) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tm4.f(tm4Var, (um4) arrayList.get(i), 0, 0);
                }
                return nm6Var;
            case 1:
                tm4.f((tm4) obj, (um4) obj2, 0, 0);
                return nm6Var;
            case 2:
                sm smVar = (sm) obj;
                float f = smVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = smVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = smVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = smVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new ps0(ps0.a(rl3.b(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, at0.x), (xs0) obj2));
            case 3:
                return new vn2(((long) ((Number) ((t4) obj2).A(Integer.valueOf((int) (((eo2) obj).a >> 32)))).intValue()) << 32);
            case 4:
                return new vn2(((long) ((Number) ((w1) obj2).A(Integer.valueOf((int) (((eo2) obj).a >> 32)))).intValue()) << 32);
            default:
                zm1 zm1Var = (zm1) obj;
                sc2 sc2Var = (sc2) obj2;
                gh ghVar = sc2Var.l;
                if (sc2Var.n && sc2Var.A && ghVar != null) {
                    kr krVarR0 = zm1Var.r0();
                    long jZ = krVarR0.z();
                    krVarR0.v().e();
                    try {
                        ((kr) ((d45) krVarR0.l).l).v().f(ghVar);
                        sc2Var.c(zm1Var);
                    } finally {
                        ps4.u(krVarR0, jZ);
                    }
                } else {
                    sc2Var.c(zm1Var);
                }
                return nm6Var;
        }
    }
}
