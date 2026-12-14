package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mv0 implements o82, p82, q82, r82, s82, t82, u82, v82, a82, b82, d82, e82, f82, g82, h82, i82, j82, l82, m82 {
    public final int k;
    public final boolean l;
    public Object m;
    public s05 n;
    public ArrayList o;

    public mv0(int i, boolean z, Object obj) {
        this.k = i;
        this.l = z;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.q82
    public final /* bridge */ /* synthetic */ Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        return h(obj, obj2, (z92) obj3, ((Number) obj4).intValue());
    }

    @Override // com.aibrowser.runtime.r82
    public final /* bridge */ /* synthetic */ Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return k(obj, obj2, obj3, (z92) obj4, ((Number) obj5).intValue());
    }

    @Override // com.aibrowser.runtime.s82
    public final /* bridge */ /* synthetic */ Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        return n(obj, obj2, obj3, obj4, (z92) obj5, ((Number) serializable).intValue());
    }

    @Override // com.aibrowser.runtime.u82
    public final /* bridge */ /* synthetic */ Object P(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, Integer num) {
        return g(obj, bool, obj2, obj3, obj4, z92Var, num.intValue());
    }

    public final Object d(int i, z92 z92Var) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = i | (z92Var.f(this) ? ds3.A(2, 0) : ds3.A(1, 0));
        Object obj = this.m;
        obj.getClass();
        pj6.S(2, obj);
        Object objInvoke = ((o82) obj).invoke(z92Var, Integer.valueOf(iA));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new lv0(2, this, mv0.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objInvoke;
    }

    public final Object e(Object obj, z92 z92Var, int i) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = z92Var.f(this) ? ds3.A(2, 1) : ds3.A(1, 1);
        Object obj2 = this.m;
        obj2.getClass();
        pj6.S(3, obj2);
        Object objF = ((p82) obj2).f(obj, z92Var, Integer.valueOf(iA | i));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0((byte) 0, i, (Object) this, obj);
        }
        return objF;
    }

    @Override // com.aibrowser.runtime.p82
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3) {
        return e(obj, (z92) obj2, ((Number) obj3).intValue());
    }

    public final Object g(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, z92 z92Var, int i) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = z92Var.f(this) ? ds3.A(2, 6) : ds3.A(1, 6);
        Object obj5 = this.m;
        obj5.getClass();
        pj6.S(8, obj5);
        Object objP = ((u82) obj5).P(obj, bool, obj2, obj3, obj4, z92Var, Integer.valueOf(i | iA));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nb0(this, obj, bool, obj2, obj3, obj4, i);
        }
        return objP;
    }

    public final Object h(Object obj, Object obj2, z92 z92Var, int i) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = z92Var.f(this) ? ds3.A(2, 2) : ds3.A(1, 2);
        Object obj3 = this.m;
        obj3.getClass();
        pj6.S(4, obj3);
        Object objF = ((q82) obj3).F(obj, obj2, z92Var, Integer.valueOf(iA | i));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70(this, obj, obj2, i);
        }
        return objF;
    }

    @Override // com.aibrowser.runtime.o82
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return d(((Number) obj2).intValue(), (z92) obj);
    }

    public final Object k(Object obj, Object obj2, Object obj3, z92 z92Var, int i) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = z92Var.f(this) ? ds3.A(2, 3) : ds3.A(1, 3);
        Object obj4 = this.m;
        obj4.getClass();
        pj6.S(5, obj4);
        Object objK = ((r82) obj4).K(obj, obj2, obj3, z92Var, Integer.valueOf(iA | i));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new e30(this, obj, obj2, obj3, i);
        }
        return objK;
    }

    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, z92 z92Var, int i) {
        z92Var.X(this.k);
        o(z92Var);
        int iA = z92Var.f(this) ? ds3.A(2, 4) : ds3.A(1, 4);
        Object obj5 = this.m;
        obj5.getClass();
        pj6.S(6, obj5);
        Object objO = ((s82) obj5).O(obj, obj2, obj3, obj4, z92Var, Integer.valueOf(i | iA));
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa0((Object) this, obj, obj2, obj3, obj4, i, (byte) 3);
        }
        return objO;
    }

    public final void o(z92 z92Var) {
        s05 s05VarW;
        if (!this.l || (s05VarW = z92Var.w()) == null) {
            return;
        }
        s05VarW.b |= 1;
        s05 s05Var = this.n;
        if (s05Var == null || !s05Var.a() || s05Var == s05VarW || qp2.o(s05Var.c, s05VarW.c)) {
            this.n = s05VarW;
            return;
        }
        ArrayList arrayList = this.o;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.o = arrayList2;
            arrayList2.add(s05VarW);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            s05 s05Var2 = (s05) arrayList.get(i);
            if (s05Var2 == null || !s05Var2.a() || s05Var2 == s05VarW || qp2.o(s05Var2.c, s05VarW.c)) {
                arrayList.set(i, s05VarW);
                return;
            }
        }
        arrayList.add(s05VarW);
    }
}
