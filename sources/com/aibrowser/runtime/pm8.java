package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pm8 implements m11, t41, hk6, w60, wj6, n44, cg6, a20, ow, s01, n05, pu1, ir0, t43, bm6 {
    public static pm8 l;
    public static final vn m = new vn();
    public static final pm8 n = new pm8((byte) 2);
    public static final pm8 o = new pm8((byte) 4);
    public static final c15 p = new c15(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final pm8 q = new pm8((byte) 6);
    public static final pm8 r = new pm8((byte) 7);
    public static final /* synthetic */ pm8 s = new pm8((byte) 8);
    public static final wq3 t = new wq3("PackageViewDescriptorFactory", (byte) 0);
    public static final pm8 u = new pm8((byte) 9);
    public static final pm8 v = new pm8((byte) 10);
    public static final pm8 w = new pm8((byte) 11);
    public static final pm8 x = new pm8((byte) 12);
    public static final /* synthetic */ pm8 y = new pm8((byte) 13);
    public static final /* synthetic */ pm8 z = new pm8((byte) 14);
    public final /* synthetic */ byte k;

    public /* synthetic */ pm8(byte b) {
        this.k = b;
    }

    public static hx F0(List list, xq3 xq3Var, mt4 mt4Var) {
        List listJ1 = is0.j1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listJ1.iterator();
        while (it.hasNext()) {
            rz0 rz0VarG0 = G0(null, it.next());
            if (rz0VarG0 != null) {
                arrayList.add(rz0VarG0);
            }
        }
        return xq3Var != null ? new ok6(arrayList, xq3Var.f().r(mt4Var)) : new hx(arrayList, new m(mt4Var, (byte) 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.aibrowser.runtime.lq1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static rz0 G0(yq3 yq3Var, Object obj) {
        if (obj instanceof Byte) {
            return new yf0(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new cr5(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new io2(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new bj3(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new eo0((Character) obj);
        }
        if (obj instanceof Float) {
            return new g60(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new g60(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new g60((Boolean) obj);
        }
        if (obj instanceof String) {
            return new i06((String) obj);
        }
        if (obj instanceof byte[]) {
            return F0(ix.Y0((byte[]) obj), yq3Var, mt4.BYTE);
        }
        boolean z2 = obj instanceof short[];
        ?? V = lq1.k;
        int i = 0;
        if (z2) {
            short[] sArr = (short[]) obj;
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    V = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i < length2) {
                        V.add(Short.valueOf(sArr[i]));
                        i++;
                    }
                } else {
                    V = qp2.V(Short.valueOf(sArr[0]));
                }
            }
            return F0(V, yq3Var, mt4.SHORT);
        }
        if (obj instanceof int[]) {
            return F0(ix.b1((int[]) obj), yq3Var, mt4.INT);
        }
        if (obj instanceof long[]) {
            return F0(ix.c1((long[]) obj), yq3Var, mt4.LONG);
        }
        if (!(obj instanceof char[])) {
            if (obj instanceof float[]) {
                return F0(ix.a1((float[]) obj), yq3Var, mt4.FLOAT);
            }
            if (obj instanceof double[]) {
                return F0(ix.Z0((double[]) obj), yq3Var, mt4.DOUBLE);
            }
            if (obj instanceof boolean[]) {
                return F0(ix.e1((boolean[]) obj), yq3Var, mt4.BOOLEAN);
            }
            if (obj == null) {
                return new a14(null);
            }
            return null;
        }
        char[] cArr = (char[]) obj;
        int length3 = cArr.length;
        if (length3 != 0) {
            if (length3 != 1) {
                V = new ArrayList(cArr.length);
                int length4 = cArr.length;
                while (i < length4) {
                    V.add(Character.valueOf(cArr[i]));
                    i++;
                }
            } else {
                V = qp2.V(Character.valueOf(cArr[0]));
            }
        }
        return F0(V, yq3Var, mt4.CHAR);
    }

    public static nx4 H0(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return nx4.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return nx4.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return nx4.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return nx4.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return nx4.SPDY_3;
        }
        if (str.equals("quic")) {
            return nx4.QUIC;
        }
        if (q06.c0(str, "h3", false)) {
            return nx4.HTTP_3;
        }
        lw.u("Unexpected protocol: ".concat(str));
        return null;
    }

    public static dc1 I0(pn6 pn6Var, boolean z2) {
        boolean zE;
        pn6Var.getClass();
        if (pn6Var instanceof dc1) {
            return (dc1) pn6Var;
        }
        pn6Var.o0();
        if ((pn6Var.o0().A() instanceof tj6) || (pn6Var instanceof vy3)) {
            pq0 pq0VarA = pn6Var.o0().A();
            uj6 uj6Var = pq0VarA instanceof uj6 ? (uj6) pq0VarA : null;
            zE = true;
            if (uj6Var == null || uj6Var.v) {
                zE = (z2 && (pn6Var.o0().A() instanceof tj6)) ? lk6.e(pn6Var) : true ^ q38.a(zs8.v.N0(), dj8.a(pn6Var), wi6.b);
            }
        } else {
            zE = false;
        }
        if (!zE) {
            return null;
        }
        if (pn6Var instanceof k02) {
            k02 k02Var = (k02) pn6Var;
            qp2.o(k02Var.l.o0(), k02Var.m.o0());
        }
        return new dc1(dj8.a(pn6Var).s0(false), z2);
    }

    public static void K0(Object obj) {
        throw new h31("This method should not be called on " + obj + " with a new kotlin-reflect implementation. Please file an issue at https://kotl.in/issue");
    }

    public static synchronized void L0() {
        if (l == null) {
            l = new pm8((byte) 0);
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public g98 A(d75 d75Var) {
        h03 h03Var = h03.c;
        return new c35(do8.a((a03) d75Var));
    }

    @Override // com.aibrowser.runtime.hk6
    public si6 A0(d75 d75Var) {
        d75Var.getClass();
        return (si6) d75Var;
    }

    @Override // com.aibrowser.runtime.n44
    public void B0(Exception exc) {
        mp3.o.a("MobileVisionBase", "Error preloading model resource", exc);
    }

    @Override // com.aibrowser.runtime.hk6
    public Collection C(d75 d75Var) {
        K0(d75Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean C0(w43 w43Var) {
        w43Var.getClass();
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public mk6 D(vj6 vj6Var) {
        int iOrdinal = ((c03) vj6Var).n.ordinal();
        if (iOrdinal == 0) {
            return mk6.INV;
        }
        if (iOrdinal == 1) {
            return mk6.IN;
        }
        if (iOrdinal == 2) {
            return mk6.OUT;
        }
        bv1.p();
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public n02 D0(w43 w43Var) {
        w43Var.getClass();
        if (!(w43Var instanceof v0) || ((v0) w43Var).O() == null) {
            return null;
        }
        return (n02) w43Var;
    }

    public ec1 E0(d75 d75Var) {
        d75Var.getClass();
        if ((d75Var instanceof v0) && ((v0) d75Var).w()) {
            return (ec1) d75Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 F(w43 w43Var) {
        w43Var.getClass();
        n02 n02VarD0 = D0(w43Var);
        if (n02VarD0 != null) {
            return h(n02VarD0);
        }
        d75 d75VarU0 = u0(w43Var);
        d75VarU0.getClass();
        return d75VarU0;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean G(d75 d75Var) {
        u(d75Var).getClass();
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean H(aj6 aj6Var) {
        return aj6Var.equals(f35.a.b(Object.class));
    }

    @Override // com.aibrowser.runtime.ir0
    public en2 I() {
        Instant instantNow = Instant.now();
        instantNow.getClass();
        en2 en2Var = en2.m;
        return vj8.p(instantNow.getEpochSecond(), instantNow.getNano());
    }

    @Override // com.aibrowser.runtime.hk6
    public void J(d75 d75Var) {
        d75Var.getClass();
    }

    public bs5 J0(d75 d75Var) {
        ec1 ec1VarE0 = E0(d75Var);
        if (ec1VarE0 == null) {
            return (bs5) d75Var;
        }
        K0(ec1VarE0);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public em0 K(bs5 bs5Var) {
        if (bs5Var instanceof em0) {
            return (em0) bs5Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 L(w43 w43Var) {
        w43Var.getClass();
        n02 n02VarD0 = D0(w43Var);
        if (n02VarD0 != null) {
            return i(n02VarD0);
        }
        d75 d75VarU0 = u0(w43Var);
        d75VarU0.getClass();
        return d75VarU0;
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 N(w43 w43Var) {
        K0(w43Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public o82 O() {
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean P(d75 d75Var) {
        d75Var.getClass();
        return E0(d75Var) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean Q(aj6 aj6Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 R(em0 em0Var) {
        return (w43) ((vl0) em0Var).l;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean S(aj6 aj6Var, aj6 aj6Var2) {
        aj6Var.getClass();
        aj6Var2.getClass();
        return aj6Var.equals(aj6Var2);
    }

    @Override // com.aibrowser.runtime.hk6
    public vj6 T(aj6 aj6Var, int i) {
        Object obj = xl0.a((gy2) aj6Var).get(i);
        obj.getClass();
        return (c03) obj;
    }

    @Override // com.aibrowser.runtime.wj6
    public tj6 U(o25 o25Var) {
        o25Var.getClass();
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public em0 V(d75 d75Var) {
        bs5 bs5VarJ0 = J0(d75Var);
        if (bs5VarJ0 instanceof em0) {
            return (em0) bs5VarJ0;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 W(dm0 dm0Var) {
        return new g03(((wl0) dm0Var).k);
    }

    @Override // com.aibrowser.runtime.hk6
    public int X(si6 si6Var) {
        si6Var.getClass();
        if (si6Var instanceof d75) {
            return d((w43) si6Var);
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
    public boolean Y(aj6 aj6Var) {
        aj6Var.getClass();
        return aj6Var.equals(r04.l);
    }

    @Override // com.aibrowser.runtime.hk6
    public tl0 Z(em0 em0Var) {
        return tl0.k;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean a0(d75 d75Var) {
        d75Var.getClass();
        aj6 aj6VarU = u(d75Var);
        aj6VarU.getClass();
        return aj6VarU instanceof gy2;
    }

    @Override // com.aibrowser.runtime.cg6
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                break;
            default:
                kd1Var.getClass();
                break;
        }
        return kd1Var.d();
    }

    @Override // com.aibrowser.runtime.s01
    public long c(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        int i = fd5.a;
        return jFloatToRawIntBits;
    }

    @Override // com.aibrowser.runtime.ow
    public void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int i5 = iArr[i2];
            iArr2[i3] = i4;
            i4 += i5;
            i2++;
            i3++;
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public int d(w43 w43Var) {
        w43Var.getClass();
        return ((a03) w43Var).I().size();
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean d0(w43 w43Var) {
        w43Var.getClass();
        return ((a03) w43Var).z();
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        return (v55) obj;
    }

    @Override // com.aibrowser.runtime.hk6
    public Collection e0(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof gy2) {
            List<a03> listD = ((gy2) aj6Var).d();
            ArrayList arrayList = new ArrayList(js0.p0(listD, 10));
            for (a03 a03Var : listD) {
                a03Var.getClass();
                arrayList.add((w43) a03Var);
            }
            return arrayList;
        }
        if (aj6Var instanceof c03) {
            List<a03> upperBounds = ((c03) aj6Var).getUpperBounds();
            ArrayList arrayList2 = new ArrayList(js0.p0(upperBounds, 10));
            for (a03 a03Var2 : upperBounds) {
                a03Var2.getClass();
                arrayList2.add((w43) a03Var2);
            }
            return arrayList2;
        }
        if (!(aj6Var instanceof wl0)) {
            StringBuilder sbL = l8.l("Unsupported type constructor: ", aj6Var, " (");
            sbL.append(aj6Var.getClass().getName());
            sbL.append(')');
            throw new IllegalStateException(sbL.toString().toString());
        }
        ArrayList<a03> arrayList3 = ((wl0) aj6Var).l;
        if (arrayList3 == null) {
            qp2.m0("supertypes");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
        for (a03 a03Var3 : arrayList3) {
            a03Var3.getClass();
            arrayList4.add((w43) a03Var3);
        }
        return arrayList4;
    }

    @Override // com.aibrowser.runtime.t43
    public boolean f0(zi6 zi6Var, zi6 zi6Var2) {
        return zi6Var.equals(zi6Var2);
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 g(d75 d75Var) {
        return ((v0) d75Var).S(false);
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 g0(ArrayList arrayList) {
        K0(this);
        throw null;
    }

    @Override // com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public s43 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 h(n02 n02Var) {
        v0 v0VarO = ((v0) n02Var).O();
        v0VarO.getClass();
        return v0VarO;
    }

    @Override // com.aibrowser.runtime.hk6
    public dm0 h0(em0 em0Var) {
        return ((vl0) em0Var).m;
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 i(n02 n02Var) {
        v0 v0VarT = ((v0) n02Var).T();
        v0VarT.getClass();
        return v0VarT;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean j(d75 d75Var) {
        d75 d75VarU0 = u0(d75Var);
        em0 em0Var = null;
        if (d75VarU0 != null) {
            bs5 bs5VarJ0 = J0(d75VarU0);
            if (bs5VarJ0 instanceof em0) {
                em0Var = (em0) bs5VarJ0;
            }
        }
        return em0Var != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public int j0(aj6 aj6Var) {
        aj6Var.getClass();
        if (aj6Var instanceof gy2) {
            return xl0.a((gy2) aj6Var).size();
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        switch (this.k) {
            case xb8.e /* 15 */:
                String str = (String) obj;
                ld1Var.getClass();
                str.getClass();
                ld1Var.m().A(str);
                break;
            default:
                String str2 = (String) obj;
                ld1Var.getClass();
                str2.getClass();
                ld1Var.m().A(str2);
                break;
        }
    }

    @Override // com.aibrowser.runtime.t41
    public Iterable l(Object obj) {
        int i = tf1.a;
        Collection collectionR = ((up6) obj).r();
        ArrayList arrayList = new ArrayList(js0.p0(collectionR, 10));
        Iterator it = ((ArrayList) collectionR).iterator();
        while (it.hasNext()) {
            arrayList.add(((up6) it.next()).s0());
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 l0(w43 w43Var) {
        K0(w43Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public void m(w43 w43Var) {
        w43Var.getClass();
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean m0(w43 w43Var) {
        s43 s43Var;
        if (!(w43Var instanceof v0) || !(((v0) w43Var).J() instanceof wu1)) {
            cf1 cf1Var = w43Var instanceof cf1 ? (cf1) w43Var : null;
            if (cf1Var == null || (s43Var = cf1Var.l) == null || !zo8.a(s43Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean n(d75 d75Var) {
        d75Var.getClass();
        if (!Y(s0(d75Var))) {
            return false;
        }
        K0(d75Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean n0(d75 d75Var, d75 d75Var2) {
        d75Var.getClass();
        d75Var2.getClass();
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean o(w43 w43Var) {
        w43Var.getClass();
        return !qp2.o(u(F(w43Var)), u(L(w43Var)));
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 o0(w43 w43Var, int i) {
        w43Var.getClass();
        return new g03((f03) ((a03) w43Var).I().get(i));
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 p(w43 w43Var) {
        K0(w43Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public w43 p0(ti6 ti6Var) {
        ti6Var.getClass();
        return (w43) ((g03) ti6Var).a.b;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean q(vj6 vj6Var, aj6 aj6Var) {
        K0(vj6Var);
        throw null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean q0(w43 w43Var) {
        w43Var.getClass();
        d75 d75VarU0 = u0(w43Var);
        return (d75VarU0 != null ? E0(d75VarU0) : null) != null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean r(em0 em0Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public aj6 s0(w43 w43Var) {
        w43Var.getClass();
        d75 d75VarU0 = u0(w43Var);
        if (d75VarU0 == null) {
            d75VarU0 = F(w43Var);
        }
        return u(d75VarU0);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean t(aj6 aj6Var) {
        return aj6Var instanceof gy2;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean t0(em0 em0Var) {
        return false;
    }

    public String toString() {
        switch (this.k) {
            case 17:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.hk6
    public aj6 u(d75 d75Var) {
        Class<?> componentType;
        d75Var.getClass();
        if (d75Var instanceof vl0) {
            return ((vl0) d75Var).m;
        }
        v0 v0Var = (v0) d75Var;
        if (v0Var.A()) {
            return r04.l;
        }
        vy2 vy2VarJ = v0Var.J();
        oy2 oy2Var = vy2VarJ instanceof oy2 ? (oy2) vy2VarJ : null;
        if (oy2Var != null && (componentType = hw2.m(oy2Var).getComponentType()) != null && !componentType.isPrimitive()) {
            return (aj6) f35.a.b(Object[].class);
        }
        vy2 vy2VarF = v0Var.f();
        if (vy2VarF == null) {
            vy2VarF = v0Var.J();
        }
        vy2VarF.getClass();
        return (aj6) vy2VarF;
    }

    @Override // com.aibrowser.runtime.hk6
    public d75 u0(w43 w43Var) {
        w43Var.getClass();
        if (D0(w43Var) != null) {
            return null;
        }
        return (d75) w43Var;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean v(ti6 ti6Var) {
        ti6Var.getClass();
        f03 f03Var = ((g03) ti6Var).a;
        f03 f03Var2 = f03.c;
        return qp2.o(f03Var, f03.c);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean v0(aj6 aj6Var) {
        return !(aj6Var instanceof wl0);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean w(aj6 aj6Var) {
        eq3 eq3Var;
        if (!(aj6Var instanceof oy2)) {
            return false;
        }
        oy2 oy2Var = (oy2) aj6Var;
        Class cls = oy2Var.l;
        z13 z13VarJ0 = oy2Var.j0();
        if (z13VarJ0 == null || (eq3Var = (eq3) dz.b.y(dz.a[7], z13VarJ0)) == null) {
            if (cls.isAnnotation() || cls.isEnum()) {
                eq3Var = eq3.FINAL;
            } else if (qp2.o(wl8.b(cls), Boolean.TRUE)) {
                eq3Var = eq3.SEALED;
            } else if (Modifier.isAbstract(cls.getModifiers())) {
                eq3Var = eq3.ABSTRACT;
            } else {
                eq3Var = !Modifier.isFinal(cls.getModifiers()) ? eq3.OPEN : eq3.FINAL;
            }
        }
        return (eq3Var != eq3.FINAL || oy2Var.h0() == bq0.ENUM_CLASS || oy2Var.h0() == bq0.ENUM_ENTRY || oy2Var.h0() == bq0.ANNOTATION_CLASS) ? false : true;
    }

    @Override // com.aibrowser.runtime.hk6
    public mk6 w0(ti6 ti6Var) {
        ti6Var.getClass();
        j03 j03Var = ((g03) ti6Var).a.a;
        mk6 mk6Var = mk6.OUT;
        if (j03Var == null) {
            return mk6Var;
        }
        int iOrdinal = j03Var.ordinal();
        if (iOrdinal == 0) {
            return mk6.INV;
        }
        if (iOrdinal == 1) {
            return mk6.IN;
        }
        if (iOrdinal == 2) {
            return mk6Var;
        }
        bv1.p();
        return null;
    }

    @Override // com.aibrowser.runtime.w60
    public long x(jk5 jk5Var, int i) {
        return jk5Var.f.k(i);
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean x0(w43 w43Var) {
        w43Var.getClass();
        return ((a03) F(w43Var)).z() != ((a03) L(w43Var)).z();
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 y(si6 si6Var, int i) {
        si6Var.getClass();
        if (si6Var instanceof bs5) {
            return o0((w43) si6Var, i);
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
    public d75 y0(d75 d75Var) throws IOException {
        List listI;
        int i;
        a03 a03Var = (a03) d75Var;
        vy2 vy2VarJ = a03Var.J();
        gy2 gy2Var = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : null;
        if (gy2Var != null && ((listI = a03Var.I()) == null || !listI.isEmpty())) {
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                j03 j03Var = ((f03) it.next()).a;
                j03 j03Var2 = j03.k;
                if (j03Var != j03Var2) {
                    List listA = xl0.a(gy2Var);
                    if (listA.size() != listI.size()) {
                        break;
                    }
                    ArrayList arrayList = new ArrayList(js0.p0(listI, 10));
                    Iterator it2 = listI.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        f03 f03VarA = (f03) it2.next();
                        j03 j03Var3 = f03VarA.a;
                        if (j03Var3 != j03Var2) {
                            a03 a03Var2 = f03VarA.b;
                            if (j03Var3 != j03.l) {
                                a03Var2 = null;
                            }
                            f03 f03Var = f03.c;
                            f03VarA = co8.a(new vl0(a03Var2, new wl0(f03VarA), false));
                        }
                        arrayList.add(f03VarA);
                    }
                    h03 h03Var = h03.c;
                    List listA2 = xl0.a(gy2Var);
                    if (listA2.size() != arrayList.size()) {
                        StringBuilder sb = new StringBuilder("Params vs args count mismatch (");
                        sb.append(listA2.size());
                        sb.append(" != ");
                        sb.append(arrayList.size());
                        sb.append(") for class '");
                        sb.append(gy2Var);
                        String strL0 = is0.L0(arrayList, null, null, null, null, 63);
                        sb.append("' with args: ");
                        sb.append(strL0);
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    h03 h03VarA = listA2.isEmpty() ? h03.c.a(false) : new h03(il3.X(is0.p1(listA2, arrayList)), false);
                    int size = listI.size();
                    for (i = 0; i < size; i++) {
                        f03 f03Var2 = (f03) listI.get(i);
                        if (f03Var2.a != j03Var2) {
                            List upperBounds = ((c03) listA.get(i)).getUpperBounds();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it3 = upperBounds.iterator();
                            while (it3.hasNext()) {
                                a03 a03Var3 = h03VarA.b((a03) it3.next(), j03Var2).b;
                                a03Var3.getClass();
                                arrayList2.add(a03Var3);
                            }
                            if (f03Var2.a == j03.m) {
                                a03 a03Var4 = f03Var2.b;
                                a03Var4.getClass();
                                arrayList2.add(a03Var4);
                            }
                            a03 a03Var5 = ((f03) arrayList.get(i)).b;
                            a03Var5.getClass();
                            ((vl0) a03Var5).m.l = arrayList2;
                        }
                    }
                    boolean z2 = a03Var.z();
                    List annotations = a03Var.getAnnotations();
                    boolean z3 = a03Var instanceof v0;
                    v0 v0Var = z3 ? (v0) a03Var : null;
                    a03 a03VarA = v0Var != null ? v0Var.a() : null;
                    v0 v0Var2 = z3 ? (v0) a03Var : null;
                    return new wr5(gy2Var, arrayList, z2, annotations, a03VarA, false, false, false, v0Var2 != null ? v0Var2.f() : null, null);
                }
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.hk6
    public boolean z(aj6 aj6Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.hk6
    public ti6 z0(d75 d75Var, int i) {
        if (i < 0 || i >= d(d75Var)) {
            return null;
        }
        return o0(d75Var, i);
    }

    @Override // com.aibrowser.runtime.bm6
    public void M() {
    }

    @Override // com.aibrowser.runtime.bm6
    public void a() {
    }

    @Override // com.aibrowser.runtime.pu1
    public void B(ck0 ck0Var) {
    }

    @Override // com.aibrowser.runtime.hk6
    public void E(d75 d75Var) {
    }

    @Override // com.aibrowser.runtime.pu1
    public void i0(uq3 uq3Var, ArrayList arrayList) {
    }

    @Override // com.aibrowser.runtime.hk6
    public void k0(d75 d75Var, aj6 aj6Var) {
    }
}
