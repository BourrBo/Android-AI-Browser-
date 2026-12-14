package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vu extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu(Object obj, boolean z, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.m = z;
        this.o = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                vu vuVar = new vu((qt) obj2, this.m, g11Var);
                vuVar.n = obj;
                return vuVar;
            case 1:
                return new vu((zw1) this.n, this.m, (String) obj2, g11Var, (byte) 1);
            default:
                return new vu((al) this.n, this.m, (qx5) obj2, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((vu) create((up5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((vu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((vu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        boolean z = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                up5 up5Var = (up5) this.n;
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                xu xuVar = ((qt) obj2).b;
                this.n = null;
                this.l = true;
                up5Var.getClass();
                return up5Var.g(new char[0][], new tp5(up5Var, xuVar, z, null), this) == e31Var ? e31Var : nm6Var;
            case 1:
                zw1 zw1Var = (zw1) this.n;
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                nj5 nj5Var = ((kj5) zw1Var.c.e.k.getValue()).a;
                Set setM1 = is0.m1(nj5Var.i);
                String str = (String) obj2;
                if (z) {
                    setM1.add(str);
                } else {
                    setM1.remove(str);
                }
                hs1 hs1Var = zw1Var.c;
                nj5 nj5VarA = nj5.a(nj5Var, null, false, false, null, false, false, false, null, setM1, false, false, null, false, false, false, false, false, null, null, 1048319);
                this.l = true;
                return hs1Var.d(nj5VarA, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                al alVar = (al) this.n;
                float f = z ? 1.0f : 0.8f;
                this.l = true;
                return al.a(alVar, new Float(f), (qx5) obj2, this, 12) == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu(qt qtVar, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.o = qtVar;
        this.m = z;
    }
}
