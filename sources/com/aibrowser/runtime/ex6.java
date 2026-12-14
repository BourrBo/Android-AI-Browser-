package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ex6 implements ld3 {
    public final /* synthetic */ e11 k;
    public final /* synthetic */ tj l;
    public final /* synthetic */ y05 m;
    public final /* synthetic */ m15 n;

    public ex6(e11 e11Var, tj tjVar, y05 y05Var, m15 m15Var) {
        this.k = e11Var;
        this.l = tjVar;
        this.m = y05Var;
        this.n = m15Var;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) throws ni1 {
        boolean z;
        il0 il0VarY = null;
        switch (dx6.a[bd3Var.ordinal()]) {
            case 1:
                qp2.U(this.k, null, g31.n, new cl(this.n, this.m, od3Var, this, null, (byte) 3), 1);
                return;
            case 2:
                tj tjVar = this.l;
                if (tjVar != null) {
                    i53 i53Var = (i53) tjVar.m;
                    synchronized (i53Var.b) {
                        try {
                            synchronized (i53Var.b) {
                                z = i53Var.a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) i53Var.c;
                                i53Var.c = (ArrayList) i53Var.d;
                                i53Var.d = arrayList;
                                i53Var.a = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((g11) arrayList.get(i)).resumeWith(nm6.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                y05 y05Var = this.m;
                synchronized (y05Var.c) {
                    if (y05Var.t) {
                        y05Var.t = false;
                        il0VarY = y05Var.y();
                    }
                    break;
                }
                if (il0VarY != null) {
                    ((jl0) il0VarY).resumeWith(nm6.a);
                    return;
                }
                return;
            case 3:
                y05 y05Var2 = this.m;
                synchronized (y05Var2.c) {
                    y05Var2.t = true;
                }
                return;
            case 4:
                this.m.x();
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return;
            default:
                lw.q();
                return;
        }
    }
}
