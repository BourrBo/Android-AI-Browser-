package com.aibrowser.runtime;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ka3 {
    public final k82 a;
    public i53 c;
    public int f;
    public final kr b = new kr((byte) 14);
    public int d = -1;
    public int e = -1;

    public ka3(k82 k82Var) {
        this.a = k82Var;
    }

    public final ja3 a(int i, long j, boolean z, k82 k82Var) {
        i53 i53Var = this.c;
        if (i53Var == null) {
            return sn1.a;
        }
        ts4 ts4Var = (ts4) i53Var.d;
        boolean z2 = ts4Var instanceof xh;
        ss4 ss4Var = new ss4(i53Var, i, j, this.b, k82Var);
        if (!z2) {
            ts4Var.a(ss4Var);
        } else if (z) {
            xh xhVar = (xh) ts4Var;
            xhVar.l.add(new qt4(1, ss4Var));
            if (!xhVar.m) {
                xhVar.m = true;
                xhVar.k.post(xhVar);
            }
        } else {
            xh xhVar2 = (xh) ts4Var;
            xhVar2.l.add(new qt4(0, ss4Var));
            if (!xhVar2.m) {
                xhVar2.m = true;
                xhVar2.k.post(xhVar2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return ss4Var;
    }
}
