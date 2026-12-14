package com.aibrowser.runtime;

import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t60 {
    public static final mh I;
    public static final Object J;
    public static final vs0 K;
    public static final float L;
    public static final ji6 M;
    public static final ji6 N;
    public static final ji6 O;
    public static final ji6 P;
    public static final ji6 Q;
    public static final ji6 R;
    public static final ji6 S;
    public static final ji6 T;
    public static final ji6 U;
    public static final float V = 24.0f;
    public static final float W = 24.0f;
    public static final /* synthetic */ int X = 0;
    public static final pm k = new pm(Float.POSITIVE_INFINITY);
    public static final qm l = new qm(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final rm m = new rm(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final sm n = new sm(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final pm o = new pm(Float.NEGATIVE_INFINITY);
    public static final qm p = new qm(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final rm q = new rm(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final sm r = new sm(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final dq5 s = dq5.n;
    public static final float t = 1.0f;
    public static final mv0 u = new mv0(-1759434350, false, new tv0((byte) 13));
    public static final Class[] v = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final t4 w = new t4((byte) 24);
    public static final tv0 x = new tv0((byte) 23);
    public static final nv5 y = new nv5("COMPLETING_ALREADY", (byte) 6);
    public static final nv5 z = new nv5("COMPLETING_WAITING_CHILDREN", (byte) 6);
    public static final nv5 A = new nv5("COMPLETING_RETRY", (byte) 6);
    public static final nv5 B = new nv5("TOO_LATE_TO_CANCEL", (byte) 6);
    public static final nv5 C = new nv5("SEALED", (byte) 6);
    public static final bq1 D = new bq1(false);
    public static final bq1 E = new bq1(true);
    public static final vh F = new vh((byte) 5);
    public static final si2 G = new si2((byte) 17);
    public static final mh H = new mh(1000);

    static {
        new mh(1007);
        I = new mh(1008);
        new mh(1002);
        J = new Object();
        K = vs0.s;
        L = 0.38f;
        M = new ji6(new so5((byte) 11), new so5((byte) 28));
        N = new ji6(new so5((byte) 12), new so5((byte) 13));
        O = new ji6(new so5((byte) 14), new so5((byte) 15));
        P = new ji6(new so5((byte) 16), new so5((byte) 17));
        Q = new ji6(new so5((byte) 18), new so5((byte) 19));
        R = new ji6(new so5((byte) 20), new so5((byte) 21));
        S = new ji6(new so5((byte) 22), new so5((byte) 23));
        T = new ji6(new so5((byte) 24), new so5((byte) 25));
        U = new ji6(new so5((byte) 26), new so5((byte) 27));
    }

    public static gm0 A(us0 us0Var) {
        gm0 gm0Var = us0Var.a0;
        if (gm0Var != null) {
            return gm0Var;
        }
        vs0 vs0Var = pj6.u;
        gm0 gm0Var2 = new gm0(ws0.d(us0Var, vs0Var), ws0.a(us0Var, ws0.d(us0Var, vs0Var)), rl3.w(ps0.b(pj6.x, ws0.d(us0Var, pj6.w)), ws0.d(us0Var, vs0Var)), ps0.b(0.38f, ws0.a(us0Var, ws0.d(us0Var, vs0Var))));
        us0Var.a0 = gm0Var2;
        return gm0Var2;
    }

    public static final az5 B(cw5 cw5Var) {
        az5 az5Var = cw5Var.k;
        az5Var.getClass();
        return (az5) sv5.s(az5Var, cw5Var);
    }

    public static final int C(cw5 cw5Var) {
        az5 az5Var = cw5Var.k;
        az5Var.getClass();
        return ((az5) sv5.f(az5Var)).e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(ym1 ym1Var) {
        if (((kq3) ym1Var).k.x) {
            O(ym1Var, 1).g1();
        }
    }

    public static final void E(z92 z92Var, o82 o82Var) {
        o82Var.getClass();
        pj6.S(2, o82Var);
        o82Var.invoke(z92Var, 1);
    }

    public static final boolean F(hm5 hm5Var) {
        tm5 tm5Var = rm5.s;
        du3 du3Var = hm5Var.k;
        Object objG = du3Var.g(tm5Var);
        if (objG == null) {
            objG = null;
        }
        if (qp2.o(objG, lr0.A)) {
            return false;
        }
        return du3Var.b(gm5.g) || du3Var.b(gm5.h);
    }

    public static final int G(da3 da3Var, boolean z2) {
        int i;
        int iA;
        if (z2) {
            i = da3Var.c();
            iA = da3Var.e();
        } else {
            i = da3Var.i();
            iA = da3Var.a();
        }
        return iA + i;
    }

    public static u21 H(s21 s21Var, t21 t21Var) {
        t21Var.getClass();
        return qp2.o(s21Var.getKey(), t21Var) ? iq1.k : s21Var;
    }

    public static final boolean I(cw5 cw5Var, k82 k82Var) {
        int i;
        i1 i1Var;
        Object objA;
        jv5 jv5VarH;
        boolean zL;
        do {
            synchronized (J) {
                az5 az5Var = cw5Var.k;
                az5Var.getClass();
                az5 az5Var2 = (az5) sv5.f(az5Var);
                i = az5Var2.d;
                i1Var = az5Var2.c;
            }
            i1Var.getClass();
            mm4 mm4VarF = i1Var.f();
            objA = k82Var.A(mm4VarF);
            i1 i1VarC = mm4VarF.c();
            if (qp2.o(i1VarC, i1Var)) {
                break;
            }
            az5 az5Var3 = cw5Var.k;
            az5Var3.getClass();
            synchronized (sv5.c) {
                jv5VarH = sv5.h();
                zL = l((az5) sv5.w(az5Var3, cw5Var, jv5VarH), i, i1VarC, true);
            }
            sv5.l(jv5VarH, cw5Var);
        } while (!zL);
        return ((Boolean) objA).booleanValue();
    }

    public static u21 L(s21 s21Var, u21 u21Var) {
        u21Var.getClass();
        return u21Var == iq1.k ? s21Var : (u21) u21Var.S(new tv0((byte) 18), s21Var);
    }

    public static final kq3 M(nu3 nu3Var) {
        int i;
        if (nu3Var == null || (i = nu3Var.m) == 0) {
            return null;
        }
        return (kq3) nu3Var.k(i - 1);
    }

    public static final void N(hc1 hc1Var) {
        qc autofillManager;
        i63 i63VarQ = Q(hc1Var);
        if (i63VarQ.D || (autofillManager = ((sd) l63.a(i63VarQ)).getAutofillManager()) == null) {
            return;
        }
        Rect rect = autofillManager.p;
        e15 e15Var = autofillManager.n;
        i63 i63Var = (i63) e15Var.a.b(i63VarQ.l);
        if (i63Var == null || i63Var.q == -4) {
            return;
        }
        ht3 ht3Var = e15Var.c;
        int iD = e15Var.d(i63Var);
        long[] jArr = (long[]) ht3Var.b;
        long j = jArr[iD];
        long j2 = jArr[iD + 1];
        rect.set((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
        autofillManager.k.D().requestAutofill(autofillManager.m, i63VarQ.l, rect);
    }

    public static final qz3 O(hc1 hc1Var, int i) {
        qz3 qz3Var = ((kq3) hc1Var).k.r;
        qz3Var.getClass();
        if (qz3Var.Y0() != hc1Var || !rz3.g(i)) {
            return qz3Var;
        }
        qz3 qz3Var2 = qz3Var.F;
        qz3Var2.getClass();
        return qz3Var2;
    }

    public static final qz3 P(hc1 hc1Var) {
        if (!((kq3) hc1Var).k.x) {
            rl2.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        qz3 qz3VarO = O(hc1Var, 2);
        if (!qz3VarO.Y0().x) {
            rl2.b("LayoutCoordinates is not attached.");
        }
        return qz3VarO;
    }

    public static final i63 Q(hc1 hc1Var) {
        qz3 qz3Var = ((kq3) hc1Var).k.r;
        if (qz3Var != null) {
            return qz3Var.E;
        }
        rl2.c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        lw.m();
        return null;
    }

    public static final q84 R(hc1 hc1Var) {
        q84 q84Var = Q(hc1Var).x;
        if (q84Var != null) {
            return q84Var;
        }
        rl2.c("This node does not have an owner.");
        lw.m();
        return null;
    }

    public static lq3 S(lq3 lq3Var, boolean z2, gt3 gt3Var, k75 k75Var, boolean z3, z72 z72Var) {
        lq3 lq3VarY0;
        if (k75Var != null) {
            lq3VarY0 = new ik5(z2, gt3Var, k75Var, z3, z72Var);
        } else if (k75Var == null) {
            lq3VarY0 = new ik5(z2, gt3Var, null, z3, z72Var);
        } else {
            iq3 iq3Var = iq3.k;
            lq3VarY0 = gt3Var != null ? lk2.a(iq3Var, gt3Var, k75Var).y0(new ik5(z2, gt3Var, null, z3, z72Var)) : he.s(iq3Var, new kk5(k75Var, z2, z3, z72Var));
        }
        return lq3Var.y0(lq3VarY0);
    }

    public static final Shader.TileMode T(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i == 3) {
            return Build.VERSION.SDK_INT >= 31 ? z78.a() : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }

    public static final String U(byte b) {
        if (b == 1) {
            return "quotation mark '\"'";
        }
        if (b == 2) {
            return "string escape sequence '\\'";
        }
        if (b == 4) {
            return "comma ','";
        }
        if (b == 5) {
            return "colon ':'";
        }
        if (b == 6) {
            return "start of the object '{'";
        }
        if (b == 7) {
            return "end of the object '}'";
        }
        if (b == 8) {
            return "start of the array '['";
        }
        if (b == 9) {
            return "end of the array ']'";
        }
        if (b == 10) {
            return "end of the input";
        }
        return b == 127 ? "invalid token" : "valid token";
    }

    public static final Object V(Object obj) {
        bk2 bk2Var = obj instanceof bk2 ? (bk2) obj : null;
        return bk2Var != null ? bk2Var.a : obj;
    }

    public static final List W(int i, int i2, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return lq1.k;
        }
        ArrayList arrayList2 = new ArrayList(list);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            da3 da3Var = (da3) arrayList.get(i3);
            int index = da3Var.getIndex();
            if (i <= index && index <= i2) {
                arrayList2.add(da3Var);
            }
        }
        ms0.r0(arrayList2, F);
        return arrayList2;
    }

    public static final void X(int i, int i2) {
        if (i < 0 || i >= i2) {
            lw.f(ps4.j("index (", i, ") is out of bound of [0, ", i2, ")"));
        }
    }

    public static al c(float f) {
        return new al(Float.valueOf(f), M, Float.valueOf(0.01f), 8);
    }

    public static final n60 d(float f, long j) {
        return new n60(f, new lw5(j));
    }

    public static final void e(rl5 rl5Var, mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(-614342087);
        int i2 = (z92Var.h(rl5Var) ? 4 : 2) | i;
        byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.W(-1009319487);
            hq2.e(rl5Var.g(), mv0Var, z92Var, 48);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new qt0(rl5Var, mv0Var, i, b);
        }
    }

    public static final void g(y96 y96Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(1533506138);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(y96Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        byte b = 1;
        byte b2 = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.W(-885604480);
            hq2.e(!y96Var.i() ? iq3.k : rl3.W(b91.P(new e36(b, null, y96Var)), y96Var.y, new q96(y96Var, null), new r96(y96Var, null), new c21(y96Var, b)), mv0Var, z92Var, i2 & 112);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new st0(y96Var, mv0Var, i, b2);
        }
    }

    public static final void h(ra6 ra6Var, boolean z2, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        lq3 lq3VarP;
        z92Var.X(-1442752422);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(ra6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            z92Var.W(-1299459355);
            if (z2) {
                z92Var.W(-1299415211);
                boolean zH = z92Var.h(ra6Var);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    objK = new tt0((byte) 0, null, ra6Var);
                    z92Var.g0(objK);
                }
                lq3VarP = b91.P((o82) objK);
                z92Var.p(false);
            } else {
                z92Var.W(-1298836224);
                z92Var.p(false);
                lq3VarP = iq3.k;
            }
            hq2.e(lq3VarP, mv0Var, z92Var, (i2 >> 3) & 112);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rt0(ra6Var, z2, mv0Var, i, (byte) 0);
        }
    }

    public static final void i(nu3 nu3Var, kq3 kq3Var) {
        nu3 nu3VarA = Q(kq3Var).A();
        int i = nu3VarA.m - 1;
        Object[] objArr = nu3VarA.k;
        if (i < objArr.length) {
            while (i >= 0) {
                nu3Var.b(((i63) objArr[i]).P.f);
                i--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final z53 k(kq3 kq3Var) {
        if ((kq3Var.m & 2) != 0) {
            if (kq3Var instanceof z53) {
                return (z53) kq3Var;
            }
            if (kq3Var instanceof ic1) {
                kq3 kq3Var2 = ((ic1) kq3Var).z;
                while (kq3Var2 != 0) {
                    if (kq3Var2 instanceof z53) {
                        return (z53) kq3Var2;
                    }
                    kq3Var2 = (!(kq3Var2 instanceof ic1) || (kq3Var2.m & 2) == 0) ? kq3Var2.p : ((ic1) kq3Var2).z;
                }
            }
        }
        return null;
    }

    public static final boolean l(az5 az5Var, int i, i1 i1Var, boolean z2) {
        boolean z3;
        synchronized (J) {
            try {
                int i2 = az5Var.d;
                if (i2 == i) {
                    az5Var.c = i1Var;
                    z3 = true;
                    if (z2) {
                        az5Var.e++;
                    }
                    az5Var.d = i2 + 1;
                } else {
                    z3 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    public static final boolean n(Object obj) {
        if (obj instanceof wv5) {
            wv5 wv5Var = (wv5) obj;
            if (wv5Var.c() == lr0.H || wv5Var.c() == hq3.q || wv5Var.c() == es3.q) {
                Object value = wv5Var.getValue();
                if (value == null) {
                    return true;
                }
                return n(value);
            }
        } else if (!(obj instanceof w82) || !(obj instanceof Serializable)) {
            for (int i = 0; i < 7; i++) {
                if (v[i].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static gm0 o(long j, z92 z92Var) {
        long jB = ws0.b(j, z92Var);
        long j2 = ps0.g;
        long jB2 = ps0.b(0.38f, jB);
        gm0 gm0VarA = A((us0) z92Var.j(ws0.a));
        long j3 = j != 16 ? j : gm0VarA.a;
        if (jB == 16) {
            jB = gm0VarA.b;
        }
        long j4 = jB;
        if (j2 == 16) {
            j2 = gm0VarA.c;
        }
        long j5 = j2;
        if (jB2 == 16) {
            jB2 = gm0VarA.d;
        }
        return new gm0(j3, j4, j5, jB2);
    }

    public static km0 p() {
        return new km0(0.0f, 0.0f, 0.0f, pj6.z, pj6.y, 0.0f);
    }

    public static final byte q(char c) {
        if (c < '~') {
            return yn0.b[c];
        }
        return (byte) 0;
    }

    public static final void r(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                oh8.a(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object s(ux0 ux0Var, ox4 ox4Var) {
        if (!((kq3) ux0Var).k.x) {
            rl2.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        zl4 zl4Var = (zl4) Q(ux0Var).L;
        zl4Var.getClass();
        return qp2.g0(zl4Var, ox4Var);
    }

    public static final e12 t(e12 e12Var) {
        return e12Var instanceof vy5 ? e12Var : u(e12Var, w, x);
    }

    public static final lj1 u(e12 e12Var, k82 k82Var, o82 o82Var) {
        if (e12Var instanceof lj1) {
            lj1 lj1Var = (lj1) e12Var;
            if (lj1Var.l == k82Var && lj1Var.m == o82Var) {
                return lj1Var;
            }
        }
        return new lj1(e12Var, k82Var, o82Var);
    }

    public static final oa v(e12 e12Var, int i) {
        if (i >= 0) {
            return new oa(e12Var, i, (byte) 3);
        }
        lw.e(ps4.h(i, "Drop count should be non-negative, but had "));
        return null;
    }

    public static gm0 w(z92 z92Var) {
        us0 us0Var = (us0) z92Var.j(ws0.a);
        gm0 gm0Var = us0Var.b0;
        if (gm0Var != null) {
            return gm0Var;
        }
        gm0 gm0Var2 = new gm0(ws0.d(us0Var, lm7.b()), ws0.a(us0Var, ws0.d(us0Var, lm7.b())), rl3.w(ps0.b(lm7.g(), ws0.d(us0Var, lm7.e())), ws0.d(us0Var, lm7.e())), ps0.b(0.38f, ws0.a(us0Var, ws0.d(us0Var, lm7.b()))));
        us0Var.b0 = gm0Var2;
        return gm0Var2;
    }

    public static km0 x() {
        return new km0(lm7.c(), lm7.k(), lm7.i(), lm7.j(), lm7.h(), lm7.f());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void y(f12 f12Var, Object obj, Object obj2, h11 h11Var) {
        e22 e22Var;
        if (h11Var instanceof e22) {
            e22Var = (e22) h11Var;
            int i = e22Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                e22Var.m = i - Integer.MIN_VALUE;
            } else {
                e22Var = new e22(h11Var);
            }
        } else {
            e22Var = new e22(h11Var);
        }
        Object obj3 = e22Var.l;
        int i2 = e22Var.m;
        if (i2 == 0) {
            et2.M(obj3);
            e22Var.k = obj2;
            e22Var.m = 1;
            if (f12Var.d(obj, e22Var) == e31.k) {
                return;
            }
        } else if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            obj2 = e22Var.k;
            et2.M(obj3);
        }
        throw new h(obj2);
    }

    public static s21 z(s21 s21Var, t21 t21Var) {
        t21Var.getClass();
        if (qp2.o(s21Var.getKey(), t21Var)) {
            return s21Var;
        }
        return null;
    }

    public abstract View J(int i);

    public abstract boolean K();
}
