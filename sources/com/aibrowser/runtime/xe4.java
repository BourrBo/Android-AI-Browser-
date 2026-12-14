package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.Log;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xe4 extends na4 {
    public final kc4 h;
    public final o i;
    public Paint j;
    public Canvas k;
    public g6 l;
    public float m;
    public float n;
    public Path o;
    public Region p;
    public int q;
    public ArrayList r;
    public final HashMap s;
    public final PointF t;
    public final ArrayDeque u;
    public int v;
    public final int w;
    public mn x;

    public xe4(d14 d14Var) {
        this.h = (kc4) d14Var.m;
        a(new yv((byte) 6));
        a(new yv((byte) 15));
        a(new yv((byte) 5));
        a(new yv((byte) 13));
        a(new yv((byte) 1));
        a(new r30((byte) 2));
        a(new yv((byte) 8));
        a(new r30((byte) 3));
        a(new r30((byte) 24));
        a(new r30((byte) 22));
        a(new r30((byte) 17));
        a(new yv((byte) 11));
        a(new r30((byte) 6));
        a(new yv((byte) 16));
        a(new nc3((byte) 16));
        a(new yv((byte) 14));
        a(new jo5((byte) 2));
        a(new ho5((byte) 2));
        a(new r30((byte) 15));
        a(new yv((byte) 7));
        a(new r30((byte) 13));
        a(new r30((byte) 18));
        a(new r30((byte) 16));
        a(new jo5((byte) 1));
        a(new ho5((byte) 1));
        a(new yv((byte) 17));
        a(new yv((byte) 18));
        a(new r30((byte) 19));
        a(new yv((byte) 12));
        a(new r30((byte) 11));
        a(new r30((byte) 10));
        a(new yv((byte) 0));
        a(new jo5((byte) 3));
        a(new ho5((byte) 3));
        a(new r30((byte) 23));
        a(new yv((byte) 4));
        a(new yv((byte) 20));
        a(new go5((byte) 1));
        a(new go5((byte) 0));
        a(new jo5((byte) 0));
        a(new ho5((byte) 0));
        a(new yv((byte) 19));
        a(new r30((byte) 9));
        a(new r30((byte) 12));
        a(new r30((byte) 7));
        a(new r30((byte) 8));
        a(new r30((byte) 14));
        a(new hr5((byte) 0));
        a(new hr5((byte) 1));
        a(new r30((byte) 26));
        a(new r30((byte) 21));
        a(new r30((byte) 27));
        a(new r30((byte) 28));
        a(new r30((byte) 29));
        a(new r30((byte) 25));
        a(new yv((byte) 10));
        a(new r30((byte) 20));
        a(new yv((byte) 3));
        a(new yv((byte) 2));
        a(new yv((byte) 9));
        a(new hr5((byte) 2));
        a(new hr5((byte) 3));
        a(new r30((byte) 0));
        a(new r30((byte) 1));
        a(new r30((byte) 5));
        this.o = new Path();
        this.q = 0;
        this.s = new HashMap();
        this.t = new PointF();
        this.u = new ArrayDeque();
        this.x = new pc2((byte) 27);
        this.i = (o) d14Var.l;
        this.w = 1;
    }

    public static boolean C(ud4 ud4Var, HashSet hashSet) {
        id4 id4Var = ud4Var.k;
        if (hashSet.contains((ki0) id4Var.l)) {
            return false;
        }
        hashSet.add((ki0) id4Var.l);
        wc4 wc4VarF = ud4Var.f();
        if (wc4VarF == null) {
            return false;
        }
        Iterator it = wc4VarF.i(ci0.B1).iterator();
        while (it.hasNext()) {
            ja4 ja4VarF = wc4VarF.f((ci0) it.next());
            if (ja4VarF != null && ja4VarF.c() != b04.a) {
                return true;
            }
        }
        Iterator it2 = wc4VarF.i(ci0.r5).iterator();
        while (it2.hasNext()) {
            try {
                fe4 fe4VarK = wc4VarF.k((ci0) it2.next());
                if ((fe4VarK instanceof ud4) && C((ud4) fe4VarK, hashSet)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final void A(Path.FillType fillType) {
        g();
        this.j.setColor(B(g().p));
        F();
        this.o.setFillType(fillType);
        RectF rectF = new RectF();
        this.o.computeBounds(rectF, true);
        boolean z = this.o.isRect(new RectF()) && rectF.width() > 1.0f && rectF.height() > 1.0f;
        if (z) {
            this.j.setAntiAlias(false);
        }
        if (D()) {
            this.j.setStyle(Paint.Style.FILL);
            this.k.drawPath(this.o, this.j);
        }
        this.o.reset();
        if (z) {
            this.j.setAntiAlias(true);
        }
    }

    public final int B(w94 w94Var) {
        double d = g().z;
        float[] fArrH = w94Var.c.h(w94Var.a());
        return Color.argb(Long.valueOf(Math.round(d * 255.0d)).intValue(), Math.round(fArrH[0] * 255.0f), Math.round(fArrH[1] * 255.0f), Math.round(fArrH[2] * 255.0f));
    }

    public final boolean D() {
        return this.v <= 0;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x023e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:1: B:53:0x0105->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x011c  */
    public final boolean E(tc4 tc4Var) {
        List listSingletonList;
        ci0 ci0Var;
        gc4 gc4VarValueOf;
        jc4 jc4VarValueOf;
        th0 th0VarL0;
        vh0 vh0Var;
        vh0 vh0Var2;
        if (!(tc4Var instanceof hc4)) {
            if (tc4Var instanceof ic4) {
                ic4 ic4Var = (ic4) tc4Var;
                if (ic4Var.G().h0(ci0.g5) != null) {
                    Log.i("PdfBox-Android", "/VE entry ignored in Optional Content Membership Dictionary");
                }
                th0 th0VarL1 = ic4Var.k.l0(ci0.x3);
                if (th0VarL1 instanceof vh0) {
                    listSingletonList = Collections.singletonList(tc4.c((vh0) th0VarL1));
                } else if (th0VarL1 instanceof rh0) {
                    rh0 rh0Var = (rh0) th0VarL1;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < rh0Var.k.size(); i++) {
                        th0 th0VarJ0 = rh0Var.j0(i);
                        if (th0VarJ0 instanceof vh0) {
                            arrayList.add(tc4.c((vh0) th0VarJ0));
                        }
                    }
                    listSingletonList = arrayList;
                } else {
                    listSingletonList = Collections.EMPTY_LIST;
                }
                if (!listSingletonList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = listSingletonList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Boolean.valueOf(!E((tc4) it.next())));
                    }
                    vh0 vh0Var3 = ic4Var.k;
                    ci0 ci0Var2 = ci0.K3;
                    ci0 ci0Var3 = ci0.B;
                    th0 th0VarL2 = vh0Var3.l0(ci0Var2);
                    if (th0VarL2 instanceof ci0) {
                        ci0Var3 = (ci0) th0VarL2;
                    }
                    if (ci0.A.equals(ci0Var3)) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!((Boolean) it2.next()).booleanValue()) {
                            }
                        }
                        return true;
                    }
                    if (ci0.w.equals(ci0Var3)) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            if (!((Boolean) it3.next()).booleanValue()) {
                                return true;
                            }
                        }
                    } else {
                        if (!ci0.v.equals(ci0Var3)) {
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                if (((Boolean) it4.next()).booleanValue()) {
                                }
                            }
                            return true;
                        }
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            if (((Boolean) it5.next()).booleanValue()) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        hc4 hc4Var = (hc4) tc4Var;
        vh0 vh0Var4 = (vh0) hc4Var.k.n0("Usage");
        if (vh0Var4 != null) {
            int i2 = this.w;
            if (ps4.a(3, i2)) {
                vh0 vh0Var5 = (vh0) vh0Var4.n0("Print");
                if (vh0Var5 == null) {
                    ci0Var = null;
                } else {
                    ci0Var = (ci0) vh0Var5.n0("PrintState");
                }
            } else if (!ps4.a(2, i2) || (vh0Var2 = (vh0) vh0Var4.n0("View")) == null) {
                ci0Var = null;
            } else {
                ci0Var = (ci0) vh0Var2.n0("ViewState");
            }
            if (ci0Var == null) {
                vh0 vh0Var6 = (vh0) vh0Var4.n0("Export");
                if (vh0Var6 == null) {
                    ci0Var = null;
                } else {
                    ci0Var = (ci0) vh0Var6.n0("ExportState");
                }
            }
        } else {
            ci0Var = null;
        }
        if (ci0Var == null) {
            gc4VarValueOf = null;
        } else {
            gc4 gc4Var = gc4.k;
            gc4VarValueOf = gc4.valueOf(ci0Var.k.toUpperCase());
        }
        if (gc4VarValueOf != null) {
            if (gc4.k.equals(gc4VarValueOf)) {
                return true;
            }
            return false;
        }
        vh0 vh0Var7 = (vh0) ((ga4) this.i.l).a().k.l0(ci0.z3);
        j94 j94Var = vh0Var7 != null ? new j94(vh0Var7, (byte) 8) : null;
        if (j94Var != null) {
            ci0 ci0Var4 = (ci0) j94Var.e().s0(ci0.Q);
            if (ci0Var4 == null) {
                jc4VarValueOf = jc4.k;
            } else {
                jc4 jc4Var = jc4.k;
                jc4VarValueOf = jc4.valueOf(ci0Var4.k.toUpperCase());
            }
            boolean z = !jc4VarValueOf.equals(jc4.l);
            vh0 vh0VarE = j94Var.e();
            th0 th0VarL3 = vh0VarE.l0(ci0.D3);
            if (!(th0VarL3 instanceof rh0)) {
                th0VarL0 = vh0VarE.l0(ci0.B3);
                if (th0VarL0 instanceof rh0) {
                    while (r0.hasNext()) {
                        if (th0Var instanceof fi0) {
                            vh0Var = (vh0) ((fi0) th0Var).k;
                        } else {
                            vh0Var = (vh0) th0Var;
                        }
                        if (vh0Var == hc4Var.G()) {
                            z = false;
                            break;
                        }
                    }
                }
            } else {
                for (th0 th0Var : ((rh0) th0VarL3).k) {
                    if ((th0Var instanceof fi0 ? (vh0) ((fi0) th0Var).k : (vh0) th0Var) == hc4Var.G()) {
                        z = true;
                    }
                }
                th0VarL0 = vh0VarE.l0(ci0.B3);
                if (th0VarL0 instanceof rh0) {
                    for (th0 th0Var2 : ((rh0) th0VarL0).k) {
                        if (th0Var2 instanceof fi0) {
                            vh0Var = (vh0) ((fi0) th0Var2).k;
                        } else {
                            vh0Var = (vh0) th0Var2;
                        }
                        if (vh0Var == hc4Var.G()) {
                            z = false;
                            break;
                        }
                    }
                }
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    public final void F() {
        Region regionA;
        lb4 lb4VarG = g();
        if (lb4VarG.l.size() == 1) {
            Path path = (Path) lb4VarG.l.get(0);
            regionA = (Region) lb4VarG.m.get(path);
            if (regionA == null) {
                regionA = ck8.a(path);
                lb4VarG.m.put(path, regionA);
            }
        } else {
            Path path2 = new Path((Path) lb4VarG.l.get(0));
            for (int i = 1; i < lb4VarG.l.size(); i++) {
                path2.op((Path) lb4VarG.l.get(i), Path.Op.INTERSECT);
            }
            regionA = ck8.a(path2);
            ArrayList arrayList = new ArrayList(1);
            lb4VarG.l = arrayList;
            arrayList.add(path2);
            lb4VarG.m.put(path2, regionA);
        }
        if (regionA != this.p) {
            int i2 = this.q;
            if (i2 >= 1) {
                this.k.restoreToCount(i2);
            }
            this.q = this.k.save();
            if (!regionA.isEmpty()) {
                this.k.clipPath(regionA.getBoundaryPath());
            }
            this.p = regionA;
        }
    }

    public final void G() {
        lb4 lb4VarG = g();
        float fV = v(lb4VarG.t);
        if (fV < 0.25d) {
            fV = 0.25f;
        }
        ub4 ub4Var = lb4VarG.x;
        float[] fArr = (float[]) ub4Var.l.clone();
        int i = ub4Var.k;
        if (fArr.length > 0) {
            for (float f : fArr) {
                if (f == 0.0f) {
                }
            }
            return;
        }
        float f2 = i;
        float[] fArr2 = (float[]) ub4Var.l.clone();
        if (fArr2.length == 0 || Float.isInfinite(f2) || Float.isNaN(f2)) {
            fArr2 = null;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= fArr2.length) {
                for (int i3 = 0; i3 < fArr2.length; i3++) {
                    float fV2 = v(fArr2[i3]);
                    if (this.m < 0.5f) {
                        fArr2[i3] = Math.max(fV2, 0.2f);
                    } else {
                        fArr2[i3] = Math.max(fV2, 0.062f);
                    }
                }
                break;
            }
            if (Float.isInfinite(fArr2[i2]) || Float.isNaN(fArr2[i2])) {
                fArr2 = null;
                break;
            }
            i2++;
        }
        float fV3 = v(f2);
        this.j.setStrokeWidth(fV);
        this.j.setStrokeCap(lb4VarG.u);
        this.j.setStrokeJoin(lb4VarG.v);
        float f3 = lb4VarG.w;
        if (f3 < 1.0f) {
            Log.w("PdfBox-Android", "Miter limit must be >= 1, value " + f3 + " is ignored");
            f3 = 10.0f;
        }
        this.j.setStrokeMiter(f3);
        if (fArr2 != null) {
            this.j.setPathEffect(new DashPathEffect(fArr2, fV3));
        }
    }

    public final void H() {
        if (D()) {
            G();
            this.j.setStyle(Paint.Style.STROKE);
            this.j.setColor(B(g().o));
            F();
            this.k.drawPath(this.o, this.j);
        }
        this.o.reset();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    @Override // com.aibrowser.runtime.na4
    public final void b(ci0 ci0Var) {
        tc4 tc4VarC;
        tc4 tc4Var;
        int i = this.v;
        if (i > 0) {
            this.v = i + 1;
            return;
        }
        if (ci0Var != null) {
            kc4 kc4Var = this.h;
            if (kc4Var.f() == null) {
                return;
            }
            wc4 wc4VarF = kc4Var.f();
            wc4VarF.getClass();
            ci0 ci0Var2 = ci0.a4;
            fi0 fi0VarH = wc4VarF.h(ci0Var2, ci0Var);
            lc lcVar = wc4VarF.l;
            if (lcVar == null || fi0VarH == null) {
                th0 th0VarD = wc4VarF.d(ci0Var2, ci0Var);
                tc4VarC = th0VarD instanceof vh0 ? tc4.c((vh0) th0VarD) : null;
                if (lcVar != null && fi0VarH != null) {
                    ((HashMap) lcVar.p).put(fi0VarH, new SoftReference(tc4VarC));
                }
                tc4Var = tc4VarC;
            } else {
                SoftReference softReference = (SoftReference) ((HashMap) lcVar.p).get(fi0VarH);
                tc4Var = softReference != null ? (tc4) softReference.get() : null;
                if (tc4Var == null) {
                    th0 th0VarD2 = wc4VarF.d(ci0Var2, ci0Var);
                    if (th0VarD2 instanceof vh0) {
                    }
                    if (lcVar != null) {
                        ((HashMap) lcVar.p).put(fi0VarH, new SoftReference(tc4VarC));
                    }
                    tc4Var = tc4VarC;
                }
            }
            if (E(tc4Var)) {
                this.v = 1;
            }
        }
    }

    @Override // com.aibrowser.runtime.na4
    public final void c() {
        F();
        this.r = new ArrayList();
    }

    @Override // com.aibrowser.runtime.na4
    public final void e() {
        int i = this.v;
        if (i > 0) {
            this.v = i - 1;
        }
    }

    @Override // com.aibrowser.runtime.na4
    public final void f() {
        lb4 lb4VarG = g();
        k45 k45Var = lb4VarG.s.q;
        k45Var.getClass();
        if ((k45Var == k45.o || k45Var == k45.p || k45Var == k45.q || k45Var == k45.r) && !this.r.isEmpty()) {
            Path path = new Path();
            path.setFillType(Path.FillType.WINDING);
            Iterator it = this.r.iterator();
            while (it.hasNext()) {
                path.addPath((Path) it.next());
            }
            if (!lb4VarG.k) {
                lb4VarG.l = new ArrayList(lb4VarG.l);
                lb4VarG.k = true;
            }
            lb4VarG.l.add(new Path(path));
            this.r = new ArrayList();
            this.p = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    @Override // com.aibrowser.runtime.na4
    public final void p(sl3 sl3Var, ya4 ya4Var, int i, zp6 zp6Var) {
        z36 z36Var;
        tb2 oi6Var;
        g6 g6VarC = sl3Var.c();
        g6VarC.a(ya4Var.d().c());
        HashMap map = this.s;
        tb2 lh0Var = (tb2) map.get(ya4Var);
        if (lh0Var == null) {
            if (ya4Var instanceof vd4) {
                vd4 vd4Var = (vd4) ya4Var;
                z36 z36Var2 = new z36(vd4Var.C, vd4Var, false);
                z36Var2.c = vd4Var;
                oi6Var = z36Var2;
            } else if (ya4Var instanceof yd4) {
                oi6Var = new oi6((yd4) ya4Var);
            } else {
                if (ya4Var instanceof xd4) {
                    oi6Var = new oi6((xd4) ya4Var);
                } else {
                    if (!(ya4Var instanceof wd4)) {
                        lw.r("Bad font type: ".concat(ya4Var.getClass().getSimpleName()));
                        return;
                    }
                    wd4 wd4Var = (wd4) ya4Var;
                    p94 p94Var = wd4Var.t;
                    if (p94Var instanceof r94) {
                        z36Var = new z36(((r94) p94Var).t, wd4Var, true);
                        z36Var.c = wd4Var;
                    } else if (p94Var instanceof q94) {
                        lh0Var = lh0Var;
                        lh0Var = new lh0((q94) p94Var);
                    }
                }
                if (lh0Var != null) {
                    lh0Var = z36Var;
                    map.put(ya4Var, lh0Var);
                }
                if (lh0Var == null) {
                    b35.c("No font for ", ya4Var.getName());
                    return;
                }
            }
            lh0Var = oi6Var;
            if (lh0Var != null) {
                lh0Var = z36Var;
                map.put(ya4Var, lh0Var);
            }
            if (lh0Var == null) {
                b35.c("No font for ", ya4Var.getName());
                return;
            }
        }
        try {
            x(lh0Var, ya4Var, i, zp6Var, g6VarC);
        } catch (IOException e) {
            StringBuilder sbP = ps4.p("Could not draw glyph for code ", i, " at position (");
            sbP.append(g6VarC.o);
            sbP.append(",");
            sbP.append(g6VarC.p);
            sbP.append(")");
            Log.e("PdfBox-Android", sbP.toString(), e);
        }
    }

    @Override // com.aibrowser.runtime.na4
    public final void q(bb4 bb4Var) {
        th0 th0VarL0 = ((ki0) bb4Var.k.l).l0(ci0.v3);
        if (!E(th0VarL0 instanceof vh0 ? tc4.c((vh0) th0VarL0) : null) && D()) {
            Path path = new Path(this.o);
            this.o = new Path();
            super.q(bb4Var);
            this.o = path;
        }
    }

    @Override // com.aibrowser.runtime.na4
    public final void t(ud4 ud4Var) {
        vh0 vh0Var;
        vh0 vh0Var2;
        id4 id4Var = ud4Var.k;
        th0 th0VarL0 = ((ki0) id4Var.l).l0(ci0.v3);
        if (!E(th0VarL0 instanceof vh0 ? tc4.c((vh0) th0VarL0) : null) && D()) {
            sl3 sl3Var = g().n;
            we4 we4Var = new we4();
            sl3 sl3VarO = ud4Var.c().o(sl3Var);
            vc4 vc4VarD = ud4Var.d();
            if (vc4VarD == null) {
                Log.w("PdfBox-Android", "transparency group ignored because BBox is null");
                vc4VarD = new vc4();
            }
            vc4VarD.q(sl3VarO);
            g6 g6Var = this.l;
            this.l = g6.d(this.m, this.n);
            if (ud4Var.l == null && (vh0Var2 = (vh0) ((ki0) id4Var.l).l0(ci0.d2)) != null) {
                ud4Var.l = new v84(vh0Var2, (byte) 2);
            }
            v84 v84Var = ud4Var.l;
            wc4 wc4VarF = ud4Var.f();
            vh0 vh0Var3 = v84Var.l;
            if (((x94) v84Var.m) == null) {
                ci0 ci0Var = ci0.R0;
                if (vh0Var3.k.containsKey(ci0Var)) {
                    v84Var.m = x94.c(vh0Var3.l0(ci0Var), wc4VarF, false);
                }
            }
            if (ud4Var.l == null && (vh0Var = (vh0) ((ki0) id4Var.l).l0(ci0.d2)) != null) {
                ud4Var.l = new v84(vh0Var, (byte) 2);
            }
            boolean zG0 = ud4Var.l.l.g0(ci0.j2, null, false);
            ArrayDeque arrayDeque = this.u;
            if (!zG0 && C(ud4Var, new HashSet())) {
                if (arrayDeque.isEmpty()) {
                }
            }
            Path path = this.o;
            this.o = new Path();
            this.j.setAntiAlias(true);
            try {
                arrayDeque.push(we4Var);
                l(ud4Var);
                if (!arrayDeque.isEmpty()) {
                    arrayDeque.pop();
                }
                this.o = path;
                this.l = g6Var;
                F();
                new g6(this.l).f(1.0d / ((double) this.m), 1.0d / ((double) this.n));
                j94 j94Var = g().y;
            } catch (Throwable th) {
                this.o = path;
                this.l = g6Var;
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.na4
    public final void u(sl3 sl3Var, zd4 zd4Var, int i, zp6 zp6Var) {
        if (k45.n.equals(g().s.q)) {
            return;
        }
        super.u(sl3Var, zd4Var, i, zp6Var);
    }

    public final void x(tb2 tb2Var, ya4 ya4Var, int i, zp6 zp6Var, g6 g6Var) {
        k45 k45Var = g().s.q;
        Path pathA = tb2Var.a(i);
        if (pathA != null) {
            if (!ya4Var.h() && !ya4Var.z() && !ya4Var.y() && ya4Var.c(i)) {
                float f = ya4Var.f(i);
                if (f > 0.0f && Math.abs(f - (zp6Var.a * 1000.0f)) > 1.0E-4d) {
                    g6Var.f((zp6Var.a * 1000.0f) / f, 1.0d);
                }
            }
            pathA.transform(g6Var.g());
            if (D()) {
                k45Var.getClass();
                if (k45Var == k45.k || k45Var == k45.m || k45Var == k45.o || k45Var == k45.q) {
                    this.j.setColor(B(g().p));
                    F();
                    this.j.setStyle(Paint.Style.FILL);
                    this.k.drawPath(pathA, this.j);
                }
                if (k45Var == k45.l || k45Var == k45.m || k45Var == k45.p || k45Var == k45.q) {
                    this.j.setColor(B(g().o));
                    G();
                    F();
                    this.j.setStyle(Paint.Style.STROKE);
                    this.k.drawPath(pathA, this.j);
                }
            }
            k45Var.getClass();
        }
    }

    public final void y(nb4 nb4Var) {
        eb4 eb4VarE;
        Integer[] numArr;
        eb4 eb4VarE2;
        eb4 eb4VarE3;
        Integer[] numArr2;
        Integer[] numArr3;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (nb4Var instanceof ob4) {
            th0 th0VarL0 = ((ki0) ((ob4) nb4Var).k.l).l0(ci0.v3);
            if (E(th0VarL0 instanceof vh0 ? tc4.c((vh0) th0VarL0) : null)) {
                return;
            }
        }
        if (D()) {
            g6 g6VarC = g().n.c();
            if (!nb4Var.t()) {
                Bitmap bitmapJ = nb4Var.j();
                sl3 sl3Var = new sl3(g6VarC);
                if (bitmapJ.getWidth() >= Math.abs(Math.round(sl3Var.g()))) {
                    bitmapJ.getHeight();
                    Math.abs(Math.round(sl3Var.h()));
                }
            }
            F();
            if (!nb4Var.m()) {
                Bitmap bitmapJ2 = nb4Var.j();
                F();
                g6 g6Var = new g6(g6VarC);
                int width = bitmapJ2.getWidth();
                int height = bitmapJ2.getHeight();
                g6Var.f(1.0d / ((double) width), (-1.0d) / ((double) height));
                g6Var.a(g6.e(0.0d, -height));
                if (g().y != null) {
                    new RectF(0.0f, 0.0f, width, height);
                } else {
                    th0 th0Var = g().A;
                    boolean z = th0Var instanceof rh0;
                    if (z || (th0Var instanceof vh0)) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapJ2.getWidth(), bitmapJ2.getHeight(), Bitmap.Config.ARGB_8888);
                        int i = 0;
                        if (z) {
                            rh0 rh0Var = (rh0) th0Var;
                            eb4VarE = eb4.e(rh0Var.j0(0));
                            eb4VarE3 = eb4.e(rh0Var.j0(1));
                            eb4VarE2 = eb4.e(rh0Var.j0(2));
                            numArr = new Integer[256];
                            numArr3 = new Integer[256];
                            numArr2 = new Integer[256];
                        } else {
                            eb4VarE = eb4.e(th0Var);
                            numArr = new Integer[256];
                            eb4VarE2 = eb4VarE;
                            eb4VarE3 = eb4VarE2;
                            numArr2 = numArr;
                            numArr3 = numArr2;
                        }
                        float[] fArr = new float[1];
                        int i2 = 0;
                        while (i2 < bitmapJ2.getWidth()) {
                            int i3 = i;
                            while (i3 < bitmapJ2.getHeight()) {
                                int pixel = bitmapJ2.getPixel(i2, i3);
                                int i4 = (pixel >> 16) & 255;
                                int i5 = (pixel >> 8) & 255;
                                Bitmap bitmap = bitmapJ2;
                                int i6 = pixel & 255;
                                Integer num = numArr[i4];
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    fArr[i3] = i4 / 255.0f;
                                    int i7 = (int) (eb4VarE.f(fArr)[i3] * 255.0f);
                                    numArr[i4] = Integer.valueOf(i7);
                                    iIntValue = i7;
                                }
                                Integer num2 = numArr3[i5];
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                } else {
                                    fArr[i3] = i5 / 255.0f;
                                    int i8 = (int) (eb4VarE3.f(fArr)[i3] * 255.0f);
                                    numArr3[i5] = Integer.valueOf(i8);
                                    iIntValue2 = i8;
                                }
                                Integer num3 = numArr2[i6];
                                if (num3 != null) {
                                    iIntValue3 = num3.intValue();
                                } else {
                                    fArr[i3] = i6 / 255.0f;
                                    int i9 = (int) (eb4VarE2.f(fArr)[i3] * 255.0f);
                                    numArr2[i6] = Integer.valueOf(i9);
                                    iIntValue3 = i9;
                                }
                                bitmapCreateBitmap.setPixel(i2, i3, (iIntValue2 << 8) | (iIntValue << 16) | ((-16777216) & pixel) | iIntValue3);
                                i3++;
                                bitmapJ2 = bitmap;
                                g6Var = g6Var;
                            }
                            i2++;
                            i = i3;
                        }
                        bitmapJ2 = bitmapCreateBitmap;
                    }
                    this.k.drawBitmap(bitmapJ2, g6Var.g(), this.j);
                }
            }
            if (nb4Var.t()) {
                return;
            }
            this.j.setAntiAlias(true);
        }
    }

    public final void z(Paint paint, Canvas canvas, vc4 vc4Var) {
        sh0 sh0Var;
        this.j = paint;
        this.k = canvas;
        Matrix matrix = canvas.getMatrix();
        g6 g6Var = new g6();
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        g6Var.k = fArr[0];
        g6Var.m = fArr[1];
        g6Var.o = fArr[2];
        g6Var.l = fArr[3];
        g6Var.n = fArr[4];
        g6Var.p = fArr[5];
        this.l = g6Var;
        sl3 sl3Var = new sl3(g6Var);
        this.m = Math.abs(sl3Var.g());
        this.n = Math.abs(sl3Var.h());
        this.k.save();
        this.j.setAntiAlias(true);
        this.k.translate(0.0f, vc4Var.d());
        this.k.scale(1.0f, -1.0f);
        this.k.translate(-vc4Var.e(), -vc4Var.f());
        kc4 kc4Var = this.h;
        i(kc4Var);
        mn mnVar = this.x;
        vh0 vh0Var = kc4Var.k;
        ci0 ci0Var = ci0.z;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < rh0Var.k.size(); i++) {
                th0 th0VarJ0 = rh0Var.j0(i);
                if (th0VarJ0 != null) {
                    x84 x84VarD = x84.d(th0VarJ0);
                    mnVar.getClass();
                    arrayList.add(x84VarD);
                }
            }
            sh0Var = new sh0(arrayList, rh0Var);
        } else {
            sh0Var = new sh0(ci0Var, vh0Var);
        }
        for (x84 x84Var : sh0Var.l) {
            this.p = null;
            vh0 vh0Var2 = x84Var.k;
            ci0 ci0Var2 = ci0.C1;
            boolean zP0 = vh0Var2.p0(ci0Var2, 32);
            vh0 vh0Var3 = x84Var.k;
            if (!zP0 && !vh0Var3.p0(ci0Var2, 2) && (!vh0Var3.p0(ci0Var2, 1) || !(x84Var instanceof h94))) {
                th0 th0VarL1 = vh0Var3.l0(ci0.v3);
                if (!E(th0VarL1 instanceof vh0 ? tc4.c((vh0) th0VarL1) : null)) {
                    j94 j94VarE = x84Var.e();
                    if (j94VarE == null || j94VarE.g() == null) {
                        x84Var.c((ga4) this.i.l);
                    }
                    if (!vh0Var3.p0(ci0Var2, 16) || this.f.k() == 0) {
                        super.o(x84Var);
                    } else {
                        vc4 vc4VarK = x84Var.k();
                        Matrix matrix2 = this.k.getMatrix();
                        this.k.rotate(this.f.k(), vc4VarK.e(), vc4VarK.h());
                        super.o(x84Var);
                        this.k.setMatrix(matrix2);
                    }
                }
            }
        }
        this.k.restore();
    }
}
