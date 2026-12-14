package com.aibrowser.runtime;

import java.net.ProtocolException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t5 implements hd1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.hd1
    public final void c(ld1 ld1Var, Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ld1Var.getClass();
                for (gh4 gh4Var : (gh4[]) obj2) {
                    gy2 gy2Var = (gy2) gh4Var.k;
                    hd1 hd1Var = (hd1) gh4Var.l;
                    if (gy2Var.L(obj) || (obj == null && gy2Var.equals(f35.a.b(nm6.class)))) {
                        hd1Var.getClass();
                        hd1Var.c(ld1Var, obj);
                    }
                    break;
                }
                break;
            case 1:
                gh4 gh4Var2 = (gh4) obj;
                ld1Var.getClass();
                gh4Var2.getClass();
                hd1 hd1Var2 = (hd1) gh4Var2.k;
                Object obj3 = gh4Var2.l;
                hd1Var2.getClass();
                hd1Var2.c(ld1Var, obj3);
                break;
            default:
                ld1Var.getClass();
                hd1 hd1Var3 = (hd1) ((k82) obj2).A(is0.O0((ArrayList) ld1Var.d));
                if (hd1Var3 != null) {
                    hd1Var3.c(ld1Var, obj);
                } else {
                    obj.getClass();
                    ld1Var.m().a0((xf0) obj);
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.hd1
    public final boolean d(id1 id1Var) {
        switch (this.a) {
        }
        return true;
    }

    @Override // com.aibrowser.runtime.hd1
    public final Object e(kd1 kd1Var) throws ProtocolException {
        hd1 hd1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                kd1Var.getClass();
                id1 id1VarC = kd1Var.c();
                if (id1VarC == null) {
                    throw new ProtocolException("expected a value at " + kd1Var);
                }
                gh4[] gh4VarArr = (gh4[]) obj;
                int length = gh4VarArr.length;
                while (i < length) {
                    hd1 hd1Var2 = (hd1) gh4VarArr[i].l;
                    if (hd1Var2.d(id1VarC)) {
                        return hd1Var2.e(kd1Var);
                    }
                    i++;
                }
                bv1.l("expected any but was ", id1VarC, kd1Var);
                return null;
            case 1:
                kd1Var.getClass();
                id1 id1VarC2 = kd1Var.c();
                if (id1VarC2 == null) {
                    throw new ProtocolException("expected a value at " + kd1Var);
                }
                hd1[] hd1VarArr = (hd1[]) obj;
                int length2 = hd1VarArr.length;
                while (true) {
                    if (i < length2) {
                        hd1Var = hd1VarArr[i];
                        if (!hd1Var.d(id1VarC2)) {
                            i++;
                        }
                    } else {
                        hd1Var = null;
                    }
                }
                if (hd1Var != null) {
                    return new gh4(hd1Var, hd1Var.e(kd1Var));
                }
                bv1.l("expected a matching choice but was ", id1VarC2, kd1Var);
                return null;
            default:
                kd1Var.getClass();
                hd1 hd1Var3 = (hd1) ((k82) obj).A(is0.O0(kd1Var.d));
                return hd1Var3 != null ? hd1Var3.e(kd1Var) : kd1Var.b.j(kd1Var.b());
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return ix.S0((hd1[]) this.b, " OR ", null, null, null, 62);
            default:
                return super.toString();
        }
    }
}
