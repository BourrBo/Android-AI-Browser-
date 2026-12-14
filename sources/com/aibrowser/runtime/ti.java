package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ti {
    public boolean a;
    public Object b;
    public Object c = t60.c(0.0f);
    public Object d = new ArrayList();
    public Object e;

    public ti(boolean z, nc1 nc1Var) {
        this.a = z;
        this.b = nc1Var;
    }

    public void a() {
        synchronized (((qi0) this.e)) {
            if (this.a) {
                return;
            }
            this.a = true;
            kz6.c((xs5) this.c);
            try {
                ((ld1) this.b).c();
            } catch (IOException unused) {
            }
        }
    }

    public boolean b(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentE;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.d;
        if (this.a && (viewParentE = e(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    int[] iArr4 = (int[]) this.e;
                    if (iArr4 == null) {
                        iArr4 = new int[2];
                        this.e = iArr4;
                    }
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentE instanceof gy3) {
                    ((gy3) viewParentE).h(nestedScrollView, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentE instanceof fy3) {
                        ((fy3) viewParentE).a(nestedScrollView, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentE.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentE + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public void c(k63 k63Var, float f, long j) {
        rl0 rl0Var = k63Var.k;
        float fFloatValue = ((Number) ((al) this.c).d()).floatValue();
        if (fFloatValue > 0.0f) {
            long jB = ps0.b(fFloatValue, j);
            if (!this.a) {
                zm1.g0(k63Var, jB, f, 0L, 124);
                return;
            }
            float fD = kt5.d(rl0Var.h());
            float fB = kt5.b(rl0Var.h());
            kr krVar = rl0Var.l;
            long jZ = krVar.z();
            krVar.v().e();
            try {
                ((kr) ((d45) krVar.l).l).v().m(0.0f, 0.0f, fD, fB, 1);
                zm1.g0(k63Var, jB, f, 0L, 124);
            } finally {
                ps4.u(krVar, jZ);
            }
        }
    }

    public void d(String str, boolean z) {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        if (this.a) {
            return;
        }
        this.a = true;
        oz5 oz5Var = (oz5) this.e;
        if (((ti) oz5Var.n) == this) {
            oz5Var.n = null;
        }
        AutoCloseable autoCloseable = (iv) this.c;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z2 = false;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    zu3.m();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z3 = false;
                    while (!zIsTerminated2) {
                        try {
                            zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused) {
                            if (!z3) {
                                executorService.shutdownNow();
                                z3 = true;
                            }
                        }
                    }
                    if (z3) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        AutoCloseable autoCloseable2 = (AutoCloseable) this.d;
        if (autoCloseable2 != null) {
            if (autoCloseable2 instanceof AutoCloseable) {
                autoCloseable2.close();
            } else if (autoCloseable2 instanceof ExecutorService) {
                ExecutorService executorService2 = (ExecutorService) autoCloseable2;
                if (executorService2 != ForkJoinPool.commonPool() && !(zIsTerminated = executorService2.isTerminated())) {
                    executorService2.shutdown();
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                        } catch (InterruptedException unused2) {
                            if (!z2) {
                                executorService2.shutdownNow();
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                if (!(autoCloseable2 instanceof TypedArray)) {
                    zu3.m();
                    return;
                }
                ((TypedArray) autoCloseable2).recycle();
            }
        }
        o82 o82Var = (o82) this.b;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            str = null;
        }
        o82Var.invoke(boolValueOf, str);
    }

    public ViewParent e(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    public void f(mo2 mo2Var, d31 d31Var) {
        ti tiVar;
        float f;
        ArrayList arrayList = (ArrayList) this.d;
        if (mo2Var instanceof rg2) {
            arrayList.add(mo2Var);
        } else if (mo2Var instanceof sg2) {
            arrayList.remove(((sg2) mo2Var).a);
        } else if (mo2Var instanceof c32) {
            arrayList.add(mo2Var);
        } else if (mo2Var instanceof d32) {
            arrayList.remove(((d32) mo2Var).a);
        } else if (mo2Var instanceof lm1) {
            arrayList.add(mo2Var);
        } else if (mo2Var instanceof mm1) {
            arrayList.remove(((mm1) mo2Var).a);
        } else if (!(mo2Var instanceof km1)) {
            return;
        } else {
            arrayList.remove(((km1) mo2Var).a);
        }
        mo2 mo2Var2 = (mo2) is0.O0(arrayList);
        if (qp2.o((mo2) this.e, mo2Var2)) {
            return;
        }
        g11 g11Var = null;
        if (mo2Var2 != null) {
            ((nc1) this.b).a();
            boolean z = mo2Var2 instanceof rg2;
            if (z) {
                f = 0.08f;
            } else if (mo2Var2 instanceof c32) {
                f = 0.1f;
            } else {
                f = mo2Var2 instanceof lm1 ? 0.16f : 0.0f;
            }
            float f2 = f;
            fi6 fi6Var = j75.a;
            if (!z && ((mo2Var2 instanceof c32) || (mo2Var2 instanceof lm1))) {
                fi6Var = new fi6(45, 0, ho1.c);
            }
            fi6 fi6Var2 = fi6Var;
            tiVar = this;
            qp2.U(d31Var, null, null, new tw3(tiVar, f2, fi6Var2, g11Var, (byte) 1), 3);
        } else {
            tiVar = this;
            mo2 mo2Var3 = (mo2) tiVar.e;
            fi6 fi6Var3 = j75.a;
            if (!(mo2Var3 instanceof rg2) && !(mo2Var3 instanceof c32) && (mo2Var3 instanceof lm1)) {
                fi6Var3 = new fi6(150, 0, ho1.c);
            }
            qp2.U(d31Var, null, null, new r12(tiVar, fi6Var3, null, (byte) 24), 3);
        }
        tiVar.e = mo2Var2;
    }

    public synchronized void g() {
        try {
            if (this.a) {
                return;
            }
            this.a = true;
            Context context = (Context) this.e;
            if (context != null) {
                ((ri) this.c).b(context);
                context.unregisterComponentCallbacks((si) this.d);
            }
            ((WeakReference) this.b).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void h(int i, int i2) {
        if (i < 0.0f) {
            ul2.a("Index should be non-negative");
        }
        ((ei4) this.b).h(i);
        ((ea3) this.e).a(i);
        ((ei4) this.c).h(i2);
    }
}
