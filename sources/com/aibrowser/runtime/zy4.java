package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zy4 {
    public final ev3 a;
    public final ri1 b;
    public final cr6 c;
    public final boolean d;
    public final zy4 e;
    public final List f;
    public final LinkedHashMap g;
    public final List h;

    public zy4(ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, boolean z, zy4 zy4Var, List list) {
        ev3Var.getClass();
        ri1Var.getClass();
        cr6Var.getClass();
        list.getClass();
        this.a = ev3Var;
        this.b = ri1Var;
        this.c = cr6Var;
        this.d = z;
        this.e = zy4Var;
        this.f = list;
        this.g = new LinkedHashMap();
        qo3.a.getClass();
        this.h = po3.a();
    }

    public final Integer a(int i) {
        Integer num = (Integer) this.g.get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        zy4 zy4Var = this.e;
        if (zy4Var != null) {
            return zy4Var.a(i);
        }
        return null;
    }

    public final zy4 b(List list) {
        list.getClass();
        zy4 zy4Var = new zy4(this.a, this.b, this.c, this.d, this, this.f);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ww4 ww4Var = (ww4) it.next();
            zy4Var.g.put(Integer.valueOf(ww4Var.o), Integer.valueOf(ww4Var.n));
        }
        return zy4Var;
    }

    public /* synthetic */ zy4(ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, boolean z, List list, int i) {
        this(ev3Var, ri1Var, cr6Var, z, (zy4) null, (i & 32) != 0 ? lq1.k : list);
    }
}
