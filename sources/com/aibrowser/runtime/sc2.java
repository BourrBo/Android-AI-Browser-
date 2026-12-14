package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sc2 {
    public boolean A;
    public RectF B;
    public final xc2 a;
    public Outline f;
    public float j;
    public qu2 k;
    public gh l;
    public gh m;
    public boolean n;
    public rl0 o;
    public zg p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public wc1 b = b91.c;
    public p53 c = p53.k;
    public k82 d = fl.s;
    public final yl e = new yl(this, 5);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final wo0 r = new wo0();

    static {
        qp2.o(Build.FINGERPRINT, "robolectric");
    }

    public sc2(xc2 xc2Var) {
        this.a = xc2Var;
        xc2Var.w = false;
        xc2Var.a();
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        xc2 xc2Var = this.a;
        RenderNode renderNode = xc2Var.c;
        if (this.g) {
            boolean z = this.A;
            if (z || xc2Var.p > 0.0f) {
                gh ghVar = this.l;
                if (ghVar != null) {
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    boolean z2 = ghVar instanceof gh;
                    if (!z2) {
                        lw.w("Unable to obtain android.graphics.Path");
                        return;
                    }
                    ghVar.e().computeBounds(rectF, false);
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        f41.b(outline, ghVar);
                    } else {
                        if (!z2) {
                            lw.w("Unable to obtain android.graphics.Path");
                            return;
                        }
                        outline.setConvexPath(ghVar.e());
                    }
                    outline.offset(this.v, this.w);
                    this.n = !outline.canClip();
                    this.l = ghVar;
                    outline.setAlpha(xc2Var.h);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    xc2Var.g = true;
                    xc2Var.a();
                    if (this.n && this.A) {
                        xc2Var.w = false;
                        xc2Var.a();
                        renderNode.discardDisplayList();
                    } else {
                        xc2Var.w = this.A;
                        xc2Var.a();
                    }
                } else {
                    xc2Var.w = z;
                    xc2Var.a();
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jD = fo2.D(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jD = j2;
                    }
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    int i3 = (int) (jD >> 32);
                    int i4 = (int) (jD & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), this.j);
                    outline3.setAlpha(xc2Var.h);
                    Math.round(Float.intBitsToFloat(i3));
                    Math.round(Float.intBitsToFloat(i4));
                    renderNode.setOutline(outline3);
                    xc2Var.g = true;
                    xc2Var.a();
                }
            } else {
                xc2Var.w = false;
                xc2Var.a();
                renderNode.setOutline(null);
                xc2Var.g = false;
                xc2Var.a();
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            wo0 wo0Var = this.r;
            sc2 sc2Var = (sc2) wo0Var.b;
            if (sc2Var != null) {
                sc2Var.q--;
                sc2Var.b();
                wo0Var.b = null;
            }
            eu3 eu3Var = (eu3) wo0Var.d;
            if (eu3Var != null) {
                Object[] objArr = eu3Var.b;
                long[] jArr = eu3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    sc2 sc2Var2 = (sc2) objArr[(i << 3) + i3];
                                    sc2Var2.q--;
                                    sc2Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                eu3Var.b();
            }
            this.a.c.discardDisplayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(zm1 zm1Var) {
        wo0 wo0Var = this.r;
        wo0Var.c = (sc2) wo0Var.b;
        eu3 eu3Var = (eu3) wo0Var.d;
        if (eu3Var != null && eu3Var.h()) {
            eu3 eu3Var2 = (eu3) wo0Var.e;
            if (eu3Var2 == null) {
                eu3 eu3Var3 = hd5.a;
                eu3Var2 = new eu3();
                wo0Var.e = eu3Var2;
            }
            eu3Var2.j(eu3Var);
            eu3Var.b();
        }
        wo0Var.a = true;
        this.d.A(zm1Var);
        wo0Var.a = false;
        sc2 sc2Var = (sc2) wo0Var.c;
        if (sc2Var != null) {
            sc2Var.q--;
            sc2Var.b();
        }
        eu3 eu3Var4 = (eu3) wo0Var.e;
        if (eu3Var4 == null || !eu3Var4.h()) {
            return;
        }
        Object[] objArr = eu3Var4.b;
        long[] jArr = eu3Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            sc2 sc2Var2 = (sc2) objArr[(i << 3) + i3];
                            sc2Var2.q--;
                            sc2Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        eu3Var4.b();
    }

    public final qu2 d() {
        qu2 g74Var;
        qu2 qu2Var = this.k;
        gh ghVar = this.l;
        if (qu2Var != null) {
            return qu2Var;
        }
        if (ghVar != null) {
            f74 f74Var = new f74(ghVar);
            this.k = f74Var;
            return f74Var;
        }
        long jD = fo2.D(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jD = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jD >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jD & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            g74Var = new h74(ao2.f(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f)))));
        } else {
            g74Var = new g74(new c15(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = g74Var;
        return g74Var;
    }

    public final void e() {
        wc1 wc1Var = this.b;
        p53 p53Var = this.c;
        xc2 xc2Var = this.a;
        rl0 rl0Var = xc2Var.b;
        RenderNode renderNode = xc2Var.c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        float f = xc2Var.x;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(xc2Var.y)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        try {
            sl0 sl0Var = xc2Var.a;
            uc ucVar = sl0Var.a;
            Canvas canvas = ucVar.a;
            ucVar.a = recordingCanvasBeginRecording;
            kr krVar = rl0Var.l;
            krVar.H(wc1Var);
            krVar.J(p53Var);
            krVar.m = this;
            krVar.K(xc2Var.d);
            krVar.G(ucVar);
            float f2 = xc2Var.x;
            yl ylVar = this.e;
            if (f2 > 0.0f || xc2Var.y > 0.0f) {
                int i = (int) (jFloatToRawIntBits >> 32);
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                ucVar.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                ylVar.A(rl0Var);
                ucVar.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
            } else {
                ylVar.A(rl0Var);
            }
            sl0Var.a.a = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    public final void f(long j) {
        if (c34.b(this.z, j)) {
            return;
        }
        this.z = j;
        xc2 xc2Var = this.a;
        xc2Var.k = j;
        xc2Var.d();
    }

    public final void g(long j, long j2) {
        xc2 xc2Var = this.a;
        RenderNode renderNode = xc2Var.c;
        xc2Var.D = (int) (j >> 32);
        xc2Var.E = (int) (j & 4294967295L);
        boolean zA = kt5.a(xc2Var.d, fo2.D(j2));
        xc2Var.d = fo2.D(j2);
        xc2Var.e();
        if (zA || !c34.b(xc2Var.k, 9205357640488583168L)) {
            return;
        }
        renderNode.setPivotX((((int) (j2 >> 32)) / 2.0f) + xc2Var.x);
        renderNode.setPivotY((((int) (j2 & 4294967295L)) / 2.0f) + xc2Var.y);
    }

    public final void h(float f, long j, long j2) {
        float f2 = this.v;
        long jF = c34.f(j, (((long) Float.floatToRawIntBits(this.w)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32));
        if (c34.b(this.h, jF) && kt5.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jF;
        this.i = j2;
        this.j = f;
        a();
    }
}
