package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.KeyEvent;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hq2 {
    public static final boolean A(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != 0.0f) {
            float f30 = 1.0f / f29;
            fArr2[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
            fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
            fArr2[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
            fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
            float f31 = -f5;
            fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
            fArr2[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
            float f32 = -f13;
            fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
            fArr2[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
            fArr2[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
            fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
            fArr2[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
            fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
            fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
            fArr2[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
            fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
            fArr2[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        }
        return !(f29 == 0.0f);
    }

    public static final boolean B(Object obj) {
        return obj == qp2.a;
    }

    public static final boolean C(int i, KeyEvent keyEvent) {
        return no8.b(ko8.a(keyEvent)) == i;
    }

    public static final gm2 D(o82 o82Var, k82 k82Var) {
        i0 i0Var = new i0(o82Var, (byte) 8);
        pj6.S(1, k82Var);
        return new gm2(i0Var, k82Var);
    }

    public static List E(eu5 eu5Var, int i, eu5 eu5Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iT = eu5Var.t(i);
        int i2 = i + iT;
        int iF = eu5Var.f(eu5Var.b, eu5Var.q(i));
        int iF2 = eu5Var.f(eu5Var.b, eu5Var.q(i2));
        int i3 = iF2 - iF;
        boolean z5 = i >= 0 && (eu5Var.b[(eu5Var.q(i) * 5) + 1] & 201326592) != 0;
        eu5Var2.v(iT);
        eu5Var2.w(i3, eu5Var2.t);
        if (eu5Var.g < i2) {
            eu5Var.A(i2);
        }
        if (eu5Var.k < iF2) {
            eu5Var.B(iF2, i2);
        }
        int[] iArr = eu5Var2.b;
        int i4 = eu5Var2.t;
        int i5 = i4 * 5;
        ix.v0(i5, i * 5, i2 * 5, eu5Var.b, iArr);
        Object[] objArr = eu5Var2.c;
        int i6 = eu5Var2.i;
        System.arraycopy(eu5Var.c, iF, objArr, i6, i3);
        int i7 = eu5Var2.v;
        iArr[i5 + 2] = i7;
        int i8 = i4 - i;
        int i9 = i4 + iT;
        int iF3 = i6 - eu5Var2.f(iArr, i4);
        int i10 = eu5Var2.m;
        int i11 = eu5Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i12 = i10;
        int i13 = i4;
        while (i13 < i9) {
            if (i13 != i4) {
                int i14 = (i13 * 5) + 2;
                iArr[i14] = iArr[i14] + i8;
            }
            int[] iArr2 = iArr;
            iArr2[(i13 * 5) + 4] = eu5.h(eu5Var2.f(iArr, i13) + iF3, i12 < i13 ? 0 : eu5Var2.k, i11, length);
            if (i13 == i12) {
                i12++;
            }
            i13++;
            i4 = i4;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        eu5Var2.m = i12;
        int iB = du5.b(eu5Var.d, i, eu5Var.o());
        int iB2 = du5.b(eu5Var.d, i2, eu5Var.o());
        if (iB < iB2) {
            ArrayList arrayList = eu5Var.d;
            ArrayList arrayList2 = new ArrayList(iB2 - iB);
            for (int i15 = iB; i15 < iB2; i15++) {
                t92 t92Var = (t92) arrayList.get(i15);
                t92Var.a += i8;
                arrayList2.add(t92Var);
            }
            eu5Var2.d.addAll(du5.b(eu5Var2.d, eu5Var2.t, eu5Var2.o()), arrayList2);
            arrayList.subList(iB, iB2).clear();
            list = arrayList2;
        } else {
            list = lq1.k;
        }
        if (!list.isEmpty()) {
            HashMap map = eu5Var.e;
            HashMap map2 = eu5Var2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                }
            }
        }
        int i17 = eu5Var2.v;
        eu5Var2.N(i7);
        int iD = eu5Var.D(eu5Var.b, i);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iD >= 0;
            if (z7) {
                eu5Var.O();
                eu5Var.a(iD - eu5Var.t);
                eu5Var.O();
            }
            eu5Var.a(i - eu5Var.t);
            boolean zG = eu5Var.G();
            if (z7) {
                eu5Var.L();
                eu5Var.i();
                eu5Var.L();
                eu5Var.i();
            }
            z4 = zG;
        } else {
            boolean zH = eu5Var.H(i, iT);
            eu5Var.I(iF, i3, i - 1);
            z4 = zH;
        }
        if (z4) {
            ix0.a("Unexpectedly removed anchors");
        }
        int i18 = eu5Var2.o;
        int i19 = iArr3[i5 + 1];
        eu5Var2.o = i18 + ((1073741824 & i19) != 0 ? 1 : i19 & 67108863);
        if (z2) {
            eu5Var2.t = i9;
            eu5Var2.i = i6 + i3;
        }
        if (z6) {
            eu5Var2.S(i7);
        }
        return list;
    }

    public static final sb5 F(z92 z92Var) {
        z92Var.W(1967007413);
        Object[] objArr = new Object[0];
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = new ol3((byte) 10);
            z92Var.g0(objK);
        }
        sb5 sb5Var = (sb5) ip2.D(objArr, sb5.o, (z72) objK, z92Var, 384);
        sb5Var.m = (ub5) z92Var.j(wb5.a);
        z92Var.p(false);
        return sb5Var;
    }

    public static final float G(long j, float f, wc1 wc1Var) {
        float fC;
        long jB = qc6.b(j);
        if (rc6.a(jB, 4294967296L)) {
            if (wc1Var.e0() <= 1.05d) {
                return wc1Var.J0(j);
            }
            fC = qc6.c(j) / qc6.c(wc1Var.M(f));
        } else {
            if (!rc6.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = qc6.c(j);
        }
        return fC * f;
    }

    public static final void H(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(rl3.X(j)), i, i2, 33);
        }
    }

    public static final void I(Spannable spannable, long j, wc1 wc1Var, int i, int i2) {
        long jB = qc6.b(j);
        if (rc6.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(rl3.U(wc1Var.J0(j)), false), i, i2, 33);
        } else if (rc6.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(qc6.c(j)), i, i2, 33);
        }
    }

    public static final void J(n64 n64Var, int i, Object obj) {
        n64Var.f[(n64Var.g - n64Var.b[n64Var.c - 1].b) + i] = obj;
    }

    public static final void K(n64 n64Var, int i, Object obj, int i2, Object obj2) {
        int i3 = n64Var.g - n64Var.b[n64Var.c - 1].b;
        Object[] objArr = n64Var.f;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    public static final Object L(pd5 pd5Var, boolean z, Object obj, o82 o82Var) {
        Object ku0Var;
        Object objW;
        try {
            if (o82Var instanceof s10) {
                pj6.S(2, o82Var);
                ku0Var = o82Var.invoke(obj, pd5Var);
            } else {
                ku0Var = vp2.C(o82Var, obj, pd5Var);
            }
        } catch (ni1 e) {
            Throwable th = e.k;
            pd5Var.V(new ku0(th, false));
            throw th;
        } catch (Throwable th2) {
            ku0Var = new ku0(th2, false);
        }
        e31 e31Var = e31.k;
        if (ku0Var == e31Var || (objW = pd5Var.W(ku0Var)) == t60.z) {
            return e31Var;
        }
        pd5Var.m0();
        if (!(objW instanceof ku0)) {
            return t60.V(objW);
        }
        if (!z) {
            Throwable th3 = ((ku0) objW).a;
            if ((th3 instanceof ce6) && ((ce6) th3).k == pd5Var) {
                if (ku0Var instanceof ku0) {
                    throw ((ku0) ku0Var).a;
                }
                return ku0Var;
            }
        }
        throw ((ku0) objW).a;
    }

    public static final int M(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public static final void N(mm mmVar, om omVar) {
        omVar.l.setValue(mmVar.e.getValue());
        tm tmVar = omVar.m;
        tm tmVar2 = mmVar.f;
        int iB = tmVar.b();
        for (int i = 0; i < iB; i++) {
            tmVar.e(i, tmVar2.a(i));
        }
        omVar.o = mmVar.h;
        omVar.n = mmVar.g;
        omVar.p = ((Boolean) mmVar.i.getValue()).booleanValue();
    }

    public static qp6 O(int i, String str) {
        return new qp6(new zm2(0, 0, 0, 0), str);
    }

    public static final void a(final z72 z72Var, lq3 lq3Var, ka3 ka3Var, ba3 ba3Var, z92 z92Var, final int i) {
        ba3 ba3Var2;
        final ka3 ka3Var2;
        final lq3 lq3Var2;
        z92Var.X(1055276397);
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i | (z92Var.f(lq3Var) ? 32 : 16) | (z92Var.f(ka3Var) ? 256 : 128) | (z92Var.f(ba3Var) ? 2048 : 1024);
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            ba3Var2 = ba3Var;
            z93 z93Var = new z93(ka3Var, lq3Var, ba3Var2, ip2.E(z72Var, z92Var), (byte) 0);
            ka3Var2 = ka3Var;
            lq3Var2 = lq3Var;
            ao2.b(ds3.e0(-933153643, z93Var, z92Var), z92Var, 6);
        } else {
            ba3Var2 = ba3Var;
            ka3Var2 = ka3Var;
            lq3Var2 = lq3Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final ba3 ba3Var3 = ba3Var2;
            s05VarR.d = new o82(lq3Var2, ka3Var2, ba3Var3, i) { // from class: com.aibrowser.runtime.aa3
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ ka3 m;
                public final /* synthetic */ ba3 n;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    hq2.a(this.k, this.l, this.m, this.n, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final kt4 b(String str) {
        if (!j06.o0(str)) {
            return nt4.a(str);
        }
        lw.n("Blank serial names are prohibited");
        return null;
    }

    public static final void c(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        lq3 lq3Var2;
        mv0 mv0Var2;
        z92Var.X(790527681);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                hi4 hi4Var = new hi4(null, lr0.H);
                z92Var.g0(hi4Var);
                objK = hi4Var;
            }
            ku3 ku3Var = (ku3) objK;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new f21(ku3Var, (byte) 3);
                z92Var.g0(objK2);
            }
            z72 z72Var = (z72) objK2;
            fq4 fq4Var = qb1.a;
            l20 l20VarM = b91.m(ds3.h, z92Var, 6);
            lq3Var2 = lq3Var;
            mv0Var2 = mv0Var;
            b91.g(new rx4[]{x66.b.a(he.e0(z72Var, z92Var, 2)), x66.a.a(l20VarM)}, ds3.e0(1070596993, new gh1(lq3Var2, ku3Var, mv0Var2, l20VarM, z72Var, (byte) 1), z92Var), z92Var, 56);
        } else {
            lq3Var2 = lq3Var;
            mv0Var2 = mv0Var;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new pn4(lq3Var2, mv0Var2, i, b);
        }
    }

    public static final void d(final long j, final jc6 jc6Var, final o82 o82Var, z92 z92Var, final int i) {
        int i2;
        z92Var.X(-684938728);
        if ((i & 6) == 0) {
            i2 = (z92Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(jc6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(o82Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            zn1 zn1Var = mb6.a;
            b91.g(new rx4[]{e01.a.a(new ps0(j)), zn1Var.a(((jc6) z92Var.j(zn1Var)).d(jc6Var))}, o82Var, z92Var, ((i2 >> 3) & 112) | 8);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.qx4
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    hq2.d(j, jc6Var, o82Var, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void e(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(155925518);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            boolean z = z92Var.j(x66.a) != null;
            boolean z2 = z92Var.j(x66.b) != null;
            if (z && z2) {
                z92Var.W(-1977187922);
                am3 am3VarC = g70.c(lr0.l, true);
                int iHashCode = Long.hashCode(z92Var.T);
                zl4 zl4VarL = z92Var.l();
                lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
                xw0.c.getClass();
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(i63.c0);
                } else {
                    z92Var.j0();
                }
                qu2.M(wz7.p, z92Var, am3VarC);
                qu2.M(wz7.o, z92Var, zl4VarL);
                qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                qu2.F(z92Var);
                qu2.M(wz7.n, z92Var, lq3VarD0);
                mv0Var.invoke(z92Var, Integer.valueOf((i2 >> 3) & 14));
                z92Var.p(true);
                z92Var.p(false);
            } else if (z) {
                z92Var.W(-1976997706);
                he.d(lq3Var, mv0Var, z92Var, i2 & 126);
                z92Var.p(false);
            } else if (z2) {
                z92Var.W(-1976846922);
                qb1.d(lq3Var, mv0Var, z92Var, i2 & 126);
                z92Var.p(false);
            } else {
                z92Var.W(-1976716505);
                c(lq3Var, mv0Var, z92Var, i2 & 126);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new pn4(lq3Var, mv0Var, i, b);
        }
    }

    public static final void f(z72 z72Var, z92 z92Var, int i) {
        s05 s05VarR;
        tf2 tf2Var;
        x72 x72Var;
        z92Var.X(-2047119994);
        byte b = 2;
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            y72 y72Var = (y72) z92Var.j(bh3.a);
            Context context = null;
            if (y72Var == null) {
                z92Var.W(-571362883);
                View view = (View) z92Var.j(ie.f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        y72Var = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.report_drawn);
                    y72 y72Var2 = tag instanceof y72 ? (y72) tag : null;
                    if (y72Var2 != null) {
                        y72Var = y72Var2;
                        break;
                    } else {
                        Object objX = et2.x(view);
                        view = objX instanceof View ? (View) objX : null;
                    }
                }
            } else {
                z92Var.W(-571365177);
            }
            z92Var.p(false);
            if (y72Var == null) {
                z92Var.W(-571361040);
                for (Context baseContext = (Context) z92Var.j(ie.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof y72) {
                        context = baseContext;
                        break;
                    }
                }
                y72Var = (y72) context;
            } else {
                z92Var.W(-571365101);
            }
            z92Var.p(false);
            if (y72Var == null || (x72Var = (x72) ((zu0) y72Var).q.getValue()) == null) {
                s05VarR = z92Var.r();
                if (s05VarR == null) {
                    return;
                } else {
                    tf2Var = new tf2(z72Var, i, b2);
                }
            } else {
                boolean zH = z92Var.h(x72Var) | ((i2 & 14) == 4);
                Object objK = z92Var.K();
                if (zH || objK == dx0.a) {
                    objK = new i50(x72Var, z72Var, (byte) 9);
                    z92Var.g0(objK);
                }
                rl3.g(x72Var, z72Var, (k82) objK, z92Var);
            }
            s05VarR.d = tf2Var;
        }
        z92Var.Q();
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            tf2Var = new tf2(z72Var, i, b);
            s05VarR.d = tf2Var;
        }
    }

    public static final Object g(float f, float f2, float f3, nm nmVar, o82 o82Var, x26 x26Var) {
        ji6 ji6Var = t60.M;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        k82 k82Var = ji6Var.a;
        tm tmVarC = (tm) k82Var.A(f6);
        if (tmVarC == null) {
            tmVarC = ((tm) k82Var.A(f4)).c();
        }
        tm tmVar = tmVarC;
        Object objH = h(new om(ji6Var, f4, tmVar, 56), new h56(nmVar, ji6Var, f4, f5, tmVar), Long.MIN_VALUE, new b6(o82Var, (byte) 28), x26Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objH != e31Var) {
            objH = nm6Var;
        }
        return objH == e31Var ? objH : nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final Object h(om omVar, jm jmVar, long j, final k82 k82Var, h11 h11Var) {
        u26 u26Var;
        final m15 m15Var;
        final om omVar2;
        om omVar3;
        m15 m15Var2;
        Object objC;
        k82 k82Var2;
        mm mmVar;
        mm mmVar2;
        Object objC2;
        final jm jmVar2 = jmVar;
        wz7 wz7Var = wz7.t;
        if (h11Var instanceof u26) {
            u26Var = (u26) h11Var;
            int i = u26Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                u26Var.p = i - Integer.MIN_VALUE;
            } else {
                u26Var = new u26(h11Var);
            }
        } else {
            u26Var = new u26(h11Var);
        }
        u26 u26Var2 = u26Var;
        Object obj = u26Var2.o;
        int i2 = u26Var2.p;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            final Object objF = jmVar2.f(0L);
            final tm tmVarD = jmVar2.d(0L);
            m15Var = new m15();
            if (j == Long.MIN_VALUE) {
                try {
                    final float fU = u(u26Var2.getContext());
                    omVar2 = omVar;
                    try {
                        k82 k82Var3 = new k82() { // from class: com.aibrowser.runtime.r26
                            @Override // com.aibrowser.runtime.k82
                            public final Object A(Object obj2) {
                                long jLongValue = ((Long) obj2).longValue();
                                jm jmVar3 = jmVar2;
                                ji6 ji6VarC = jmVar3.c();
                                Object objG = jmVar3.g();
                                om omVar4 = omVar2;
                                mm mmVar3 = new mm(objF, ji6VarC, tmVarD, jLongValue, objG, jLongValue, new s26(omVar4, (byte) 1));
                                hq2.p(mmVar3, jLongValue, fU, jmVar3, omVar4, k82Var);
                                m15Var.k = mmVar3;
                                return nm6.a;
                            }
                        };
                        m15Var2 = m15Var;
                        try {
                            u26Var2.k = omVar2;
                            u26Var2.l = jmVar2;
                            u26Var2.m = k82Var;
                            u26Var2.n = m15Var2;
                            u26Var2.p = 1;
                            if (!jmVar2.a()) {
                                objC = ip2.q(u26Var2.getContext()).c(u26Var2, new rv5(k82Var3, (byte) 1));
                            } else {
                                if (u26Var2.getContext().b0(wz7Var) != null) {
                                    throw new ClassCastException();
                                }
                                objC = ip2.q(u26Var2.getContext()).c(u26Var2, k82Var3);
                            }
                            if (objC != e31Var) {
                                omVar3 = omVar2;
                                k82Var2 = k82Var;
                                m15Var = m15Var2;
                            }
                            return e31Var;
                        } catch (CancellationException e) {
                            e = e;
                            omVar3 = omVar2;
                            m15Var = m15Var2;
                            mmVar = (mm) m15Var.k;
                            if (mmVar != null) {
                                mmVar.i.setValue(Boolean.FALSE);
                            }
                            mmVar2 = (mm) m15Var.k;
                            if (mmVar2 != null) {
                                omVar3.p = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        omVar3 = omVar2;
                        mmVar = (mm) m15Var.k;
                        if (mmVar != null) {
                            mmVar.i.setValue(Boolean.FALSE);
                        }
                        mmVar2 = (mm) m15Var.k;
                        if (mmVar2 != null && mmVar2.g == omVar3.n) {
                            omVar3.p = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    omVar2 = omVar;
                }
            } else {
                m15Var2 = m15Var;
                try {
                    mm mmVar3 = new mm(objF, jmVar2.c(), tmVarD, j, jmVar2.g(), j, new s26(omVar, (byte) 0));
                    p(mmVar3, j, u(u26Var2.getContext()), jmVar2, omVar, k82Var);
                    m15Var2.k = mmVar3;
                    omVar3 = omVar;
                    jmVar2 = jmVar;
                    k82Var2 = k82Var;
                    m15Var = m15Var2;
                } catch (CancellationException e4) {
                    e = e4;
                    omVar3 = omVar;
                    m15Var = m15Var2;
                    mmVar = (mm) m15Var.k;
                    if (mmVar != null) {
                        mmVar.i.setValue(Boolean.FALSE);
                    }
                    mmVar2 = (mm) m15Var.k;
                    if (mmVar2 != null) {
                        omVar3.p = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15Var = u26Var2.n;
            k82Var2 = u26Var2.m;
            jmVar2 = u26Var2.l;
            omVar3 = u26Var2.k;
            try {
                et2.M(obj);
            } catch (CancellationException e5) {
                e = e5;
                mmVar = (mm) m15Var.k;
                if (mmVar != null) {
                    mmVar.i.setValue(Boolean.FALSE);
                }
                mmVar2 = (mm) m15Var.k;
                if (mmVar2 != null) {
                    omVar3.p = false;
                }
                throw e;
            }
        }
        do {
            Object obj2 = m15Var.k;
            obj2.getClass();
            if (!((Boolean) ((mm) obj2).i.getValue()).booleanValue()) {
                return nm6.a;
            }
            final float fU2 = u(u26Var2.getContext());
            final m15 m15Var3 = m15Var;
            final k82 k82Var4 = k82Var2;
            final jm jmVar3 = jmVar2;
            final om omVar4 = omVar3;
            try {
                k82 k82Var5 = new k82() { // from class: com.aibrowser.runtime.t26
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj3) {
                        long jLongValue = ((Long) obj3).longValue();
                        Object obj4 = m15Var3.k;
                        obj4.getClass();
                        hq2.p((mm) obj4, jLongValue, fU2, jmVar3, omVar4, k82Var4);
                        return nm6.a;
                    }
                };
                m15Var = m15Var3;
                jmVar2 = jmVar3;
                omVar3 = omVar4;
                k82Var2 = k82Var4;
                u26Var2.k = omVar3;
                u26Var2.l = jmVar2;
                u26Var2.m = k82Var2;
                u26Var2.n = m15Var;
                u26Var2.p = 2;
                if (!jmVar2.a()) {
                    objC2 = ip2.q(u26Var2.getContext()).c(u26Var2, new rv5(k82Var5, (byte) 1));
                } else {
                    if (u26Var2.getContext().b0(wz7Var) != null) {
                        throw new ClassCastException();
                    }
                    objC2 = ip2.q(u26Var2.getContext()).c(u26Var2, k82Var5);
                }
            } catch (CancellationException e6) {
                e = e6;
                m15Var = m15Var3;
                omVar3 = omVar4;
                mmVar = (mm) m15Var.k;
                if (mmVar != null) {
                    mmVar.i.setValue(Boolean.FALSE);
                }
                mmVar2 = (mm) m15Var.k;
                if (mmVar2 != null) {
                    omVar3.p = false;
                }
                throw e;
            }
        } while (objC2 != e31Var);
        return e31Var;
    }

    public static final Object i(om omVar, Float f, nm nmVar, boolean z, k82 k82Var, h11 h11Var) {
        Object objH = h(omVar, new h56(nmVar, omVar.k, omVar.l.getValue(), f, omVar.m), z ? omVar.n : Long.MIN_VALUE, k82Var, h11Var);
        return objH == e31.k ? objH : nm6.a;
    }

    public static /* synthetic */ Object j(om omVar, Float f, qx5 qx5Var, boolean z, k82 k82Var, h11 h11Var, int i) {
        if ((i & 2) != 0) {
            qx5Var = b91.R(0.0f, 0.0f, null, 7);
        }
        qx5 qx5Var2 = qx5Var;
        if ((i & 8) != 0) {
            k82Var = new xn5((byte) 6);
        }
        return i(omVar, f, qx5Var2, z, k82Var, h11Var);
    }

    public static final pn5 k(String str, et2 et2Var, nn5[] nn5VarArr, k82 k82Var) {
        if (j06.o0(str)) {
            lw.n("Blank serial names are prohibited");
            return null;
        }
        if (et2Var.equals(s06.b)) {
            lw.n("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        hq0 hq0Var = new hq0(str);
        k82Var.A(hq0Var);
        return new pn5(str, et2Var, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
    }

    public static pn5 l(String str, et2 et2Var, nn5[] nn5VarArr) {
        if (j06.o0(str)) {
            lw.n("Blank serial names are prohibited");
            return null;
        }
        if (et2Var.equals(s06.b)) {
            lw.n("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        hq0 hq0Var = new hq0(str);
        return new pn5(str, et2Var, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
    }

    public static void m(Object obj) {
        if (obj != null) {
            return;
        }
        zu3.f("Cannot return null from a non-@Nullable @Provides method");
    }

    public static qw6 n(z92 z92Var) {
        View view = (View) z92Var.j(ie.f);
        qw6 qw6VarW = w(view);
        boolean zH = z92Var.h(qw6VarW) | z92Var.h(view);
        Object objK = z92Var.K();
        if (zH || objK == dx0.a) {
            objK = new i50(qw6VarW, view, (byte) 23);
            z92Var.g0(objK);
        }
        rl3.f(qw6VarW, (k82) objK, z92Var);
        return qw6VarW;
    }

    public static final long o() {
        return Thread.currentThread().getId();
    }

    public static final void p(mm mmVar, long j, float f, jm jmVar, om omVar, k82 k82Var) {
        long jB = f == 0.0f ? jmVar.b() : (long) ((j - mmVar.c) / f);
        mmVar.g = j;
        mmVar.e.setValue(jmVar.f(jB));
        mmVar.f = jmVar.d(jB);
        if (jmVar.e(jB)) {
            mmVar.h = mmVar.g;
            mmVar.i.setValue(Boolean.FALSE);
        }
        N(mmVar, omVar);
        k82Var.A(mmVar);
    }

    public static final int q(int i, List list) {
        int i2;
        byte b;
        int i3 = ((ih4) is0.N0(list)).c;
        if (i > ((ih4) is0.N0(list)).c) {
            sl2.a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            ih4 ih4Var = (ih4) list.get(i2);
            if (ih4Var.b > i) {
                b = 1;
            } else {
                b = ih4Var.c <= i ? (byte) -1 : (byte) 0;
            }
            if (b >= 0) {
                if (b <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        int size2 = list.size();
        String strA = bg3.a(list, null, new hn2((byte) 27), 31);
        StringBuilder sbQ = ps4.q("Found paragraph index ", i2, " should be in range [0, ", size2, ").\nDebug info: index=");
        sbQ.append(i);
        sbQ.append(", paragraphs=[");
        sbQ.append(strA);
        sbQ.append("]");
        sl2.a(sbQ.toString());
        return i2;
    }

    public static final int r(int i, List list) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ih4 ih4Var = (ih4) list.get(i3);
            if (ih4Var.d > i) {
                b = 1;
            } else {
                b = ih4Var.e <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int s(ArrayList arrayList, float f) {
        byte b;
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((ih4) is0.N0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            ih4 ih4Var = (ih4) arrayList.get(i2);
            if (ih4Var.f > f) {
                b = 1;
            } else {
                b = ih4Var.g <= f ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i = i2 + 1;
            } else {
                if (b <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void t(ArrayList arrayList, long j, k82 k82Var) {
        int size = arrayList.size();
        for (int iQ = q(zb6.g(j), arrayList); iQ < size; iQ++) {
            ih4 ih4Var = (ih4) arrayList.get(iQ);
            if (ih4Var.b >= zb6.f(j)) {
                return;
            }
            if (ih4Var.b != ih4Var.c) {
                k82Var.A(ih4Var);
            }
        }
    }

    public static final float u(u21 u21Var) {
        jr3 jr3Var = (jr3) u21Var.b0(es3.o);
        float fX = jr3Var != null ? jr3Var.x() : 1.0f;
        if (fX >= 0.0f) {
            return fX;
        }
        wr4.b("negative scale factor");
        return fX;
    }

    public static final Object v(vl3 vl3Var) {
        Object objJ = vl3Var.J();
        t53 t53Var = objJ instanceof t53 ? (t53) objJ : null;
        if (t53Var != null) {
            return t53Var.y;
        }
        return null;
    }

    public static qw6 w(View view) {
        qw6 qw6Var;
        WeakHashMap weakHashMap = qw6.w;
        synchronized (weakHashMap) {
            try {
                Object qw6Var2 = weakHashMap.get(view);
                if (qw6Var2 == null) {
                    qw6Var2 = new qw6(view);
                    weakHashMap.put(view, qw6Var2);
                }
                qw6Var = (qw6) qw6Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qw6Var;
    }

    public static final yj5 x(Object obj) {
        if (obj != qp2.a) {
            return (yj5) obj;
        }
        lw.r("Does not contain segment");
        return null;
    }

    public static final o31 y(ns6 ns6Var) {
        return ns6Var instanceof yd2 ? ((yd2) ns6Var).e() : m31.b;
    }

    public static final ks6 z(ns6 ns6Var) {
        return ns6Var instanceof yd2 ? ((yd2) ns6Var).d() : ub1.b;
    }
}
