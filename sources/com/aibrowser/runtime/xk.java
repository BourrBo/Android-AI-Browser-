package com.aibrowser.runtime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xk implements t43 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final Object m;
    public Object n;

    public xk(qv2 qv2Var, m mVar) {
        this.k = (byte) 2;
        this.m = qv2Var;
        this.n = mVar;
        this.l = qv2Var.d || mVar.A(fs2.a) == s45.IGNORE;
    }

    public void a(y28 y28Var) {
        synchronized (this.m) {
            try {
                ArrayDeque arrayDeque = (ArrayDeque) this.n;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.n = arrayDeque;
                }
                arrayDeque.add(y28Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(pt8 pt8Var) {
        y28 y28Var;
        synchronized (this.m) {
            if (((ArrayDeque) this.n) != null && !this.l) {
                this.l = true;
                while (true) {
                    synchronized (this.m) {
                        try {
                            y28Var = (y28) ((ArrayDeque) this.n).poll();
                            if (y28Var == null) {
                                this.l = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    y28Var.a(pt8Var);
                }
            }
        }
    }

    public byte[] c() {
        vj8 vj8Var = vj8.A;
        lc lcVar = (lc) this.m;
        ((oe8) this.n).h = false;
        oe8 oe8Var = (oe8) this.n;
        oe8Var.f = Boolean.FALSE;
        lcVar.k = new pr8(oe8Var);
        try {
            zs8.V0();
            mn8 mn8Var = new mn8(lcVar);
            yq7 yq7Var = new yq7((byte) 0);
            vj8Var.n(yq7Var);
            HashMap map = new HashMap(yq7Var.b);
            HashMap map2 = new HashMap(yq7Var.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                qq7 qq7Var = new qq7(byteArrayOutputStream, map, map2);
                r14 r14Var = (r14) map.get(mn8.class);
                if (r14Var == null) {
                    throw new er1("No encoder for ".concat(String.valueOf(mn8.class)));
                }
                r14Var.a(mn8Var, qq7Var);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // com.aibrowser.runtime.t43
    public boolean f0(zi6 zi6Var, zi6 zi6Var2) {
        boolean z = this.l;
        ak0 ak0Var = (ak0) this.m;
        ak0 ak0Var2 = (ak0) this.n;
        byte b = 1;
        if (zi6Var.equals(zi6Var2)) {
            return true;
        }
        pq0 pq0VarA = zi6Var.A();
        pq0 pq0VarA2 = zi6Var2.A();
        if ((pq0VarA instanceof tj6) && (pq0VarA2 instanceof tj6)) {
            return vj8.q.m((tj6) pq0VarA, (tj6) pq0VarA2, z, new i30(ak0Var, ak0Var2, b));
        }
        return false;
    }

    public String toString() {
        switch (this.k) {
            case 2:
                return "JavaTypeEnhancementState(jsr305=" + ((qv2) this.m) + ')';
            default:
                return super.toString();
        }
    }

    public xk(ak0 ak0Var, ak0 ak0Var2, boolean z) {
        this.k = (byte) 1;
        this.l = z;
        this.m = ak0Var;
        this.n = ak0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xk(lc lcVar, int i) {
        this.k = (byte) 4;
        this.n = new oe8();
        this.m = lcVar;
        zs8.V0();
        this.l = i;
    }

    public xk() {
        this.k = (byte) 3;
        this.m = new Object();
    }

    public xk(o62 o62Var, String str, eh0 eh0Var) {
        this.k = (byte) 0;
        this.m = str;
        this.n = eh0Var;
    }
}
