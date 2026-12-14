package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m41 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public tf6 l;
    public byte m;
    public /* synthetic */ Object n;
    public final /* synthetic */ x75 o;
    public final /* synthetic */ k82 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m41(byte b, g11 g11Var, k82 k82Var, x75 x75Var) {
        super(2, g11Var);
        this.k = b;
        this.o = x75Var;
        this.p = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                m41 m41Var = new m41((byte) 0, g11Var, this.p, this.o);
                m41Var.n = obj;
                return m41Var;
            default:
                m41 m41Var2 = new m41((byte) 1, g11Var, this.p, this.o);
                m41Var2.n = obj;
                return m41Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        uf6 uf6Var = (uf6) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m41) create(uf6Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[PHI: r0 r1
  0x0085: PHI (r0v15 com.aibrowser.runtime.tf6) = (r0v14 com.aibrowser.runtime.tf6), (r0v14 com.aibrowser.runtime.tf6), (r0v20 com.aibrowser.runtime.tf6) binds: [B:23:0x0072, B:25:0x0082, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r1v11 com.aibrowser.runtime.uf6) = (r1v10 com.aibrowser.runtime.uf6), (r1v10 com.aibrowser.runtime.uf6), (r1v16 com.aibrowser.runtime.uf6) binds: [B:23:0x0072, B:25:0x0082, B:15:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[PHI: r0 r14
  0x0099: PHI (r0v17 com.aibrowser.runtime.uf6) = (r0v16 com.aibrowser.runtime.uf6), (r0v22 com.aibrowser.runtime.uf6) binds: [B:28:0x0096, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r14v31 java.lang.Object) = (r14v29 java.lang.Object), (r14v0 java.lang.Object) binds: [B:28:0x0096, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x012a A[PHI: r0 r1
  0x012a: PHI (r0v4 com.aibrowser.runtime.tf6) = (r0v3 com.aibrowser.runtime.tf6), (r0v3 com.aibrowser.runtime.tf6), (r0v9 com.aibrowser.runtime.tf6) binds: [B:58:0x0117, B:60:0x0127, B:50:0x00e2] A[DONT_GENERATE, DONT_INLINE]
  0x012a: PHI (r1v3 com.aibrowser.runtime.uf6) = (r1v2 com.aibrowser.runtime.uf6), (r1v2 com.aibrowser.runtime.uf6), (r1v8 com.aibrowser.runtime.uf6) binds: [B:58:0x0117, B:60:0x0127, B:50:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x013f A[PHI: r0 r14
  0x013f: PHI (r0v6 com.aibrowser.runtime.uf6) = (r0v5 com.aibrowser.runtime.uf6), (r0v11 com.aibrowser.runtime.uf6) binds: [B:63:0x013c, B:49:0x00d9] A[DONT_GENERATE, DONT_INLINE]
  0x013f: PHI (r14v12 java.lang.Object) = (r14v10 java.lang.Object), (r14v0 java.lang.Object) binds: [B:63:0x013c, B:49:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0156  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        tf6 tf6Var;
        uf6 uf6Var;
        tf6 tf6Var2;
        uf6 uf6Var2;
        Boolean boolA;
        Object obj2;
        tf6 tf6Var3;
        uf6 uf6Var3;
        tf6 tf6Var4;
        uf6 uf6Var4;
        Boolean boolA2;
        Object obj3;
        byte b = this.k;
        tf6 tf6Var5 = tf6.l;
        e31 e31Var = e31.k;
        x75 x75Var = this.o;
        k82 k82Var = this.p;
        switch (b) {
            case 0:
                byte b2 = this.m;
                if (b2 == 0) {
                    et2.M(obj);
                    uf6 uf6Var5 = (uf6) this.n;
                    this.n = uf6Var5;
                    this.l = tf6Var5;
                    this.m = (byte) 1;
                    Boolean boolA3 = uf6Var5.a(this);
                    if (boolA3 != e31Var) {
                        tf6Var = tf6Var5;
                        uf6Var = uf6Var5;
                        obj = boolA3;
                    }
                    return e31Var;
                }
                if (b2 == 1) {
                    tf6 tf6Var6 = this.l;
                    uf6 uf6Var6 = (uf6) this.n;
                    et2.M(obj);
                    tf6Var = tf6Var6;
                    uf6Var = uf6Var6;
                } else {
                    if (b2 == 2) {
                        tf6Var2 = this.l;
                        uf6Var = (uf6) this.n;
                        et2.M(obj);
                        tf6 tf6Var7 = tf6Var2;
                        uf6Var2 = uf6Var;
                        l41 l41Var = new l41((byte) 0, null, k82Var);
                        this.n = uf6Var2;
                        this.l = null;
                        this.m = (byte) 3;
                        obj = uf6Var2.d(tf6Var7, l41Var, this);
                        if (obj != e31Var) {
                            this.n = obj;
                            this.m = (byte) 4;
                            boolA = uf6Var2.a(this);
                            if (boolA != e31Var) {
                                Object obj4 = obj;
                                obj = boolA;
                                obj2 = obj4;
                            }
                        }
                        return e31Var;
                    }
                    if (b2 == 3) {
                        uf6Var2 = (uf6) this.n;
                        et2.M(obj);
                        this.n = obj;
                        this.m = (byte) 4;
                        boolA = uf6Var2.a(this);
                        if (boolA != e31Var) {
                            Object obj5 = obj;
                            obj = boolA;
                            obj2 = obj5;
                        }
                        return e31Var;
                    }
                    if (b2 != 4) {
                        if (b2 == 5) {
                            et2.M(obj);
                            return obj;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.n;
                    et2.M(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    x75Var.f().b();
                }
                return obj2;
                tf6Var2 = tf6Var;
                if (((Boolean) obj).booleanValue()) {
                    tf6 tf6Var8 = tf6Var2;
                    uf6Var2 = uf6Var;
                    l41 l41Var2 = new l41((byte) 0, null, k82Var);
                    this.n = uf6Var2;
                    this.l = null;
                    this.m = (byte) 3;
                    obj = uf6Var2.d(tf6Var8, l41Var2, this);
                    if (obj != e31Var) {
                        this.n = obj;
                        this.m = (byte) 4;
                        boolA = uf6Var2.a(this);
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
                    this.n = uf6Var;
                    this.l = tf6Var2;
                    this.m = (byte) 2;
                    if (gq2VarF.c(this) != e31Var) {
                        tf6 tf6Var9 = tf6Var2;
                        uf6Var2 = uf6Var;
                        l41 l41Var3 = new l41((byte) 0, null, k82Var);
                        this.n = uf6Var2;
                        this.l = null;
                        this.m = (byte) 3;
                        obj = uf6Var2.d(tf6Var9, l41Var3, this);
                        if (obj != e31Var) {
                            this.n = obj;
                            this.m = (byte) 4;
                            boolA = uf6Var2.a(this);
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
            default:
                byte b3 = this.m;
                if (b3 == 0) {
                    et2.M(obj);
                    uf6 uf6Var7 = (uf6) this.n;
                    this.n = uf6Var7;
                    this.l = tf6Var5;
                    this.m = (byte) 1;
                    Boolean boolA4 = uf6Var7.a(this);
                    if (boolA4 != e31Var) {
                        tf6Var3 = tf6Var5;
                        uf6Var3 = uf6Var7;
                        obj = boolA4;
                    }
                    return e31Var;
                }
                if (b3 == 1) {
                    tf6 tf6Var10 = this.l;
                    uf6 uf6Var8 = (uf6) this.n;
                    et2.M(obj);
                    tf6Var3 = tf6Var10;
                    uf6Var3 = uf6Var8;
                } else {
                    if (b3 == 2) {
                        tf6Var4 = this.l;
                        uf6Var3 = (uf6) this.n;
                        et2.M(obj);
                        tf6 tf6Var11 = tf6Var4;
                        uf6Var4 = uf6Var3;
                        l41 l41Var4 = new l41((byte) 1, null, k82Var);
                        this.n = uf6Var4;
                        this.l = null;
                        this.m = (byte) 3;
                        obj = uf6Var4.d(tf6Var11, l41Var4, this);
                        if (obj != e31Var) {
                            this.n = obj;
                            this.m = (byte) 4;
                            boolA2 = uf6Var4.a(this);
                            if (boolA2 != e31Var) {
                                Object obj8 = obj;
                                obj = boolA2;
                                obj3 = obj8;
                            }
                        }
                        return e31Var;
                    }
                    if (b3 == 3) {
                        uf6Var4 = (uf6) this.n;
                        et2.M(obj);
                        this.n = obj;
                        this.m = (byte) 4;
                        boolA2 = uf6Var4.a(this);
                        if (boolA2 != e31Var) {
                            Object obj9 = obj;
                            obj = boolA2;
                            obj3 = obj9;
                        }
                        return e31Var;
                    }
                    if (b3 != 4) {
                        if (b3 == 5) {
                            et2.M(obj);
                            return obj;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj3 = this.n;
                    et2.M(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    x75Var.f().b();
                }
                return obj3;
                tf6Var4 = tf6Var3;
                if (((Boolean) obj).booleanValue()) {
                    tf6 tf6Var12 = tf6Var4;
                    uf6Var4 = uf6Var3;
                    l41 l41Var5 = new l41((byte) 1, null, k82Var);
                    this.n = uf6Var4;
                    this.l = null;
                    this.m = (byte) 3;
                    obj = uf6Var4.d(tf6Var12, l41Var5, this);
                    if (obj != e31Var) {
                        this.n = obj;
                        this.m = (byte) 4;
                        boolA2 = uf6Var4.a(this);
                        if (boolA2 != e31Var) {
                            Object obj10 = obj;
                            obj = boolA2;
                            obj3 = obj10;
                            if (!((Boolean) obj).booleanValue()) {
                                x75Var.f().b();
                            }
                            return obj3;
                        }
                    }
                } else {
                    gq2 gq2VarF2 = x75Var.f();
                    this.n = uf6Var3;
                    this.l = tf6Var4;
                    this.m = (byte) 2;
                    if (gq2VarF2.c(this) != e31Var) {
                        tf6 tf6Var13 = tf6Var4;
                        uf6Var4 = uf6Var3;
                        l41 l41Var6 = new l41((byte) 1, null, k82Var);
                        this.n = uf6Var4;
                        this.l = null;
                        this.m = (byte) 3;
                        obj = uf6Var4.d(tf6Var13, l41Var6, this);
                        if (obj != e31Var) {
                            this.n = obj;
                            this.m = (byte) 4;
                            boolA2 = uf6Var4.a(this);
                            if (boolA2 != e31Var) {
                                Object obj11 = obj;
                                obj = boolA2;
                                obj3 = obj11;
                                if (!((Boolean) obj).booleanValue()) {
                                    x75Var.f().b();
                                }
                                return obj3;
                            }
                        }
                    }
                }
                return e31Var;
        }
    }
}
