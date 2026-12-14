package com.aibrowser.runtime;

import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a2 implements k82 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;

    public /* synthetic */ a2(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:185:0x0431  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        pq0 pq0VarA;
        us2 us2Var;
        InputConnection inputConnection;
        Class<?> cls;
        fr2 fr2VarV;
        Class<?> cls2;
        String str;
        boolean z = true;
        switch (this.k) {
            case 0:
                qr5 qr5Var = (qr5) this.l;
                o oVar = (o) qr5Var.d;
                c2 c2Var = (c2) this.m;
                obj.getClass();
                w43 w43Var = c2Var.a;
                jn jnVar = (jn) obj;
                if (jnVar instanceof j83) {
                    Object obj2 = oVar.l;
                    if (!((j83) jnVar).g && ((on) qr5Var.e) != on.TYPE_PARAMETER_BOUNDS) {
                        if (w43Var != null) {
                            cv3 cv3Var = y23.e;
                            pq0VarA = ((s43) w43Var).o0().A();
                            if (pq0VarA != null || y23.s(pq0VarA) == null) {
                                z = false;
                            } else {
                                Object obj3 = oVar.l;
                                LinkedHashMap linkedHashMap = qn.c;
                                Object objC = qn.c(jnVar, dy5.t);
                                if (objC == null) {
                                    z = false;
                                } else {
                                    ArrayList arrayListA = qn.a(objC, false);
                                    if (arrayListA.isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator it = arrayListA.iterator();
                                        while (it.hasNext()) {
                                            if (qp2.o((String) it.next(), "TYPE")) {
                                                Object obj4 = oVar.l;
                                            }
                                        }
                                        z = false;
                                    }
                                }
                            }
                        } else {
                            z = false;
                        }
                    }
                } else if (w43Var != null) {
                    cv3 cv3Var2 = y23.e;
                    pq0VarA = ((s43) w43Var).o0().A();
                    if (pq0VarA != null) {
                        z = false;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                gj6 gj6Var = (gj6) this.l;
                us2[] us2VarArr = (us2[]) this.m;
                int iIntValue = ((Number) obj).intValue();
                if (gj6Var == null || (us2Var = (us2) gj6Var.a.get(Integer.valueOf(iIntValue))) == null) {
                    return (iIntValue < 0 || iIntValue >= us2VarArr.length) ? us2.f : us2VarArr[iIntValue];
                }
                return us2Var;
            case 2:
                hm2 hm2Var = (hm2) this.l;
                synchronized (hm2Var.c) {
                    try {
                        hm2Var.e = true;
                        nu3 nu3Var = hm2Var.d;
                        Object[] objArr = nu3Var.k;
                        int i = nu3Var.m;
                        for (int i2 = 0; i2 < i; i2++) {
                            g14 g14Var = (g14) ((xt6) objArr[i2]).get();
                            if (g14Var != null && (inputConnection = g14Var.b) != null) {
                                inputConnection.closeConnection();
                                g14Var.b = null;
                            }
                        }
                        hm2Var.d.g();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hb6 hb6Var = ((lh) this.m).l;
                hb6Var.b.set(null);
                hb6Var.a.f();
                return nm6.a;
            case 3:
                ((Choreographer) ((tj) this.l).l).removeFrameCallback((sj) this.m);
                return nm6.a;
            case 4:
                KeyEvent keyEvent = ((o03) obj).a;
                ku3 ku3Var = (ku3) this.m;
                if (!((ff6) this.l).b()) {
                    ku3Var.setValue(Boolean.FALSE);
                }
                return Boolean.FALSE;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                o oVar2 = (o) this.l;
                hg1 hg1Var = (hg1) this.m;
                xf1 xf1Var = hg1Var.v;
                cv3 cv3Var3 = (cv3) obj;
                cv3Var3.getClass();
                uv4 uv4Var = (uv4) ((LinkedHashMap) oVar2.l).get(cv3Var3);
                if (uv4Var != null) {
                    return zt1.B0(xf1Var.a.a, hg1Var, cv3Var3, (ai3) oVar2.n, new yf1(xf1Var.a.a, new h2((byte) 8, hg1Var, uv4Var, false)), qw5.h);
                }
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((o82) this.l).invoke(((r90) this.m).a, bool);
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                i53 i53Var = (i53) this.l;
                Object obj5 = i53Var.b;
                jl0 jl0Var = (jl0) this.m;
                synchronized (obj5) {
                    ((ArrayList) i53Var.c).remove(jl0Var);
                }
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                q83 q83Var = (q83) this.l;
                o oVar3 = (o) this.m;
                cv3 cv3Var4 = (cv3) obj;
                cv3Var4.getClass();
                ai3 ai3Var = q83Var.r;
                uq3 uq3Var = q83Var.n;
                if (!((Set) ai3Var.a()).contains(cv3Var4)) {
                    if (!((Set) q83Var.s.a()).contains(cv3Var4)) {
                        g25 g25Var = (g25) ((Map) q83Var.t.a()).get(cv3Var4);
                        if (g25Var == null) {
                            return null;
                        }
                        ci3 ci3Var = ((is2) oVar3.l).a;
                        return zt1.B0(ci3Var, q83Var.n, cv3Var4, new ai3(ci3Var, new o83(q83Var, (byte) 2)), kp8.a(oVar3, g25Var), qe0.v(g25Var));
                    }
                    df3 df3VarF = qp2.F();
                    uq3Var.getClass();
                    oVar3.getClass();
                    df3 df3VarT = qp2.t(df3VarF);
                    int iA = df3VarT.a();
                    if (iA == 0) {
                        return null;
                    }
                    if (iA == 1) {
                        return (uq3) is0.Z0(df3VarT);
                    }
                    zu3.g("Multiple classes with same name are generated: ", df3VarT);
                    return null;
                }
                ln3 ln3Var = ((is2) oVar3.l).b;
                aq0 aq0VarF = tf1.f(uq3Var);
                aq0VarF.getClass();
                aq0 aq0VarD = aq0VarF.d(cv3Var4);
                c62 c62Var = aq0VarD.a;
                String strZ = q06.Z(aq0VarD.b.a.a, '.', '$');
                if (!c62Var.a.c()) {
                    strZ = c62Var.a.a + '.' + strZ;
                }
                try {
                    cls = Class.forName(strZ, false, (ClassLoader) ln3Var.l);
                    break;
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                a25 a25Var = cls != null ? new a25(cls) : null;
                if (a25Var != null) {
                    return new m83(oVar3, uq3Var, a25Var, null);
                }
                return null;
            case lo8.a /* 9 */:
                ur5 ur5Var = (ur5) this.l;
                q83 q83Var2 = (q83) this.m;
                cv3 cv3Var5 = (cv3) obj;
                cv3Var5.getClass();
                return qp2.o(ur5Var.getName(), cv3Var5) ? qp2.V(ur5Var) : is0.T0(q83Var2.N(cv3Var5), q83Var2.O(cv3Var5));
            case lo8.b /* 10 */:
                y83 y83Var = (y83) this.l;
                o oVar4 = y83Var.b;
                o oVar5 = (o) this.m;
                u83 u83Var = (u83) obj;
                u83Var.getClass();
                s83 s83Var = y83Var.o;
                c62 c62Var2 = s83Var.o;
                cv3 cv3Var6 = u83Var.a;
                c62Var2.getClass();
                d62 d62Var = c62Var2.a;
                cv3Var6.getClass();
                c62 c62Var3 = c62.c;
                d62 d62Var2 = tj8.a(cv3Var6).a;
                d62Var2.c();
                String str2 = d62Var2.a;
                a25 a25Var2 = u83Var.b;
                is2 is2Var = (is2) oVar5.l;
                if (a25Var2 != null) {
                    fr2 fr2Var = is2Var.c;
                    ((is2) oVar4.l).d.c().c.getClass();
                    uo3.g.getClass();
                    c62 c62VarC = a25Var2.c();
                    fr2VarV = (c62VarC == null || (str = c62VarC.a.a) == null) ? null : fr2Var.v(str);
                } else {
                    fr2 fr2Var2 = is2Var.c;
                    ((is2) oVar4.l).d.c().c.getClass();
                    uo3.g.getClass();
                    String strZ2 = q06.Z(str2, '.', '$');
                    if (!d62Var.c()) {
                        strZ2 = c62Var2 + '.' + strZ2;
                    }
                    fr2VarV = fr2Var2.v(strZ2);
                }
                x25 x25Var = fr2VarV != null ? (x25) fr2VarV.l : null;
                aq0 aq0VarA = x25Var != null ? p15.a(x25Var.a) : null;
                if (aq0VarA != null && (aq0VarA.g() || aq0VarA.c)) {
                    return null;
                }
                Object v83Var = w83.a;
                if (x25Var != null) {
                    if (x25Var.b.a == z23.CLASS) {
                        lg1 lg1Var = ((is2) oVar4.l).d;
                        rp0 rp0VarG = lg1Var.g(x25Var);
                        uq3 uq3VarA = rp0VarG == null ? null : lg1Var.c().t.a(p15.a(x25Var.a), rp0VarG);
                        if (uq3VarA != null) {
                            v83Var = new v83(uq3VarA);
                        }
                    } else {
                        v83Var = x83.a;
                    }
                }
                if (v83Var instanceof v83) {
                    return ((v83) v83Var).a;
                }
                if (v83Var instanceof x83) {
                    return null;
                }
                if (!(v83Var instanceof w83)) {
                    bv1.p();
                    return null;
                }
                if (a25Var2 == null) {
                    ln3 ln3Var2 = is2Var.b;
                    String strZ3 = q06.Z(str2, '.', '$');
                    if (!d62Var.c()) {
                        strZ3 = d62Var.a + '.' + strZ3;
                    }
                    try {
                        cls2 = Class.forName(strZ3, false, (ClassLoader) ln3Var2.l);
                    } catch (ClassNotFoundException unused2) {
                        cls2 = null;
                    }
                    a25Var2 = cls2 != null ? new a25(cls2) : null;
                    break;
                }
                c62 c62VarC2 = a25Var2 != null ? a25Var2.c() : null;
                if (c62VarC2 == null || c62VarC2.a.c() || !c62VarC2.b().equals(s83Var.o)) {
                    return null;
                }
                return new m83(oVar5, s83Var, a25Var2, null);
            case 11:
                ck0 ck0Var = (ck0) obj;
                cs8 cs8Var = (cs8) this.l;
                ck0 ck0Var2 = (ck0) this.m;
                ck0Var.getClass();
                cs8Var.b(ck0Var2, ck0Var);
                return nm6.a;
            case lo8.c /* 12 */:
                return ((uc5) this.l).A(((List) this.m).get(((Number) obj).intValue()));
            default:
                ((nu3) ((bg6) this.l).a.i).j((hj) this.m);
                return nm6.a;
        }
    }
}
