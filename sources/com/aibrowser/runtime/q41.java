package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q41 extends x26 implements o82 {
    public tf6 k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ x75 p;
    public final /* synthetic */ k82 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q41(g11 g11Var, k82 k82Var, x75 x75Var, boolean z, boolean z2) {
        super(2, g11Var);
        this.n = z;
        this.o = z2;
        this.p = x75Var;
        this.q = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        q41 q41Var = new q41(g11Var, this.q, this.p, this.n, this.o);
        q41Var.m = obj;
        return q41Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((q41) create((uf6) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT, PHI: r0 r12
  0x009c: PHI (r0v11 com.aibrowser.runtime.uf6) = (r0v8 com.aibrowser.runtime.uf6), (r0v15 com.aibrowser.runtime.uf6) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r12v15 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[RETURN] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        tf6 tf6Var;
        uf6 uf6Var;
        tf6 tf6Var2;
        uf6 uf6Var2;
        uf6 uf6Var3;
        Boolean boolA;
        Object obj2;
        byte b = this.l;
        k82 k82Var = this.q;
        x75 x75Var = this.p;
        boolean z = this.o;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            uf6 uf6Var4 = (uf6) this.m;
            if (!this.n) {
                uf6Var4.getClass();
                return k82Var.A(((vy4) uf6Var4).c());
            }
            tf6Var = z ? tf6.k : tf6.l;
            if (z) {
                tf6 tf6Var3 = tf6Var;
                uf6Var = uf6Var4;
                tf6Var2 = tf6Var3;
                tu tuVar = new tu(null, k82Var);
                this.m = uf6Var;
                this.k = null;
                this.l = (byte) 3;
                obj = uf6Var.d(tf6Var2, tuVar, this);
                if (obj != e31Var) {
                    if (z) {
                        return obj;
                    }
                    this.m = obj;
                    this.l = (byte) 4;
                    boolA = uf6Var.a(this);
                    if (boolA != e31Var) {
                        Object obj3 = obj;
                        obj = boolA;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            x75Var.f().b();
                        }
                        return obj2;
                    }
                }
            } else {
                this.m = uf6Var4;
                this.k = tf6Var;
                this.l = (byte) 1;
                Boolean boolA2 = uf6Var4.a(this);
                if (boolA2 != e31Var) {
                    uf6Var2 = uf6Var4;
                    obj = boolA2;
                }
            }
            return e31Var;
        }
        if (b == 1) {
            tf6Var = this.k;
            uf6Var2 = (uf6) this.m;
            et2.M(obj);
        } else {
            if (b == 2) {
                tf6Var = this.k;
                uf6Var3 = (uf6) this.m;
                et2.M(obj);
                tf6Var2 = tf6Var;
                uf6Var = uf6Var3;
                tu tuVar2 = new tu(null, k82Var);
                this.m = uf6Var;
                this.k = null;
                this.l = (byte) 3;
                obj = uf6Var.d(tf6Var2, tuVar2, this);
                if (obj != e31Var) {
                    if (z) {
                        return obj;
                    }
                    this.m = obj;
                    this.l = (byte) 4;
                    boolA = uf6Var.a(this);
                    if (boolA != e31Var) {
                        Object obj4 = obj;
                        obj = boolA;
                        obj2 = obj4;
                    }
                }
                return e31Var;
            }
            if (b == 3) {
                uf6Var = (uf6) this.m;
                et2.M(obj);
                if (z) {
                    return obj;
                }
                this.m = obj;
                this.l = (byte) 4;
                boolA = uf6Var.a(this);
                if (boolA != e31Var) {
                    Object obj5 = obj;
                    obj = boolA;
                    obj2 = obj5;
                }
                return e31Var;
            }
            if (b != 4) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.m;
            et2.M(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            x75Var.f().b();
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            tf6Var2 = tf6Var;
            uf6Var = uf6Var2;
            tu tuVar3 = new tu(null, k82Var);
            this.m = uf6Var;
            this.k = null;
            this.l = (byte) 3;
            obj = uf6Var.d(tf6Var2, tuVar3, this);
            if (obj != e31Var) {
                if (z) {
                    return obj;
                }
                this.m = obj;
                this.l = (byte) 4;
                boolA = uf6Var.a(this);
                if (boolA != e31Var) {
                    Object obj6 = obj;
                    obj = boolA;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        x75Var.f().b();
                    }
                    return obj2;
                }
            }
        } else {
            gq2 gq2VarF = x75Var.f();
            this.m = uf6Var2;
            this.k = tf6Var;
            this.l = (byte) 2;
            if (gq2VarF.c(this) != e31Var) {
                uf6Var3 = uf6Var2;
                tf6Var2 = tf6Var;
                uf6Var = uf6Var3;
                tu tuVar4 = new tu(null, k82Var);
                this.m = uf6Var;
                this.k = null;
                this.l = (byte) 3;
                obj = uf6Var.d(tf6Var2, tuVar4, this);
                if (obj != e31Var) {
                    if (z) {
                        return obj;
                    }
                    this.m = obj;
                    this.l = (byte) 4;
                    boolA = uf6Var.a(this);
                    if (boolA != e31Var) {
                        Object obj7 = obj;
                        obj = boolA;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            x75Var.f().b();
                        }
                        return obj2;
                    }
                }
            }
        }
        return e31Var;
    }
}
