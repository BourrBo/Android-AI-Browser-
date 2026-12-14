package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l30 extends z55 implements o82 {
    public xy5 l;
    public uo4 m;
    public long n;
    public byte o;
    public /* synthetic */ Object p;
    public final /* synthetic */ d31 q;
    public final /* synthetic */ ff6 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l30(d31 d31Var, ff6 ff6Var, g11 g11Var) {
        super(2, g11Var);
        this.q = d31Var;
        this.r = ff6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        l30 l30Var = new l30(this.q, this.r, g11Var);
        l30Var.p = obj;
        return l30Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((l30) create((d36) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:41:0x00c0, B:43:0x00c4), top: B:50:0x0014 }] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        xy5 xy5VarM;
        uo4 uo4Var;
        long j;
        d36 d36Var;
        xy5 xy5Var;
        xy5 xy5Var2;
        ap4 ap4Var;
        byte b = this.o;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            d36 d36Var2 = (d36) this.p;
            xy5VarM = rl3.m(Boolean.FALSE);
            long jB = d36Var2.d().b();
            this.p = d36Var2;
            this.l = xy5VarM;
            uo4Var = uo4.k;
            this.m = uo4Var;
            this.n = jB;
            this.o = (byte) 1;
            Object objB = f56.b(d36Var2, this, 1);
            if (objB != e31Var) {
                j = jB;
                d36Var = d36Var2;
                obj = objB;
            }
            return e31Var;
        }
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xy5Var2 = (xy5) this.p;
                try {
                    et2.M(obj);
                    ap4Var = (ap4) obj;
                    if (ap4Var != null) {
                        ap4Var.a();
                    }
                    Boolean bool = Boolean.FALSE;
                    xy5Var2.getClass();
                    xy5Var2.j(null, bool);
                    return nm6.a;
                } catch (Throwable th) {
                    th = th;
                    Boolean bool2 = Boolean.FALSE;
                    xy5Var2.getClass();
                    xy5Var2.j(null, bool2);
                    throw th;
                }
            }
            uo4 uo4Var2 = this.m;
            xy5Var = this.l;
            d36Var = (d36) this.p;
            try {
                et2.M(obj);
                Boolean bool3 = Boolean.FALSE;
                xy5Var.getClass();
                xy5Var.j(null, bool3);
            } catch (vo4 unused) {
                uo4Var = uo4Var2;
                xy5VarM = xy5Var;
                qp2.U(this.q, null, g31.n, new b0(xy5VarM, this.r, null, (byte) 3), 1);
                this.p = xy5VarM;
                this.l = null;
                this.m = null;
                this.o = (byte) 3;
                obj = f56.j(d36Var, uo4Var, this);
                if (obj != e31Var) {
                    xy5Var2 = xy5VarM;
                    ap4Var = (ap4) obj;
                    if (ap4Var != null) {
                        ap4Var.a();
                    }
                    Boolean bool4 = Boolean.FALSE;
                    xy5Var2.getClass();
                    xy5Var2.j(null, bool4);
                }
                return e31Var;
            } catch (Throwable th2) {
                th = th2;
                xy5Var2 = xy5Var;
                Boolean bool5 = Boolean.FALSE;
                xy5Var2.getClass();
                xy5Var2.j(null, bool5);
                throw th;
            }
            return nm6.a;
        }
        long j2 = this.n;
        uo4 uo4Var3 = this.m;
        xy5 xy5Var3 = this.l;
        d36 d36Var3 = (d36) this.p;
        et2.M(obj);
        uo4Var = uo4Var3;
        xy5VarM = xy5Var3;
        j = j2;
        d36Var = d36Var3;
        long j3 = j;
        int i = ((ap4) obj).i;
        if (i == 1 || i == 3) {
            try {
                try {
                    k30 k30Var = new k30((byte) 0, null, uo4Var);
                    this.p = d36Var;
                    this.l = xy5VarM;
                    this.m = uo4Var;
                    this.o = (byte) 2;
                    if (d36Var.e(j3, k30Var, this) != e31Var) {
                        xy5Var = xy5VarM;
                        Boolean bool6 = Boolean.FALSE;
                        xy5Var.getClass();
                        xy5Var.j(null, bool6);
                    }
                } catch (vo4 unused2) {
                    qp2.U(this.q, null, g31.n, new b0(xy5VarM, this.r, null, (byte) 3), 1);
                    this.p = xy5VarM;
                    this.l = null;
                    this.m = null;
                    this.o = (byte) 3;
                    obj = f56.j(d36Var, uo4Var, this);
                    if (obj != e31Var) {
                        xy5Var2 = xy5VarM;
                        ap4Var = (ap4) obj;
                        if (ap4Var != null) {
                            ap4Var.a();
                        }
                        Boolean bool7 = Boolean.FALSE;
                        xy5Var2.getClass();
                        xy5Var2.j(null, bool7);
                        return nm6.a;
                    }
                }
                return e31Var;
            } catch (Throwable th3) {
                th = th3;
                xy5Var2 = xy5VarM;
                Boolean bool8 = Boolean.FALSE;
                xy5Var2.getClass();
                xy5Var2.j(null, bool8);
                throw th;
            }
        }
        return nm6.a;
    }
}
