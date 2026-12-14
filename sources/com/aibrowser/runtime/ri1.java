package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ri1 {
    public final List a;

    public ri1(xw4 xw4Var) {
        xw4Var.getClass();
        List list = xw4Var.m;
        if ((xw4Var.l & 1) == 1) {
            int i = xw4Var.n;
            list.getClass();
            ArrayList arrayList = new ArrayList(js0.p0(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    qp2.l0();
                    throw null;
                }
                rw4 rw4VarH = (rw4) obj;
                if (i2 >= i) {
                    rw4VarH.getClass();
                    qw4 qw4VarR = rw4.r(rw4VarH);
                    qw4VarR.n |= 2;
                    qw4VarR.p = true;
                    rw4VarH = qw4VarR.h();
                    if (!rw4VarH.c()) {
                        throw new lu0((byte) 11);
                    }
                }
                arrayList.add(rw4VarH);
                i2 = i3;
            }
            list = arrayList;
        }
        list.getClass();
        this.a = list;
    }

    public rw4 a(int i) {
        return (rw4) this.a.get(i);
    }

    public /* synthetic */ ri1(List list) {
        this.a = list;
    }
}
