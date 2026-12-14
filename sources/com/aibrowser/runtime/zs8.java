package com.aibrowser.runtime;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class zs8 implements b70, m11, xr5, vt1, rn4, pu1, oq0, co3, a20, s01, mn {
    public static zs8 l;
    public static rq2 q;
    public final /* synthetic */ byte k;
    public static final zs8 m = new zs8((byte) 1);
    public static final zs8 n = new zs8((byte) 2);
    public static final zs8 o = new zs8((byte) 4);
    public static final zs8 p = new zs8((byte) 5);
    public static final zs8 r = new zs8((byte) 6);
    public static final /* synthetic */ zs8 s = new zs8((byte) 7);
    public static final zs8 t = new zs8((byte) 8);
    public static final zs8 u = new zs8((byte) 9);
    public static final zs8 v = new zs8((byte) 10);
    public static final zs8 w = new zs8((byte) 13);

    public /* synthetic */ zs8(byte b) {
        this.k = b;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static rs2 B0(zr5 zr5Var, a2 a2Var, int i, yi6 yi6Var, boolean z, boolean z2) {
        uq3 uq3VarC;
        Boolean bool;
        zi6 zi6VarO0;
        Boolean bool2;
        oa oaVar;
        jy5 jy5VarJ;
        ?? r3 = 0;
        yi6 yi6Var2 = yi6.m;
        boolean z3 = yi6Var != yi6Var2;
        boolean z4 = (z2 && z) ? false : true;
        Object obj = null;
        if (!z3 && zr5Var.m0().isEmpty()) {
            return new rs2(null, 1, false);
        }
        pq0 pq0VarA = zr5Var.o0().A();
        if (pq0VarA == null) {
            return new rs2(null, 1, false);
        }
        us2 us2Var = (us2) a2Var.A(Integer.valueOf(i));
        yn ynVar = ij6.a;
        if (yi6Var == yi6Var2 || !(pq0VarA instanceof uq3)) {
            uq3VarC = null;
        } else if (us2Var.b == xs3.k && yi6Var == yi6.k) {
            uq3 uq3Var = (uq3) pq0VarA;
            String str = os2.a;
            d62 d62VarF = rf1.f(uq3Var);
            HashMap map = os2.j;
            if (map.containsKey(d62VarF)) {
                c62 c62Var = (c62) map.get(rf1.f(uq3Var));
                if (c62Var == null) {
                    lw.v("Given class ", uq3Var, " is not a mutable collection");
                    return null;
                }
                uq3VarC = tf1.e(uq3Var).j(c62Var);
            } else if (us2Var.b == xs3.l) {
                uq3VarC = null;
            } else {
                uq3VarC = null;
            }
        } else if (us2Var.b == xs3.l || yi6Var != yi6.l) {
            uq3VarC = null;
        } else {
            uq3 uq3Var2 = (uq3) pq0VarA;
            String str2 = os2.a;
            if (os2.k.containsKey(rf1.f(uq3Var2))) {
                uq3VarC = pc2.c(uq3Var2);
            } else {
                uq3VarC = null;
            }
        }
        if (yi6Var == yi6Var2) {
            bool = null;
        } else {
            e14 e14Var = us2Var.a;
            int i2 = e14Var == null ? -1 : hj6.a[e14Var.ordinal()];
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else if (i2 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (uq3VarC == null || (zi6VarO0 = uq3VarC.m()) == null) {
            zi6VarO0 = zr5Var.o0();
        }
        int i3 = i + 1;
        List listM0 = zr5Var.m0();
        List listG = zi6VarO0.g();
        listG.getClass();
        Iterator it = listM0.iterator();
        Iterator it2 = listG.iterator();
        ArrayList arrayList = new ArrayList(Math.min(js0.p0(listM0, 10), js0.p0(listG, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            tj6 tj6Var = (tj6) it2.next();
            zj6 zj6Var = (zj6) next;
            if (z4) {
                bool2 = bool;
                if (!zj6Var.c()) {
                    oaVar = E0(zj6Var.b().r0(), a2Var, i3, z2);
                } else if (((us2) a2Var.A(Integer.valueOf(i3))).a == e14.k) {
                    pn6 pn6VarR0 = zj6Var.b().r0();
                    oaVar = new oa(yo8.a(dj8.a(pn6VarR0).s0(r3), dj8.b(pn6VarR0).s0(true)), 1, (byte) 6);
                } else {
                    oaVar = new oa(null, 1, (byte) 6);
                }
            } else {
                bool2 = bool;
                oaVar = new oa(obj, r3, (byte) 6);
            }
            i3 += oaVar.l;
            s43 s43Var = (s43) oaVar.m;
            if (s43Var != null) {
                yp6 yp6VarA = zj6Var.a();
                yp6VarA.getClass();
                jy5VarJ = u98.c(s43Var, yp6VarA, tj6Var);
            } else if (uq3VarC == null || zj6Var.c()) {
                jy5VarJ = uq3VarC != null ? lk6.j(tj6Var) : null;
            } else {
                s43 s43VarB = zj6Var.b();
                s43VarB.getClass();
                yp6 yp6VarA2 = zj6Var.a();
                yp6VarA2.getClass();
                jy5VarJ = u98.c(s43VarB, yp6VarA2, tj6Var);
            }
            arrayList.add(jy5VarJ);
            bool = bool2;
            r3 = 0;
            obj = null;
        }
        Boolean bool3 = bool;
        int i4 = i3 - i;
        if (uq3VarC == null && bool3 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((zj6) it3.next()) == null);
            }
            return new rs2(null, i4, false);
        }
        wn annotations = zr5Var.getAnnotations();
        yn ynVar2 = ij6.b;
        if (uq3VarC == null) {
            ynVar2 = null;
        }
        yn ynVar3 = ij6.a;
        if (bool3 == null) {
            ynVar3 = null;
        }
        ArrayList arrayListI0 = ix.I0(new wn[]{annotations, ynVar2, ynVar3});
        int size = arrayListI0.size();
        if (size == 0) {
            lw.r("At least one Annotations object expected");
            return null;
        }
        ui6 ui6VarB = d98.b(size != 1 ? new yn(is0.j1(arrayListI0), (byte) 1) : (wn) is0.Z0(arrayListI0));
        List listM1 = zr5Var.m0();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listM1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(js0.p0(arrayList, 10), js0.p0(listM1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            zj6 zj6Var2 = (zj6) it5.next();
            zj6 zj6Var3 = (zj6) next2;
            if (zj6Var3 != null) {
                zj6Var2 = zj6Var3;
            }
            arrayList2.add(zj6Var2);
        }
        zr5 zr5VarC = yo8.c(ui6VarB, zi6VarO0, arrayList2, bool3 != null ? bool3.booleanValue() : zr5Var.p0());
        if (us2Var.c) {
            zr5VarC = new q04(zr5VarC);
        }
        return new rs2(zr5VarC, i4, bool3 != null && us2Var.d);
    }

    public static oa E0(pn6 pn6Var, a2 a2Var, int i, boolean z) {
        pn6 pn6VarA;
        zr5 zr5Var;
        Object objD = null;
        if (zo8.a(pn6Var)) {
            return new oa(null, 1, (byte) 6);
        }
        if (!(pn6Var instanceof k02)) {
            if (!(pn6Var instanceof zr5)) {
                bv1.p();
                return null;
            }
            rs2 rs2VarB0 = B0((zr5) pn6Var, a2Var, i, yi6.m, false, z);
            boolean z2 = rs2VarB0.c;
            pn6 pn6VarD = rs2VarB0.a;
            if (z2) {
                pn6VarD = v98.d(pn6Var, pn6VarD);
            }
            return new oa(pn6VarD, rs2VarB0.b, (byte) 6);
        }
        boolean z3 = pn6Var instanceof yy4;
        k02 k02Var = (k02) pn6Var;
        zr5 zr5Var2 = k02Var.m;
        zr5 zr5Var3 = k02Var.l;
        rs2 rs2VarB1 = B0(zr5Var3, a2Var, i, yi6.k, z3, z);
        rs2 rs2VarB2 = B0(k02Var.m, a2Var, i, yi6.l, z3, z);
        zr5 zr5Var4 = rs2VarB2.a;
        zr5 zr5Var5 = rs2VarB1.a;
        if (zr5Var5 != null || zr5Var4 != null) {
            if (rs2VarB1.c || rs2VarB2.c) {
                if (zr5Var4 != null) {
                    if (zr5Var5 == null) {
                        zr5Var5 = zr5Var4;
                    }
                    pn6VarA = yo8.a(zr5Var5, zr5Var4);
                } else {
                    zr5Var5.getClass();
                    pn6VarA = zr5Var5;
                }
                objD = v98.d(pn6Var, pn6VarA);
            } else if (z3) {
                zr5 zr5Var6 = zr5Var5;
                if (zr5Var5 == null) {
                }
                if (zr5Var4 != null) {
                    zr5Var6 = zr5Var3;
                    zr5Var2 = zr5Var4;
                }
                zr5Var6 = zr5Var3;
                objD = new yy4(zr5Var6, zr5Var2);
            } else {
                if (zr5Var5 == null) {
                }
                if (zr5Var4 != null) {
                    zr5Var = zr5Var3;
                    zr5Var2 = zr5Var4;
                }
                zr5Var = zr5Var3;
                objD = yo8.a(zr5Var, zr5Var2);
            }
        }
        return new oa(objD, rs2VarB1.b, (byte) 6);
    }

    public static pj4 F0(String str) {
        str.getClass();
        xf0 xf0Var = c.a;
        id0 id0Var = new id0();
        id0Var.q0(str);
        return c.d(id0Var, false);
    }

    public static pj4 G0(File file) {
        String str = pj4.l;
        String string = file.toString();
        string.getClass();
        return F0(string);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    public static boolean H0(String str) {
        Object a65Var;
        String host;
        try {
            a65Var = new URI(str);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        URI uri = (URI) a65Var;
        if (q06.V(uri != null ? uri.getScheme() : null, "http", true)) {
            host = uri != null ? uri.getHost() : null;
            if (host == null && !j06.o0(host)) {
                return true;
            }
        } else {
            if (q06.V(uri != null ? uri.getScheme() : null, "https", true)) {
                if (uri != null) {
                }
                if (host == null) {
                }
            }
        }
        return false;
    }

    public static boolean I0(String str) {
        str.getClass();
        String string = j06.K0(str).toString();
        return (string.length() <= 0 || string.equalsIgnoreCase("about:blank") || H0(string) || L0(string)) ? false : true;
    }

    public static boolean J0(String str) {
        Object a65Var;
        if (str.equals("about:blank")) {
            return true;
        }
        try {
            a65Var = new URI(str).getScheme();
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        String str2 = (String) a65Var;
        return q06.V(str2, "http", true) || q06.V(str2, "https", true);
    }

    public static boolean L0(String str) {
        if (j06.g0(str, ' ')) {
            return false;
        }
        return j06.g0(str, '.') || q06.c0(str, "localhost", true);
    }

    public static int O0() {
        int i = hf1.d;
        hf1.d = i << 1;
        return i;
    }

    public static String P0(String str, kg5 kg5Var, String str2) {
        str.getClass();
        kg5Var.getClass();
        String string = j06.K0(str).toString();
        if (string.length() == 0 || string.equalsIgnoreCase("about:blank")) {
            return "about:blank";
        }
        if (H0(string)) {
            return string;
        }
        return L0(string) ? "https://".concat(string) : kg5Var.a(string, str2);
    }

    public static aa0 S0(String str, kg5 kg5Var, String str2) {
        str.getClass();
        kg5Var.getClass();
        String string = j06.K0(str).toString();
        boolean zI0 = I0(string);
        kg5 kg5Var2 = kg5.o;
        if (zI0 && kg5Var == kg5Var2) {
            kg5.n.getClass();
            if (wz7.h(str2) != null) {
                return new y90(string);
            }
        }
        return (I0(string) && kg5Var == kg5Var2) ? new z90(kg5.r.a(string, null)) : new z90(P0(string, kg5Var, str2));
    }

    public static ue4 T0() {
        return new ue4(16.0f, 4.0f, 16.0f, 0.0f);
    }

    public static g50 U0(long j) {
        return new g50(j, 5);
    }

    public static synchronized void V0() {
        if (l == null) {
            l = new zs8((byte) 0);
        }
    }

    public static byte[] f0(char[] cArr, byte[] bArr, int i) {
        cArr.getClass();
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, 256);
        try {
            byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
            encoded.getClass();
            return encoded;
        } finally {
            pBEKeySpec.clearPassword();
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ g98 A(d75 d75Var) {
        return xc8.U(this, d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ si6 A0(d75 d75Var) {
        return xc8.c(d75Var);
    }

    @Override // com.aibrowser.runtime.pu1
    public void B(ck0 ck0Var) {
        throw new IllegalStateException("Cannot infer visibility for " + ck0Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ Collection C(d75 d75Var) {
        return xc8.R(this, d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean C0(w43 w43Var) {
        w43Var.getClass();
        return w43Var instanceof q04;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ mk6 D(vj6 vj6Var) {
        return xc8.t(vj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ n02 D0(w43 w43Var) {
        return xc8.f(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ void E(d75 d75Var) {
        xc8.M(d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 F(w43 w43Var) {
        zr5 zr5VarN;
        w43Var.getClass();
        k02 k02VarF = xc8.f(w43Var);
        if (k02VarF != null && (zr5VarN = xc8.N(k02VarF)) != null) {
            return zr5VarN;
        }
        zr5 zr5VarG = xc8.g(w43Var);
        zr5VarG.getClass();
        return zr5VarG;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean G(d75 d75Var) {
        return xc8.D(xc8.X(d75Var));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean H(aj6 aj6Var) {
        return xc8.x(aj6Var);
    }

    @Override // com.aibrowser.runtime.vt1
    public Boolean I() {
        return Boolean.TRUE;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ void J(d75 d75Var) {
        xc8.L(d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ em0 K(bs5 bs5Var) {
        return xc8.d(this, bs5Var);
    }

    public ArrayList K0(Member member) throws IllegalAccessException, InvocationTargetException {
        Method method;
        rq2 rq2Var;
        member.getClass();
        rq2 rq2Var2 = q;
        if (rq2Var2 == null) {
            synchronized (this) {
                rq2Var2 = q;
                if (rq2Var2 == null) {
                    Class<?> cls = member.getClass();
                    try {
                        rq2Var = new rq2(cls.getMethod("getParameters", null), p15.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        rq2Var = new rq2(null, null);
                    }
                    q = rq2Var;
                    rq2Var2 = rq2Var;
                }
            }
        }
        Method method2 = rq2Var2.a;
        if (method2 == null || (method = rq2Var2.b) == null) {
            return null;
        }
        Object objInvoke = method2.invoke(member, null);
        objInvoke.getClass();
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = method.invoke(obj, null);
            objInvoke2.getClass();
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 L(w43 w43Var) {
        zr5 zr5VarY;
        w43Var.getClass();
        k02 k02VarF = xc8.f(w43Var);
        if (k02VarF != null && (zr5VarY = xc8.Y(k02VarF)) != null) {
            return zr5VarY;
        }
        zr5 zr5VarG = xc8.g(w43Var);
        zr5VarG.getClass();
        return zr5VarG;
    }

    @Override // com.aibrowser.runtime.co3
    public boolean M(gn3 gn3Var) {
        return false;
    }

    public w43 M0(w43 w43Var) {
        zr5 zr5VarA0;
        w43Var.getClass();
        zr5 zr5VarG = xc8.g(w43Var);
        return (zr5VarG == null || (zr5VarA0 = xc8.a0(zr5VarG, true)) == null) ? w43Var : zr5VarA0;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ ti6 N(w43 w43Var) {
        return xc8.h(w43Var);
    }

    public xi6 N0() {
        return vc8.a(false, this, null, 24);
    }

    @Override // com.aibrowser.runtime.hk6
    public o82 O() {
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean P(d75 d75Var) {
        d75Var.getClass();
        return xc8.e(d75Var) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean Q(aj6 aj6Var) {
        return xc8.D(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ w43 R(em0 em0Var) {
        return xc8.O(em0Var);
    }

    public bs5 R0(d75 d75Var) {
        zr5 zr5Var;
        dc1 dc1VarE = xc8.e(d75Var);
        return (dc1VarE == null || (zr5Var = dc1VarE.l) == null) ? (bs5) d75Var : zr5Var;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean S(aj6 aj6Var, aj6 aj6Var2) {
        return xc8.a(aj6Var, aj6Var2);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ vj6 T(aj6 aj6Var, int i) {
        return xc8.n(aj6Var, i);
    }

    public List U(Executor executor) {
        return Collections.singletonList(new da1(executor));
    }

    @Override // com.aibrowser.runtime.hk6
    public em0 V(d75 d75Var) {
        return xc8.d(this, R0(d75Var));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ ti6 W(dm0 dm0Var) {
        return xc8.S(dm0Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public int X(si6 si6Var) {
        si6Var.getClass();
        if (si6Var instanceof d75) {
            return xc8.b((w43) si6Var);
        }
        if (si6Var instanceof jw) {
            return ((jw) si6Var).size();
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(si6Var);
        b35.f(sb, f35.a.b(si6Var.getClass()));
        return 0;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean Y(aj6 aj6Var) {
        return xc8.G(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ tl0 Z(em0 em0Var) {
        return xc8.j(em0Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean a0(d75 d75Var) {
        d75Var.getClass();
        return xc8.y(xc8.X(d75Var));
    }

    @Override // com.aibrowser.runtime.b70
    public Rect b(Activity activity) throws Exception {
        a70 a70Var = b70.a;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            a70Var.getClass();
            Log.w(a70.b, e);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof NoSuchFieldException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof InstantiationException)) {
                    throw e2;
                }
                a70Var.getClass();
                Log.w(a70.b, e2);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) throws ProtocolException {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                oz4 oz4Var = kd1Var.b;
                long jB = kd1Var.b();
                if (1 <= jB && jB < 9) {
                    long jD = oz4Var.d();
                    while (kd1Var.a() < kd1Var.c) {
                        jD = (jD << 8) + ((long) (oz4Var.d() & 255));
                    }
                    return Long.valueOf(jD);
                }
                throw new ProtocolException("unexpected length: " + kd1Var.b() + " at " + kd1Var);
            default:
                kd1Var.getClass();
                return kd1Var.d();
        }
    }

    @Override // com.aibrowser.runtime.s01
    public long c(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
            int i = fd5.a;
            return jFloatToRawIntBits;
        }
        float fA = nd8.a(j, j2);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        int i2 = fd5.a;
        return jFloatToRawIntBits2;
    }

    public List c0() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ int d(w43 w43Var) {
        return xc8.b(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean d0(w43 w43Var) {
        return xc8.F(w43Var);
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        ((v55) obj).close();
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ Collection e0(aj6 aj6Var) {
        return xc8.V(aj6Var);
    }

    @Override // com.aibrowser.runtime.oq0
    public y23 f() {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ d75 g(d75 d75Var) {
        return xc8.a0(d75Var, false);
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 g0(ArrayList arrayList) {
        zr5 zr5Var;
        int size = arrayList.size();
        if (size == 0) {
            lw.r("Expected some types");
            return null;
        }
        if (size == 1) {
            return (pn6) is0.Y0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            pn6 pn6Var = (pn6) it.next();
            z = z || zo8.a(pn6Var);
            if (pn6Var instanceof zr5) {
                zr5Var = (zr5) pn6Var;
            } else {
                if (!(pn6Var instanceof k02)) {
                    bv1.p();
                    return null;
                }
                zr5Var = ((k02) pn6Var).l;
                z2 = true;
            }
            arrayList2.add(zr5Var);
        }
        if (z) {
            return xu1.c(vu1.H, arrayList.toString());
        }
        oj6 oj6Var = oj6.a;
        if (!z2) {
            return oj6Var.b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(dj8.b((pn6) it2.next()));
        }
        return yo8.a(oj6Var.b(arrayList2), oj6Var.b(arrayList3));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ d75 h(n02 n02Var) {
        return xc8.N(n02Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ dm0 h0(em0 em0Var) {
        return xc8.W(em0Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ d75 i(n02 n02Var) {
        return xc8.Y(n02Var);
    }

    @Override // com.aibrowser.runtime.pu1
    public void i0(uq3 uq3Var, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + uq3Var.getName() + ", unresolved classes " + arrayList);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean j(d75 d75Var) {
        zr5 zr5VarG = xc8.g(d75Var);
        return (zr5VarG != null ? xc8.d(this, R0(zr5VarG)) : null) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ int j0(aj6 aj6Var) {
        return xc8.Q(aj6Var);
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        switch (this.k) {
            case xb8.e /* 15 */:
                long jLongValue = ((Number) obj).longValue();
                ld1Var.getClass();
                vd0 vd0VarM = ld1Var.m();
                int iNumberOfLeadingZeros = ((((65 - (jLongValue < 0 ? Long.numberOfLeadingZeros(~jLongValue) : Long.numberOfLeadingZeros(jLongValue))) + 7) / 8) - 1) * 8;
                int iJ = vp2.j(iNumberOfLeadingZeros, 0, -8);
                if (iJ <= iNumberOfLeadingZeros) {
                    while (true) {
                        vd0VarM.writeByte((int) (jLongValue >> iNumberOfLeadingZeros));
                        if (iNumberOfLeadingZeros != iJ) {
                            iNumberOfLeadingZeros -= 8;
                        }
                    }
                }
                break;
            default:
                String str = (String) obj;
                ld1Var.getClass();
                str.getClass();
                ld1Var.m().A(str);
                break;
        }
    }

    public void l(br1 br1Var) {
        br1Var.a(jc8.class, jx7.a);
        br1Var.a(nj8.class, o58.a);
        br1Var.a(mc8.class, mx7.a);
        br1Var.a(uc8.class, sx7.a);
        br1Var.a(oc8.class, px7.a);
        br1Var.a(rc8.class, vx7.a);
        br1Var.a(c98.class, eu7.a);
        br1Var.a(z88.class, bu7.a);
        br1Var.a(sa8.class, zv7.a);
        br1Var.a(wi8.class, k48.a);
        br1Var.a(w88.class, yt7.a);
        br1Var.a(q88.class, rt7.a);
        br1Var.a(bf8.class, i08.a);
        br1Var.a(kl8.class, iv7.a);
        br1Var.a(ga8.class, qv7.a);
        br1Var.a(aa8.class, fv7.a);
        br1Var.a(ef8.class, l08.a);
        br1Var.a(pi8.class, b48.a);
        br1Var.a(ri8.class, e48.a);
        br1Var.a(mi8.class, y38.a);
        br1Var.a(gd8.class, ny7.a);
        br1Var.a(il8.class, vr7.a);
        br1Var.a(jd8.class, qy7.a);
        br1Var.a(cg8.class, j18.a);
        br1Var.a(lg8.class, s18.a);
        br1Var.a(ig8.class, p18.a);
        br1Var.a(fg8.class, m18.a);
        br1Var.a(lh8.class, t28.a);
        br1Var.a(oh8.class, w28.a);
        br1Var.a(sh8.class, e38.a);
        br1Var.a(qh8.class, b38.a);
        br1Var.a(dd8.class, ky7.a);
        br1Var.a(xh8.class, h38.a);
        br1Var.a(zh8.class, k38.a);
        br1Var.a(ci8.class, m38.a);
        br1Var.a(ei8.class, p38.a);
        br1Var.a(ji8.class, s38.a);
        br1Var.a(gi8.class, v38.a);
        br1Var.a(jh8.class, h28.a);
        br1Var.a(eb8.class, ow7.a);
        br1Var.a(dh8.class, n28.a);
        br1Var.a(ah8.class, k28.a);
        br1Var.a(gh8.class, q28.a);
        br1Var.a(ui8.class, h48.a);
        br1Var.a(bk8.class, h68.a);
        br1Var.a(k78.class, ks7.a);
        br1Var.a(e78.class, es7.a);
        br1Var.a(b78.class, bs7.a);
        br1Var.a(h78.class, hs7.a);
        br1Var.a(p78.class, qs7.a);
        br1Var.a(m78.class, ns7.a);
        br1Var.a(r78.class, ts7.a);
        br1Var.a(u78.class, ws7.a);
        br1Var.a(oz6.class, zs7.a);
        br1Var.a(z78.class, ct7.a);
        br1Var.a(c88.class, ft7.a);
        br1Var.a(tn7.class, jr7.a);
        br1Var.a(yn7.class, pr7.a);
        br1Var.a(wn7.class, mr7.a);
        br1Var.a(ya8.class, iw7.a);
        br1Var.a(f98.class, hu7.a);
        br1Var.a(uk7.class, co7.a);
        br1Var.a(rk7.class, ho7.a);
        br1Var.a(u98.class, zu7.a);
        br1Var.a(zk7.class, jo7.a);
        br1Var.a(xk7.class, lo7.a);
        br1Var.a(gm7.class, op7.a);
        br1Var.a(em7.class, qp7.a);
        br1Var.a(el7.class, oo7.a);
        br1Var.a(bl7.class, ro7.a);
        br1Var.a(wm7.class, bq7.a);
        br1Var.a(tm7.class, dq7.a);
        br1Var.a(en7.class, mq7.a);
        br1Var.a(cn7.class, oq7.a);
        br1Var.a(rn7.class, dr7.a);
        br1Var.a(pn7.class, gr7.a);
        br1Var.a(jn7.class, rq7.a);
        br1Var.a(gn7.class, wq7.a);
        br1Var.a(nn7.class, zq7.a);
        br1Var.a(ln7.class, br7.a);
        br1Var.a(yk8.class, t48.a);
        br1Var.a(dk8.class, ku7.a);
        br1Var.a(sk8.class, hy7.a);
        br1Var.a(qk8.class, ey7.a);
        br1Var.a(mk8.class, lv7.a);
        br1Var.a(wk8.class, q48.a);
        br1Var.a(uk8.class, n48.a);
        br1Var.a(al8.class, w48.a);
        br1Var.a(ok8.class, cw7.a);
        br1Var.a(gl8.class, n68.a);
        br1Var.a(el8.class, q68.a);
        br1Var.a(cl8.class, k68.a);
        br1Var.a(yi8.class, z48.a);
        br1Var.a(va8.class, fw7.a);
        br1Var.a(hb8.class, rw7.a);
        br1Var.a(y68.class, yr7.a);
        br1Var.a(ja8.class, sv7.a);
        br1Var.a(bb8.class, lw7.a);
        br1Var.a(x98.class, cv7.a);
        br1Var.a(l98.class, qu7.a);
        br1Var.a(o98.class, tu7.a);
        br1Var.a(i98.class, nu7.a);
        br1Var.a(r98.class, wu7.a);
        br1Var.a(ad8.class, by7.a);
        br1Var.a(xc8.class, yx7.a);
        br1Var.a(ok7.class, ao7.a);
        br1Var.a(uj8.class, x58.a);
        br1Var.a(zj8.class, e68.a);
        br1Var.a(xj8.class, b68.a);
        br1Var.a(v68.class, sr7.a);
        br1Var.a(n88.class, ot7.a);
        br1Var.a(k88.class, lt7.a);
        br1Var.a(f88.class, it7.a);
        br1Var.a(qe8.class, zz7.a);
        br1Var.a(ye8.class, f08.a);
        br1Var.a(se8.class, c08.a);
        br1Var.a(cm7.class, jp7.a);
        br1Var.a(am7.class, mp7.a);
        br1Var.a(hf8.class, o08.a);
        br1Var.a(qf8.class, x08.a);
        br1Var.a(kf8.class, r08.a);
        br1Var.a(nf8.class, u08.a);
        br1Var.a(lm7.class, sp7.a);
        br1Var.a(im7.class, up7.a);
        br1Var.a(ij8.class, l58.a);
        br1Var.a(fj8.class, i58.a);
        br1Var.a(pj8.class, r58.a);
        br1Var.a(rj8.class, u58.a);
        br1Var.a(og8.class, v18.a);
        br1Var.a(xg8.class, e28.a);
        br1Var.a(rg8.class, y18.a);
        br1Var.a(ug8.class, b28.a);
        br1Var.a(pa8.class, xv7.a);
        br1Var.a(an7.class, gq7.a);
        br1Var.a(ym7.class, jq7.a);
        br1Var.a(ma8.class, uv7.a);
        br1Var.a(da8.class, ov7.a);
        br1Var.a(tf8.class, a18.a);
        br1Var.a(zf8.class, g18.a);
        br1Var.a(wf8.class, d18.a);
        br1Var.a(qm7.class, wp7.a);
        br1Var.a(nm7.class, zp7.a);
        br1Var.a(vd8.class, cz7.a);
        br1Var.a(yd8.class, fz7.a);
        br1Var.a(be8.class, iz7.a);
        br1Var.a(nl7.class, zo7.a);
        br1Var.a(kl7.class, cp7.a);
        br1Var.a(md8.class, ty7.a);
        br1Var.a(pd8.class, wy7.a);
        br1Var.a(sd8.class, zy7.a);
        br1Var.a(il7.class, uo7.a);
        br1Var.a(gl7.class, xo7.a);
        br1Var.a(ee8.class, lz7.a);
        br1Var.a(he8.class, oz7.a);
        br1Var.a(ke8.class, rz7.a);
        br1Var.a(ne8.class, uz7.a);
        br1Var.a(yl7.class, fp7.a);
        br1Var.a(ql7.class, hp7.a);
        br1Var.a(dj8.class, c58.a);
        br1Var.a(bj8.class, f58.a);
        br1Var.a(kb8.class, xw7.a);
        br1Var.a(qb8.class, dx7.a);
        br1Var.a(nb8.class, ax7.a);
        br1Var.a(tb8.class, gx7.a);
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 l0(w43 w43Var) {
        return xc8.P(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public void m(w43 w43Var) {
        w43Var.getClass();
        xc8.f(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean m0(w43 w43Var) {
        return xc8.B(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean n(d75 d75Var) {
        d75Var.getClass();
        return xc8.G(s0(d75Var)) && !xc8.H(d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean n0(d75 d75Var, d75 d75Var2) {
        return xc8.w(d75Var, d75Var2);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean o(w43 w43Var) {
        w43Var.getClass();
        return !qp2.o(xc8.X(F(w43Var)), xc8.X(L(w43Var)));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ ti6 o0(w43 w43Var, int i) {
        return xc8.l(w43Var, i);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ w43 p(w43 w43Var) {
        return xc8.Z(this, w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ w43 p0(ti6 ti6Var) {
        return xc8.q(this, ti6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean q(vj6 vj6Var, aj6 aj6Var) {
        return xc8.v(vj6Var, aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean q0(w43 w43Var) {
        w43Var.getClass();
        zr5 zr5VarG = xc8.g(w43Var);
        return (zr5VarG != null ? xc8.e(zr5VarG) : null) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean r(em0 em0Var) {
        return xc8.J(em0Var);
    }

    @Override // com.aibrowser.runtime.oq0
    public /* bridge */ zr5 r0(s43 s43Var) {
        return xc8.g(s43Var);
    }

    @Override // com.aibrowser.runtime.oq0
    public /* bridge */ pn6 s(bs5 bs5Var, bs5 bs5Var2) {
        return xc8.k(this, bs5Var, bs5Var2);
    }

    @Override // com.aibrowser.runtime.hk6
    public aj6 s0(w43 w43Var) {
        w43Var.getClass();
        d75 d75VarG = xc8.g(w43Var);
        if (d75VarG == null) {
            d75VarG = F(w43Var);
        }
        return xc8.X(d75VarG);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean t(aj6 aj6Var) {
        return xc8.y(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean t0(em0 em0Var) {
        return em0Var instanceof yl0;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ aj6 u(d75 d75Var) {
        return xc8.X(d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ d75 u0(w43 w43Var) {
        return xc8.g(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean v(ti6 ti6Var) {
        return xc8.K(ti6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean v0(aj6 aj6Var) {
        return xc8.A(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean w(aj6 aj6Var) {
        return xc8.z(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ mk6 w0(ti6 ti6Var) {
        return xc8.s(ti6Var);
    }

    @Override // com.aibrowser.runtime.rn4
    public boolean x(uq3 uq3Var, ug1 ug1Var) {
        uq3Var.getClass();
        return !ug1Var.getAnnotations().J(sn4.a);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean x0(w43 w43Var) {
        w43Var.getClass();
        return xc8.F(F(w43Var)) != xc8.F(L(w43Var));
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 y(si6 si6Var, int i) {
        si6Var.getClass();
        if (si6Var instanceof bs5) {
            return xc8.l((w43) si6Var, i);
        }
        if (si6Var instanceof jw) {
            E e = ((jw) si6Var).get(i);
            e.getClass();
            return (ti6) e;
        }
        StringBuilder sb = new StringBuilder("unknown type argument list type: ");
        sb.append(si6Var);
        b35.f(sb, f35.a.b(si6Var.getClass()));
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ d75 y0(d75 d75Var) {
        return xc8.i(d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean z(aj6 aj6Var) {
        return xc8.E(aj6Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 z0(d75 d75Var, int i) {
        if (i < 0 || i >= xc8.b(d75Var)) {
            return null;
        }
        return xc8.l(d75Var, i);
    }

    @Override // com.aibrowser.runtime.oq0, com.aibrowser.runtime.hk6
    public /* bridge */ zr5 h(n02 n02Var) {
        return xc8.N(n02Var);
    }

    @Override // com.aibrowser.runtime.oq0, com.aibrowser.runtime.hk6
    public /* bridge */ zr5 i(n02 n02Var) {
        return xc8.Y(n02Var);
    }

    @Override // com.aibrowser.runtime.oq0, com.aibrowser.runtime.hk6
    public /* bridge */ zr5 g(d75 d75Var) {
        return xc8.a0(d75Var, true);
    }

    @Override // com.aibrowser.runtime.xr5
    public void lock() {
    }

    @Override // com.aibrowser.runtime.xr5
    public void unlock() {
    }

    @Override // com.aibrowser.runtime.co3
    public void a(gn3 gn3Var, boolean z) {
    }

    @Override // com.aibrowser.runtime.hk6
    public void k0(d75 d75Var, aj6 aj6Var) {
    }
}
