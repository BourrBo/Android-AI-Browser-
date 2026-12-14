package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class na4 {
    public sl3 b;
    public sl3 c;
    public wc4 e;
    public kc4 f;
    public final HashMap a = new HashMap(80);
    public Deque d = new ArrayDeque();
    public int g = 0;

    public final void a(s64 s64Var) {
        s64Var.d(this);
        this.a.put(s64Var.b(), s64Var);
    }

    public final void d() {
        int i = this.g - 1;
        this.g = i;
        if (i < 0) {
            Log.e("PdfBox-Android", "level is " + this.g);
        }
    }

    public final lb4 g() {
        return (lb4) this.d.peek();
    }

    public final void h(p64 p64Var, List list) throws IOException {
        s64 s64Var = (s64) this.a.get(p64Var.a);
        if (s64Var != null) {
            s64Var.d(this);
            try {
                s64Var.c(p64Var, list);
            } catch (IOException e) {
                if ((e instanceof gp3) || (e instanceof hp3) || (e instanceof fp3)) {
                    Log.e("PdfBox-Android", e.getMessage());
                } else if (e instanceof jq1) {
                    Log.w("PdfBox-Android", e.getMessage());
                } else {
                    if (!p64Var.a.equals("Do")) {
                        throw e;
                    }
                    Log.w("PdfBox-Android", e.getMessage());
                }
            }
        }
    }

    public void i(kc4 kc4Var) {
        if (kc4Var == null) {
            lw.n("Page cannot be null");
            return;
        }
        this.f = kc4Var;
        this.d.clear();
        Deque deque = this.d;
        vc4 vc4VarH = kc4Var.h();
        lb4 lb4Var = new lb4();
        lb4Var.l = new ArrayList(1);
        lb4Var.m = new IdentityHashMap();
        lb4Var.n = new sl3();
        da4 da4Var = da4.l;
        w94 w94Var = da4Var.k;
        lb4Var.o = w94Var;
        lb4Var.p = w94Var;
        lb4Var.q = da4Var;
        lb4Var.r = da4Var;
        sd4 sd4Var = new sd4();
        sd4Var.k = 0.0f;
        sd4Var.l = 0.0f;
        sd4Var.m = 100.0f;
        sd4Var.n = 0.0f;
        sd4Var.q = k45.k;
        sd4Var.r = 0.0f;
        lb4Var.s = sd4Var;
        lb4Var.t = 1.0f;
        lb4Var.u = Paint.Cap.BUTT;
        lb4Var.v = Paint.Join.MITER;
        lb4Var.w = 10.0f;
        lb4Var.x = new ub4();
        e50 e50Var = b04.a;
        lb4Var.z = 1.0d;
        lb4Var.A = null;
        lb4Var.l.add(vc4VarH.p());
        deque.push(lb4Var);
        this.b = null;
        this.c = null;
        this.e = null;
        if (kc4Var.l()) {
            j(kc4Var);
        }
    }

    public final void j(z94 z94Var) {
        wc4 wc4VarM = m(z94Var);
        Deque dequeN = n();
        lb4 lb4VarG = g();
        sl3 sl3Var = lb4VarG.n;
        sl3 sl3VarC = z94Var.c();
        sl3Var.getClass();
        sl3VarC.p(sl3Var, sl3Var);
        lb4VarG.n.clone();
        vc4 vc4VarD = z94Var.d();
        if (vc4VarD != null) {
            lb4 lb4VarG2 = g();
            Path pathQ = vc4VarD.q(lb4VarG2.n);
            if (!lb4VarG2.k) {
                lb4VarG2.l = new ArrayList(lb4VarG2.l);
                lb4VarG2.k = true;
            }
            lb4VarG2.l.add(new Path(pathQ));
        }
        try {
            k(z94Var);
        } finally {
            this.d = dequeN;
            this.e = wc4VarM;
        }
    }

    public final void k(z94 z94Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        oa4 oa4Var = new oa4(z94Var);
        for (Object objW = oa4Var.w(); objW != null; objW = oa4Var.w()) {
            if (objW instanceof p64) {
                h((p64) objW, arrayList);
                arrayList.clear();
            } else {
                arrayList.add((th0) objW);
            }
        }
    }

    public final void l(ud4 ud4Var) {
        if (this.f == null) {
            lw.r("No current page, call #processChildStream(PDContentStream, PDPage) instead");
            return;
        }
        wc4 wc4VarM = m(ud4Var);
        Deque dequeN = n();
        lb4 lb4VarG = g();
        lb4VarG.n.clone();
        sl3 sl3Var = lb4VarG.n;
        sl3 sl3VarC = ud4Var.c();
        sl3Var.getClass();
        sl3VarC.p(sl3Var, sl3Var);
        e50 e50Var = b04.a;
        lb4VarG.z = 1.0d;
        lb4VarG.y = null;
        vc4 vc4VarD = ud4Var.d();
        if (vc4VarD != null) {
            lb4 lb4VarG2 = g();
            Path pathQ = vc4VarD.q(lb4VarG2.n);
            if (!lb4VarG2.k) {
                lb4VarG2.l = new ArrayList(lb4VarG2.l);
                lb4VarG2.k = true;
            }
            lb4VarG2.l.add(new Path(pathQ));
        }
        try {
            k(ud4Var);
        } finally {
            this.d = dequeN;
            this.e = wc4VarM;
        }
    }

    public final wc4 m(z94 z94Var) {
        wc4 wc4Var = this.e;
        wc4 wc4VarF = z94Var.f();
        if (wc4VarF != null) {
            this.e = wc4VarF;
            return wc4Var;
        }
        if (this.e == null) {
            wc4 wc4VarF2 = this.f.f();
            this.e = wc4VarF2;
            if (wc4VarF2 == null) {
                this.e = new wc4();
            }
        }
        return wc4Var;
    }

    public final Deque n() {
        Deque deque = this.d;
        ArrayDeque arrayDeque = new ArrayDeque(1);
        this.d = arrayDeque;
        arrayDeque.add(((lb4) deque.peek()).clone());
        return deque;
    }

    public void o(x84 x84Var) {
        l94 l94VarI = x84Var.i();
        if (l94VarI != null) {
            vc4 vc4VarD = l94VarI.d();
            vc4 vc4VarK = x84Var.k();
            if (vc4VarK == null || vc4VarK.i() <= 0.0f || vc4VarK.d() <= 0.0f || vc4VarD == null || vc4VarD.i() <= 0.0f || vc4VarD.d() <= 0.0f) {
                return;
            }
            wc4 wc4VarM = m(l94VarI);
            Deque dequeN = n();
            sl3 sl3VarC = l94VarI.c();
            RectF rectF = new RectF();
            vc4VarD.q(sl3VarC).computeBounds(rectF, true);
            sl3 sl3VarI = sl3.i(vc4VarK.e(), vc4VarK.f());
            sl3.f(vc4VarK.i() / rectF.width(), vc4VarK.d() / rectF.height()).p(sl3VarI, sl3VarI);
            sl3.i(-rectF.left, -rectF.top).p(sl3VarI, sl3VarI);
            sl3 sl3VarO = sl3VarC.o(sl3VarI);
            g().n = sl3VarO;
            lb4 lb4VarG = g();
            Path pathQ = vc4VarD.q(lb4VarG.n);
            if (!lb4VarG.k) {
                lb4VarG.l = new ArrayList(lb4VarG.l);
                lb4VarG.k = true;
            }
            lb4VarG.l.add(new Path(pathQ));
            sl3VarO.clone();
            try {
                k(l94VarI);
            } finally {
                this.d = dequeN;
                this.e = wc4VarM;
            }
        }
    }

    public void p(sl3 sl3Var, ya4 ya4Var, int i, zp6 zp6Var) {
        ya4Var.C(i);
    }

    public void q(bb4 bb4Var) {
        if (this.f == null) {
            lw.r("No current page, call #processChildStream(PDContentStream, PDPage) instead");
            return;
        }
        ki0 ki0Var = (ki0) bb4Var.k.l;
        if (ki0Var.n) {
            lw.r("There is an open OutputStream associated with this COSStream. It must be closed before querying the length of this COSStream.");
        } else if (ki0Var.r0(ci0.M2, null, 0) > 0) {
            j(bb4Var);
        }
    }

    public void r(sl3 sl3Var, ya4 ya4Var, int i, zp6 zp6Var) {
        if (ya4Var instanceof zd4) {
            u(sl3Var, (zd4) ya4Var, i, zp6Var);
        } else {
            p(sl3Var, ya4Var, i, zp6Var);
        }
    }

    public final void s(byte[] bArr) throws IOException {
        float f;
        lb4 lb4VarG = g();
        sd4 sd4Var = lb4VarG.s;
        ya4 ya4Var = sd4Var.o;
        if (ya4Var == null) {
            Log.w("PdfBox-Android", "No current font, will use default");
            ya4Var = yd4.E;
        }
        float f2 = sd4Var.p;
        float f3 = sd4Var.m / 100.0f;
        float f4 = sd4Var.k;
        sl3 sl3Var = new sl3(f2 * f3, 0.0f, 0.0f, f2, 0.0f, sd4Var.r);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            int iAvailable = byteArrayInputStream.available();
            int iB = ya4Var.B(byteArrayInputStream);
            float f5 = 0.0f;
            float f6 = (iAvailable - byteArrayInputStream.available() == 1 && iB == 32) ? sd4Var.l + 0.0f : 0.0f;
            sl3 sl3VarO = sl3Var.o(this.b).o(lb4VarG.n);
            if (ya4Var.z()) {
                zp6 zp6VarQ = ya4Var.q(iB);
                sl3.i(zp6VarQ.a, zp6VarQ.b).p(sl3VarO, sl3VarO);
            }
            zp6 zp6VarO = ya4Var.o(iB);
            ya4Var.C(iB);
            r(sl3VarO, ya4Var, iB, zp6VarO);
            if (ya4Var.z()) {
                f = (zp6VarO.b * f2) + f4 + f6;
            } else {
                f5 = ((zp6VarO.a * f2) + f4 + f6) * f3;
                f = 0.0f;
            }
            sl3 sl3Var2 = this.b;
            sl3 sl3VarI = sl3.i(f5, f);
            sl3Var2.getClass();
            sl3VarI.p(sl3Var2, sl3Var2);
        }
    }

    public void t(ud4 ud4Var) {
        l(ud4Var);
    }

    public void u(sl3 sl3Var, zd4 zd4Var, int i, zp6 zp6Var) {
        zd4Var.E(i, vb2.d);
        v84 v84VarM = zd4Var.M(i);
        if (v84VarM != null) {
            if (this.f == null) {
                lw.r("No current page, call #processChildStream(PDContentStream, PDPage) instead");
                return;
            }
            wc4 wc4VarM = m(v84VarM);
            Deque dequeN = n();
            g().n = sl3Var;
            ((zd4) v84VarM.m).d().p(sl3Var, sl3Var);
            sl3 sl3Var2 = this.b;
            this.b = new sl3();
            sl3 sl3Var3 = this.c;
            this.c = new sl3();
            try {
                k(v84VarM);
            } finally {
                this.b = sl3Var2;
                this.c = sl3Var3;
                this.d = dequeN;
                this.e = wc4VarM;
            }
        }
    }

    public final float v(float f) {
        float[] fArr = g().n.k;
        float f2 = fArr[0] + fArr[3];
        float f3 = fArr[4] + fArr[1];
        return f * ((float) Math.sqrt(((double) ((f3 * f3) + (f2 * f2))) * 0.5d));
    }

    public final PointF w(float f, float f2) {
        float[] fArr = {f, f2};
        g().n.c().i(fArr, fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    public void c() {
    }

    public void e() {
    }

    public void f() {
    }

    public void b(ci0 ci0Var) {
    }
}
