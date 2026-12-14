package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sw0 implements ScrollCaptureCallback {
    public final nm5 a;
    public final zn2 b;
    public final d45 c;
    public final sd d;
    public final e11 e;
    public final ig2 f;

    public sw0(nm5 nm5Var, zn2 zn2Var, e11 e11Var, d45 d45Var, sd sdVar) {
        this.a = nm5Var;
        this.b = zn2Var;
        this.c = d45Var;
        this.d = sdVar;
        this.e = new e11(e11Var.k.T(bi1.k));
        this.f = new ig2(zn2Var.b(), new rw0(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ScrollCaptureSession scrollCaptureSession, zn2 zn2Var, h11 h11Var) {
        qw0 qw0Var;
        int i;
        int i2;
        ScrollCaptureSession scrollCaptureSessionJ;
        int i3;
        zn2 zn2Var2;
        int i4;
        int iO;
        int iO2;
        int i5;
        int i6;
        Canvas canvasLockHardwareCanvas;
        if (h11Var instanceof qw0) {
            qw0Var = (qw0) h11Var;
            int i7 = qw0Var.q;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                qw0Var.q = i7 - Integer.MIN_VALUE;
            } else {
                qw0Var = new qw0(this, h11Var);
            }
        } else {
            qw0Var = new qw0(this, h11Var);
        }
        Object obj = qw0Var.o;
        int i8 = qw0Var.q;
        ig2 ig2Var = this.f;
        e31 e31Var = e31.k;
        if (i8 == 0) {
            et2.M(obj);
            i = zn2Var.b;
            i2 = zn2Var.d;
            qw0Var.k = scrollCaptureSession;
            qw0Var.l = zn2Var;
            qw0Var.m = i;
            qw0Var.n = i2;
            qw0Var.q = 1;
            if (i > i2) {
                ig2Var.getClass();
                throw new IllegalArgumentException(("Expected min=" + i + " ≤ max=" + i2).toString());
            }
            int i9 = i2 - i;
            int i10 = ig2Var.a;
            if (i9 > i10) {
                lw.e(ps4.g(i9, i10, "Expected range (", ") to be ≤ viewportSize="));
                return null;
            }
            Object objB = ig2Var.b((((i9 / 2) + i) - (i10 / 2)) - ig2Var.b, qw0Var);
            Object obj2 = nm6.a;
            if (objB != e31Var) {
                objB = obj2;
            }
            if (objB == e31Var) {
                obj2 = objB;
            }
            if (obj2 != e31Var) {
            }
            return e31Var;
        }
        if (i8 == 1) {
            int i11 = qw0Var.n;
            int i12 = qw0Var.m;
            zn2 zn2Var3 = qw0Var.l;
            ScrollCaptureSession scrollCaptureSessionJ2 = de.j(qw0Var.k);
            et2.M(obj);
            i = i12;
            zn2Var = zn2Var3;
            i2 = i11;
            scrollCaptureSession = scrollCaptureSessionJ2;
        } else {
            if (i8 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = qw0Var.n;
            i4 = qw0Var.m;
            zn2Var2 = qw0Var.l;
            scrollCaptureSessionJ = de.j(qw0Var.k);
            et2.M(obj);
        }
        iO = et2.o(i4 - rl3.U(ig2Var.b), 0, ig2Var.a);
        iO2 = et2.o(i3 - rl3.U(ig2Var.b), 0, ig2Var.a);
        i5 = zn2Var2.a;
        i6 = zn2Var2.c;
        if (iO == iO2) {
            return zn2.e;
        }
        canvasLockHardwareCanvas = scrollCaptureSessionJ.getSurface().lockHardwareCanvas();
        try {
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iO);
            zn2 zn2Var4 = this.b;
            canvasLockHardwareCanvas.translate(-zn2Var4.a, -zn2Var4.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iU = rl3.U(ig2Var.b);
            return new zn2(i5, iO + iU, i6, iO2 + iU);
        } finally {
            scrollCaptureSessionJ.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
        vm0 vm0Var = new vm0((byte) 6);
        qw0Var.k = scrollCaptureSession;
        qw0Var.l = zn2Var;
        qw0Var.m = i;
        qw0Var.n = i2;
        qw0Var.q = 2;
        if (ip2.q(qw0Var.getContext()).c(qw0Var, vm0Var) != e31Var) {
            scrollCaptureSessionJ = scrollCaptureSession;
            i3 = i2;
            zn2Var2 = zn2Var;
            i4 = i;
            iO = et2.o(i4 - rl3.U(ig2Var.b), 0, ig2Var.a);
            iO2 = et2.o(i3 - rl3.U(ig2Var.b), 0, ig2Var.a);
            i5 = zn2Var2.a;
            i6 = zn2Var2.c;
            if (iO == iO2) {
                return zn2.e;
            }
            canvasLockHardwareCanvas = scrollCaptureSessionJ.getSurface().lockHardwareCanvas();
            canvasLockHardwareCanvas.save();
            canvasLockHardwareCanvas.translate(-i5, -iO);
            zn2 zn2Var5 = this.b;
            canvasLockHardwareCanvas.translate(-zn2Var5.a, -zn2Var5.b);
            this.d.getRootView().draw(canvasLockHardwareCanvas);
            int iU2 = rl3.U(ig2Var.b);
            return new zn2(i5, iO + iU2, i6, iO2 + iU2);
        }
        return e31Var;
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        qp2.U(this.e, wz3.l, null, new w(this, runnable, null, (byte) 23), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        vx5 vx5VarU = qp2.U(this.e, null, null, new j7(this, scrollCaptureSession, rect, consumer, null, (byte) 3), 3);
        vx5VarU.j(new f0(cancellationSignal, (byte) 24));
        cancellationSignal.setOnCancelListener(new tw0(vx5VarU, (byte) 0));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(wm7.b(this.b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f.b = 0.0f;
        ((hi4) this.c.l).setValue(Boolean.TRUE);
        runnable.run();
    }
}
