package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ac {
    public final i8 a;
    public final z72 b;
    public final p73 c;
    public final k82 d;
    public final hi4 g;
    public final di4 i;
    public final di4 j;
    public final hi4 k;
    public final hi4 l;
    public final xb m;
    public final zo2 e = new zo2();
    public final eh0 f = new eh0(this);
    public final pd1 h = zv5.b(new sb(this, 0));

    public ac(yq5 yq5Var, i8 i8Var, z72 z72Var, p73 p73Var, k82 k82Var) {
        this.a = i8Var;
        this.b = z72Var;
        this.c = p73Var;
        this.d = k82Var;
        this.g = ip2.A(yq5Var);
        zv5.b(new sb(this, (byte) 1));
        this.i = new di4(Float.NaN);
        new ky(0);
        new od1(sv5.h().g());
        this.j = new di4(0.0f);
        this.k = ip2.A(null);
        this.l = ip2.A(new yk3(mq1.k));
        this.m = new xb(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(qu3 qu3Var, yb ybVar, h11 h11Var) {
        tb tbVar;
        if (h11Var instanceof tb) {
            tbVar = (tb) h11Var;
            int i = tbVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                tbVar.m = i - Integer.MIN_VALUE;
            } else {
                tbVar = new tb(this, h11Var);
            }
        } else {
            tbVar = new tb(this, h11Var);
        }
        Object obj = tbVar.k;
        int i2 = tbVar.m;
        di4 di4Var = this.i;
        k82 k82Var = this.d;
        try {
            if (i2 == 0) {
                et2.M(obj);
                zo2 zo2Var = this.e;
                g11 g11Var = null;
                ub ubVar = new ub(this, ybVar, g11Var, (byte) 0);
                tbVar.m = 1;
                zo2Var.getClass();
                Object objE = qp2.E(new yo2(qu3Var, zo2Var, ubVar, g11Var, (byte) 0), tbVar);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            Object objA = d().a(di4Var.g());
            if (objA != null && Math.abs(di4Var.g() - d().d(objA)) <= 0.5f && ((Boolean) k82Var.A(objA)).booleanValue()) {
                g(objA);
            }
            return nm6.a;
        } catch (Throwable th) {
            Object objA2 = d().a(di4Var.g());
            if (objA2 == null || Math.abs(di4Var.g() - d().d(objA2)) > 0.5f || !((Boolean) k82Var.A(objA2)).booleanValue()) {
                throw th;
            }
            g(objA2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(Object obj, qu3 qu3Var, q82 q82Var, h11 h11Var) {
        vb vbVar;
        if (h11Var instanceof vb) {
            vbVar = (vb) h11Var;
            int i = vbVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                vbVar.m = i - Integer.MIN_VALUE;
            } else {
                vbVar = new vb(this, h11Var);
            }
        } else {
            vbVar = new vb(this, h11Var);
        }
        vb vbVar2 = vbVar;
        Object obj2 = vbVar2.k;
        int i2 = vbVar2.m;
        di4 di4Var = this.i;
        k82 k82Var = this.d;
        g11 g11Var = null;
        try {
            if (i2 == 0) {
                et2.M(obj2);
                if (d().a.containsKey(obj)) {
                    zo2 zo2Var = this.e;
                    try {
                        wb wbVar = new wb(this, obj, q82Var, g11Var, (byte) 0);
                        vbVar2.m = 1;
                        zo2Var.getClass();
                        Object objE = qp2.E(new yo2(qu3Var, zo2Var, wbVar, g11Var, (byte) 0), vbVar2);
                        e31 e31Var = e31.k;
                        if (objE == e31Var) {
                            return e31Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        g11Var = null;
                        h(g11Var);
                        Object objA = d().a(di4Var.g());
                        if (objA != null && Math.abs(di4Var.g() - d().d(objA)) <= 0.5f && ((Boolean) k82Var.A(objA)).booleanValue()) {
                            g(objA);
                        }
                        throw th;
                    }
                } else {
                    g(obj);
                }
                return nm6.a;
            }
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj2);
            h(null);
            Object objA2 = d().a(di4Var.g());
            if (objA2 != null && Math.abs(di4Var.g() - d().d(objA2)) <= 0.5f && ((Boolean) k82Var.A(objA2)).booleanValue()) {
                g(objA2);
            }
            return nm6.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object c(float f, float f2, Object obj) {
        yk3 yk3VarD = d();
        float fD = yk3VarD.d(obj);
        float fFloatValue = ((Number) this.b.a()).floatValue();
        if (fD != f && !Float.isNaN(fD)) {
            i8 i8Var = this.a;
            if (fD < f) {
                if (f2 >= fFloatValue) {
                    Object objB = yk3VarD.b(f, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = yk3VarD.b(f, true);
                objB2.getClass();
                if (f >= Math.abs(Math.abs(((Number) i8Var.A(Float.valueOf(Math.abs(yk3VarD.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objB3 = yk3VarD.b(f, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = yk3VarD.b(f, false);
                objB4.getClass();
                float fAbs = Math.abs(fD - Math.abs(((Number) i8Var.A(Float.valueOf(Math.abs(fD - yk3VarD.d(objB4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final yk3 d() {
        return (yk3) this.l.getValue();
    }

    public final float e(float f) {
        Float fValueOf;
        di4 di4Var = this.i;
        float fG = (Float.isNaN(di4Var.g()) ? 0.0f : di4Var.g()) + f;
        float fC = d().c();
        Collection collectionValues = d().a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return et2.n(fG, fC, fValueOf != null ? fValueOf.floatValue() : Float.NaN);
    }

    public final float f() {
        di4 di4Var = this.i;
        if (!Float.isNaN(di4Var.g())) {
            return di4Var.g();
        }
        lw.r("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public final void g(Object obj) {
        this.g.setValue(obj);
    }

    public final void h(Object obj) {
        this.k.setValue(obj);
    }
}
