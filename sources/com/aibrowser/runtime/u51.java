package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u51 implements kq6 {
    public final Object k;
    public Object l;
    public Object m;
    public Object n;

    public u51(Typeface typeface, so3 so3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.n = typeface;
        this.k = so3Var;
        this.m = new to3(1024);
        int iA = so3Var.a(6);
        if (iA != 0) {
            int i5 = iA + so3Var.k;
            i = ((ByteBuffer) so3Var.n).getInt(((ByteBuffer) so3Var.n).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.l = new char[i * 2];
        int iA2 = so3Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + so3Var.k;
            i2 = ((ByteBuffer) so3Var.n).getInt(((ByteBuffer) so3Var.n).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            rk6 rk6Var = new rk6(this, i7);
            ro3 ro3VarB = rk6Var.b();
            int iA3 = ro3VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) ro3VarB.n).getInt(iA3 + ro3VarB.k) : 0, (char[]) this.l, i7 * 2);
            ro3 ro3VarB2 = rk6Var.b();
            int iA4 = ro3VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + ro3VarB2.k;
                i3 = ((ByteBuffer) ro3VarB2.n).getInt(((ByteBuffer) ro3VarB2.n).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                lw.n("invalid metadata codepoint length");
                throw null;
            }
            to3 to3Var = (to3) this.m;
            ro3 ro3VarB3 = rk6Var.b();
            int iA5 = ro3VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + ro3VarB3.k;
                i4 = ((ByteBuffer) ro3VarB3.n).getInt(((ByteBuffer) ro3VarB3.n).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            to3Var.a(rk6Var, 0, i4 - 1);
        }
    }

    public static void i(u51 u51Var, ix3 ix3Var) {
        u51Var.getClass();
        ix3Var.getClass();
        if (((ut3) u51Var.m).a(ix3Var)) {
            lx3 lx3Var = (lx3) u51Var.l;
            if (ix3Var.e != null) {
                zu3.h("Handler '", ix3Var, "' is already registered with a dispatcher");
                return;
            }
            lx3Var.e.addFirst(ix3Var);
            ix3Var.e = u51Var;
            lx3Var.b();
        }
    }

    @Override // com.aibrowser.runtime.hq6
    public long b(tm tmVar, tm tmVar2, tm tmVar3) {
        int iB = tmVar.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((um) this.k).get(i).b(tmVar.a(i), tmVar2.a(i), tmVar3.a(i)));
        }
        return jMax;
    }

    @Override // com.aibrowser.runtime.hq6
    public tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        tm tmVarC = (tm) this.l;
        if (tmVarC == null) {
            tmVarC = tmVar.c();
            this.l = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar4 = (tm) this.l;
            if (i >= iB) {
                if (tmVar4 != null) {
                    return tmVar4;
                }
                qp2.m0("valueVector");
                throw null;
            }
            if (tmVar4 == null) {
                qp2.m0("valueVector");
                throw null;
            }
            long j2 = j;
            tmVar4.e(i, ((um) this.k).get(i).e(tmVar.a(i), tmVar2.a(i), tmVar3.a(i), j2));
            i++;
            j = j2;
        }
    }

    @Override // com.aibrowser.runtime.hq6
    public tm d(tm tmVar, tm tmVar2, tm tmVar3) {
        tm tmVarC = (tm) this.n;
        if (tmVarC == null) {
            tmVarC = tmVar3.c();
            this.n = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar4 = (tm) this.n;
            if (i >= iB) {
                if (tmVar4 != null) {
                    return tmVar4;
                }
                qp2.m0("endVelocityVector");
                throw null;
            }
            if (tmVar4 == null) {
                qp2.m0("endVelocityVector");
                throw null;
            }
            tmVar4.e(i, ((um) this.k).get(i).d(tmVar.a(i), tmVar2.a(i), tmVar3.a(i)));
            i++;
        }
    }

    public void e(l62 l62Var) {
        if (((ArrayList) this.k).contains(l62Var)) {
            lw.o("Fragment already added: ", l62Var);
            return;
        }
        synchronized (((ArrayList) this.k)) {
            ((ArrayList) this.k).add(l62Var);
        }
        l62Var.u = true;
    }

    @Override // com.aibrowser.runtime.hq6
    public tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        tm tmVarC = (tm) this.m;
        if (tmVarC == null) {
            tmVarC = tmVar3.c();
            this.m = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar4 = (tm) this.m;
            if (i >= iB) {
                if (tmVar4 != null) {
                    return tmVar4;
                }
                qp2.m0("velocityVector");
                throw null;
            }
            if (tmVar4 == null) {
                qp2.m0("velocityVector");
                throw null;
            }
            long j2 = j;
            tmVar4.e(i, ((um) this.k).get(i).c(tmVar.a(i), tmVar2.a(i), tmVar3.a(i), j2));
            i++;
            j = j2;
        }
    }

    public void j(kx3 kx3Var) {
        if (((ut3) this.n).a(kx3Var)) {
            ((lx3) this.l).a(this, kx3Var, -1);
        }
    }

    public void k(v34 v34Var, int i) {
        if (i != 1 && i != 0) {
            lw.e(ps4.h(i, "Unsupported priority value: "));
        } else if (((ut3) this.n).a(v34Var)) {
            ((lx3) this.l).a(this, v34Var, i);
        }
    }

    public void l(String str, String str2) {
        this.n = ps4.m((String) this.n, ((String) this.n).length() == 0 ? "?" : "&", str, "=", str2);
    }

    public void m(kx3 kx3Var, gx3 gx3Var) {
        lx3 lx3Var = (lx3) this.l;
        if (lx3Var.g != 0) {
            return;
        }
        ix3 ix3VarC = lx3Var.c(-1);
        lx3Var.f = ix3VarC;
        lx3Var.g = -1;
        lx3Var.h = kx3Var;
        if (gx3Var != null) {
            if (ix3VarC != null) {
                ix3VarC.d(gx3Var);
            }
            lx3Var.a.j(null, new nx3(gx3Var));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r7 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(com.aibrowser.runtime.h11 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.n
            com.aibrowser.runtime.o61 r0 = (com.aibrowser.runtime.o61) r0
            boolean r1 = r7 instanceof com.aibrowser.runtime.q51
            if (r1 == 0) goto L17
            r1 = r7
            com.aibrowser.runtime.q51 r1 = (com.aibrowser.runtime.q51) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.m = r2
            goto L1c
        L17:
            com.aibrowser.runtime.q51 r1 = new com.aibrowser.runtime.q51
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.k
            int r2 = r1.m
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            com.aibrowser.runtime.et2.M(r7)
            goto L5b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r3
        L33:
            com.aibrowser.runtime.et2.M(r7)
            goto L68
        L37:
            com.aibrowser.runtime.et2.M(r7)
            java.lang.Object r7 = r6.m
            java.util.List r7 = (java.util.List) r7
            com.aibrowser.runtime.e31 r2 = com.aibrowser.runtime.e31.k
            if (r7 == 0) goto L5e
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L49
            goto L5e
        L49:
            com.aibrowser.runtime.js5 r7 = r0.c()
            com.aibrowser.runtime.t51 r5 = new com.aibrowser.runtime.t51
            r5.<init>(r0, r6, r3)
            r1.m = r4
            java.lang.Object r7 = r7.b(r5, r1)
            if (r7 != r2) goto L5b
            goto L67
        L5b:
            com.aibrowser.runtime.e51 r7 = (com.aibrowser.runtime.e51) r7
            goto L6a
        L5e:
            r1.m = r5
            r6 = 0
            java.lang.Object r7 = r0.h(r6, r1)
            if (r7 != r2) goto L68
        L67:
            return r2
        L68:
            com.aibrowser.runtime.e51 r7 = (com.aibrowser.runtime.e51) r7
        L6a:
            com.aibrowser.runtime.p61 r6 = r0.q
            r6.c(r7)
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.u51.n(com.aibrowser.runtime.h11):java.lang.Object");
    }

    public l62 o(String str) {
        h72 h72Var = (h72) ((HashMap) this.l).get(str);
        if (h72Var != null) {
            return h72Var.j();
        }
        return null;
    }

    public l62 p(String str) {
        l62 l62VarH;
        for (h72 h72Var : ((HashMap) this.l).values()) {
            if (h72Var != null && (l62VarH = h72Var.j().h(str)) != null) {
                return l62VarH;
            }
        }
        return null;
    }

    public ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (h72 h72Var : ((HashMap) this.l).values()) {
            if (h72Var != null) {
                arrayList.add(h72Var);
            }
        }
        return arrayList;
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (h72 h72Var : ((HashMap) this.l).values()) {
            if (h72Var != null) {
                arrayList.add(h72Var.j());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List s() {
        ArrayList arrayList;
        if (((ArrayList) this.k).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.k)) {
            arrayList = new ArrayList((ArrayList) this.k);
        }
        return arrayList;
    }

    public gs6 t(gy2 gy2Var, String str) {
        gs6 gs6Var;
        gs6 gs6VarA;
        gy2Var.getClass();
        synchronized (((hq3) this.n)) {
            try {
                gs6Var = (gs6) ((ms6) this.k).a.get(str);
                if (gy2Var.L(gs6Var)) {
                    ks6 ks6Var = (ks6) this.l;
                    if (ks6Var instanceof lc5) {
                        lc5 lc5Var = (lc5) ks6Var;
                        gs6Var.getClass();
                        rd3 rd3Var = lc5Var.d;
                        if (rd3Var != null) {
                            gm2 gm2Var = lc5Var.e;
                            gm2Var.getClass();
                            rp8.a(gs6Var, gm2Var, rd3Var);
                        }
                    }
                    gs6Var.getClass();
                } else {
                    bt3 bt3Var = new bt3((o31) this.m);
                    bt3Var.a.put(qp2.h, str);
                    ks6 ks6Var2 = (ks6) this.l;
                    ks6Var2.getClass();
                    try {
                        try {
                            gs6VarA = ks6Var2.b(gy2Var, bt3Var);
                        } catch (AbstractMethodError unused) {
                            gs6VarA = ks6Var2.c(hw2.m(gy2Var), bt3Var);
                        }
                    } catch (AbstractMethodError unused2) {
                        gs6VarA = ks6Var2.a(hw2.m(gy2Var));
                    }
                    gs6Var = gs6VarA;
                    ms6 ms6Var = (ms6) this.k;
                    ms6Var.getClass();
                    gs6Var.getClass();
                    gs6 gs6Var2 = (gs6) ms6Var.a.put(str, gs6Var);
                    if (gs6Var2 != null) {
                        gs6Var2.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gs6Var;
    }

    public void u(h72 h72Var) {
        l62 l62VarJ = h72Var.j();
        String str = l62VarJ.o;
        HashMap map = (HashMap) this.l;
        if (map.get(str) != null) {
            return;
        }
        map.put(l62VarJ.o, h72Var);
        if (a72.J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + l62VarJ);
        }
    }

    public void v(h72 h72Var) {
        HashMap map = (HashMap) this.l;
        l62 l62VarJ = h72Var.j();
        if (l62VarJ.M) {
            ((d72) this.n).h(l62VarJ);
        }
        if (map.get(l62VarJ.o) == h72Var && ((h72) map.put(l62VarJ.o, null)) != null && a72.J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + l62VarJ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object w(h11 h11Var) throws Throwable {
        pa5 pa5Var;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        du0 du0Var = (du0) this.l;
        if (h11Var instanceof pa5) {
            pa5Var = (pa5) h11Var;
            int i = pa5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pa5Var.n = i - Integer.MIN_VALUE;
            } else {
                pa5Var = new pa5(this, h11Var);
            }
        } else {
            pa5Var = new pa5(this, h11Var);
        }
        Object obj = pa5Var.l;
        int i2 = pa5Var.n;
        nm6 nm6Var = nm6.a;
        Object obj2 = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj);
                if (du0Var.R()) {
                    return nm6Var;
                }
                yu3Var = (bv3) this.k;
                pa5Var.k = yu3Var;
                pa5Var.n = 1;
                if (yu3Var.a(pa5Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = pa5Var.k;
                try {
                    et2.M(obj);
                    du0Var.V(nm6Var);
                    yu3Var2.b(null);
                    return nm6Var;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3 yu3Var3 = pa5Var.k;
            et2.M(obj);
            yu3Var = yu3Var3;
            if (du0Var.R()) {
                yu3Var.b(null);
                return nm6Var;
            }
            pa5Var.k = yu3Var;
            pa5Var.n = 2;
            if (n(pa5Var) != obj2) {
                yu3Var2 = yu3Var;
                du0Var.V(nm6Var);
                yu3Var2.b(null);
                return nm6Var;
            }
            return obj2;
        } catch (Throwable th3) {
            yu3 yu3Var4 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var4;
            yu3Var2.b(null);
            throw th;
        }
    }

    public Bundle x(String str, Bundle bundle) {
        HashMap map = (HashMap) this.m;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    public u51(ms6 ms6Var, ks6 ks6Var, o31 o31Var) {
        ms6Var.getClass();
        ks6Var.getClass();
        o31Var.getClass();
        this.k = ms6Var;
        this.l = ks6Var;
        this.m = o31Var;
        this.n = new hq3((byte) 20);
    }

    public u51() {
        this.k = new ArrayList();
        this.l = new HashMap();
        this.m = new HashMap();
    }

    public u51(zz2 zz2Var) {
        this.m = "";
        this.n = "";
        this.k = zz2Var;
        this.l = zz2Var.d().a();
    }

    public u51(c44 c44Var) {
        this.k = c44Var;
        this.l = new lx3();
        b74.a();
        this.m = b74.a();
        this.n = b74.a();
    }

    public u51(d31 d31Var, b6 b6Var, tv0 tv0Var, gn0 gn0Var) {
        this.k = d31Var;
        this.l = gn0Var;
        byte b = 6;
        this.m = qp2.h(Integer.MAX_VALUE, 6, null);
        this.n = new d45((byte) 6);
        bt2 bt2Var = (bt2) d31Var.w().b0(lr0.G);
        if (bt2Var != null) {
            bt2Var.j(new q20(b6Var, this, tv0Var, b));
        }
    }

    public u51(o61 o61Var, List list) {
        this.n = o61Var;
        this.k = new bv3();
        this.l = qp2.i();
        this.m = is0.j1(list);
    }

    public u51(um umVar) {
        this.k = umVar;
    }

    public u51(u02 u02Var) {
        this(new nv5((Object) u02Var, (byte) 9));
    }
}
