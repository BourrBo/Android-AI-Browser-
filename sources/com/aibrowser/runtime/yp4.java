package com.aibrowser.runtime;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp4 implements uf6, vy4 {
    public final pc2 a;
    public final az0 b;
    public final boolean c;
    public final uw d;
    public volatile boolean e;

    public yp4(pc2 pc2Var, az0 az0Var, boolean z) {
        pc2Var.getClass();
        this.a = pc2Var;
        this.b = az0Var;
        this.c = z;
        this.d = new uw();
    }

    @Override // com.aibrowser.runtime.uf6
    public final Boolean a(g11 g11Var) {
        if (this.e) {
            ir7.i(21, "Connection is recycled");
            throw null;
        }
        py0 py0Var = (py0) g11Var.getContext().b0(this.a);
        if (py0Var != null && py0Var.l == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.k.M());
        }
        ir7.i(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.rp4
    public final Object b(String str, k82 k82Var, h11 h11Var) {
        xp4 xp4Var;
        az0 az0Var;
        if (h11Var instanceof xp4) {
            xp4Var = (xp4) h11Var;
            int i = xp4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                xp4Var.p = i - Integer.MIN_VALUE;
            } else {
                xp4Var = new xp4(this, h11Var);
            }
        } else {
            xp4Var = new xp4(this, h11Var);
        }
        Object obj = xp4Var.n;
        e31 e31Var = e31.k;
        int i2 = xp4Var.p;
        if (i2 == 0) {
            et2.M(obj);
            if (this.e) {
                ir7.i(21, "Connection is recycled");
                throw null;
            }
            py0 py0Var = (py0) xp4Var.getContext().b0(this.a);
            if (py0Var == null || py0Var.l != this) {
                ir7.i(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            az0Var = this.b;
            xp4Var.k = str;
            xp4Var.l = k82Var;
            xp4Var.m = az0Var;
            xp4Var.p = 1;
            if (az0Var.l.a(xp4Var) == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            az0 az0Var2 = xp4Var.m;
            k82Var = xp4Var.l;
            String str2 = xp4Var.k;
            et2.M(obj);
            az0Var = az0Var2;
            str = str2;
        }
        try {
            sp4 sp4Var = new sp4(this, this.b.d0(str));
            try {
                Object objA = k82Var.A(sp4Var);
                a98.a(sp4Var, null);
                az0Var.b(null);
                return objA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a98.a(sp4Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            az0Var.b(null);
            throw th3;
        }
    }

    @Override // com.aibrowser.runtime.vy4
    public final va5 c() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.uf6
    public final Object d(tf6 tf6Var, o82 o82Var, x26 x26Var) {
        if (this.e) {
            ir7.i(21, "Connection is recycled");
            throw null;
        }
        py0 py0Var = (py0) x26Var.getContext().b0(this.a);
        if (py0Var != null && py0Var.l == this) {
            return g(tf6Var, o82Var, x26Var);
        }
        ir7.i(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(tf6 tf6Var, h11 h11Var) {
        up4 up4Var;
        az0 az0Var;
        uw uwVar = this.d;
        if (h11Var instanceof up4) {
            up4Var = (up4) h11Var;
            int i = up4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                up4Var.o = i - Integer.MIN_VALUE;
            } else {
                up4Var = new up4(this, h11Var);
            }
        } else {
            up4Var = new up4(this, h11Var);
        }
        Object obj = up4Var.m;
        int i2 = up4Var.o;
        az0 az0Var2 = this.b;
        if (i2 == 0) {
            et2.M(obj);
            up4Var.k = tf6Var;
            up4Var.l = az0Var2;
            up4Var.o = 1;
            Object objA = az0Var2.l.a(up4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            az0Var = az0Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            az0 az0Var3 = up4Var.l;
            tf6 tf6Var2 = up4Var.k;
            et2.M(obj);
            az0Var = az0Var3;
            tf6Var = tf6Var2;
        }
        try {
            int i3 = uwVar.m;
            if (uwVar.isEmpty()) {
                int iOrdinal = tf6Var.ordinal();
                if (iOrdinal == 0) {
                    ir7.h(az0Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    ir7.h(az0Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new lu0();
                    }
                    ir7.h(az0Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                ir7.h(az0Var2, "SAVEPOINT '" + i3 + '\'');
            }
            uwVar.addLast(new tp4(i3));
            nm6 nm6Var = nm6.a;
            az0Var.b(null);
            return nm6Var;
        } catch (Throwable th) {
            az0Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, h11 h11Var) {
        vp4 vp4Var;
        az0 az0Var;
        uw uwVar = this.d;
        if (h11Var instanceof vp4) {
            vp4Var = (vp4) h11Var;
            int i = vp4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vp4Var.o = i - Integer.MIN_VALUE;
            } else {
                vp4Var = new vp4(this, h11Var);
            }
        } else {
            vp4Var = new vp4(this, h11Var);
        }
        Object obj = vp4Var.m;
        int i2 = vp4Var.o;
        az0 az0Var2 = this.b;
        if (i2 == 0) {
            et2.M(obj);
            vp4Var.l = az0Var2;
            vp4Var.k = z;
            vp4Var.o = 1;
            Object objA = az0Var2.l.a(vp4Var);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            az0Var = az0Var2;
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = vp4Var.k;
            az0Var = vp4Var.l;
            et2.M(obj);
        }
        try {
            if (uwVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            tp4 tp4Var = (tp4) ns0.v0(uwVar);
            if (z) {
                tp4Var.getClass();
                if (uwVar.isEmpty()) {
                    ir7.h(az0Var2, "END TRANSACTION");
                } else {
                    ir7.h(az0Var2, "RELEASE SAVEPOINT '" + tp4Var.a + '\'');
                }
            } else if (uwVar.isEmpty()) {
                ir7.h(az0Var2, "ROLLBACK TRANSACTION");
            } else {
                ir7.h(az0Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + tp4Var.a + '\'');
            }
            nm6 nm6Var = nm6.a;
            az0Var.b(null);
            return nm6Var;
        } catch (Throwable th) {
            az0Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    public final Object g(tf6 tf6Var, o82 o82Var, h11 h11Var) throws Throwable {
        wp4 wp4Var;
        SQLException e;
        Throwable th;
        if (h11Var instanceof wp4) {
            wp4Var = (wp4) h11Var;
            int i = wp4Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                wp4Var.p = i - Integer.MIN_VALUE;
            } else {
                wp4Var = new wp4(this, h11Var);
            }
        } else {
            wp4Var = new wp4(this, h11Var);
        }
        Object objInvoke = wp4Var.n;
        int i2 = wp4Var.p;
        boolean z = true;
        e31 e31Var = e31.k;
        try {
            if (i2 == 0) {
                et2.M(objInvoke);
                if (tf6Var == null) {
                    tf6Var = tf6.k;
                }
                wp4Var.k = o82Var;
                wp4Var.p = 1;
                if (e(tf6Var, wp4Var) != e31Var) {
                }
                return e31Var;
            }
            if (i2 == 1) {
                o82Var = (o82) wp4Var.k;
                et2.M(objInvoke);
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj = wp4Var.k;
                        et2.M(objInvoke);
                        return obj;
                    }
                    if (i2 != 5) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = wp4Var.l;
                    th = (Throwable) wp4Var.k;
                    try {
                        et2.M(objInvoke);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        oh8.a(th, e);
                        throw th;
                    }
                }
                z = wp4Var.m;
                et2.M(objInvoke);
            }
            wp4Var.k = objInvoke;
            wp4Var.p = 3;
            this = f(z, wp4Var);
            if (this != e31Var) {
                return e31Var;
            }
            return objInvoke;
            vi4 vi4Var = new vi4(this, (byte) 1);
            wp4Var.k = null;
            wp4Var.m = true;
            wp4Var.p = 2;
            objInvoke = o82Var.invoke(vi4Var, wp4Var);
            if (objInvoke != e31Var) {
                wp4Var.k = objInvoke;
                wp4Var.p = 3;
                this = f(z, wp4Var);
                if (this != e31Var) {
                    return objInvoke;
                }
            }
            return e31Var;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    wp4Var.k = th;
                    wp4Var.l = th3;
                    wp4Var.p = 5;
                    if (this.f(false, wp4Var) != e31Var) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    oh8.a(th, e);
                    throw th;
                }
            }
        }
    }
}
