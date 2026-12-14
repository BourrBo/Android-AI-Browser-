package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hf1 {
    public static final zs8 c = new zs8(20);
    public static int d = 1;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final hf1 m;
    public static final hf1 n;
    public static final hf1 o;
    public static final hf1 p;
    public static final hf1 q;
    public static final o36 r;
    public static final o36 s;
    public final List a;
    public final int b;

    static {
        int iO0 = zs8.O0();
        e = iO0;
        int iO1 = zs8.O0();
        f = iO1;
        int iO2 = zs8.O0();
        g = iO2;
        int iO3 = zs8.O0();
        h = iO3;
        int iO4 = zs8.O0();
        i = iO4;
        int iO5 = zs8.O0();
        j = iO5;
        int iO6 = zs8.O0() - 1;
        k = iO6;
        int i2 = iO0 | iO1 | iO2;
        l = i2;
        m = new hf1(iO6);
        n = new hf1(iO4 | iO5);
        new hf1(iO0);
        new hf1(iO1);
        new hf1(iO2);
        o = new hf1(i2);
        new hf1(iO3);
        p = new hf1(iO4);
        q = new hf1(iO5);
        new hf1(iO1 | iO4 | iO5);
        r = new o36(ke0.o);
        s = new o36(ke0.p);
    }

    public hf1(int i2, List list) {
        list.getClass();
        this.a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i2 &= ~((ff1) it.next()).a();
        }
        this.b = i2;
    }

    public final boolean a(int i2) {
        return (this.b & i2) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!hf1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        hf1 hf1Var = (hf1) obj;
        return qp2.o(this.a, hf1Var.a) && this.b == hf1Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() throws IOException {
        Object next;
        Iterator it = ((List) r.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((gf1) next).a != this.b);
        gf1 gf1Var = (gf1) next;
        String strL0 = gf1Var != null ? gf1Var.b : null;
        if (strL0 == null) {
            List<gf1> list = (List) s.getValue();
            ArrayList arrayList = new ArrayList();
            for (gf1 gf1Var2 : list) {
                String str = a(gf1Var2.a) ? gf1Var2.b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strL0 = is0.L0(arrayList, " | ", null, null, null, 62);
        }
        return "DescriptorKindFilter(" + strL0 + ", " + this.a + ')';
    }

    public /* synthetic */ hf1(int i2) {
        this(i2, lq1.k);
    }
}
