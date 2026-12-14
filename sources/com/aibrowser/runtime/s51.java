package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s51 {
    public final /* synthetic */ yu3 a;
    public final /* synthetic */ i15 b;
    public final /* synthetic */ m15 c;
    public final /* synthetic */ o61 d;

    public s51(yu3 yu3Var, i15 i15Var, m15 m15Var, o61 o61Var) {
        this.a = yu3Var;
        this.b = i15Var;
        this.c = m15Var;
        this.d = o61Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h51 h51Var, h11 h11Var) throws Throwable {
        r51 r51Var;
        yu3 yu3Var;
        i15 i15Var;
        m15 m15Var;
        o61 o61Var;
        o82 o82Var;
        yu3 yu3Var2;
        yu3 yu3Var3;
        m15 m15Var2;
        Object obj;
        if (h11Var instanceof r51) {
            r51Var = (r51) h11Var;
            int i = r51Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                r51Var.r = i - Integer.MIN_VALUE;
            } else {
                r51Var = new r51(this, h11Var);
            }
        } else {
            r51Var = new r51(this, h11Var);
        }
        Object obj2 = r51Var.p;
        int i2 = r51Var.r;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj2);
                r51Var.k = h51Var;
                yu3Var = this.a;
                r51Var.l = yu3Var;
                i15Var = this.b;
                r51Var.m = i15Var;
                m15Var = this.c;
                r51Var.n = m15Var;
                o61Var = this.d;
                r51Var.o = o61Var;
                r51Var.r = 1;
                if (yu3Var.a(r51Var) != e31Var) {
                }
                o82Var = h51Var;
                return e31Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = r51Var.m;
                    m15Var2 = (m15) r51Var.l;
                    yu3Var2 = (yu3) r51Var.k;
                    try {
                        et2.M(obj2);
                        m15Var2.k = obj;
                        Object obj3 = m15Var2.k;
                        yu3Var2.b(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        yu3Var2.b(null);
                        throw th;
                    }
                }
                o61Var = (o61) r51Var.m;
                m15Var2 = (m15) r51Var.l;
                yu3Var3 = (yu3) r51Var.k;
                try {
                    et2.M(obj2);
                    if (!qp2.o(obj2, m15Var2.k)) {
                        r51Var.k = yu3Var3;
                        r51Var.l = m15Var2;
                        r51Var.m = obj2;
                        r51Var.r = 3;
                        if (o61Var.i(obj2, false, r51Var) != e31Var) {
                            obj = obj2;
                            yu3Var2 = yu3Var3;
                            m15Var2.k = obj;
                        }
                        o82Var = h51Var;
                        return e31Var;
                    }
                    yu3Var2 = yu3Var3;
                    Object obj4 = m15Var2.k;
                    yu3Var2.b(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2 = yu3Var3;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            o61Var = r51Var.o;
            m15 m15Var3 = r51Var.n;
            i15Var = (i15) r51Var.m;
            yu3 yu3Var4 = (yu3) r51Var.l;
            o82 o82Var2 = (o82) r51Var.k;
            et2.M(obj2);
            m15Var = m15Var3;
            o82Var = o82Var2;
            yu3Var = yu3Var4;
            o82Var = h51Var;
            if (i15Var.k) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = m15Var.k;
            r51Var.k = yu3Var;
            r51Var.l = m15Var;
            r51Var.m = o61Var;
            r51Var.n = null;
            r51Var.o = null;
            r51Var.r = 2;
            Object objInvoke = o82Var.invoke(obj5, r51Var);
            if (objInvoke != e31Var) {
                yu3Var3 = yu3Var;
                obj2 = objInvoke;
                m15Var2 = m15Var;
                if (!qp2.o(obj2, m15Var2.k)) {
                    r51Var.k = yu3Var3;
                    r51Var.l = m15Var2;
                    r51Var.m = obj2;
                    r51Var.r = 3;
                    if (o61Var.i(obj2, false, r51Var) != e31Var) {
                        obj = obj2;
                        yu3Var2 = yu3Var3;
                        m15Var2.k = obj;
                    }
                } else {
                    yu3Var2 = yu3Var3;
                }
                Object obj6 = m15Var2.k;
                yu3Var2.b(null);
                return obj6;
            }
            o82Var = h51Var;
            return e31Var;
        } catch (Throwable th3) {
            th = th3;
            yu3Var2 = yu3Var;
            yu3Var2.b(null);
            throw th;
        }
    }
}
