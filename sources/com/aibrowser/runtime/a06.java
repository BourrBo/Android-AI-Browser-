package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a06 extends ic1 implements ym1 {
    public final mf A;
    public final mo1 B;
    public RenderNode C;

    public a06(f36 f36Var, mf mfVar, mo1 mo1Var) {
        this.A = mfVar;
        this.B = mo1Var;
        e1(f36Var);
    }

    public static boolean h1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final RenderNode i1() {
        RenderNode renderNode = this.C;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.C = renderNode2;
        return renderNode2;
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        boolean zH1;
        float f;
        rl0 rl0Var = k63Var.k;
        long jH = rl0Var.h();
        mf mfVar = this.A;
        mfVar.j(jH);
        Canvas canvasA = vc.a(rl0Var.l.v());
        mfVar.d.getValue();
        if (kt5.e(rl0Var.h())) {
            k63Var.b();
            return;
        }
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        mo1 mo1Var = this.B;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = mo1Var.d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = mo1Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = mo1Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = mo1Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = mo1Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = mo1Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = mo1Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = mo1Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            k63Var.b();
            return;
        }
        float fM0 = k63Var.m0(30.0f);
        boolean z = mo1.f(mo1Var.d) || mo1.g(mo1Var.h) || mo1.f(mo1Var.e) || mo1.g(mo1Var.i);
        boolean z2 = mo1.f(mo1Var.f) || mo1.g(mo1Var.j) || mo1.f(mo1Var.g) || mo1.g(mo1Var.k);
        if (z && z2) {
            i1().setPosition(0, 0, canvasA.getWidth(), canvasA.getHeight());
        } else if (z) {
            i1().setPosition(0, 0, (rl3.U(fM0) * 2) + canvasA.getWidth(), canvasA.getHeight());
        } else {
            if (!z2) {
                k63Var.b();
                return;
            }
            i1().setPosition(0, 0, canvasA.getWidth(), (rl3.U(fM0) * 2) + canvasA.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = i1().beginRecording();
        boolean zG = mo1.g(mo1Var.j);
        c74 c74Var = c74.l;
        if (zG) {
            EdgeEffect edgeEffectA = mo1Var.j;
            if (edgeEffectA == null) {
                edgeEffectA = mo1Var.a(c74Var);
                mo1Var.j = edgeEffectA;
            }
            h1(90.0f, edgeEffectA, recordingCanvasBeginRecording);
            edgeEffectA.finish();
        }
        if (mo1.f(mo1Var.f)) {
            EdgeEffect edgeEffectC = mo1Var.c();
            zH1 = h1(270.0f, edgeEffectC, recordingCanvasBeginRecording);
            if (mo1.g(mo1Var.f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (mfVar.c() & 4294967295L));
                EdgeEffect edgeEffectA2 = mo1Var.j;
                if (edgeEffectA2 == null) {
                    edgeEffectA2 = mo1Var.a(c74Var);
                    mo1Var.j = edgeEffectA2;
                }
                rg8.e(edgeEffectA2, rg8.c(edgeEffectC), 1.0f - fIntBitsToFloat);
            }
        } else {
            zH1 = false;
        }
        boolean zG2 = mo1.g(mo1Var.h);
        c74 c74Var2 = c74.k;
        if (zG2) {
            EdgeEffect edgeEffectA3 = mo1Var.h;
            if (edgeEffectA3 == null) {
                edgeEffectA3 = mo1Var.a(c74Var2);
                mo1Var.h = edgeEffectA3;
            }
            h1(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
            edgeEffectA3.finish();
        }
        if (mo1.f(mo1Var.d)) {
            EdgeEffect edgeEffectE = mo1Var.e();
            zH1 = h1(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zH1;
            if (mo1.g(mo1Var.d)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (mfVar.c() >> 32));
                EdgeEffect edgeEffectA4 = mo1Var.h;
                if (edgeEffectA4 == null) {
                    edgeEffectA4 = mo1Var.a(c74Var2);
                    mo1Var.h = edgeEffectA4;
                }
                rg8.e(edgeEffectA4, rg8.c(edgeEffectE), fIntBitsToFloat2);
            }
        }
        if (mo1.g(mo1Var.k)) {
            EdgeEffect edgeEffectA5 = mo1Var.k;
            if (edgeEffectA5 == null) {
                edgeEffectA5 = mo1Var.a(c74Var);
                mo1Var.k = edgeEffectA5;
            }
            h1(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
            edgeEffectA5.finish();
        }
        if (mo1.f(mo1Var.g)) {
            EdgeEffect edgeEffectD = mo1Var.d();
            zH1 = h1(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zH1;
            if (mo1.g(mo1Var.g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (mfVar.c() & 4294967295L));
                EdgeEffect edgeEffectA6 = mo1Var.k;
                if (edgeEffectA6 == null) {
                    edgeEffectA6 = mo1Var.a(c74Var);
                    mo1Var.k = edgeEffectA6;
                }
                rg8.e(edgeEffectA6, rg8.c(edgeEffectD), fIntBitsToFloat3);
            }
        }
        if (mo1.g(mo1Var.i)) {
            EdgeEffect edgeEffectA7 = mo1Var.i;
            if (edgeEffectA7 == null) {
                edgeEffectA7 = mo1Var.a(c74Var2);
                mo1Var.i = edgeEffectA7;
            }
            f = 0.0f;
            h1(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
            edgeEffectA7.finish();
        } else {
            f = 0.0f;
        }
        if (mo1.f(mo1Var.e)) {
            EdgeEffect edgeEffectB = mo1Var.b();
            boolean z3 = h1(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zH1;
            if (mo1.g(mo1Var.e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (mfVar.c() >> 32));
                EdgeEffect edgeEffectA8 = mo1Var.i;
                if (edgeEffectA8 == null) {
                    edgeEffectA8 = mo1Var.a(c74Var2);
                    mo1Var.i = edgeEffectA8;
                }
                rg8.e(edgeEffectA8, rg8.c(edgeEffectB), 1.0f - fIntBitsToFloat4);
            }
            zH1 = z3;
        }
        if (zH1) {
            mfVar.d();
        }
        float f2 = z2 ? f : fM0;
        if (z) {
            fM0 = f;
        }
        p53 layoutDirection = k63Var.getLayoutDirection();
        uc ucVar = new uc();
        ucVar.a = recordingCanvasBeginRecording;
        long jH2 = rl0Var.h();
        kr krVar = rl0Var.l;
        ql0 ql0Var = ((rl0) krVar.n).k;
        wc1 wc1Var = ql0Var.a;
        p53 p53Var = ql0Var.b;
        pl0 pl0VarV = krVar.v();
        long jZ = rl0Var.l.z();
        kr krVar2 = rl0Var.l;
        sc2 sc2Var = (sc2) krVar2.m;
        krVar2.H(k63Var);
        krVar2.J(layoutDirection);
        krVar2.G(ucVar);
        krVar2.K(jH2);
        krVar2.m = null;
        ucVar.e();
        try {
            ((d45) rl0Var.l.l).v(f2, fM0);
            try {
                k63Var.b();
                float f3 = -f2;
                float f4 = -fM0;
                ((d45) rl0Var.l.l).v(f3, f4);
                ucVar.p();
                kr krVar3 = rl0Var.l;
                krVar3.H(wc1Var);
                krVar3.J(p53Var);
                krVar3.G(pl0VarV);
                krVar3.K(jZ);
                krVar3.m = sc2Var;
                i1().endRecording();
                int iSave = canvasA.save();
                canvasA.translate(f3, f4);
                canvasA.drawRenderNode(i1());
                canvasA.restoreToCount(iSave);
            } catch (Throwable th) {
                ((d45) rl0Var.l.l).v(-f2, -fM0);
                throw th;
            }
        } catch (Throwable th2) {
            ucVar.p();
            kr krVar4 = rl0Var.l;
            krVar4.H(wc1Var);
            krVar4.J(p53Var);
            krVar4.G(pl0VarV);
            krVar4.K(jZ);
            krVar4.m = sc2Var;
            throw th2;
        }
    }
}
