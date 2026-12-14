package com.aibrowser.runtime;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rs1 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public final /* synthetic */ us1 m;
    public final /* synthetic */ yi2 n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ pc2 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(us1 us1Var, yi2 yi2Var, Object obj, a74 a74Var, pc2 pc2Var, xm3 xm3Var, d05 d05Var, g11 g11Var) {
        super(2, g11Var);
        this.m = us1Var;
        this.n = yi2Var;
        this.o = obj;
        this.q = a74Var;
        this.p = pc2Var;
        this.r = xm3Var;
        this.s = d05Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case 0:
                pc2 pc2Var = this.p;
                return new rs1(this.m, (m15) obj4, (m15) obj3, this.n, this.o, (m15) obj2, pc2Var, g11Var);
            default:
                return new rs1(this.m, this.n, this.o, (a74) obj4, this.p, (xm3) obj3, (d05) obj2, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((rs1) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        boolean z;
        e05 e05VarC;
        switch (this.k) {
            case 0:
                e31 e31Var = e31.k;
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                us1 us1Var = this.m;
                rw5 rw5Var = (rw5) ((m15) this.q).k;
                gv0 gv0Var = (gv0) ((m15) this.r).k;
                yi2 yi2Var = this.n;
                Object obj2 = this.o;
                a74 a74Var = (a74) ((m15) this.s).k;
                pc2 pc2Var = this.p;
                this.l = true;
                Object objA = us1Var.a(rw5Var, gv0Var, yi2Var, obj2, a74Var, pc2Var, this);
                return objA == e31Var ? e31Var : objA;
            default:
                Object t16Var = e31.k;
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    us1 us1Var2 = this.m;
                    yi2 yi2Var2 = this.n;
                    Object obj3 = this.o;
                    a74 a74Var2 = (a74) this.q;
                    pc2 pc2Var2 = this.p;
                    this.l = true;
                    objB = us1Var2.b(yi2Var2, obj3, a74Var2, pc2Var2, this);
                    if (objB != t16Var) {
                    }
                    return t16Var;
                }
                if (!z3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                objB = obj;
                os1 os1Var = (os1) objB;
                ti tiVar = this.m.b;
                synchronized (tiVar) {
                    try {
                        zz4 zz4Var = (zz4) ((WeakReference) tiVar.b).get();
                        if (zz4Var == null) {
                            tiVar.g();
                        } else if (((Context) tiVar.e) == null) {
                            Context context = zz4Var.a.a;
                            tiVar.e = context;
                            context.registerComponentCallbacks((si) tiVar.d);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                yh yhVar = this.m.d;
                xm3 xm3Var = (xm3) this.r;
                yi2 yi2Var3 = this.n;
                if (xm3Var == null || !yi2Var3.i.l || !os1Var.a.d() || (e05VarC = yhVar.a.c()) == null) {
                    z = false;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("coil#is_sampled", Boolean.valueOf(os1Var.b));
                    String str = os1Var.d;
                    if (str != null) {
                        linkedHashMap.put("coil#disk_cache_key", str);
                    }
                    ni2 ni2Var = os1Var.a;
                    Map mapB = gd8.b(linkedHashMap);
                    synchronized (e05VarC.c) {
                        long jC = ni2Var.c();
                        if (jC < 0) {
                            throw new IllegalStateException(("Image size must be non-negative: " + jC).toString());
                        }
                        e05VarC.a.b(xm3Var, ni2Var, mapB, jC);
                    }
                    z = true;
                }
                ni2 ni2Var2 = os1Var.a;
                yi2 yi2Var4 = this.n;
                j51 j51Var = os1Var.c;
                xm3 xm3Var2 = z ? (xm3) this.r : null;
                String str2 = os1Var.d;
                boolean z4 = os1Var.b;
                d05 d05Var = (d05) this.s;
                t16Var = new t16(ni2Var2, yi2Var4, j51Var, xm3Var2, str2, z4, d05Var != null && d05Var.a);
                return t16Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(us1 us1Var, m15 m15Var, m15 m15Var2, yi2 yi2Var, Object obj, m15 m15Var3, pc2 pc2Var, g11 g11Var) {
        super(2, g11Var);
        this.m = us1Var;
        this.q = m15Var;
        this.r = m15Var2;
        this.n = yi2Var;
        this.o = obj;
        this.s = m15Var3;
        this.p = pc2Var;
    }
}
