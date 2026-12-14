package com.aibrowser.runtime;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vi2 {
    public final Context a;
    public wi2 b;
    public Object c;
    public g56 d;
    public final Map e;
    public u21 f;
    public u21 g;
    public u21 h;
    public st5 i;
    public dd5 j;
    public rr4 k;
    public final cx1 l;

    public vi2(yi2 yi2Var, Context context) {
        this.a = context;
        this.b = yi2Var.t;
        this.c = yi2Var.b;
        this.d = yi2Var.c;
        this.e = yi2Var.d;
        xi2 xi2Var = yi2Var.s;
        this.f = xi2Var.a;
        this.g = xi2Var.b;
        this.h = xi2Var.c;
        this.i = xi2Var.d;
        this.j = xi2Var.e;
        this.k = xi2Var.f;
        this.l = yi2Var.r;
    }

    public final yi2 a() {
        Object obj = this.c;
        if (obj == null) {
            obj = y04.a;
        }
        Object obj2 = obj;
        g56 g56Var = this.d;
        Boolean bool = Boolean.FALSE;
        Map mapB = this.e;
        if (qp2.o(mapB, bool)) {
            mapB.getClass();
            mapB = gd8.b(pj6.Q(mapB));
        } else if (mapB == null) {
            throw new AssertionError();
        }
        Map map = mapB;
        map.getClass();
        wi2 wi2Var = this.b;
        ty1 ty1Var = wi2Var.a;
        aj0 aj0Var = wi2Var.e;
        aj0 aj0Var2 = wi2Var.f;
        aj0 aj0Var3 = wi2Var.g;
        u21 u21Var = this.f;
        if (u21Var == null) {
            u21Var = wi2Var.b;
        }
        u21 u21Var2 = u21Var;
        u21 u21Var3 = this.g;
        if (u21Var3 == null) {
            u21Var3 = wi2Var.c;
        }
        u21 u21Var4 = u21Var3;
        u21 u21Var5 = this.h;
        if (u21Var5 == null) {
            u21Var5 = wi2Var.d;
        }
        u21 u21Var6 = u21Var5;
        dj6 dj6Var = dj6.v;
        st5 st5Var = this.i;
        if (st5Var == null) {
            st5Var = wi2Var.k;
        }
        st5 st5Var2 = st5Var;
        dd5 dd5Var = this.j;
        if (dd5Var == null) {
            dd5Var = wi2Var.l;
        }
        dd5 dd5Var2 = dd5Var;
        rr4 rr4Var = this.k;
        if (rr4Var == null) {
            rr4Var = wi2Var.m;
        }
        rr4 rr4Var2 = rr4Var;
        cx1 cx1Var = this.l;
        if (cx1Var == null) {
            throw new AssertionError();
        }
        return new yi2(this.a, obj2, g56Var, map, ty1Var, u21Var2, u21Var4, u21Var6, aj0Var, aj0Var2, aj0Var3, dj6Var, dj6Var, dj6Var, st5Var2, dd5Var2, rr4Var2, cx1Var, new xi2(this.f, this.g, this.h, this.i, this.j, this.k), this.b);
    }

    public vi2(Context context) {
        this.a = context;
        this.b = wi2.o;
        this.c = null;
        this.d = null;
        this.e = mq1.k;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = cx1.b;
    }
}
