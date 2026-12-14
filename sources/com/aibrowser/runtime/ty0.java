package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ty0 implements qy0 {
    public final qp4 k;
    public final qp4 l;
    public final pc2 m;
    public final ThreadLocal n;
    public volatile boolean o;
    public final long p;

    public ty0(final eh0 eh0Var, final String str, int i) {
        str.getClass();
        this.m = new pc2((byte) 19);
        this.n = new ThreadLocal();
        zs8 zs8Var = un1.l;
        this.p = mg8.d(30, yn1.SECONDS);
        if (i <= 0) {
            lw.n("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.k = new qp4(i, new z72() { // from class: com.aibrowser.runtime.ry0
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                String str2 = str;
                eh0 eh0Var2 = eh0Var;
                switch (b2) {
                    case 0:
                        va5 va5VarQ = eh0Var2.q(str2);
                        ir7.h(va5VarQ, "PRAGMA query_only = 1");
                        return va5VarQ;
                    default:
                        return eh0Var2.q(str2);
                }
            }
        });
        final byte b2 = 1;
        this.l = new qp4(1, new z72() { // from class: com.aibrowser.runtime.ry0
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                String str2 = str;
                eh0 eh0Var2 = eh0Var;
                switch (b3) {
                    case 0:
                        va5 va5VarQ = eh0Var2.q(str2);
                        ir7.h(va5VarQ, "PRAGMA query_only = 1");
                        return va5VarQ;
                    default:
                        return eh0Var2.q(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.k.c();
        this.l.c();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[Catch: all -> 0x019d, TRY_LEAVE, TryCatch #3 {all -> 0x019d, blocks: (B:64:0x011e, B:69:0x013a, B:71:0x0145, B:86:0x01a1, B:87:0x01a8), top: B:113:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x018e  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1 A[Catch: all -> 0x019d, TRY_ENTER, TryCatch #3 {all -> 0x019d, blocks: (B:64:0x011e, B:69:0x013a, B:71:0x0145, B:86:0x01a1, B:87:0x01a8), top: B:113:0x011e }] */
    @Override // com.aibrowser.runtime.qy0
    public final Object r(boolean z, o82 o82Var, h11 h11Var) throws Throwable {
        sy0 sy0Var;
        m15 m15Var;
        Throwable th;
        qp4 qp4Var;
        u21 context;
        o82 o82Var2;
        pc2 pc2Var;
        qp4 qp4Var2;
        m15 m15Var2;
        boolean z2;
        Object obj;
        m15 m15Var3;
        yp4 yp4Var;
        boolean z3 = z;
        if (h11Var instanceof sy0) {
            sy0Var = (sy0) h11Var;
            int i = sy0Var.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                sy0Var.t = i - Integer.MIN_VALUE;
            } else {
                sy0Var = new sy0(this, h11Var);
            }
        } else {
            sy0Var = new sy0(this, h11Var);
        }
        Object objO0 = sy0Var.r;
        e31 e31Var = e31.k;
        int i2 = sy0Var.t;
        if (i2 != 0) {
            if (i2 == 1) {
                et2.M(objO0);
                return objO0;
            }
            if (i2 == 2) {
                et2.M(objO0);
                return objO0;
            }
            if (i2 == 3) {
                z3 = sy0Var.k;
                pc2Var = sy0Var.q;
                m15 m15Var4 = sy0Var.p;
                u21 u21Var = sy0Var.o;
                m15 m15Var5 = sy0Var.n;
                qp4Var2 = (qp4) sy0Var.m;
                o82Var2 = (o82) sy0Var.l;
                try {
                    et2.M(objO0);
                    m15Var2 = m15Var4;
                    m15Var = m15Var5;
                    context = u21Var;
                    try {
                        az0 az0Var = (az0) objO0;
                        az0Var.getClass();
                        context.getClass();
                        az0Var.m = context;
                        az0Var.n = new Throwable();
                        if (this.k == this.l && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        m15Var2.k = new yp4(pc2Var, az0Var, z2);
                        obj = m15Var.k;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        yp4 yp4Var2 = (yp4) obj;
                        u21 u21VarL = t60.L(new py0(this.m, yp4Var2), new yc6(yp4Var2, this.n));
                        w wVar = new w(o82Var2, m15Var, null, (byte) 25);
                        sy0Var.l = qp4Var2;
                        sy0Var.m = m15Var;
                        sy0Var.n = null;
                        sy0Var.o = null;
                        sy0Var.p = null;
                        sy0Var.q = null;
                        sy0Var.t = 4;
                        objO0 = qp2.o0(u21VarL, wVar, sy0Var);
                        if (objO0 != e31Var) {
                            m15Var3 = m15Var;
                            qp4Var = qp4Var2;
                        }
                        return e31Var;
                    } catch (Throwable th2) {
                        th = th2;
                        qp4Var = qp4Var2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    m15Var = m15Var5;
                    qp4Var = qp4Var2;
                    throw th;
                }
            }
            if (i2 != 4) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15Var3 = (m15) sy0Var.m;
            qp4Var = (qp4) sy0Var.l;
            try {
                et2.M(objO0);
            } catch (Throwable th4) {
                m15Var = m15Var3;
                th = th4;
            }
            yp4Var = (yp4) m15Var3.k;
            if (yp4Var != null) {
                if (!yp4Var.e) {
                    yp4Var.e = true;
                    if (yp4Var.b.k.M()) {
                        ir7.h(yp4Var.b, "ROLLBACK TRANSACTION");
                    }
                }
                az0 az0Var2 = yp4Var.b;
                az0Var2.m = null;
                az0Var2.n = null;
                qp4Var.e(az0Var2);
            }
            return objO0;
        }
        et2.M(objO0);
        if (this.o) {
            ir7.i(21, "Connection pool is closed");
            throw null;
        }
        yp4 yp4Var3 = (yp4) this.n.get();
        if (yp4Var3 == null) {
            py0 py0Var = (py0) sy0Var.getContext().b0(this.m);
            yp4Var3 = py0Var != null ? py0Var.l : null;
        }
        if (yp4Var3 == null) {
            qp4 qp4Var3 = z3 ? this.k : this.l;
            m15Var = new m15();
            try {
                context = sy0Var.getContext();
                pc2 pc2Var2 = this.m;
                long j = this.p;
                lt ltVar = new lt(this, z3, (byte) 3);
                sy0Var.l = o82Var;
                sy0Var.m = qp4Var3;
                sy0Var.n = m15Var;
                sy0Var.o = context;
                sy0Var.p = m15Var;
                sy0Var.q = pc2Var2;
                sy0Var.k = z3;
                sy0Var.t = 3;
                Object objB = qp4Var3.b(j, ltVar, sy0Var);
                if (objB != e31Var) {
                    o82Var2 = o82Var;
                    pc2Var = pc2Var2;
                    qp4Var2 = qp4Var3;
                    objO0 = objB;
                    m15Var2 = m15Var;
                    az0 az0Var3 = (az0) objO0;
                    az0Var3.getClass();
                    context.getClass();
                    az0Var3.m = context;
                    az0Var3.n = new Throwable();
                    if (this.k == this.l) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    m15Var2.k = new yp4(pc2Var, az0Var3, z2);
                    obj = m15Var.k;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    yp4 yp4Var4 = (yp4) obj;
                    u21 u21VarL2 = t60.L(new py0(this.m, yp4Var4), new yc6(yp4Var4, this.n));
                    w wVar2 = new w(o82Var2, m15Var, null, (byte) 25);
                    sy0Var.l = qp4Var2;
                    sy0Var.m = m15Var;
                    sy0Var.n = null;
                    sy0Var.o = null;
                    sy0Var.p = null;
                    sy0Var.q = null;
                    sy0Var.t = 4;
                    objO0 = qp2.o0(u21VarL2, wVar2, sy0Var);
                    if (objO0 != e31Var) {
                        m15Var3 = m15Var;
                        qp4Var = qp4Var2;
                        yp4Var = (yp4) m15Var3.k;
                        if (yp4Var != null) {
                            if (!yp4Var.e) {
                                yp4Var.e = true;
                                if (yp4Var.b.k.M()) {
                                    ir7.h(yp4Var.b, "ROLLBACK TRANSACTION");
                                }
                            }
                            az0 az0Var4 = yp4Var.b;
                            az0Var4.m = null;
                            az0Var4.n = null;
                            qp4Var.e(az0Var4);
                        }
                        return objO0;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                qp4Var = qp4Var3;
            }
        } else {
            if (!z3 && yp4Var3.c) {
                ir7.i(1, "Cannot upgrade connection from reader to writer");
                throw null;
            }
            if (sy0Var.getContext().b0(this.m) == null) {
                u21 u21VarL3 = t60.L(new py0(this.m, yp4Var3), new yc6(yp4Var3, this.n));
                w wVar3 = new w(o82Var, yp4Var3, null, (byte) 24);
                sy0Var.t = 1;
                Object objO1 = qp2.o0(u21VarL3, wVar3, sy0Var);
                if (objO1 != e31Var) {
                    return objO1;
                }
            } else {
                sy0Var.t = 2;
                Object objInvoke = o82Var.invoke(yp4Var3, sy0Var);
                if (objInvoke != e31Var) {
                    return objInvoke;
                }
            }
        }
        return e31Var;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                yp4 yp4Var5 = (yp4) m15Var.k;
                if (yp4Var5 == null) {
                    throw th6;
                }
                if (!yp4Var5.e) {
                    yp4Var5.e = true;
                    if (yp4Var5.b.k.M()) {
                        ir7.h(yp4Var5.b, "ROLLBACK TRANSACTION");
                    }
                }
                az0 az0Var5 = yp4Var5.b;
                az0Var5.m = null;
                az0Var5.n = null;
                qp4Var.e(az0Var5);
                throw th6;
            } catch (Throwable th7) {
                oh8.a(th, th7);
                throw th6;
            }
        }
    }

    public ty0(eh0 eh0Var) {
        this.m = new pc2((byte) 19);
        this.n = new ThreadLocal();
        zs8 zs8Var = un1.l;
        this.p = mg8.d(30, yn1.SECONDS);
        qp4 qp4Var = new qp4(1, new s6(eh0Var, (byte) 17));
        this.k = qp4Var;
        this.l = qp4Var;
    }
}
