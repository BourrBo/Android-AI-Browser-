package com.aibrowser.runtime;

import android.database.sqlite.SQLiteDatabase;
import android.view.WindowInsetsAnimation;
import java.io.IOException;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import java.time.Clock;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d14 implements c14, gk0, m64, oq0, bm6, e12, xa5, n36 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;

    public d14(h65 h65Var) {
        this.k = (byte) 8;
        h65Var.getClass();
        if (!u16.class.isInterface()) {
            lw.n("API declarations must be interfaces.");
            throw null;
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(u16.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls.getName());
                if (cls != u16.class) {
                    sb.append(" which is an interface of ");
                    sb.append(u16.class.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        this.l = (u16) Proxy.newProxyInstance(u16.class.getClassLoader(), new Class[]{u16.class}, new g65(h65Var));
        this.m = qu2.a(new ov3((byte) 25));
    }

    public static ui6 B0(List list) {
        return list.isEmpty() ? ui6.m : new ui6(list);
    }

    public static byte[] G0(byte[] bArr, int i, int i2) {
        if (i2 == -1) {
            return bArr;
        }
        if (bArr.length == 0 || i2 > bArr.length) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length - i2];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = bArr[i3] & 255;
            int i5 = (i >> 8) ^ i4;
            if (i3 >= i2) {
                bArr2[i3 - i2] = (byte) i5;
            }
            i = 65535 & (((i4 + i) * 52845) + 22719);
        }
        return bArr2;
    }

    public static d14 c1(WindowInsetsAnimation.Bounds bounds) {
        return new d14(bounds);
    }

    public static ArrayList i0(ArrayList arrayList) throws IOException {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size() - 1;
        for (int i = 1; i < size; i++) {
            le6 le6Var = (le6) arrayList.get(i);
            int i2 = le6Var.c;
            if (i2 == 5) {
                arrayList2.add(Float.valueOf(Float.parseFloat(le6Var.a)));
            } else {
                if (i2 != 6) {
                    throw new IOException("Expected INTEGER or REAL but got " + le6Var + " at array position " + i);
                }
                arrayList2.add(Integer.valueOf(le6Var.a()));
            }
        }
        return arrayList2;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ g98 A(d75 d75Var) {
        return xc8.U(this, d75Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ si6 A0(d75 d75Var) {
        return xc8.c(d75Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object E0(bg5 bg5Var, h11 h11Var) {
        t85 t85Var;
        if (h11Var instanceof t85) {
            t85Var = (t85) h11Var;
            int i = t85Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                t85Var.n = i - Integer.MIN_VALUE;
            } else {
                t85Var = new t85(this, h11Var);
            }
        } else {
            t85Var = new t85(this, h11Var);
        }
        Object obj = t85Var.l;
        int i2 = t85Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = t85Var.k;
            et2.M(obj);
            return str;
        }
        et2.M(obj);
        long jMillis = ((Clock) this.m).millis();
        String string = UUID.randomUUID().toString();
        string.getClass();
        ag5 ag5Var = (ag5) this.l;
        cg5 cg5Var = new cg5(string, bg5Var.a, bg5Var.b, is0.L0(is0.c1(bg5Var.c), ",", null, null, null, 62), is0.L0(is0.c1(bg5Var.d), ",", null, null, null, 62), bg5Var.e, false, jMillis, jMillis, jMillis);
        t85Var.k = string;
        t85Var.n = 1;
        Object objC = le8.c(t85Var, new gl1(ag5Var, cg5Var, (byte) 25), ag5Var.a, false, true);
        Object obj2 = e31.k;
        if (objC != obj2) {
            objC = nm6.a;
        }
        return objC == obj2 ? obj2 : string;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object F0(dj5 dj5Var, h11 h11Var) {
        d95 d95Var;
        if (h11Var instanceof d95) {
            d95Var = (d95) h11Var;
            int i = d95Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                d95Var.n = i - Integer.MIN_VALUE;
            } else {
                d95Var = new d95(this, h11Var);
            }
        } else {
            d95Var = new d95(this, h11Var);
        }
        Object obj = d95Var.l;
        int i2 = d95Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = d95Var.k;
            et2.M(obj);
            return str;
        }
        et2.M(obj);
        String string = UUID.randomUUID().toString();
        string.getClass();
        long jMillis = ((Clock) this.m).millis();
        cj5 cj5Var = (cj5) this.l;
        ej5 ej5Var = new ej5(string, dj5Var.a, dj5Var.b, dj5Var.c, dj5Var.d, dj5Var.e, dj5Var.f, jMillis, jMillis);
        d95Var.k = string;
        d95Var.n = 1;
        Object objC = le8.c(d95Var, new ai5(cj5Var, ej5Var, (byte) 2), cj5Var.a, false, true);
        Object obj2 = e31.k;
        if (objC != obj2) {
            objC = nm6.a;
        }
        return objC == obj2 ? obj2 : string;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean G(d75 d75Var) {
        return xc8.D(xc8.X(d75Var));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean H(aj6 aj6Var) {
        return xc8.x(aj6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object H0(String str, h11 h11Var) {
        e45 e45Var;
        Object a65Var;
        String strC;
        Throwable th;
        Charset charsetA;
        if (h11Var instanceof e45) {
            e45Var = (e45) h11Var;
            int i = e45Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                e45Var.n = i - Integer.MIN_VALUE;
            } else {
                e45Var = new e45(this, h11Var);
            }
        } else {
            e45Var = new e45(this, h11Var);
        }
        Object objA = e45Var.l;
        int i2 = e45Var.n;
        lq1 lq1Var = lq1.k;
        try {
            if (i2 == 0) {
                et2.M(objA);
                if (str.length() < 2) {
                    return lq1Var;
                }
                u16 u16Var = (u16) this.l;
                u16Var.getClass();
                e45Var.k = this;
                e45Var.n = 1;
                objA = u16Var.a(str, "list", e45Var);
                e31 e31Var = e31.k;
                if (objA == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = e45Var.k;
                et2.M(objA);
            }
            s55 s55Var = (s55) objA;
            if (s55Var.a.A) {
                v55 v55Var = (v55) s55Var.b;
                if (v55Var != null) {
                    wd0 wd0VarW = v55Var.W();
                    try {
                        im3 im3VarB = v55Var.b();
                        if (im3VarB == null || (charsetA = im3.a(im3VarB)) == null) {
                            charsetA = ho0.a;
                        }
                        strC = wd0VarW.C(mz6.g(wd0VarW, charsetA));
                        try {
                            wd0VarW.close();
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        if (wd0VarW != null) {
                            try {
                                wd0VarW.close();
                            } catch (Throwable th4) {
                                oh8.a(th3, th4);
                            }
                        }
                        th = th3;
                        strC = null;
                    }
                    if (th != null) {
                        throw th;
                    }
                } else {
                    strC = null;
                }
                if (strC == null) {
                    strC = "";
                }
                pt2 pt2VarF = gu2.f(((pu2) this.m).c(strC));
                ArrayList arrayList = new ArrayList();
                Iterator it = pt2VarF.k.iterator();
                while (it.hasNext()) {
                    eu2 eu2Var = (eu2) gu2.g((eu2) it.next()).get("phrase");
                    String strA = eu2Var != null ? gu2.h(eu2Var).a() : null;
                    if (strA != null) {
                        arrayList.add(strA);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!j06.o0((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                a65Var = is0.e1(is0.j1(is0.m1(arrayList2)), 8);
            } else {
                a65Var = lq1Var;
            }
        } catch (Throwable th5) {
            a65Var = new a65(th5);
        }
        return a65Var instanceof a65 ? lq1Var : a65Var;
    }

    public void I0() {
        hi4 hi4Var = (hi4) this.m;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            pc6 pc6Var = (pc6) hi4Var.getValue();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            if (pc6Var != null) {
                d14 d14Var = (d14) this.l;
                cw5 cw5Var = (cw5) d14Var.l;
                cw5 cw5Var2 = (cw5) d14Var.m;
                cw5Var2.clear();
                while (cw5Var2.size() + cw5Var.size() > 99) {
                    ns0.u0(cw5Var);
                }
                cw5Var.add(pc6Var);
            }
            hi4Var.setValue(null);
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ void J(d75 d75Var) {
        xc8.L(d75Var);
    }

    public void J0(String str, String str2, k82 k82Var) {
        LinkedHashMap linkedHashMap = ((ry3) this.m).a;
        or5 or5Var = new or5(this, str, str2);
        k82Var.A(or5Var);
        String str3 = (String) this.l;
        ArrayList arrayList = or5Var.b;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((gh4) it.next()).k);
        }
        String strF = (String) or5Var.c.k;
        strF.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append('(');
        sb.append(is0.L0(arrayList2, "", null, null, hb3.H, 30));
        sb.append(')');
        if (strF.length() > 1) {
            strF = ps4.f(';', hy5.u, strF);
        }
        sb.append(strF);
        String str4 = str3 + '.' + sb.toString();
        gj6 gj6Var = (gj6) or5Var.c.l;
        ArrayList arrayList3 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((gj6) ((gh4) it2.next()).l);
        }
        linkedHashMap.put(str4, new as4(gj6Var, arrayList3, or5Var.a));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ em0 K(bs5 bs5Var) {
        return xc8.d(this, bs5Var);
    }

    public pn6 K0(qs2 qs2Var) {
        pn6 pn6VarK;
        zr5 zr5Var = qs2Var.f;
        return (zr5Var == null || (pn6VarK = u98.k(zr5Var)) == null) ? (tu1) ((o36) this.l).getValue() : pn6VarK;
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

    public s43 L0(tj6 tj6Var, qs2 qs2Var) {
        tj6Var.getClass();
        qs2Var.getClass();
        return (s43) ((xh3) this.m).A(new yj6(tj6Var, qs2Var));
    }

    @Override // com.aibrowser.runtime.bm6
    public void M() {
        mf4.b((mf4) this.m);
    }

    public int M0(String str) {
        int andIncrement;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.l;
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    andIncrement = num2.intValue();
                } else {
                    andIncrement = ((AtomicInteger) this.m).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return andIncrement;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ ti6 N(w43 w43Var) {
        return xc8.h(w43Var);
    }

    public bs5 N0(d75 d75Var) {
        zr5 zr5Var;
        dc1 dc1VarE = xc8.e(d75Var);
        return (dc1VarE == null || (zr5Var = dc1VarE.l) == null) ? (bs5) d75Var : zr5Var;
    }

    @Override // com.aibrowser.runtime.hk6
    public o82 O() {
        return null;
    }

    public ni6 O0(byte[] bArr, byte[] bArr2) throws IOException {
        byte[] bArrG0;
        le6 le6Var;
        ni6 ni6Var;
        char c;
        char c2;
        this.m = new ni6();
        try {
            P0(bArr);
            if (bArr2.length > 0) {
                int i = 4;
                int i2 = 13;
                if (bArr2.length < 4) {
                    bArrG0 = G0(bArr2, 55665, 4);
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= 4) {
                        int i4 = 0;
                        for (byte b : bArr2) {
                            if (Character.digit((char) b, 16) != -1) {
                                i4++;
                            }
                        }
                        byte[] bArr3 = new byte[i4 / 2];
                        int i5 = -1;
                        int i6 = 0;
                        for (byte b2 : bArr2) {
                            int iDigit = Character.digit((char) b2, 16);
                            if (iDigit != -1) {
                                if (i5 == -1) {
                                    i5 = iDigit;
                                } else {
                                    bArr3[i6] = (byte) ((i5 * 16) + iDigit);
                                    i5 = -1;
                                    i6++;
                                }
                            }
                        }
                        bArrG0 = G0(bArr3, 55665, 4);
                        break;
                    }
                    byte b3 = bArr2[i3];
                    if (b3 != 10 && b3 != 13 && b3 != 32 && b3 != 9 && Character.digit((char) b3, 16) == -1) {
                        bArrG0 = G0(bArr2, 55665, 4);
                        break;
                    }
                    i3++;
                }
                yf yfVar = new yf(bArrG0);
                this.l = yfVar;
                Object obj = yfVar.n;
                while (true) {
                    le6Var = (le6) obj;
                    if (le6Var == null || hy5.l.equals(le6Var.a)) {
                        break;
                    }
                    ((yf) this.l).k();
                    obj = ((yf) this.l).n;
                }
                ni6 ni6Var2 = null;
                if (le6Var == null) {
                    lw.u("/Private token not found");
                    return null;
                }
                R0(4, hy5.l);
                int i7 = 6;
                int iA = Q0(6).a();
                R0(3, "dict");
                T0("dup");
                R0(3, "begin");
                int iA2 = 4;
                int i8 = 0;
                while (i8 < iA && ((yf) this.l).l(i)) {
                    String str = Q0(i).a;
                    if ("Subrs".equals(str)) {
                        int iA3 = Q0(i7).a();
                        for (int i9 = 0; i9 < iA3; i9++) {
                            ((ni6) this.m).p.add(ni6Var2);
                        }
                        R0(3, "array");
                        int i10 = 0;
                        while (i10 < iA3) {
                            yf yfVar2 = (yf) this.l;
                            if (((le6) yfVar2.n) == null || !yfVar2.l(3) || !((le6) ((yf) this.l).n).a.equals("dup")) {
                                break;
                            }
                            R0(3, "dup");
                            le6 le6VarQ0 = Q0(i7);
                            Q0(i7);
                            le6 le6VarQ1 = Q0(i2);
                            int iA4 = le6VarQ0.a();
                            ni6 ni6Var3 = ni6Var2;
                            if (iA4 < ((ni6) this.m).p.size()) {
                                ((ni6) this.m).p.set(iA4, G0(le6VarQ1.b, 4330, iA2));
                            }
                            V0();
                            i10++;
                            ni6Var2 = ni6Var3;
                        }
                        ni6Var = ni6Var2;
                        S0();
                    } else {
                        ni6Var = ni6Var2;
                        if ("OtherSubrs".equals(str)) {
                            yf yfVar3 = (yf) this.l;
                            if (((le6) yfVar3.n) == null) {
                                lw.u("Missing start token of OtherSubrs procedure");
                                return ni6Var;
                            }
                            if (yfVar3.l(7)) {
                                X0();
                                S0();
                            } else {
                                int iA5 = Q0(i7).a();
                                R0(3, "array");
                                for (int i11 = 0; i11 < iA5; i11++) {
                                    R0(3, "dup");
                                    Q0(i7);
                                    X0();
                                    V0();
                                }
                                S0();
                            }
                        } else {
                            if ("lenIV".equals(str)) {
                                ArrayList arrayListX0 = X0();
                                S0();
                                iA2 = ((le6) arrayListX0.get(0)).a();
                            } else if ("ND".equals(str)) {
                                c = '\t';
                                Q0(9);
                                T0("noaccess");
                                R0(3, "def");
                                Q0(10);
                                T0("executeonly");
                                T0("readonly");
                                R0(3, "def");
                                c2 = '\n';
                            } else {
                                c = '\t';
                                c2 = '\n';
                                if ("NP".equals(str)) {
                                    Q0(9);
                                    T0("noaccess");
                                    Q0(3);
                                    Q0(10);
                                    T0("executeonly");
                                    T0("readonly");
                                    R0(3, "def");
                                } else if ("RD".equals(str)) {
                                    Q0(9);
                                    U0();
                                    T0("bind");
                                    T0("executeonly");
                                    T0("readonly");
                                    R0(3, "def");
                                } else {
                                    ArrayList arrayListX1 = X0();
                                    S0();
                                    if (str.equals("BlueValues")) {
                                        ni6 ni6Var4 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var4.getClass();
                                    } else if (str.equals("OtherBlues")) {
                                        ni6 ni6Var5 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var5.getClass();
                                    } else if (str.equals("FamilyBlues")) {
                                        ni6 ni6Var6 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var6.getClass();
                                    } else if (str.equals("FamilyOtherBlues")) {
                                        ni6 ni6Var7 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var7.getClass();
                                    } else if (str.equals("BlueScale")) {
                                        ni6 ni6Var8 = (ni6) this.m;
                                        Float.parseFloat(((le6) arrayListX1.get(0)).a);
                                        ni6Var8.getClass();
                                    } else if (str.equals("BlueShift")) {
                                        ni6 ni6Var9 = (ni6) this.m;
                                        ((le6) arrayListX1.get(0)).a();
                                        ni6Var9.getClass();
                                    } else if (str.equals("BlueFuzz")) {
                                        ni6 ni6Var10 = (ni6) this.m;
                                        ((le6) arrayListX1.get(0)).a();
                                        ni6Var10.getClass();
                                    } else if (str.equals("StdHW")) {
                                        ni6 ni6Var11 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var11.getClass();
                                    } else if (str.equals("StdVW")) {
                                        ni6 ni6Var12 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var12.getClass();
                                    } else if (str.equals("StemSnapH")) {
                                        ni6 ni6Var13 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var13.getClass();
                                    } else if (str.equals("StemSnapV")) {
                                        ni6 ni6Var14 = (ni6) this.m;
                                        i0(arrayListX1);
                                        ni6Var14.getClass();
                                    } else if (str.equals("ForceBold")) {
                                        ni6 ni6Var15 = (ni6) this.m;
                                        ((le6) arrayListX1.get(0)).a.equals("true");
                                        ni6Var15.getClass();
                                    } else if (str.equals("LanguageGroup")) {
                                        ni6 ni6Var16 = (ni6) this.m;
                                        ((le6) arrayListX1.get(0)).a();
                                        ni6Var16.getClass();
                                    }
                                }
                            }
                            i8++;
                            ni6Var2 = ni6Var;
                            i7 = 6;
                            i = 4;
                            i2 = 13;
                        }
                    }
                    c = '\t';
                    c2 = '\n';
                    i8++;
                    ni6Var2 = ni6Var;
                    i7 = 6;
                    i = 4;
                    i2 = 13;
                }
                while (true) {
                    if (((yf) this.l).l(4) && ((le6) ((yf) this.l).n).a.equals("CharStrings")) {
                        break;
                    }
                    ((yf) this.l).k();
                }
                R0(4, "CharStrings");
                int iA6 = Q0(6).a();
                R0(3, "dict");
                R0(3, "dup");
                R0(3, "begin");
                for (int i12 = 0; i12 < iA6; i12++) {
                    yf yfVar4 = (yf) this.l;
                    if (((le6) yfVar4.n) == null || (yfVar4.l(3) && ((le6) ((yf) this.l).n).a.equals("end"))) {
                        break;
                    }
                    String str2 = Q0(4).a;
                    Q0(6);
                    ((ni6) this.m).q.put(str2, G0(Q0(13).b, 4330, iA2));
                    S0();
                }
                R0(3, "end");
            }
            return (ni6) this.m;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean P(d75 d75Var) {
        d75Var.getClass();
        return xc8.e(d75Var) != null;
    }

    public void P0(byte[] bArr) throws IOException {
        le6 le6Var;
        if (bArr.length == 0) {
            lw.u("ASCII segment of type 1 font is empty");
            return;
        }
        if (bArr.length < 2 || !(bArr[0] == 37 || bArr[1] == 33)) {
            lw.u("Invalid start of ASCII segment of type 1 font");
            return;
        }
        yf yfVar = new yf(bArr);
        this.l = yfVar;
        if ("FontDirectory".equals(((le6) yfVar.n).a)) {
            R0(3, "FontDirectory");
            Q0(4);
            R0(3, "known");
            Q0(9);
            U0();
            Q0(9);
            U0();
            R0(3, "ifelse");
        }
        int iA = Q0(6).a();
        R0(3, "dict");
        T0("dup");
        R0(3, "begin");
        for (int i = 0; i < iA && (le6Var = (le6) ((yf) this.l).n) != null; i++) {
            String str = le6Var.a;
            if (le6Var.c == 3 && (str.equals("currentdict") || str.equals("end"))) {
                break;
            }
            String str2 = Q0(4).a;
            if (str2.equals("FontInfo") || str2.equals("Fontinfo")) {
                for (Map.Entry entry : W0().entrySet()) {
                    String str3 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (str3.equals("version")) {
                        ni6 ni6Var = (ni6) this.m;
                        String str4 = ((le6) list.get(0)).a;
                        ni6Var.getClass();
                    } else if (str3.equals("Notice")) {
                        ni6 ni6Var2 = (ni6) this.m;
                        String str5 = ((le6) list.get(0)).a;
                        ni6Var2.getClass();
                    } else if (str3.equals("FullName")) {
                        ((ni6) this.m).o = ((le6) list.get(0)).a;
                    } else if (str3.equals("FamilyName")) {
                        ni6 ni6Var3 = (ni6) this.m;
                        String str6 = ((le6) list.get(0)).a;
                        ni6Var3.getClass();
                    } else if (str3.equals("Weight")) {
                        ni6 ni6Var4 = (ni6) this.m;
                        String str7 = ((le6) list.get(0)).a;
                        ni6Var4.getClass();
                    } else if (str3.equals("ItalicAngle")) {
                        ni6 ni6Var5 = (ni6) this.m;
                        Float.parseFloat(((le6) list.get(0)).a);
                        ni6Var5.getClass();
                    } else if (str3.equals("isFixedPitch")) {
                        ni6 ni6Var6 = (ni6) this.m;
                        ((le6) list.get(0)).a.equals("true");
                        ni6Var6.getClass();
                    } else if (str3.equals("UnderlinePosition")) {
                        ni6 ni6Var7 = (ni6) this.m;
                        Float.parseFloat(((le6) list.get(0)).a);
                        ni6Var7.getClass();
                    } else if (str3.equals("UnderlineThickness")) {
                        ni6 ni6Var8 = (ni6) this.m;
                        Float.parseFloat(((le6) list.get(0)).a);
                        ni6Var8.getClass();
                    }
                }
            } else if (str2.equals("Metrics")) {
                W0();
            } else if (!str2.equals("Encoding")) {
                ArrayList arrayListX0 = X0();
                S0();
                if (str2.equals("FontName")) {
                    ((ni6) this.m).k = ((le6) arrayListX0.get(0)).a;
                } else if (str2.equals("PaintType")) {
                    ni6 ni6Var9 = (ni6) this.m;
                    ((le6) arrayListX0.get(0)).a();
                    ni6Var9.getClass();
                } else if (str2.equals("FontType")) {
                    ni6 ni6Var10 = (ni6) this.m;
                    ((le6) arrayListX0.get(0)).a();
                    ni6Var10.getClass();
                } else if (str2.equals("FontMatrix")) {
                    ((ni6) this.m).m = i0(arrayListX0);
                } else if (str2.equals("FontBBox")) {
                    ((ni6) this.m).n = i0(arrayListX0);
                } else if (str2.equals("UniqueID")) {
                    ni6 ni6Var11 = (ni6) this.m;
                    ((le6) arrayListX0.get(0)).a();
                    ni6Var11.getClass();
                } else if (str2.equals("StrokeWidth")) {
                    ni6 ni6Var12 = (ni6) this.m;
                    Float.parseFloat(((le6) arrayListX0.get(0)).a);
                    ni6Var12.getClass();
                } else if (str2.equals("FID")) {
                    ni6 ni6Var13 = (ni6) this.m;
                    String str8 = ((le6) arrayListX0.get(0)).a;
                    ni6Var13.getClass();
                }
            } else if (((yf) this.l).l(3)) {
                String str9 = ((yf) this.l).k().a;
                if (!str9.equals("StandardEncoding")) {
                    lw.u("Unknown encoding: ".concat(str9));
                    return;
                } else {
                    ((ni6) this.m).l = ay5.d;
                    T0("readonly");
                    R0(3, "def");
                }
            } else {
                Q0(6).a();
                T0("array");
                while (true) {
                    if (((yf) this.l).l(3) && (((le6) ((yf) this.l).n).a.equals("dup") || ((le6) ((yf) this.l).n).a.equals("readonly") || ((le6) ((yf) this.l).n).a.equals("def"))) {
                        break;
                    } else {
                        ((yf) this.l).k();
                    }
                }
                HashMap map = new HashMap();
                while (((yf) this.l).l(3) && ((le6) ((yf) this.l).n).a.equals("dup")) {
                    R0(3, "dup");
                    int iA2 = Q0(6).a();
                    String str10 = Q0(4).a;
                    R0(3, "put");
                    map.put(Integer.valueOf(iA2), str10);
                }
                ni6 ni6Var14 = (ni6) this.m;
                ee0 ee0Var = new ee0((byte) 3);
                for (Map.Entry entry2 : map.entrySet()) {
                    ee0Var.c(((Integer) entry2.getKey()).intValue(), (String) entry2.getValue());
                }
                ni6Var14.l = ee0Var;
                T0("readonly");
                R0(3, "def");
            }
        }
        T0("currentdict");
        R0(3, "end");
        R0(3, "currentfile");
        R0(3, "eexec");
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean Q(aj6 aj6Var) {
        return xc8.D(aj6Var);
    }

    public le6 Q0(int i) throws IOException {
        le6 le6VarK = ((yf) this.l).k();
        if (le6VarK != null && le6VarK.c == i) {
            return le6VarK;
        }
        StringBuilder sb = new StringBuilder("Found ");
        sb.append(le6VarK);
        String strC = gt2.C(i);
        sb.append(" but expected ");
        sb.append(strC);
        throw new IOException(sb.toString());
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ w43 R(em0 em0Var) {
        return xc8.O(em0Var);
    }

    public void R0(int i, String str) throws IOException {
        le6 le6VarQ0 = Q0(i);
        String str2 = le6VarQ0.a;
        if (str2 == null || !str2.equals(str)) {
            bv1.v("Found ", le6VarQ0, " but expected ", str);
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean S(aj6 aj6Var, aj6 aj6Var2) {
        aj6Var.getClass();
        aj6Var2.getClass();
        if (!(aj6Var instanceof zi6)) {
            lw.n("Failed requirement.");
            return false;
        }
        if (!(aj6Var2 instanceof zi6)) {
            lw.n("Failed requirement.");
            return false;
        }
        if (xc8.a(aj6Var, aj6Var2)) {
            return true;
        }
        zi6 zi6Var = (zi6) aj6Var;
        zi6 zi6Var2 = (zi6) aj6Var2;
        Map map = (Map) this.l;
        if (((t43) this.m).f0(zi6Var, zi6Var2)) {
            return true;
        }
        if (map != null) {
            zi6 zi6Var3 = (zi6) map.get(zi6Var);
            zi6 zi6Var4 = (zi6) map.get(zi6Var2);
            if (zi6Var3 != null && zi6Var3.equals(zi6Var2)) {
                return true;
            }
            if (zi6Var4 != null && zi6Var4.equals(zi6Var)) {
                return true;
            }
        }
        return false;
    }

    public void S0() throws IOException {
        T0("readonly");
        T0("noaccess");
        le6 le6VarQ0 = Q0(3);
        String str = le6VarQ0.a;
        if (str.equals("ND") || str.equals("|-")) {
            return;
        }
        if (str.equals("noaccess")) {
            le6VarQ0 = Q0(3);
        }
        if (le6VarQ0.a.equals("def")) {
            return;
        }
        throw new IOException("Found " + le6VarQ0 + " but expected ND");
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ vj6 T(aj6 aj6Var, int i) {
        return xc8.n(aj6Var, i);
    }

    public le6 T0(String str) {
        if (((yf) this.l).l(3) && ((le6) ((yf) this.l).n).a.equals(str)) {
            return ((yf) this.l).k();
        }
        return null;
    }

    public void U0() throws IOException {
        int i = 1;
        while (true) {
            yf yfVar = (yf) this.l;
            if (((le6) yfVar.n) == null) {
                lw.u("Malformed procedure: missing token");
                return;
            }
            if (yfVar.l(9)) {
                i++;
            }
            if (((yf) this.l).k().c == 10 && (i = i - 1) == 0) {
                T0("executeonly");
                return;
            }
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public em0 V(d75 d75Var) {
        return xc8.d(this, N0(d75Var));
    }

    public void V0() throws IOException {
        T0("readonly");
        le6 le6VarQ0 = Q0(3);
        String str = le6VarQ0.a;
        if (str.equals("NP") || str.equals("|")) {
            return;
        }
        if (str.equals("noaccess")) {
            le6VarQ0 = Q0(3);
        }
        if (le6VarQ0.a.equals("put")) {
            return;
        }
        throw new IOException("Found " + le6VarQ0 + " but expected NP");
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ ti6 W(dm0 dm0Var) {
        return xc8.S(dm0Var);
    }

    public HashMap W0() throws IOException {
        HashMap map = new HashMap();
        int iA = Q0(6).a();
        R0(3, "dict");
        T0("dup");
        R0(3, "begin");
        for (int i = 0; i < iA; i++) {
            yf yfVar = (yf) this.l;
            if (((le6) yfVar.n) == null) {
                break;
            }
            if (yfVar.l(3) && !((le6) ((yf) this.l).n).a.equals("end")) {
                Q0(3);
            }
            yf yfVar2 = (yf) this.l;
            if (((le6) yfVar2.n) == null || (yfVar2.l(3) && ((le6) ((yf) this.l).n).a.equals("end"))) {
                break;
            }
            String str = Q0(4).a;
            ArrayList arrayListX0 = X0();
            S0();
            map.put(str, arrayListX0);
        }
        R0(3, "end");
        T0("readonly");
        R0(3, "def");
        return map;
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

    public ArrayList X0() throws IOException {
        ArrayList arrayList = new ArrayList();
        le6 le6VarK = ((yf) this.l).k();
        if (((le6) ((yf) this.l).n) != null) {
            arrayList.add(le6VarK);
            int i = le6VarK.c;
            int i2 = 1;
            if (i == 7) {
                while (true) {
                    yf yfVar = (yf) this.l;
                    if (((le6) yfVar.n) != null) {
                        if (yfVar.l(7)) {
                            i2++;
                        }
                        le6 le6VarK2 = ((yf) this.l).k();
                        arrayList.add(le6VarK2);
                        if (le6VarK2.c == 8 && (i2 = i2 - 1) == 0) {
                            break;
                        }
                    }
                }
            } else if (i == 9) {
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    yf yfVar2 = (yf) this.l;
                    if (((le6) yfVar2.n) == null) {
                        lw.u("Malformed procedure: missing token");
                        return null;
                    }
                    if (yfVar2.l(9)) {
                        i2++;
                    }
                    le6 le6VarK3 = ((yf) this.l).k();
                    arrayList2.add(le6VarK3);
                    if (le6VarK3.c == 10 && (i2 = i2 - 1) == 0) {
                        le6 le6VarT0 = T0("executeonly");
                        if (le6VarT0 != null) {
                            arrayList2.add(le6VarT0);
                        }
                        arrayList.addAll(arrayList2);
                        break;
                    }
                }
            } else if (i == 11) {
                Q0(12);
                return arrayList;
            }
            le6 le6Var = (le6) ((yf) this.l).n;
            if (le6Var == null) {
                lw.u("Missing start token for the system dictionary");
                return null;
            }
            if ("systemdict".equals(le6Var.a)) {
                R0(3, "systemdict");
                R0(4, "internaldict");
                R0(3, "known");
                Q0(9);
                U0();
                Q0(9);
                U0();
                R0(3, "ifelse");
                Q0(9);
                R0(3, "pop");
                arrayList.clear();
                arrayList.addAll(X0());
                Q0(10);
                R0(3, "if");
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean Y(aj6 aj6Var) {
        return xc8.G(aj6Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    public void Y0(pc6 pc6Var) {
        pc6 pc6Var2;
        pc6 pc6Var3;
        hi4 hi4Var = (hi4) this.m;
        String str = pc6Var.c;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            pc6 pc6Var4 = (pc6) hi4Var.getValue();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            if (pc6Var4 == null) {
                hi4Var.setValue(pc6Var);
                return;
            }
            boolean z = pc6Var4.g;
            String str2 = pc6Var4.b;
            String str3 = pc6Var4.c;
            int i = pc6Var4.a;
            j76 j76Var = pc6Var4.h;
            if (z) {
                boolean z2 = pc6Var.g;
                String str4 = pc6Var.b;
                int i2 = pc6Var.a;
                if (z2) {
                    long j = pc6Var.f;
                    long j2 = pc6Var4.f;
                    if (j < j2 || j - j2 >= 5000 || qp2.o(str3, "\n") || qp2.o(str3, "\r\n") || qp2.o(str, "\n") || qp2.o(str, "\r\n") || j76Var != pc6Var.h) {
                        pc6Var2 = null;
                    } else {
                        if (j76Var == j76.k && str3.length() + i == i2) {
                            pc6Var3 = new pc6(pc6Var4.a, "", ps4.k(str3, str), pc6Var4.d, pc6Var.e, pc6Var4.f, false, 64);
                        } else if (j76Var != j76.l || pc6Var4.a() != pc6Var.a() || (pc6Var4.a() != g76.k && pc6Var4.a() != g76.l)) {
                            pc6Var2 = null;
                        } else if (i == str4.length() + i2) {
                            pc6Var3 = new pc6(pc6Var.a, ps4.k(str4, str2), "", pc6Var4.d, pc6Var.e, pc6Var4.f, false, 64);
                        } else {
                            int i3 = pc6Var4.a;
                            if (i3 == i2) {
                                pc6Var2 = new pc6(i3, str2 + str4, "", pc6Var4.d, pc6Var.e, pc6Var4.f, false, 64);
                            } else {
                                pc6Var2 = null;
                            }
                        }
                        pc6Var2 = pc6Var3;
                    }
                } else {
                    pc6Var2 = null;
                }
            } else {
                pc6Var2 = null;
            }
            if (pc6Var2 != null) {
                hi4Var.setValue(pc6Var2);
            } else {
                I0();
                hi4Var.setValue(pc6Var);
            }
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ tl0 Z(em0 em0Var) {
        return xc8.j(em0Var);
    }

    public Object Z0(String str, boolean z, h11 h11Var) {
        ag5 ag5Var = (ag5) this.l;
        Object objC = le8.c(h11Var, new ni(z, ((Clock) this.m).millis(), str), ag5Var.a, false, true);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objC != e31Var) {
            objC = nm6Var;
        }
        return objC == e31Var ? objC : nm6Var;
    }

    @Override // com.aibrowser.runtime.bm6
    public void a() {
        ((eh0) this.l).l0(nm6.a);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean a0(d75 d75Var) {
        d75Var.getClass();
        return xc8.y(xc8.X(d75Var));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:71:0x019a  */
    public do5 a1(gk6 gk6Var, List list, qs2 qs2Var) {
        pn6 pn6VarE;
        ek6 ek6Var = gk6Var.a;
        do5 do5Var = new do5();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            s43 s43Var = (s43) it.next();
            pq0 pq0VarA = s43Var.o0().A();
            if (pq0VarA instanceof uq3) {
                Set set = qs2Var.e;
                pn6 pn6VarR0 = s43Var.r0();
                if (pn6VarR0 instanceof k02) {
                    k02 k02Var = (k02) pn6VarR0;
                    zr5 zr5VarE = k02Var.l;
                    if (!zr5VarE.o0().g().isEmpty() && zr5VarE.o0().A() != null) {
                        List<tj6> listG = zr5VarE.o0().g();
                        listG.getClass();
                        ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
                        for (tj6 tj6Var : listG) {
                            zj6 jy5Var = (zj6) is0.G0(tj6Var.getIndex(), s43Var.m0());
                            boolean z = set != null && set.contains(tj6Var);
                            if (jy5Var == null || z) {
                                jy5Var = new jy5(tj6Var);
                            } else {
                                s43 s43VarB = jy5Var.b();
                                s43VarB.getClass();
                                if (ek6Var.d(s43VarB) == null) {
                                    jy5Var = new jy5(tj6Var);
                                }
                            }
                            arrayList.add(jy5Var);
                        }
                        zr5VarE = r98.e(zr5VarE, arrayList, null, 2);
                    }
                    zr5 zr5VarE2 = k02Var.m;
                    if (!zr5VarE2.o0().g().isEmpty() && zr5VarE2.o0().A() != null) {
                        List<tj6> listG2 = zr5VarE2.o0().g();
                        listG2.getClass();
                        ArrayList arrayList2 = new ArrayList(js0.p0(listG2, 10));
                        for (tj6 tj6Var2 : listG2) {
                            zj6 jy5Var2 = (zj6) is0.G0(tj6Var2.getIndex(), s43Var.m0());
                            boolean z2 = set != null && set.contains(tj6Var2);
                            if (jy5Var2 == null || z2) {
                                jy5Var2 = new jy5(tj6Var2);
                            } else {
                                s43 s43VarB2 = jy5Var2.b();
                                s43VarB2.getClass();
                                if (ek6Var.d(s43VarB2) == null) {
                                    jy5Var2 = new jy5(tj6Var2);
                                }
                            }
                            arrayList2.add(jy5Var2);
                        }
                        zr5VarE2 = r98.e(zr5VarE2, arrayList2, null, 2);
                    }
                    pn6VarE = yo8.a(zr5VarE, zr5VarE2);
                } else {
                    if (!(pn6VarR0 instanceof zr5)) {
                        bv1.p();
                        return null;
                    }
                    zr5 zr5Var = (zr5) pn6VarR0;
                    if (zr5Var.o0().g().isEmpty() || zr5Var.o0().A() == null) {
                        pn6VarE = zr5Var;
                    } else {
                        List<tj6> listG3 = zr5Var.o0().g();
                        listG3.getClass();
                        ArrayList arrayList3 = new ArrayList(js0.p0(listG3, 10));
                        for (tj6 tj6Var3 : listG3) {
                            zj6 jy5Var3 = (zj6) is0.G0(tj6Var3.getIndex(), s43Var.m0());
                            boolean z3 = set != null && set.contains(tj6Var3);
                            if (jy5Var3 == null || z3) {
                                jy5Var3 = new jy5(tj6Var3);
                            } else {
                                s43 s43VarB3 = jy5Var3.b();
                                s43VarB3.getClass();
                                if (ek6Var.d(s43VarB3) == null) {
                                    jy5Var3 = new jy5(tj6Var3);
                                }
                            }
                            arrayList3.add(jy5Var3);
                        }
                        pn6VarE = r98.e(zr5Var, arrayList3, null, 2);
                    }
                }
                do5Var.add(gk6Var.f(v98.c(pn6VarE, pn6VarR0), yp6.o));
            } else if (pq0VarA instanceof tj6) {
                Set set2 = qs2Var.e;
                if (set2 == null || !set2.contains(pq0VarA)) {
                    List upperBounds = ((tj6) pq0VarA).getUpperBounds();
                    upperBounds.getClass();
                    do5Var.addAll(a1(gk6Var, upperBounds, qs2Var));
                } else {
                    do5Var.add(K0(qs2Var));
                }
            }
        }
        return do5Var.b();
    }

    @Override // com.aibrowser.runtime.xa5
    public Object apply(Object obj) {
        za5 za5Var = (za5) this.l;
        h00 h00Var = (h00) this.m;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        cr1 cr1Var = za5.o;
        za5Var.getClass();
        ArrayList arrayList = new ArrayList();
        Long lB = za5.b(sQLiteDatabase, h00Var);
        if (lB != null) {
            za5.t(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lB.toString()}, null, null, null, String.valueOf(za5Var.n.b)), new oz5(za5Var, arrayList, h00Var, (byte) 28));
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(((e00) arrayList.get(i)).a);
            if (i < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        za5.t(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new sg0(map));
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            e00 e00Var = (e00) listIterator.next();
            long j = e00Var.a;
            if (map.containsKey(Long.valueOf(j))) {
                lc lcVarC = e00Var.c.c();
                for (ya5 ya5Var : (Set) map.get(Long.valueOf(j))) {
                    lcVarC.a(ya5Var.a, ya5Var.b);
                }
                listIterator.set(new e00(j, e00Var.b, lcVarC.h()));
            }
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.gk0
    public void b(t55 t55Var) {
        fk0 fk0Var = (fk0) this.l;
        p34 p34Var = (p34) this.m;
        try {
            try {
                fk0Var.l(p34Var, p34Var.d(t55Var));
            } catch (Throwable th) {
                mu7.n(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            mu7.n(th2);
            try {
                fk0Var.g(p34Var, th2);
            } catch (Throwable th3) {
                mu7.n(th3);
                th3.printStackTrace();
            }
        }
    }

    public void b0(String str, Object obj) {
        ((ArrayList) this.l).add(ps4.l(str, "=", String.valueOf(obj)));
    }

    public WindowInsetsAnimation.Bounds b1() {
        c5.o();
        return c5.i(((qm2) this.l).d(), ((qm2) this.m).d());
    }

    @Override // com.aibrowser.runtime.gk0
    public void c(IOException iOException) {
        try {
            ((fk0) this.l).g((p34) this.m, iOException);
        } catch (Throwable th) {
            mu7.n(th);
            th.printStackTrace();
        }
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        zz zzVar = (zz) this.l;
        h00 h00Var = (h00) this.m;
        za5 za5Var = (za5) zzVar.n;
        za5Var.getClass();
        return (Iterable) za5Var.d(new d14((byte) 14, za5Var, h00Var, false));
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ int d(w43 w43Var) {
        return xc8.b(w43Var);
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ boolean d0(w43 w43Var) {
        return xc8.F(w43Var);
    }

    public Object d1(final String str, final String str2, LinkedHashSet linkedHashSet, Set set, final boolean z, bh5 bh5Var) throws IOException {
        ag5 ag5Var = (ag5) this.l;
        final String strL0 = is0.L0(is0.c1(linkedHashSet), ",", null, null, null, 62);
        final String strL1 = is0.L0(is0.c1(set), ",", null, null, null, 62);
        final long jMillis = ((Clock) this.m).millis();
        Object objC = le8.c(bh5Var, new k82() { // from class: com.aibrowser.runtime.zf5
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) throws Exception {
                String str3 = str2;
                String str4 = strL0;
                String str5 = strL1;
                boolean z2 = z;
                long j = jMillis;
                String str6 = str;
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ab5 ab5VarD0 = va5Var.d0("\n        UPDATE search_connectors\n        SET name = ?,\n            categories = ?,\n            certificatePins = ?,\n            authenticated = ?,\n            updatedAt = ?\n        WHERE id = ?\n        ");
                try {
                    ab5VarD0.u(1, str3);
                    ab5VarD0.u(2, str4);
                    ab5VarD0.u(3, str5);
                    ab5VarD0.c(z2 ? 1L : 0L, 4);
                    ab5VarD0.c(j, 5);
                    ab5VarD0.u(6, str6);
                    ab5VarD0.Y();
                    return nm6.a;
                } finally {
                    ab5VarD0.close();
                }
            }
        }, ag5Var.a, false, true);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objC != e31Var) {
            objC = nm6Var;
        }
        return objC == e31Var ? objC : nm6Var;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ Collection e0(aj6 aj6Var) {
        return xc8.V(aj6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public Object e1(bd0 bd0Var, h11 h11Var) {
        p95 p95Var;
        String string;
        bd0 bd0Var2 = bd0Var;
        bu6 bu6Var = (bu6) this.l;
        x75 x75Var = bu6Var.a;
        if (h11Var instanceof p95) {
            p95Var = (p95) h11Var;
            int i = p95Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                p95Var.o = i - Integer.MIN_VALUE;
            } else {
                p95Var = new p95(this, h11Var);
            }
        } else {
            p95Var = new p95(this, h11Var);
        }
        Object objC = p95Var.m;
        int i2 = p95Var.o;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objC);
            String str = bd0Var2.a;
            p95Var.k = bd0Var2;
            p95Var.o = 1;
            objC = le8.c(p95Var, new h30(str, (byte) 24), x75Var, true, false);
            if (objC != e31Var) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = p95Var.l;
            et2.M(objC);
            return str2;
        }
        bd0Var2 = p95Var.k;
        et2.M(objC);
        fu6 fu6Var = (fu6) objC;
        long jMillis = ((Clock) this.m).millis();
        if (fu6Var == null || (string = fu6Var.a) == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        }
        String str3 = string;
        fu6 fu6Var2 = new fu6(str3, bd0Var2.a, bd0Var2.b, bd0Var2.c, bd0Var2.d, bd0Var2.e, bd0Var2.f, bd0Var2.g, fu6Var != null ? fu6Var.i : jMillis, jMillis);
        p95Var.k = null;
        p95Var.l = str3;
        p95Var.o = 2;
        Object objC2 = le8.c(p95Var, new ai5(bu6Var, fu6Var2, (byte) 12), x75Var, false, true);
        if (objC2 != e31Var) {
            objC2 = nm6.a;
        }
        return objC2 == e31Var ? e31Var : str3;
    }

    @Override // com.aibrowser.runtime.oq0
    public y23 f() {
        throw new UnsupportedOperationException("Not supported");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) {
        a85 a85Var;
        p85 p85Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Object objF0 = ((e12) this.l).f0(new c9(f12Var, (o82) this.m, (byte) 8), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            default:
                if (g11Var instanceof p85) {
                    p85Var = (p85) g11Var;
                    int i = p85Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        p85Var.l = i - Integer.MIN_VALUE;
                    } else {
                        p85Var = new p85(this, g11Var);
                    }
                } else {
                    p85Var = new p85(this, g11Var);
                }
                Object obj = p85Var.k;
                int i2 = p85Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    oz5 oz5Var = (oz5) this.l;
                    mj0 mj0Var = new mj0(f12Var, (fr2) this.m);
                    p85Var.l = 1;
                    if (oz5Var.f0(mj0Var, p85Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case lo8.a /* 9 */:
                if (g11Var instanceof a85) {
                    a85Var = (a85) g11Var;
                    int i3 = a85Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        a85Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        a85Var = new a85(this, g11Var);
                    }
                } else {
                    a85Var = new a85(this, g11Var);
                }
                Object obj2 = a85Var.k;
                int i4 = a85Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    e12 e12Var = (e12) this.l;
                    c9 c9Var = new c9(f12Var, (fr2) this.m, (byte) 9);
                    a85Var.l = 1;
                    if (e12Var.f0(c9Var, a85Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i4 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj2);
                }
                return nm6Var;
        }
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

    @Override // com.aibrowser.runtime.hk6
    public boolean j(d75 d75Var) {
        zr5 zr5VarG = xc8.g(d75Var);
        return (zr5VarG != null ? xc8.d(this, N0(zr5VarG)) : null) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public /* bridge */ int j0(aj6 aj6Var) {
        return xc8.Q(aj6Var);
    }

    @Override // com.aibrowser.runtime.m64
    public List k(Integer num) {
        List listK = ((m64) this.l).k(null);
        eu5 eu5Var = (eu5) this.m;
        int i = eu5Var.v;
        return i < 0 ? listK : is0.T0(hd8.b(eu5Var, num, i, Integer.valueOf(eu5Var.D(eu5Var.b, i))), listK);
    }

    @Override // com.aibrowser.runtime.m64
    public boolean l() {
        return ((m64) this.l).l();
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

    public String toString() {
        switch (this.k) {
            case 1:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.m.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.l;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case 29:
                return "Bounds{lower=" + ((qm2) this.l) + " upper=" + ((qm2) this.m) + "}";
            default:
                return super.toString();
        }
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

    @Override // com.aibrowser.runtime.hk6
    public void k0(d75 d75Var, aj6 aj6Var) {
    }

    public /* synthetic */ d14(byte b, boolean z) {
        this.k = b;
    }

    public /* synthetic */ d14(Object obj, Object obj2, byte b) {
        this.k = b;
        this.m = obj;
        this.l = obj2;
    }

    public d14(Object obj, byte b) {
        this.k = b;
        switch (b) {
            case 21:
                this.l = obj;
                this.m = Thread.currentThread();
                break;
            default:
                this.m = obj;
                this.l = new ArrayList();
                break;
        }
    }

    public d14(cj5 cj5Var, Clock clock) {
        this.k = (byte) 12;
        clock.getClass();
        this.l = cj5Var;
        this.m = clock;
    }

    public d14(bu6 bu6Var, Clock clock) {
        this.k = (byte) 13;
        clock.getClass();
        this.l = bu6Var;
        this.m = clock;
    }

    public d14(HashMap map, t43 t43Var) {
        this.k = (byte) 4;
        t43Var.getClass();
        this.l = map;
        this.m = t43Var;
    }

    public d14(sr8 sr8Var) {
        this.k = (byte) 25;
        ci3 ci3Var = new ci3("Type parameter upper bound erasure results");
        this.l = new o36(new nz2(this, (byte) 17));
        this.m = ci3Var.b(new f86(this, (byte) 1));
    }

    public /* synthetic */ d14(byte b, Object obj, Object obj2, boolean z) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    public d14(byte b) {
        this.k = b;
        switch (b) {
            case 24:
                this.l = new ConcurrentHashMap();
                this.m = new AtomicInteger(0);
                break;
            default:
                d14 d14Var = new d14((byte) 26, false);
                cw5 cw5Var = new cw5();
                lq1 lq1Var = lq1.k;
                cw5Var.addAll(lq1Var);
                d14Var.l = cw5Var;
                cw5 cw5Var2 = new cw5();
                cw5Var2.addAll(lq1Var);
                d14Var.m = cw5Var2;
                this.l = d14Var;
                this.m = ip2.A(null);
                break;
        }
    }

    public d14(ag5 ag5Var, Clock clock) {
        this.k = (byte) 11;
        clock.getClass();
        this.l = ag5Var;
        this.m = clock;
    }

    public d14(Map map) {
        this.k = (byte) 0;
        this.l = map;
        this.m = new ci3("Java nullability annotation states").c(new m(this, (byte) 24));
    }

    public d14(rd0 rd0Var, ld0 ld0Var) {
        this.k = (byte) 17;
        nd0 nd0Var = nd0.r;
        od0 od0Var = od0.r;
        this.l = rd0Var;
        this.m = ld0Var;
    }

    public d14(WindowInsetsAnimation.Bounds bounds) {
        this.k = (byte) 29;
        this.l = qm2.c(bounds.getLowerBound());
        this.m = qm2.c(bounds.getUpperBound());
    }

    public d14(mf4 mf4Var, eh0 eh0Var) {
        this.k = (byte) 6;
        eh0Var.getClass();
        this.m = mf4Var;
        this.l = eh0Var;
    }
}
