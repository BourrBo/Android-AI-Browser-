package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mi5 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mi5(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                mi5 mi5Var = new mi5(3, (g11) obj3, (byte) 0);
                mi5Var.l = (kg5) obj;
                mi5Var.m = (String) obj2;
                return mi5Var.invokeSuspend(nm6Var);
            case 1:
                mi5 mi5Var2 = new mi5(3, (g11) obj3, (byte) 1);
                mi5Var2.l = (m46) obj;
                mi5Var2.m = (kj5) obj2;
                return mi5Var2.invokeSuspend(nm6Var);
            default:
                mi5 mi5Var3 = new mi5(3, (g11) obj3, (byte) 2);
                mi5Var3.l = (List) obj;
                mi5Var3.m = (mu6) obj2;
                return mi5Var3.invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        String str;
        h55 h55VarB = null;
        switch (this.k) {
            case 0:
                kg5 kg5Var = (kg5) this.l;
                String str2 = (String) this.m;
                et2.M(obj);
                if (kg5Var == kg5.o) {
                    return str2;
                }
                return null;
            case 1:
                m46 m46Var = (m46) this.l;
                kj5 kj5Var = (kj5) this.m;
                et2.M(obj);
                wc0 wc0Var = m46Var.b;
                if (wc0Var != null && (str = wc0Var.b) != null) {
                    h55VarB = kj5Var.a.b(str);
                }
                ue6 ue6Var = kj5Var.a.d;
                vc0 vc0Var = m46Var.a;
                wc0 wc0Var2 = m46Var.b;
                String str3 = m46Var.c;
                boolean z = m46Var.d;
                boolean z2 = m46Var.e;
                boolean z3 = m46Var.f;
                gz4 gz4Var = m46Var.g;
                boolean z4 = m46Var.h;
                boolean z5 = m46Var.i;
                g80 g80Var = m46Var.j;
                zs5 zs5Var = m46Var.k;
                String str4 = m46Var.n;
                vc0Var.getClass();
                str3.getClass();
                ue6Var.getClass();
                return new m46(vc0Var, wc0Var2, str3, z, z2, z3, gz4Var, z4, z5, g80Var, zs5Var, h55VarB, ue6Var, str4);
            default:
                List list = (List) this.l;
                mu6 mu6Var = (mu6) this.m;
                et2.M(obj);
                return mu6.a(mu6Var, list, 6);
        }
    }
}
