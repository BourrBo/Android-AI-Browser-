package com.aibrowser.runtime;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zi4 implements uf6, vy4 {
    public final o82 a;
    public final va5 b;
    public final AtomicInteger c;
    public tf6 d;

    public zi4(o82 o82Var, va5 va5Var) {
        va5Var.getClass();
        this.a = o82Var;
        this.b = va5Var;
        this.c = new AtomicInteger(0);
    }

    @Override // com.aibrowser.runtime.uf6
    public final Boolean a(g11 g11Var) {
        return Boolean.valueOf(this.d != null || this.b.M());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.rp4
    public final Object b(String str, k82 k82Var, h11 h11Var) {
        xi4 xi4Var;
        if (h11Var instanceof xi4) {
            xi4Var = (xi4) h11Var;
            int i = xi4Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                xi4Var.o = i - Integer.MIN_VALUE;
            } else {
                xi4Var = new xi4(this, h11Var);
            }
        } else {
            xi4Var = new xi4(this, h11Var);
        }
        Object objA = xi4Var.m;
        int i2 = xi4Var.o;
        Object obj = e31.k;
        if (i2 == 0) {
            et2.M(objA);
            xi4Var.k = str;
            xi4Var.l = k82Var;
            xi4Var.o = 1;
            objA = a(xi4Var);
            if (objA != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objA);
                return objA;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        k82Var = xi4Var.l;
        str = xi4Var.k;
        et2.M(objA);
        if (((Boolean) objA).booleanValue()) {
            yi4 yi4Var = new yi4(this, str, k82Var, null);
            xi4Var.k = null;
            xi4Var.l = null;
            xi4Var.o = 2;
            Object objInvoke = this.a.invoke(yi4Var, xi4Var);
            return objInvoke == obj ? obj : objInvoke;
        }
        ab5 ab5VarD0 = this.b.d0(str);
        try {
            Object objA2 = k82Var.A(ab5VarD0);
            a98.a(ab5VarD0, null);
            return objA2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }

    @Override // com.aibrowser.runtime.vy4
    public final va5 c() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.uf6
    public final Object d(tf6 tf6Var, o82 o82Var, x26 x26Var) {
        return this.a.invoke(new wb(this, tf6Var, o82Var, null, (byte) 1), x26Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(tf6 tf6Var, o82 o82Var, h11 h11Var) {
        wi4 wi4Var;
        if (h11Var instanceof wi4) {
            wi4Var = (wi4) h11Var;
            int i = wi4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wi4Var.n = i - Integer.MIN_VALUE;
            } else {
                wi4Var = new wi4(this, h11Var);
            }
        } else {
            wi4Var = new wi4(this, h11Var);
        }
        Object objInvoke = wi4Var.l;
        int i2 = wi4Var.n;
        AtomicInteger atomicInteger = this.c;
        boolean z = true;
        va5 va5Var = this.b;
        try {
            if (i2 == 0) {
                et2.M(objInvoke);
                int iOrdinal = tf6Var.ordinal();
                if (iOrdinal == 0) {
                    ir7.h(va5Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    ir7.h(va5Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        bv1.p();
                        return null;
                    }
                    ir7.h(va5Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = tf6Var;
                }
                Object vi4Var = new vi4(this, (byte) 0);
                wi4Var.k = true;
                wi4Var.n = 1;
                objInvoke = o82Var.invoke(vi4Var, wi4Var);
                Object obj = e31.k;
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = wi4Var.k;
                et2.M(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (z) {
                ir7.h(va5Var, "END TRANSACTION");
                return objInvoke;
            }
            ir7.h(va5Var, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    ir7.h(va5Var, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    oh8.a(th, e);
                }
                throw th2;
            }
        }
    }
}
