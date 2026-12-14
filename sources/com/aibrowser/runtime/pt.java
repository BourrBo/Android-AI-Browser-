package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pt {
    public long a;
    public final Object b;
    public final Object c;

    public pt(ot otVar, long j) {
        otVar.getClass();
        this.b = otVar;
        this.a = j;
        this.c = new AtomicBoolean(false);
    }

    public void a(long j, long j2) {
        ((uq6) this.b).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((uq6) this.c).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    public void b(xm3 xm3Var, ni2 ni2Var, Map map, long j) {
        j05 j05Var = (j05) this.c;
        long j2 = j05Var.b;
        LinkedHashMap linkedHashMap = j05Var.a;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(xm3Var);
            if (objRemove != null) {
                j05Var.c = j05Var.b() - j05Var.c(xm3Var, objRemove);
                j05Var.a(xm3Var, objRemove, null);
            }
            ((oa) this.b).r(xm3Var, ni2Var, map, j);
            return;
        }
        i05 i05Var = new i05(ni2Var, map, j);
        Object objPut = linkedHashMap.put(xm3Var, i05Var);
        j05Var.c = j05Var.c(xm3Var, i05Var) + j05Var.b();
        if (objPut != null) {
            j05Var.c = j05Var.b() - j05Var.c(xm3Var, objPut);
            j05Var.a(xm3Var, objPut, i05Var);
        }
        j05Var.d(j05Var.b);
    }

    public pt() {
        this.b = new uq6();
        this.c = new uq6();
    }

    public pt(long j, oa oaVar) {
        this.a = j;
        this.b = oaVar;
        this.c = new j05(this, j);
    }
}
