package com.aibrowser.runtime;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mc implements Runnable {
    public final /* synthetic */ byte k;
    public final Object l;

    public mc(qz6 qz6Var, oa oaVar) {
        this.k = (byte) 16;
        this.l = oaVar;
    }

    private final void a() {
        i56 i56VarB;
        long jNanoTime;
        i56 i56VarB2;
        p56 p56Var = (p56) this.l;
        synchronized (p56Var) {
            p56Var.g++;
            i56VarB = p56Var.b();
        }
        if (i56VarB == null) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        while (true) {
            try {
                threadCurrentThread.setName(i56VarB.a);
                Logger logger = ((p56) this.l).b;
                o56 o56Var = i56VarB.c;
                o56Var.getClass();
                boolean zIsLoggable = logger.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = System.nanoTime();
                    m58.c(logger, i56VarB, o56Var, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    long jC = i56VarB.c();
                    if (zIsLoggable) {
                        m58.c(logger, i56VarB, o56Var, "finished run in " + m58.a(System.nanoTime() - jNanoTime));
                    }
                    p56 p56Var2 = (p56) this.l;
                    synchronized (p56Var2) {
                        p56Var2.a(i56VarB, jC, true);
                        i56VarB2 = p56Var2.b();
                    }
                    if (i56VarB2 == null) {
                        threadCurrentThread.setName(name);
                        return;
                    }
                    i56VarB = i56VarB2;
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        m58.c(logger, i56VarB, o56Var, "failed a run in " + m58.a(System.nanoTime() - jNanoTime));
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    p56 p56Var3 = (p56) this.l;
                    synchronized (p56Var3) {
                        p56Var3.a(i56VarB, -1L, false);
                        if (!(th2 instanceof InterruptedException)) {
                            throw th2;
                        }
                        Thread.currentThread().interrupt();
                        threadCurrentThread.setName(name);
                        return;
                    }
                } catch (Throwable th3) {
                    threadCurrentThread.setName(name);
                    throw th3;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Runnable runnable;
        l4 l4Var;
        switch (this.k) {
            case 0:
                ((lc) this.l).o(ln4.a);
                return;
            case 1:
                cg3 cg3Var = (cg3) this.l;
                nn1 nn1Var = cg3Var.m;
                qz qzVar = cg3Var.k;
                if (cg3Var.x) {
                    if (cg3Var.v) {
                        cg3Var.v = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        qzVar.e = jCurrentAnimationTimeMillis;
                        qzVar.g = -1L;
                        qzVar.f = jCurrentAnimationTimeMillis;
                        qzVar.h = 0.5f;
                    }
                    if ((qzVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > qzVar.g + ((long) qzVar.i)) || !cg3Var.e()) {
                        cg3Var.x = false;
                        return;
                    }
                    if (cg3Var.w) {
                        cg3Var.w = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        nn1Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (qzVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = qzVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - qzVar.f;
                    qzVar.f = jCurrentAnimationTimeMillis2;
                    cg3Var.z.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * qzVar.d));
                    WeakHashMap weakHashMap = xr6.a;
                    nn1Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                q40 q40Var = ((h40) this.l).j0;
                k40 n40Var = q40Var.c;
                if (n40Var == null) {
                    n40Var = new n40();
                    q40Var.c = n40Var;
                }
                n40Var.b();
                return;
            case 3:
                fh1 fh1Var = (fh1) this.l;
                fh1Var.l0.onDismiss(fh1Var.t0);
                return;
            case 4:
                nn1 nn1Var2 = (nn1) this.l;
                nn1Var2.v = null;
                nn1Var2.drawableStateChanged();
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                kz1 kz1Var = (kz1) this.l;
                Context contextL = kz1Var.l();
                if (contextL == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                kz1Var.A0.e(1);
                q40 q40Var2 = kz1Var.A0;
                String string = contextL.getString(R.string.fingerprint_dialog_touch_sensor);
                it3 it3Var = q40Var2.v;
                if (it3Var == null) {
                    it3Var = new it3();
                    q40Var2.v = it3Var;
                }
                q40.g(it3Var, string);
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                l62 l62Var = (l62) this.l;
                if (l62Var.S != null) {
                    l62Var.g();
                    return;
                }
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                synchronized (((it3) this.l).a) {
                    obj = ((it3) this.l).f;
                    ((it3) this.l).f = it3.k;
                    break;
                }
                ((it3) this.l).e(obj);
                return;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                synchronized (((o35) this.l)) {
                    o35 o35Var = (o35) this.l;
                    o35Var.c = true;
                    runnable = o35Var.b;
                    o35Var.b = null;
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case lo8.a /* 9 */:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.l;
                if (searchView$SearchAutoComplete.p) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.p = false;
                    return;
                }
                return;
            case lo8.b /* 10 */:
                a();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.l).k;
                if (actionMenuView == null || (l4Var = actionMenuView.D) == null) {
                    return;
                }
                l4Var.l();
                return;
            case lo8.c /* 12 */:
                o oVar = (o) this.l;
                ((za5) oVar.o).j(new ln3((Object) oVar, (byte) 20));
                return;
            case 13:
                ((uz6) this.l).h();
                return;
            case 14:
                fo foVar = ((uz6) ((ev6) this.l).k).d;
                foVar.b(foVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case xb8.e /* 15 */:
                ((g07) this.l).j.a(new uy0(4));
                return;
            case 16:
                throw null;
            default:
                synchronized (((y28) this.l).m) {
                    ((pt8) ((y28) ((y28) this.l).n).n).h();
                    break;
                }
                return;
        }
    }

    public /* synthetic */ mc(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
