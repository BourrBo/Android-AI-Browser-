package com.aibrowser.runtime;

import android.R;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.text.Layout;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp2 {
    public static final nv5 a = new nv5("CLOSED", (byte) 6);
    public static final vs0 b = vs0.v;
    public static final vs0 c = vs0.y;
    public static final tm5 d = new tm5("TestTagsAsResourceId", false, new qc5((byte) 15));
    public static final tm5 e = new tm5("AccessibilityClassName", true, new qc5((byte) 7));
    public static final tm5 f = new tm5("CredentialRequest", false, new qc5((byte) 16));
    public static final Object g = new Object();
    public static final lr0 h = new lr0((byte) 22);

    public static int A(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int B(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static final zg C(e12 e12Var) {
        en0.b.getClass();
        int i = dn0.b;
        if (1 >= i) {
            i = 1;
        }
        int i2 = i - 1;
        boolean z = e12Var instanceof hn0;
        kd0 kd0Var = kd0.k;
        if (z) {
            hn0 hn0Var = (hn0) e12Var;
            kd0 kd0Var2 = hn0Var.m;
            e12 e12VarD = hn0Var.d();
            if (e12VarD != null) {
                int i3 = hn0Var.l;
                if (i3 != -3 && i3 != -2 && i3 != 0) {
                    i2 = i3;
                } else if (kd0Var2 != kd0Var || i3 == 0) {
                    i2 = 0;
                }
                return new zg(i2, kd0Var2, hn0Var.k, e12VarD);
            }
        }
        return new zg(i2, kd0Var, iq1.k, e12Var);
    }

    public static om D(om omVar, float f2) {
        float f3 = ((pm) omVar.m).a;
        return new om(omVar.k, Float.valueOf(f2), new pm(f3), omVar.n, omVar.o, omVar.p);
    }

    public static final Object E(o82 o82Var, g11 g11Var) {
        pd5 pd5Var = new pd5(g11Var, g11Var.getContext());
        return hq2.L(pd5Var, true, pd5Var, o82Var);
    }

    public static df3 F() {
        return new df3(10);
    }

    public static final lq3 G(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new vm1(k82Var));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b1  */
    public static final void H(zm1 zm1Var, sc2 sc2Var) {
        float f2;
        float f3;
        zg zgVarK;
        float f4;
        float f5;
        Matrix matrix;
        pl0 pl0VarV = zm1Var.r0().v();
        sc2 sc2Var2 = (sc2) zm1Var.r0().m;
        xc2 xc2Var = sc2Var.a;
        xc2 xc2Var2 = sc2Var.a;
        RenderNode renderNode = xc2Var.c;
        if (sc2Var.s) {
            return;
        }
        long j = sc2Var.h;
        Canvas canvasA = vc.a(pl0VarV);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j2 = sc2Var.t;
            float f6 = (int) (j2 >> 32);
            float f7 = f6 - sc2Var.v;
            float f8 = (int) (j2 & 4294967295L);
            float f9 = f8 - sc2Var.w;
            long j3 = sc2Var.u;
            float f10 = f6 + ((int) (j3 >> 32)) + sc2Var.x;
            float f11 = f8 + ((int) (j3 & 4294967295L)) + sc2Var.y;
            float f12 = xc2Var2.h;
            g50 g50Var = xc2Var.j;
            int i = xc2Var.i;
            if (f12 >= 1.0f) {
                f2 = f11;
                if (i == 3 && g50Var == null) {
                    f3 = f9;
                    if (xc2Var.F != 1) {
                        canvasA.save();
                        canvasA = canvasA;
                        f4 = f7;
                        f5 = f3;
                    }
                    canvasA.translate(f4, f5);
                    matrix = xc2Var.f;
                    if (matrix == null) {
                        matrix = new Matrix();
                        xc2Var.f = matrix;
                    }
                    renderNode.getMatrix(matrix);
                    matrix.preTranslate(sc2Var.v, sc2Var.w);
                    canvasA.concat(matrix);
                    sc2Var.h = c34.e(sc2Var.h, (((long) Float.floatToRawIntBits(sc2Var.w)) & 4294967295L) | (((long) Float.floatToRawIntBits(sc2Var.v)) << 32));
                }
                zgVarK = sc2Var.p;
                if (zgVarK == null) {
                    zgVarK = pj6.K();
                    sc2Var.p = zgVarK;
                }
                zgVarK.e(f12);
                zgVarK.f(i);
                zgVarK.h(g50Var);
                Paint paint = (Paint) zgVarK.c;
                canvasA = canvasA;
                f4 = f7;
                f5 = f3;
                canvasA.saveLayer(f4, f5, f10, f2, paint);
                canvasA.translate(f4, f5);
                matrix = xc2Var.f;
                if (matrix == null) {
                    matrix = new Matrix();
                    xc2Var.f = matrix;
                }
                renderNode.getMatrix(matrix);
                matrix.preTranslate(sc2Var.v, sc2Var.w);
                canvasA.concat(matrix);
                sc2Var.h = c34.e(sc2Var.h, (((long) Float.floatToRawIntBits(sc2Var.w)) & 4294967295L) | (((long) Float.floatToRawIntBits(sc2Var.v)) << 32));
            } else {
                f2 = f11;
            }
            f3 = f9;
            zgVarK = sc2Var.p;
            if (zgVarK == null) {
                zgVarK = pj6.K();
                sc2Var.p = zgVarK;
            }
            zgVarK.e(f12);
            zgVarK.f(i);
            zgVarK.h(g50Var);
            Paint paint2 = (Paint) zgVarK.c;
            canvasA = canvasA;
            f4 = f7;
            f5 = f3;
            canvasA.saveLayer(f4, f5, f10, f2, paint2);
            canvasA.translate(f4, f5);
            matrix = xc2Var.f;
            if (matrix == null) {
                matrix = new Matrix();
                xc2Var.f = matrix;
            }
            renderNode.getMatrix(matrix);
            matrix.preTranslate(sc2Var.v, sc2Var.w);
            canvasA.concat(matrix);
            sc2Var.h = c34.e(sc2Var.h, (((long) Float.floatToRawIntBits(sc2Var.w)) & 4294967295L) | (((long) Float.floatToRawIntBits(sc2Var.v)) << 32));
        }
        sc2Var.a();
        if (!renderNode.hasDisplayList()) {
            try {
                sc2Var.e();
            } catch (Throwable unused) {
            }
        }
        boolean z = false;
        boolean z2 = xc2Var2.p > 0.0f;
        if (z2) {
            pl0VarV.t();
        }
        boolean z3 = !zIsHardwareAccelerated && sc2Var.A;
        if (z3) {
            pl0VarV.e();
            qu2 qu2VarD = sc2Var.d();
            if (qu2VarD instanceof g74) {
                pl0.h(pl0VarV, ((g74) qu2VarD).b);
            } else if (qu2VarD instanceof h74) {
                gh ghVarA = sc2Var.m;
                if (ghVarA != null) {
                    ghVarA.h();
                } else {
                    ghVarA = ih.a();
                    sc2Var.m = ghVarA;
                }
                gh.c(ghVarA, ((h74) qu2VarD).b);
                pl0VarV.f(ghVarA);
            } else {
                if (!(qu2VarD instanceof f74)) {
                    lw.q();
                    return;
                }
                pl0VarV.f(((f74) qu2VarD).b);
            }
        }
        if (sc2Var2 != null) {
            wo0 wo0Var = sc2Var2.r;
            if (!wo0Var.a) {
                ql2.a("Only add dependencies during a tracking");
            }
            eu3 eu3Var = (eu3) wo0Var.d;
            if (eu3Var != null) {
                eu3Var.a(sc2Var);
            } else if (((sc2) wo0Var.b) != null) {
                eu3 eu3Var2 = hd5.a;
                eu3 eu3Var3 = new eu3();
                sc2 sc2Var3 = (sc2) wo0Var.b;
                sc2Var3.getClass();
                eu3Var3.a(sc2Var3);
                eu3Var3.a(sc2Var);
                wo0Var.d = eu3Var3;
                wo0Var.b = null;
            } else {
                wo0Var.b = sc2Var;
            }
            eu3 eu3Var4 = (eu3) wo0Var.e;
            if (eu3Var4 != null) {
                z = !eu3Var4.l(sc2Var);
            } else if (((sc2) wo0Var.c) != sc2Var) {
                z = true;
            } else {
                wo0Var.c = null;
            }
            if (z) {
                sc2Var.q++;
            }
        }
        uc ucVar = (uc) pl0VarV;
        if (ucVar.a.isHardwareAccelerated()) {
            ucVar.a.drawRenderNode(renderNode);
        } else {
            rl0 rl0Var = sc2Var.o;
            if (rl0Var == null) {
                rl0Var = new rl0();
                sc2Var.o = rl0Var;
            }
            kr krVar = rl0Var.l;
            wc1 wc1Var = sc2Var.b;
            p53 p53Var = sc2Var.c;
            long jD = fo2.D(sc2Var.u);
            ql0 ql0Var = ((rl0) krVar.n).k;
            wc1 wc1Var2 = ql0Var.a;
            p53 p53Var2 = ql0Var.b;
            pl0 pl0VarV2 = krVar.v();
            long jZ = krVar.z();
            sc2 sc2Var4 = (sc2) krVar.m;
            krVar.H(wc1Var);
            krVar.J(p53Var);
            krVar.G(pl0VarV);
            krVar.K(jD);
            krVar.m = sc2Var;
            pl0VarV.e();
            try {
                sc2Var.c(rl0Var);
                pl0VarV.p();
                krVar.H(wc1Var2);
                krVar.J(p53Var2);
                krVar.G(pl0VarV2);
                krVar.K(jZ);
                krVar.m = sc2Var4;
            } catch (Throwable th) {
                pl0VarV.p();
                krVar.H(wc1Var2);
                krVar.J(p53Var2);
                krVar.G(pl0VarV2);
                krVar.K(jZ);
                krVar.m = sc2Var4;
                throw th;
            }
        }
        if (z3) {
            pl0VarV.p();
        }
        if (z2) {
            pl0VarV.g();
        }
        if (!zIsHardwareAccelerated) {
            canvasA.restore();
        }
        sc2Var.h = j;
    }

    public static final lq3 I(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new cn1(k82Var));
    }

    public static final lq3 J(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new dn1(k82Var));
    }

    public static final Object K(yj5 yj5Var, long j, o82 o82Var) {
        Unsafe unsafe;
        long j2;
        while (true) {
            yj5 yj5Var2 = yj5Var;
            while (true) {
                if (yj5Var2.n >= j && !yj5Var2.d()) {
                    return yj5Var2;
                }
                Object objectVolatile = mx.a.getObjectVolatile(yj5Var2, jy0.l);
                nv5 nv5Var = a;
                if (objectVolatile == nv5Var) {
                    return nv5Var;
                }
                yj5Var = (yj5) ((jy0) objectVolatile);
                if (yj5Var != null) {
                    break;
                }
                yj5 yj5Var3 = (yj5) o82Var.invoke(Long.valueOf(yj5Var2.n + 1), yj5Var2);
                do {
                    unsafe = mx.a;
                    j2 = jy0.l;
                    if (unsafe.compareAndSwapObject(yj5Var2, j2, (Object) null, yj5Var3)) {
                        if (yj5Var2.d()) {
                            yj5Var2.e();
                        }
                        yj5Var2 = yj5Var3;
                        break;
                    }
                } while (unsafe.getObjectVolatile(yj5Var2, j2) == null);
            }
        }
    }

    public static final lq3 L(lq3 lq3Var, o32 o32Var) {
        return lq3Var.y0(new p32(o32Var));
    }

    public static final void M(ax5 ax5Var) {
        int i = ax5Var.n;
        int[] iArr = ax5Var.l;
        Object[] objArr = ax5Var.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != g) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        ax5Var.k = false;
        ax5Var.n = i2;
    }

    public static final float N(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = sb6.a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : fk2.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float O(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = sb6.a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? fk2.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static yn2 P(Collection collection) {
        collection.getClass();
        return new yn2(0, collection.size() - 1, 1);
    }

    public static int Q(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static final boolean R(d31 d31Var) {
        bt2 bt2Var = (bt2) d31Var.w().b0(lr0.G);
        if (bt2Var != null) {
            return bt2Var.b();
        }
        return true;
    }

    public static final boolean S(KeyEvent keyEvent) {
        long jA = ko8.a(keyEvent);
        int i = m03.O;
        return m03.a(jA, ho8.c()) || m03.a(jA, ho8.h()) || m03.a(jA, ho8.l()) || m03.a(jA, ho8.o());
    }

    public static final vx5 T(d31 d31Var, u21 u21Var, g31 g31Var, o82 o82Var) {
        u21 u21VarJ = b91.J(d31Var, u21Var);
        g31Var.getClass();
        vx5 ac3Var = g31Var == g31.l ? new ac3(u21VarJ, o82Var) : new vx5(u21VarJ, true);
        ac3Var.l0(g31Var, ac3Var, o82Var);
        return ac3Var;
    }

    public static vx5 U(d31 d31Var, u21 u21Var, g31 g31Var, o82 o82Var, int i) {
        if ((i & 1) != 0) {
            u21Var = iq1.k;
        }
        if ((i & 2) != 0) {
            g31Var = g31.k;
        }
        return T(d31Var, u21Var, g31Var, o82Var);
    }

    public static List V(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List W(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return lq1.k;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List X(Object obj) {
        return obj != null ? V(obj) : lq1.k;
    }

    public static ArrayList Y(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new rw(objArr, true));
    }

    public static final void a(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1094126255);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            b91.c(lq3Var, null, ds3.e0(1353992763, new v5(mv0Var, (byte) 0), z92Var), z92Var, (i2 & 14) | 3072);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new w5(lq3Var, mv0Var, i, b2);
        }
    }

    public static final lq3 a0(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new o44(k82Var));
    }

    public static final void b(pg6 pg6Var, k82 k82Var, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, o82 o82Var, mv0 mv0Var, z92 z92Var, int i) {
        mv0 mv0Var2;
        boolean z;
        zt5 zt5Var;
        bn0 bn0Var;
        Object obj;
        qg6 qg6Var;
        boolean z2;
        ig6 ig6Var;
        ig6 ig6Var2;
        ig6 ig6Var3;
        bn0 bn0Var2;
        lq3 pq6Var;
        ig6 ig6Var4;
        ig6 ig6Var5;
        ig6 ig6VarV;
        pt1 pt1Var2;
        gw1 gw1Var2;
        im imVar;
        xs1 xs1VarJ0;
        lq3 lq3Var2 = lq3Var;
        z92Var.X(-1310802509);
        int i2 = (i & 6) == 0 ? (z92Var.f(pg6Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= z92Var.h(k82Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(lq3Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(pt1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.f(gw1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.h(o82Var) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= z92Var.h(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= z92Var.h(mv0Var) ? 67108864 : 33554432;
        }
        int i4 = i3;
        byte b2 = 0;
        if (z92Var.N(i4 & 1, (i4 & 38347923) != 38347922)) {
            hi4 hi4Var = pg6Var.e;
            hi4 hi4Var2 = pg6Var.d;
            g83 g83Var = pg6Var.a;
            Object value = hi4Var.getValue();
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (objK == obj2) {
                objK = ip2.A(Boolean.FALSE);
                z92Var.g0(objK);
            }
            ku3 ku3Var = (ku3) objK;
            Object objK2 = z92Var.K();
            if (objK2 == obj2) {
                objK2 = new am(ku3Var, b2);
                z92Var.g0(objK2);
            }
            int i5 = i4 & 14;
            int i6 = i5 | 48;
            jt1.a(pg6Var, (z72) objK2, z92Var, i6);
            if (value != null && ((Boolean) k82Var.A(value)).booleanValue()) {
                ku3Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) k82Var.A(hi4Var2.getValue())).booleanValue() || ((Boolean) k82Var.A(g83Var.g())).booleanValue() || ((value != null && ((Boolean) k82Var.A(value)).booleanValue()) || ((((Boolean) ku3Var.getValue()).booleanValue() && !o(g83Var.g(), hi4Var2.getValue())) || pg6Var.g() || pg6Var.d()))) {
                z92Var.W(-273709037);
                int i7 = i6 & 14;
                boolean z3 = ((i7 ^ 6) > 4 && z92Var.f(pg6Var)) || (i6 & 6) == 4;
                Object objK3 = z92Var.K();
                if (z3 || objK3 == obj2) {
                    objK3 = g83Var.g();
                    z92Var.g0(objK3);
                }
                if (pg6Var.g()) {
                    objK3 = g83Var.g();
                }
                z92Var.W(2016262395);
                xs1 xs1VarJ1 = j0(pg6Var, k82Var, objK3, z92Var);
                z92Var.p(false);
                Object value2 = hi4Var2.getValue();
                z92Var.W(2016262395);
                xs1 xs1VarJ2 = j0(pg6Var, k82Var, value2, z92Var);
                z92Var.p(false);
                int i8 = i7 | 3072;
                int i9 = (i8 & 14) ^ 6;
                boolean z4 = (i9 > 4 && z92Var.f(pg6Var)) || (i8 & 6) == 4;
                Object objK4 = z92Var.K();
                if (z4 || objK4 == obj2) {
                    objK4 = new rg6(new lu3(xs1VarJ1), pg6Var, pg6Var.c + " > EnterExitTransition");
                    z92Var.g0(objK4);
                }
                rg6 rg6Var = (rg6) objK4;
                boolean zF = ((i9 > 4 && z92Var.f(pg6Var)) || (i8 & 6) == 4) | z92Var.f(rg6Var);
                Object objK5 = z92Var.K();
                if (zF || objK5 == obj2) {
                    objK5 = new i50(pg6Var, rg6Var, (byte) 19);
                    z92Var.g0(objK5);
                }
                rl3.f(rg6Var, (k82) objK5, z92Var);
                if (pg6Var.g()) {
                    rg6Var.k(xs1VarJ1, xs1VarJ2);
                } else {
                    rg6Var.q(xs1VarJ2);
                    rg6Var.l.setValue(Boolean.FALSE);
                }
                if (pg6Var.g()) {
                    z92Var.W(782538635);
                    z92Var.p(false);
                } else {
                    z92Var.W(782386797);
                    Object value3 = pg6Var.e.getValue();
                    if (value3 == null) {
                        z92Var.W(782437481);
                        z92Var.p(false);
                        xs1VarJ0 = null;
                    } else {
                        z92Var.W(782437482);
                        z92Var.W(2016262395);
                        xs1VarJ0 = j0(pg6Var, k82Var, value3, z92Var);
                        z92Var.p(false);
                        z92Var.p(false);
                    }
                    g83 g83Var2 = rg6Var.a;
                    hi4 hi4Var3 = rg6Var.d;
                    hi4 hi4Var4 = rg6Var.e;
                    Object value4 = hi4Var4.getValue();
                    boolean z5 = value4 != null && xs1VarJ0 == null && o(hi4Var3.getValue(), g83Var2.g());
                    hi4Var4.setValue(xs1VarJ0);
                    if (z5) {
                        rg6Var.f.setValue(new lg6(value4, hi4Var3.getValue()));
                        g83Var2.r(value4);
                        if (rg6Var.h.g() == Long.MIN_VALUE) {
                            rg6Var.o(true);
                        }
                        cw5 cw5Var = rg6Var.j;
                        int size = cw5Var.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((mg6) cw5Var.get(i10)).r.h(-2.0f);
                        }
                    }
                    z92Var.p(false);
                }
                boolean zF2 = z92Var.f(rg6Var);
                Object objK6 = z92Var.K();
                if (zF2 || objK6 == obj2) {
                    objK6 = ip2.A(pt1Var);
                    z92Var.g0(objK6);
                }
                ku3 ku3Var2 = (ku3) objK6;
                g83 g83Var3 = rg6Var.a;
                hi4 hi4Var5 = rg6Var.d;
                Object objG = g83Var3.g();
                Object value5 = hi4Var5.getValue();
                xs1 xs1Var = xs1.m;
                xs1 xs1Var2 = xs1.l;
                if (objG == value5 && rg6Var.a.g() == xs1Var2) {
                    if (rg6Var.g()) {
                        ku3Var2.setValue(pt1Var);
                    } else {
                        ku3Var2.setValue(pt1.b);
                    }
                } else if (hi4Var5.getValue() != xs1Var) {
                    ku3Var2.setValue(((pt1) ku3Var2.getValue()).a(pt1Var));
                }
                pt1 pt1Var3 = (pt1) ku3Var2.getValue();
                hi4 hi4Var6 = rg6Var.d;
                g83 g83Var4 = rg6Var.a;
                boolean zF3 = z92Var.f(rg6Var);
                Object objK7 = z92Var.K();
                if (zF3 || objK7 == obj2) {
                    objK7 = ip2.A(gw1Var);
                    z92Var.g0(objK7);
                }
                ku3 ku3Var3 = (ku3) objK7;
                if (g83Var4.g() == hi4Var6.getValue() && g83Var4.g() == xs1Var2) {
                    z92Var.W(-505142498);
                    z92Var.p(false);
                    if (rg6Var.g()) {
                        ku3Var3.setValue(gw1Var);
                    } else {
                        ku3Var3.setValue(gw1.b);
                    }
                } else if (hi4Var6.getValue() != xs1Var2) {
                    z92Var.W(-504838512);
                    dx1 dx1Var = ((gw1) ku3Var3.getValue()).a.a;
                    dx1 dx1Var2 = dx1Var != null ? new dx1(1.0f, dx1Var.b) : null;
                    ed5 ed5Var = ((gw1) ku3Var3.getValue()).a.d;
                    ed5 ed5VarA = ed5Var != null ? ed5.a(ed5Var) : null;
                    zt5 zt5Var2 = ((gw1) ku3Var3.getValue()).a.b;
                    if (zt5Var2 == null) {
                        z92Var.W(-504119809);
                        z92Var.p(false);
                        z = false;
                        zt5Var = null;
                    } else {
                        z92Var.W(-708998590);
                        Object objK8 = z92Var.K();
                        if (objK8 == obj2) {
                            objK8 = ft1.n;
                            z92Var.g0(objK8);
                        }
                        zt5 zt5Var3 = new zt5((k82) objK8, zt5Var2.b);
                        z = false;
                        z92Var.p(false);
                        zt5Var = zt5Var3;
                    }
                    bn0 bn0Var3 = ((gw1) ku3Var3.getValue()).a.c;
                    if (bn0Var3 == null) {
                        z92Var.W(-504024174);
                        z92Var.p(z);
                        bn0Var = null;
                    } else {
                        z92Var.W(-708995505);
                        Object objK9 = z92Var.K();
                        if (objK9 == obj2) {
                            objK9 = ft1.o;
                            z92Var.g0(objK9);
                        }
                        bn0 bn0Var4 = new bn0(bn0Var3.a, (k82) objK9, bn0Var3.c, bn0Var3.d);
                        z92Var.p(false);
                        bn0Var = bn0Var4;
                    }
                    qg6 qg6Var2 = ((gw1) ku3Var3.getValue()).a;
                    ku3Var3.setValue(new gw1(new qg6(dx1Var2, zt5Var, bn0Var, ed5VarA, (LinkedHashMap) null, 96)).a(gw1Var));
                    z92Var.p(false);
                } else {
                    z92Var.W(-503833306);
                    z92Var.p(false);
                }
                gw1 gw1Var3 = (gw1) ku3Var3.getValue();
                Object objE = ip2.E(o82Var, z92Var);
                Object objInvoke = o82Var.invoke(g83Var4.g(), hi4Var6.getValue());
                boolean zF4 = z92Var.f(rg6Var) | z92Var.f(objE);
                Object objK10 = z92Var.K();
                if (zF4 || objK10 == obj2) {
                    objK10 = new dm(rg6Var, objE, null, (byte) 0);
                    z92Var.g0(objK10);
                }
                o82 o82Var2 = (o82) objK10;
                Object objK11 = z92Var.K();
                if (objK11 == obj2) {
                    objK11 = ip2.A(objInvoke);
                    z92Var.g0(objK11);
                }
                ku3 ku3Var4 = (ku3) objK11;
                boolean zH = z92Var.h(o82Var2);
                Object objK12 = z92Var.K();
                if (zH || objK12 == obj2) {
                    objK12 = new aw5(o82Var2, ku3Var4, null, (byte) 0);
                    z92Var.g0(objK12);
                }
                rl3.i((o82) objK12, z92Var, nm6.a);
                if (g83Var4.g() == xs1Var && hi4Var6.getValue() == xs1Var && ((Boolean) ku3Var4.getValue()).booleanValue()) {
                    z92Var.W(-270520625);
                    z92Var.p(false);
                    mv0Var2 = mv0Var;
                    z2 = false;
                } else {
                    z92Var.W(-272022668);
                    boolean z6 = i5 == 4;
                    Object objK13 = z92Var.K();
                    if (z6 || objK13 == obj2) {
                        objK13 = new im();
                        z92Var.g0(objK13);
                    }
                    im imVar2 = (im) objK13;
                    nq5 nq5Var = imVar2.b;
                    ji6 ji6Var = t60.S;
                    Object objK14 = z92Var.K();
                    if (objK14 == obj2) {
                        objK14 = ht1.l;
                        z92Var.g0(objK14);
                    }
                    z72 z72Var = (z72) objK14;
                    z92Var.W(-1491182875);
                    z92Var.p(false);
                    z92Var.W(-1491180092);
                    z92Var.p(false);
                    z92Var.W(-31257052);
                    z92Var.p(false);
                    nq5Var.n(rg6Var.e.getValue() != null);
                    boolean zH2 = z92Var.h(nq5Var);
                    Object objK15 = z92Var.K();
                    if (zH2 || objK15 == obj2) {
                        objK15 = new am(nq5Var, (byte) 1);
                        z92Var.g0(objK15);
                    }
                    jt1.a(rg6Var, (z72) objK15, z92Var, 0);
                    qg6 qg6Var3 = pt1Var3.a;
                    qg6 qg6Var4 = gw1Var3.a;
                    qg6 qg6Var5 = gw1Var3.a;
                    boolean zK = nq5Var.k();
                    qg6 qg6Var6 = pt1Var3.a;
                    zt5 zt5Var4 = qg6Var6.b;
                    bn0 bn0Var5 = qg6Var6.c;
                    boolean z7 = (zt5Var4 == null && qg6Var5.b == null && !nq5Var.j()) ? false : true;
                    boolean z8 = (bn0Var5 == null && qg6Var5.c == null) ? false : true;
                    if (z7) {
                        z92Var.W(1018653691);
                        Object objK16 = z92Var.K();
                        if (objK16 == obj2) {
                            objK16 = "Built-in slide";
                            z92Var.g0("Built-in slide");
                        }
                        obj = obj2;
                        qg6Var = qg6Var5;
                        z2 = false;
                        ig6 ig6VarV2 = he.v(rg6Var, ji6Var, (String) objK16, z92Var, 384, 0);
                        z92Var.p(false);
                        ig6Var = ig6VarV2;
                    } else {
                        obj = obj2;
                        qg6Var = qg6Var5;
                        z2 = false;
                        z92Var.W(1018759494);
                        z92Var.p(false);
                        ig6Var = null;
                    }
                    if (z8 != 0) {
                        z92Var.W(1018851285);
                        ji6 ji6Var2 = t60.T;
                        Object objK17 = z92Var.K();
                        if (objK17 == obj) {
                            objK17 = "Built-in shrink/expand";
                            z92Var.g0("Built-in shrink/expand");
                        }
                        ig6 ig6VarV3 = he.v(rg6Var, ji6Var2, (String) objK17, z92Var, 384, 0);
                        z92Var.p(z2);
                        ig6Var2 = ig6VarV3;
                    } else {
                        z92Var.W(1018962109);
                        z92Var.p(z2);
                        ig6Var2 = null;
                    }
                    if (z8 != 0) {
                        z92Var.W(1019035735);
                        Object objK18 = z92Var.K();
                        if (objK18 == obj) {
                            objK18 = "Built-in InterruptionHandlingOffset";
                            z92Var.g0("Built-in InterruptionHandlingOffset");
                        }
                        ig6 ig6VarV4 = he.v(rg6Var, ji6Var, (String) objK18, z92Var, 384, 0);
                        z92Var.p(z2);
                        ig6Var3 = ig6VarV4;
                    } else {
                        z92Var.W(1019206141);
                        z92Var.p(z2);
                        ig6Var3 = null;
                    }
                    boolean z9 = ((bn0Var5 == null || bn0Var5.d) && ((bn0Var2 = qg6Var.c) == null || bn0Var2.d) && z8) ? z2 : true;
                    a75 a75Var = at0.e;
                    iq3 iq3Var = iq3.k;
                    if (zK) {
                        z92Var.W(1019733235);
                        int i11 = ps0.h;
                        ji6 ji6Var3 = new ji6(fl.p, new yl(a75Var, (byte) 2));
                        Object objK19 = z92Var.K();
                        if (objK19 == obj) {
                            objK19 = "Built-in veil";
                            z92Var.g0("Built-in veil");
                        }
                        pq6Var = new pq6(rg6Var, he.v(rg6Var, ji6Var3, (String) objK19, z92Var, 384, 0), pt1Var3, gw1Var3, nq5Var);
                        z92Var.p(z2);
                    } else {
                        z92Var.W(1020031362);
                        z92Var.p(z2);
                        pq6Var = iq3Var;
                    }
                    qg6 qg6Var7 = gw1Var3.a;
                    ji6 ji6Var4 = t60.M;
                    boolean z10 = (qg6Var6.a == null && qg6Var7.a == null && !nq5Var.e()) ? z2 : true;
                    boolean z11 = (qg6Var6.d == null && qg6Var7.d == null && !nq5Var.g()) ? z2 : true;
                    if (z10) {
                        z92Var.W(-1511865571);
                        Object objK20 = z92Var.K();
                        if (objK20 == obj) {
                            objK20 = "Built-in alpha";
                            z92Var.g0("Built-in alpha");
                        }
                        ig6 ig6VarV5 = he.v(rg6Var, ji6Var4, (String) objK20, z92Var, 384, 0);
                        z92Var.p(z2);
                        ig6Var4 = ig6VarV5;
                    } else {
                        z92Var.W(-1511696126);
                        z92Var.p(z2);
                        ig6Var4 = null;
                    }
                    if (z11 != 0) {
                        z92Var.W(-1511628483);
                        Object objK21 = z92Var.K();
                        if (objK21 == obj) {
                            objK21 = "Built-in scale";
                            z92Var.g0("Built-in scale");
                        }
                        ig6 ig6VarV6 = he.v(rg6Var, ji6Var4, (String) objK21, z92Var, 384, 0);
                        z92Var.p(z2);
                        ig6Var5 = ig6VarV6;
                    } else {
                        z92Var.W(-1511459038);
                        z92Var.p(z2);
                        ig6Var5 = null;
                    }
                    if (z11) {
                        z92Var.W(-1511381382);
                        ig6VarV = he.v(rg6Var, jt1.a, "TransformOriginInterruptionHandling", z92Var, 384, 0);
                        z92Var.p(z2);
                    } else {
                        z92Var.W(-1511209054);
                        z92Var.p(z2);
                        ig6VarV = null;
                    }
                    boolean zH3 = z92Var.h(ig6Var4) | z92Var.f(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0777: ARITH (r10v40 'zH3' boolean) = (wrap boolean:0x0772: ARITH (wrap boolean:0x076d: ARITH (wrap boolean:0x0768: ARITH (wrap boolean:0x0763: ARITH (wrap boolean:0x075e: ARITH (wrap boolean:0x0756: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r24v4 'ig6Var4' com.aibrowser.runtime.ig6) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1879)) | (wrap boolean:0x075a: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r26v3 com.aibrowser.runtime.pt1) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1883)) A[DONT_WRAP, WRAPPED] (LINE:1887)) | (wrap boolean:0x075f: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r27v3 com.aibrowser.runtime.gw1) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1888)) A[DONT_WRAP, WRAPPED] (LINE:1892)) | (wrap boolean:0x0764: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r2v11 'nq5Var' com.aibrowser.runtime.nq5) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1893)) A[DONT_WRAP, WRAPPED] (LINE:1897)) | (wrap boolean:0x0769: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r26v5 'ig6Var5' com.aibrowser.runtime.ig6) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1898)) A[DONT_WRAP, WRAPPED] (LINE:1902)) | (wrap boolean:0x076e: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r8v26 'rg6Var' com.aibrowser.runtime.rg6) VIRTUAL call: com.aibrowser.runtime.z92.f(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1903)) A[DONT_WRAP, WRAPPED] (LINE:1907)) | (wrap boolean:0x0773: INVOKE (r40v0 'z92Var' com.aibrowser.runtime.z92), (r9v48 'ig6VarV' com.aibrowser.runtime.ig6) VIRTUAL call: com.aibrowser.runtime.z92.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m), WRAPPED] (LINE:1908)) A[DECLARE_VAR] (LINE:1912) in method: com.aibrowser.runtime.qp2.b(com.aibrowser.runtime.pg6, com.aibrowser.runtime.k82, com.aibrowser.runtime.lq3, com.aibrowser.runtime.pt1, com.aibrowser.runtime.gw1, com.aibrowser.runtime.o82, com.aibrowser.runtime.mv0, com.aibrowser.runtime.z92, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v3 com.aibrowser.runtime.pt1
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2220
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qp2.b(com.aibrowser.runtime.pg6, com.aibrowser.runtime.k82, com.aibrowser.runtime.lq3, com.aibrowser.runtime.pt1, com.aibrowser.runtime.gw1, com.aibrowser.runtime.o82, com.aibrowser.runtime.mv0, com.aibrowser.runtime.z92, int):void");
                }

                public static final lq3 b0(lq3 lq3Var, k82 k82Var) {
                    return lq3Var.y0(new r03(k82Var, null));
                }

                public static final void c(boolean z, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, String str, mv0 mv0Var, z92 z92Var, int i) {
                    String str2;
                    z92Var.X(-1448730565);
                    int i2 = i | (z92Var.g(z) ? 4 : 2) | (z92Var.f(pt1Var) ? 256 : 128) | (z92Var.f(gw1Var) ? 2048 : 1024) | 24576;
                    if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
                        rg6 rg6VarQ0 = he.q0(Boolean.valueOf(z), "AnimatedVisibility", z92Var, (i2 & 14) | 48, 0);
                        Object objK = z92Var.K();
                        if (objK == dx0.a) {
                            objK = fl.n;
                            z92Var.g0(objK);
                        }
                        int i3 = i2 << 3;
                        e(rg6VarQ0, (k82) objK, lq3Var, pt1Var, gw1Var, mv0Var, z92Var, (i3 & 57344) | (i3 & 7168) | 432 | 1572864);
                        str2 = "AnimatedVisibility";
                    } else {
                        z92Var.Q();
                        str2 = str;
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new em(z, lq3Var, pt1Var, gw1Var, str2, mv0Var, i, (byte) 0);
                    }
                }

                public static final void d(boolean z, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, String str, mv0 mv0Var, z92 z92Var, int i) {
                    lq3 lq3Var2;
                    String str2;
                    z92Var.X(1799879339);
                    int i2 = i | (z92Var.g(z) ? 32 : 16) | 196992;
                    if (z92Var.N(i2 & 1, (599185 & i2) != 599184)) {
                        rg6 rg6VarQ0 = he.q0(Boolean.valueOf(z), "AnimatedVisibility", z92Var, ((i2 >> 3) & 14) | 48, 0);
                        Object objK = z92Var.K();
                        if (objK == dx0.a) {
                            objK = fl.o;
                            z92Var.g0(objK);
                        }
                        iq3 iq3Var = iq3.k;
                        e(rg6VarQ0, (k82) objK, iq3Var, pt1Var, gw1Var, mv0Var, z92Var, 1600944);
                        lq3Var2 = iq3Var;
                        str2 = "AnimatedVisibility";
                    } else {
                        z92Var.Q();
                        lq3Var2 = lq3Var;
                        str2 = str;
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new em(z, lq3Var2, pt1Var, gw1Var, str2, mv0Var, i, (byte) 1);
                    }
                }

                public static final lq3 d0(lq3 lq3Var, k82 k82Var) {
                    return lq3Var.y0(new r03(null, k82Var));
                }

                public static final void e(rg6 rg6Var, k82 k82Var, lq3 lq3Var, pt1 pt1Var, gw1 gw1Var, mv0 mv0Var, z92 z92Var, int i) {
                    int i2;
                    pt1 pt1Var2;
                    gw1 gw1Var2;
                    mv0 mv0Var2;
                    z92Var.X(-497872534);
                    if ((i & 6) == 0) {
                        i2 = (z92Var.f(rg6Var) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 48) == 0) {
                        i2 |= z92Var.h(k82Var) ? 32 : 16;
                    }
                    if ((i & 384) == 0) {
                        i2 |= z92Var.f(lq3Var) ? 256 : 128;
                    }
                    if ((i & 3072) == 0) {
                        pt1Var2 = pt1Var;
                        i2 |= z92Var.f(pt1Var2) ? 2048 : 1024;
                    } else {
                        pt1Var2 = pt1Var;
                    }
                    if ((i & 24576) == 0) {
                        gw1Var2 = gw1Var;
                        i2 |= z92Var.f(gw1Var2) ? 16384 : 8192;
                    } else {
                        gw1Var2 = gw1Var;
                    }
                    int i3 = i2 | 196608;
                    if ((1572864 & i) == 0) {
                        mv0Var2 = mv0Var;
                        i3 |= z92Var.h(mv0Var2) ? 1048576 : 524288;
                    } else {
                        mv0Var2 = mv0Var;
                    }
                    if (z92Var.N(i3 & 1, (599187 & i3) != 599186)) {
                        int i4 = i3 & 112;
                        int i5 = i3 & 14;
                        boolean z = (i4 == 32) | (i5 == 4);
                        Object objK = z92Var.K();
                        wz7 wz7Var = dx0.a;
                        if (z || objK == wz7Var) {
                            objK = new fm(k82Var, rg6Var);
                            z92Var.g0(objK);
                        }
                        lq3 lq3VarK0 = pj6.k0(lq3Var, (p82) objK);
                        Object objK2 = z92Var.K();
                        if (objK2 == wz7Var) {
                            objK2 = gm.l;
                            z92Var.g0(objK2);
                        }
                        int i6 = 196608 | i5 | i4 | (i3 & 7168) | (57344 & i3);
                        int i7 = i3 << 6;
                        b(rg6Var, k82Var, lq3VarK0, pt1Var2, gw1Var2, (o82) objK2, mv0Var2, z92Var, i6 | (29360128 & i7) | (i7 & 234881024));
                    } else {
                        z92Var.Q();
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new gl(rg6Var, k82Var, lq3Var, pt1Var, gw1Var, mv0Var, i);
                    }
                }

                public static final List e0(List list) {
                    int size = list.size();
                    if (size != 0) {
                        return size != 1 ? list : V(list.get(0));
                    }
                    return lq1.k;
                }

                public static om f(int i, float f2) {
                    if ((i & 2) != 0) {
                        f2 = 0.0f;
                    }
                    return new om(t60.M, Float.valueOf(0.0f), new pm(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
                }

                public static final void f0(int i, int i2) {
                    if (i2 < 0) {
                        lw.n(ps4.i("fromIndex (0) is greater than toIndex (", i2, ")."));
                    } else {
                        if (i2 <= i) {
                            return;
                        }
                        lw.f(ps4.j("toIndex (", i2, ") is greater than size (", i, ")."));
                    }
                }

                /*  JADX ERROR: Type inference failed
                    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7591. Try increasing type updates limit count.
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
                    */
                public static final void g(java.lang.String r25, com.aibrowser.runtime.lq3 r26, com.aibrowser.runtime.jc6 r27, int r28, boolean r29, int r30, int r31, com.aibrowser.runtime.z92 r32, int r33, int r34) {
                    /*
                        Method dump skipped, instruction units count: 759
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qp2.g(java.lang.String, com.aibrowser.runtime.lq3, com.aibrowser.runtime.jc6, int, boolean, int, int, com.aibrowser.runtime.z92, int, int):void");
                }

                public static final Object g0(zl4 zl4Var, ox4 ox4Var) {
                    ox4Var.getClass();
                    Object objB = zl4Var.get(ox4Var);
                    if (objB == null) {
                        objB = ox4Var.b();
                    }
                    return ((pp6) objB).a(zl4Var);
                }

                public static rd0 h(int i, int i2, kd0 kd0Var) {
                    if ((i2 & 1) != 0) {
                        i = 0;
                    }
                    int i3 = i2 & 2;
                    kd0 kd0Var2 = kd0.k;
                    if (i3 != 0) {
                        kd0Var = kd0Var2;
                    }
                    if (i == -2) {
                        if (kd0Var != kd0Var2) {
                            return new ky0(1, kd0Var);
                        }
                        en0.b.getClass();
                        return new rd0(dn0.b);
                    }
                    if (i == -1) {
                        if (kd0Var == kd0Var2) {
                            return new ky0(1, kd0.l);
                        }
                        lw.n("CONFLATED capacity cannot be used with non-default onBufferOverflow");
                        return null;
                    }
                    if (i == 0) {
                        return kd0Var == kd0Var2 ? new rd0(0) : new ky0(1, kd0Var);
                    }
                    if (i != Integer.MAX_VALUE) {
                        return kd0Var == kd0Var2 ? new rd0(i) : new ky0(i, kd0Var);
                    }
                    return new rd0(Integer.MAX_VALUE);
                }

                public static void h0(RuntimeException runtimeException, String str) {
                    StackTraceElement[] stackTrace = runtimeException.getStackTrace();
                    int length = stackTrace.length;
                    int i = -1;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (str.equals(stackTrace[i2].getClassName())) {
                            i = i2;
                        }
                    }
                    runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
                }

                public static du0 i() {
                    du0 du0Var = new du0(true);
                    du0Var.O(null);
                    return du0Var;
                }

                public static final mz4 i0(e12 e12Var, d31 d31Var, rq5 rq5Var, Object obj) {
                    zg zgVarC = C(e12Var);
                    xy5 xy5VarM = rl3.m(obj);
                    return new mz4(xy5VarM, T(d31Var, (u21) zgVarC.e, rq5Var.equals(qq5.a) ? g31.k : g31.n, new p22(rq5Var, (e12) zgVarC.c, xy5VarM, obj, null)));
                }

                public static final e11 j(u21 u21Var) {
                    if (u21Var.b0(lr0.G) == null) {
                        u21Var = u21Var.T(et2.e());
                    }
                    return new e11(u21Var);
                }

                public static final xs1 j0(pg6 pg6Var, k82 k82Var, Object obj, z92 z92Var) {
                    z92Var.U(-422486566, pg6Var);
                    boolean zG = pg6Var.g();
                    g83 g83Var = pg6Var.a;
                    xs1 xs1Var = xs1.m;
                    xs1 xs1Var2 = xs1.l;
                    xs1 xs1Var3 = xs1.k;
                    if (zG) {
                        z92Var.W(-212166497);
                        z92Var.p(false);
                        if (((Boolean) k82Var.A(obj)).booleanValue()) {
                            xs1Var = xs1Var2;
                        } else if (!((Boolean) k82Var.A(g83Var.g())).booleanValue()) {
                            xs1Var = xs1Var3;
                        }
                    } else {
                        z92Var.W(-211886815);
                        Object objK = z92Var.K();
                        if (objK == dx0.a) {
                            objK = ip2.A(Boolean.FALSE);
                            z92Var.g0(objK);
                        }
                        ku3 ku3Var = (ku3) objK;
                        Object value = pg6Var.e.getValue();
                        if (((Boolean) k82Var.A(g83Var.g())).booleanValue() || (value != null && ((Boolean) k82Var.A(value)).booleanValue())) {
                            ku3Var.setValue(Boolean.TRUE);
                        }
                        if (((Boolean) k82Var.A(obj)).booleanValue()) {
                            xs1Var = xs1Var2;
                        } else if ((value != null && ((Boolean) k82Var.A(value)).booleanValue()) || !((Boolean) ku3Var.getValue()).booleanValue()) {
                            xs1Var = xs1Var3;
                        }
                        z92Var.p(false);
                    }
                    z92Var.p(false);
                    return xs1Var;
                }

                public static final void k(mh1 mh1Var, z92 z92Var, int i) {
                    Object obj;
                    z92Var.X(294589392);
                    int i2 = (z92Var.h(mh1Var) ? 4 : 2) | i;
                    if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
                        sb5 sb5VarF = hq2.F(z92Var);
                        ku3 ku3VarK = fo2.k(mh1Var.b().e, z92Var);
                        List list = (List) ku3VarK.getValue();
                        boolean zBooleanValue = ((Boolean) z92Var.j(an2.a)).booleanValue();
                        boolean zF = z92Var.f(list);
                        Object objK = z92Var.K();
                        Object obj2 = dx0.a;
                        if (zF || objK == obj2) {
                            obj = objK;
                            cw5 cw5Var = new cw5();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj3 : list) {
                                pv3 pv3Var = (pv3) obj3;
                                if (zBooleanValue || pv3Var.u.i.compareTo(cd3.n) >= 0) {
                                    arrayList.add(obj3);
                                }
                            }
                            cw5Var.addAll(arrayList);
                            z92Var.g0(cw5Var);
                            obj = cw5Var;
                        }
                        cw5 cw5Var2 = (cw5) obj;
                        l(cw5Var2, (List) ku3VarK.getValue(), z92Var, 0);
                        ku3 ku3VarK2 = fo2.k(mh1Var.b().f, z92Var);
                        Object objK2 = z92Var.K();
                        if (objK2 == obj2) {
                            objK2 = new cw5();
                            z92Var.g0(objK2);
                        }
                        cw5 cw5Var3 = (cw5) objK2;
                        z92Var.W(-367419233);
                        ListIterator listIterator = cw5Var2.listIterator();
                        while (true) {
                            zy5 zy5Var = (zy5) listIterator;
                            if (!zy5Var.hasNext()) {
                                break;
                            }
                            pv3 pv3Var2 = (pv3) zy5Var.next();
                            bw3 bw3Var = pv3Var2.l;
                            bw3Var.getClass();
                            lh1 lh1Var = (lh1) bw3Var;
                            boolean zH = z92Var.h(mh1Var) | z92Var.h(pv3Var2);
                            Object objK3 = z92Var.K();
                            if (zH || objK3 == obj2) {
                                objK3 = new bl(mh1Var, pv3Var2, (byte) 4);
                                z92Var.g0(objK3);
                            }
                            t68.a((z72) objK3, lh1Var.e(), ds3.e0(1129586364, new gh1(pv3Var2, mh1Var, sb5VarF, cw5Var3, lh1Var, (byte) 0), z92Var), z92Var, 384);
                        }
                        z92Var.p(false);
                        Set set = (Set) ku3VarK2.getValue();
                        boolean zF2 = z92Var.f(ku3VarK2) | z92Var.h(mh1Var);
                        Object objK4 = z92Var.K();
                        if (zF2 || objK4 == obj2) {
                            objK4 = new jh1(ku3VarK2, mh1Var, cw5Var3, null);
                            z92Var.g0(objK4);
                        }
                        rl3.j(set, cw5Var3, (o82) objK4, z92Var);
                    } else {
                        z92Var.Q();
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new i0(mh1Var, i, (byte) 5);
                    }
                }

                public static void k0() {
                    throw new ArithmeticException("Count overflow has happened.");
                }

                public static final void l(final List list, Collection collection, z92 z92Var, int i) {
                    z92Var.X(1537894851);
                    int i2 = (z92Var.h(list) ? 4 : 2) | i | (z92Var.h(collection) ? 32 : 16);
                    if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
                        final boolean zBooleanValue = ((Boolean) z92Var.j(an2.a)).booleanValue();
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            final pv3 pv3Var = (pv3) it.next();
                            rd3 rd3Var = pv3Var.u;
                            boolean zG = z92Var.g(zBooleanValue) | z92Var.h(list) | z92Var.h(pv3Var);
                            Object objK = z92Var.K();
                            if (zG || objK == dx0.a) {
                                objK = new k82() { // from class: com.aibrowser.runtime.hh1
                                    @Override // com.aibrowser.runtime.k82
                                    public final Object A(Object obj) {
                                        pv3 pv3Var2 = pv3Var;
                                        ih1 ih1Var = new ld3() { // from class: com.aibrowser.runtime.ih1
                                            public final /* synthetic */ boolean k;
                                            public final /* synthetic */ List l;
                                            public final /* synthetic */ pv3 m;

                                            public /* synthetic */ ih1() {
                                                z = z;
                                                list = list;
                                                pv3Var = pv3Var2;
                                            }

                                            @Override // com.aibrowser.runtime.ld3
                                            public final void b(od3 od3Var, bd3 bd3Var) {
                                                boolean z = z;
                                                List list2 = list;
                                                pv3 pv3Var3 = pv3Var;
                                                if (z && !list2.contains(pv3Var3)) {
                                                    list2.add(pv3Var3);
                                                }
                                                if (bd3Var == bd3.ON_START && !list2.contains(pv3Var3)) {
                                                    list2.add(pv3Var3);
                                                }
                                                if (bd3Var == bd3.ON_STOP) {
                                                    list2.remove(pv3Var3);
                                                }
                                            }
                                        };
                                        pv3Var2.u.a(ih1Var);
                                        return new b10(pv3Var2, ih1Var, (byte) 1);
                                    }
                                };
                                z92Var.g0(objK);
                            }
                            rl3.f(rd3Var, (k82) objK, z92Var);
                        }
                    } else {
                        z92Var.Q();
                    }
                    s05 s05VarR = z92Var.r();
                    if (s05VarR != null) {
                        s05VarR.d = new k70((byte) 3, i, list, collection);
                    }
                }

                public static void l0() {
                    throw new ArithmeticException("Index overflow has happened.");
                }

                public static final void m(l3 l3Var, nm5 nm5Var) {
                    hm5 hm5Var = nm5Var.d;
                    du3 du3Var = hm5Var.k;
                    Object objG = hm5Var.k.g(rm5.z);
                    if (objG == null) {
                        objG = null;
                    }
                    l75 l75Var = (l75) objG;
                    if (rl3.D(nm5Var)) {
                        if (l75Var != null && l75Var.a == 8) {
                            return;
                        }
                        Object objG2 = du3Var.g(gm5.y);
                        if (objG2 == null) {
                            objG2 = null;
                        }
                        q2 q2Var = (q2) objG2;
                        if (q2Var != null) {
                            l3Var.a(new e3(null, R.id.accessibilityActionPageUp, q2Var.a, null));
                        }
                        Object objG3 = du3Var.g(gm5.A);
                        if (objG3 == null) {
                            objG3 = null;
                        }
                        q2 q2Var2 = (q2) objG3;
                        if (q2Var2 != null) {
                            l3Var.a(new e3(null, R.id.accessibilityActionPageDown, q2Var2.a, null));
                        }
                        Object objG4 = du3Var.g(gm5.z);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        q2 q2Var3 = (q2) objG4;
                        if (q2Var3 != null) {
                            l3Var.a(new e3(null, R.id.accessibilityActionPageLeft, q2Var3.a, null));
                        }
                        Object objG5 = du3Var.g(gm5.B);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        q2 q2Var4 = (q2) objG5;
                        if (q2Var4 != null) {
                            l3Var.a(new e3(null, R.id.accessibilityActionPageRight, q2Var4.a, null));
                        }
                    }
                }

                public static void m0(String str) {
                    lu0 lu0Var = new lu0(ps4.l("lateinit property ", str, " has not been initialized"));
                    h0(lu0Var, qp2.class.getName());
                    throw lu0Var;
                }

                public static final lq3 n(lq3 lq3Var, o82 o82Var) {
                    return lq3Var.y0(new a6(o82Var));
                }

                public static final zl4 n0(rx4[] rx4VarArr, zl4 zl4Var, zl4 zl4Var2) {
                    yl4 yl4Var = new yl4(zl4.n);
                    for (rx4 rx4Var : rx4VarArr) {
                        ox4 ox4Var = rx4Var.a;
                        if (rx4Var.g || !zl4Var.containsKey(ox4Var)) {
                            yl4Var.put(ox4Var, ox4Var.d(rx4Var, (pp6) zl4Var2.get(ox4Var)));
                        }
                    }
                    return yl4Var.a();
                }

                public static boolean o(Object obj, Object obj2) {
                    if (obj == null) {
                        return obj2 == null;
                    }
                    return obj.equals(obj2);
                }

                public static final Object o0(u21 u21Var, o82 o82Var, g11 g11Var) throws Throwable {
                    Unsafe unsafe;
                    long j;
                    u21 context = g11Var.getContext();
                    u21 u21VarT = !((Boolean) u21Var.S(new tv0((byte) 21), Boolean.FALSE)).booleanValue() ? context.T(u21Var) : b91.u(context, u21Var, false);
                    et2.s(u21VarT);
                    if (u21VarT == context) {
                        pd5 pd5Var = new pd5(g11Var, u21VarT);
                        return hq2.L(pd5Var, true, pd5Var, o82Var);
                    }
                    hq3 hq3Var = hq3.m;
                    if (o(u21VarT.b0(hq3Var), context.b0(hq3Var))) {
                        hm6 hm6Var = new hm6(g11Var, u21VarT);
                        u21 u21Var2 = hm6Var.n;
                        Object objQ = y75.Q(u21Var2, null);
                        try {
                            return hq2.L(hm6Var, true, hm6Var, o82Var);
                        } finally {
                            y75.K(u21Var2, objQ);
                        }
                    }
                    pi1 pi1Var = new pi1(g11Var, u21VarT);
                    try {
                        he.g0(vp2.n(vp2.g(pi1Var, pi1Var, o82Var)), nm6.a);
                        do {
                            unsafe = mx.a;
                            j = pi1.p;
                            int intVolatile = unsafe.getIntVolatile(pi1Var, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2) {
                                    lw.r("Already suspended");
                                    return null;
                                }
                                Object objV = t60.V(pi1Var.K());
                                if (objV instanceof ku0) {
                                    throw ((ku0) objV).a;
                                }
                                return objV;
                            }
                        } while (!unsafe.compareAndSwapInt(pi1Var, j, 0, 1));
                        return e31.k;
                    } catch (Throwable th) {
                        Throwable th2 = th;
                        if (th2 instanceof ni1) {
                            th2 = ((ni1) th2).k;
                        }
                        pi1Var.resumeWith(new a65(th2));
                        throw th2;
                    }
                }

                public static ArrayList p(Object... objArr) {
                    return objArr.length == 0 ? new ArrayList() : new ArrayList(new rw(objArr, true));
                }

                public static final mz4 q(xy5 xy5Var) {
                    return new mz4(xy5Var, null);
                }

                public static wb1 r(d31 d31Var, u21 u21Var, o82 o82Var, int i) {
                    if ((i & 1) != 0) {
                        u21Var = iq1.k;
                    }
                    wb1 wb1Var = new wb1(b91.J(d31Var, u21Var));
                    wb1Var.l0(g31.k, wb1Var, o82Var);
                    return wb1Var;
                }

                public static int s(ArrayList arrayList, Comparable comparable) {
                    int size = arrayList.size();
                    arrayList.getClass();
                    f0(arrayList.size(), size);
                    int i = size - 1;
                    int i2 = 0;
                    while (i2 <= i) {
                        int i3 = (i2 + i) >>> 1;
                        int iQ = b91.q((Comparable) arrayList.get(i3), comparable);
                        if (iQ < 0) {
                            i2 = i3 + 1;
                        } else {
                            if (iQ <= 0) {
                                return i3;
                            }
                            i = i3 - 1;
                        }
                    }
                    return -(i2 + 1);
                }

                public static df3 t(List list) {
                    list.getClass();
                    df3 df3Var = (df3) list;
                    df3Var.g();
                    df3Var.m = true;
                    return df3Var.l > 0 ? df3Var : df3.n;
                }

                public static final void u(d31 d31Var, CancellationException cancellationException) {
                    bt2 bt2Var = (bt2) d31Var.w().b0(lr0.G);
                    if (bt2Var != null) {
                        bt2Var.a(cancellationException);
                    } else {
                        lw.i("Scope cannot be cancelled because it does not have a job: ", d31Var);
                    }
                }

                public static final lq3 v(lq3 lq3Var, gt3 gt3Var, pk2 pk2Var, boolean z, l75 l75Var, z72 z72Var) {
                    lq3 lq3VarY0;
                    if (pk2Var != null) {
                        lq3VarY0 = new wq0(gt3Var, pk2Var, false, z, null, l75Var, z72Var);
                    } else if (pk2Var == null) {
                        lq3VarY0 = new wq0(gt3Var, null, false, z, null, l75Var, z72Var);
                    } else {
                        iq3 iq3Var = iq3.k;
                        lq3VarY0 = gt3Var != null ? lk2.a(iq3Var, gt3Var, pk2Var).y0(new wq0(gt3Var, null, false, z, null, l75Var, z72Var)) : he.s(iq3Var, new yq0(pk2Var, z, l75Var, z72Var));
                    }
                    return lq3Var.y0(lq3VarY0);
                }

                public static /* synthetic */ lq3 w(lq3 lq3Var, gt3 gt3Var, k75 k75Var, boolean z, l75 l75Var, z72 z72Var, int i) {
                    if ((i & 16) != 0) {
                        l75Var = null;
                    }
                    return v(lq3Var, gt3Var, k75Var, z, l75Var, z72Var);
                }

                public static lq3 x(lq3 lq3Var, boolean z, String str, z72 z72Var, int i) {
                    if ((i & 1) != 0) {
                        z = true;
                    }
                    boolean z2 = z;
                    if ((i & 2) != 0) {
                        str = null;
                    }
                    return lq3Var.y0(new wq0(null, null, true, z2, str, null, z72Var));
                }

                public static final ku3 y(vy5 vy5Var, z92 z92Var) {
                    od3 od3Var = (od3) z92Var.j(ch3.a);
                    Object value = vy5Var.getValue();
                    rd3 rd3VarM = od3Var.m();
                    cd3 cd3Var = cd3.n;
                    iq1 iq1Var = iq1.k;
                    Object[] objArr = {vy5Var, rd3VarM, cd3Var, iq1Var};
                    boolean zH = z92Var.h(rd3VarM) | z92Var.d(cd3Var.ordinal()) | z92Var.h(iq1Var) | z92Var.h(vy5Var);
                    Object objK = z92Var.K();
                    Object obj = dx0.a;
                    if (zH || objK == obj) {
                        Object g21Var = new g21(rd3VarM, cd3Var, iq1Var, vy5Var, null);
                        z92Var.g0(g21Var);
                        objK = g21Var;
                    }
                    o82 o82Var = (o82) objK;
                    Object objK2 = z92Var.K();
                    if (objK2 == obj) {
                        objK2 = ip2.A(value);
                        z92Var.g0(objK2);
                    }
                    ku3 ku3Var = (ku3) objK2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
                    boolean zH2 = z92Var.h(o82Var);
                    Object objK3 = z92Var.K();
                    if (zH2 || objK3 == obj) {
                        objK3 = new aw5(o82Var, ku3Var, null, (byte) 2);
                        z92Var.g0(objK3);
                    }
                    rl3.l(objArrCopyOf, (o82) objK3, z92Var);
                    return ku3Var;
                }

                public static final Object z(ax5 ax5Var, int i) {
                    Object obj;
                    ax5Var.getClass();
                    int iR = rl3.r(ax5Var.n, i, ax5Var.l);
                    if (iR < 0 || (obj = ax5Var.m[iR]) == g) {
                        return null;
                    }
                    return obj;
                }

                public abstract void Z(Throwable th);

                public abstract void c0(u51 u51Var);
            }
