package com.aibrowser.runtime;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class aw6 extends iw6 {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public qm2[] d;
    public qm2 e;
    public mw6 f;
    public qm2 g;
    public int h;
    public yi1 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public aw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private yi1 C(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return yi1.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        z95 z95VarA = ag8.a(display, 0);
        z95 z95VarA2 = ag8.a(display, 1);
        z95 z95VarA3 = ag8.a(display, 2);
        z95 z95VarA4 = ag8.a(display, 3);
        return yi1.a(point.x, point.y, false, z95VarA != null ? z95VarA.a() : 0, z95VarA2 != null ? z95VarA2.a() : 0, z95VarA3 != null ? z95VarA3.a() : 0, z95VarA4 != null ? z95VarA4.a() : 0);
    }

    private static List<Rect> D(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[ip2.v(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] E(qm2 qm2Var) {
        ArrayList arrayList = new ArrayList();
        int i = qm2Var.a;
        int i2 = qm2Var.d;
        int i3 = qm2Var.c;
        int i4 = qm2Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, qm2Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    @SuppressLint({"WrongConstant"})
    private qm2 F(int i, boolean z) {
        qm2 qm2VarA = qm2.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                qm2VarA = qm2.a(qm2VarA, G(i2, z));
            }
        }
        return qm2VarA;
    }

    private qm2 H() {
        mw6 mw6Var = this.f;
        return mw6Var != null ? mw6Var.a.l() : qm2.e;
    }

    private qm2 I(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            lw.w("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!n) {
            K();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(objInvoke));
                if (rect != null) {
                    return qm2.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void K() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // com.aibrowser.runtime.iw6
    public void A(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // com.aibrowser.runtime.iw6
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public qm2 G(int i, boolean z) {
        qm2 qm2VarL;
        int i2;
        qm2 qm2Var = qm2.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    qm2[] qm2VarArr = this.d;
                    qm2VarL = qm2VarArr != null ? qm2VarArr[ip2.v(8)] : null;
                    if (qm2VarL != null) {
                        return qm2VarL;
                    }
                    qm2 qm2VarN = n();
                    qm2 qm2VarH = H();
                    int i3 = qm2VarN.d;
                    if (i3 > qm2VarH.d) {
                        return qm2.b(0, 0, 0, i3);
                    }
                    qm2 qm2Var2 = this.g;
                    if (qm2Var2 != null && !qm2Var2.equals(qm2Var) && (i2 = this.g.d) > qm2VarH.d) {
                        return qm2.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        mw6 mw6Var = this.f;
                        wi1 wi1VarH = mw6Var != null ? mw6Var.a.h() : h();
                        if (wi1VarH != null) {
                            DisplayCutout displayCutout = wi1VarH.a;
                            return qm2.b(cg8.c(displayCutout), cg8.e(displayCutout), cg8.d(displayCutout), cg8.b(displayCutout));
                        }
                    }
                }
            } else {
                if (z) {
                    qm2 qm2VarH2 = H();
                    qm2 qm2VarL2 = l();
                    return qm2.b(Math.max(qm2VarH2.a, qm2VarL2.a), 0, Math.max(qm2VarH2.c, qm2VarL2.c), Math.max(qm2VarH2.d, qm2VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    qm2 qm2VarN2 = n();
                    mw6 mw6Var2 = this.f;
                    qm2VarL = mw6Var2 != null ? mw6Var2.a.l() : null;
                    int iMin = qm2VarN2.d;
                    if (qm2VarL != null) {
                        iMin = Math.min(iMin, qm2VarL.d);
                    }
                    return qm2.b(qm2VarN2.a, 0, qm2VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return qm2.b(0, Math.max(H().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return qm2.b(0, n().b, 0, 0);
            }
        }
        return qm2Var;
    }

    public boolean J(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !G(i, false).equals(qm2.e);
    }

    @Override // com.aibrowser.runtime.iw6
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        qm2 qm2VarI = I(view);
        if (qm2VarI == null) {
            qm2VarI = qm2.e;
        }
        x(qm2VarI);
    }

    @Override // com.aibrowser.runtime.iw6
    public void e(mw6 mw6Var) {
        mw6Var.a.y(this.f);
        qm2 qm2Var = this.g;
        iw6 iw6Var = mw6Var.a;
        iw6Var.x(qm2Var);
        iw6Var.z(this.h);
        iw6Var.v(this.i);
        iw6Var.A(this.l);
        iw6Var.B(this.m);
    }

    @Override // com.aibrowser.runtime.iw6
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        aw6 aw6Var = (aw6) obj;
        return Objects.equals(this.g, aw6Var.g) && L(this.h, aw6Var.h);
    }

    @Override // com.aibrowser.runtime.iw6
    public List<Rect> f(int i) {
        return D(this.l, i);
    }

    @Override // com.aibrowser.runtime.iw6
    public List<Rect> g(int i) {
        return D(this.m, i);
    }

    @Override // com.aibrowser.runtime.iw6
    public qm2 i(int i) {
        return F(i, false);
    }

    @Override // com.aibrowser.runtime.iw6
    public qm2 j(int i) {
        return F(i, true);
    }

    @Override // com.aibrowser.runtime.iw6
    public final qm2 n() {
        qm2 qm2Var = this.e;
        if (qm2Var != null) {
            return qm2Var;
        }
        WindowInsets windowInsets = this.c;
        qm2 qm2VarB = qm2.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = qm2VarB;
        return qm2VarB;
    }

    @Override // com.aibrowser.runtime.iw6
    public void p(View view) {
        this.i = C(view);
    }

    @Override // com.aibrowser.runtime.iw6
    @SuppressLint({"WrongConstant"})
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iV = ip2.v(i);
            this.l[iV] = E(i(i));
            if (i != 8) {
                this.m[iV] = E(j(i));
            }
        }
    }

    @Override // com.aibrowser.runtime.iw6
    public mw6 r(int i, int i2, int i3, int i4) {
        zv6 uv6Var;
        mw6 mw6VarC = mw6.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            uv6Var = new yv6(mw6VarC);
        } else if (i5 >= 35) {
            uv6Var = new xv6(mw6VarC);
        } else if (i5 >= 34) {
            uv6Var = new wv6(mw6VarC);
        } else if (i5 >= 31) {
            uv6Var = new vv6(mw6VarC);
        } else {
            uv6Var = i5 >= 30 ? new uv6(mw6VarC) : new tv6(mw6VarC);
        }
        uv6Var.h(mw6.a(n(), i, i2, i3, i4));
        uv6Var.f(mw6.a(l(), i, i2, i3, i4));
        return uv6Var.b();
    }

    @Override // com.aibrowser.runtime.iw6
    public boolean t() {
        return this.c.isRound();
    }

    @Override // com.aibrowser.runtime.iw6
    @SuppressLint({"WrongConstant"})
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !J(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.iw6
    public void v(yi1 yi1Var) {
        this.i = yi1Var;
    }

    @Override // com.aibrowser.runtime.iw6
    public void w(qm2[] qm2VarArr) {
        this.d = qm2VarArr;
    }

    @Override // com.aibrowser.runtime.iw6
    public void x(qm2 qm2Var) {
        this.g = qm2Var;
    }

    @Override // com.aibrowser.runtime.iw6
    public void y(mw6 mw6Var) {
        this.f = mw6Var;
    }

    @Override // com.aibrowser.runtime.iw6
    public void z(int i) {
        this.h = i;
    }

    public aw6(mw6 mw6Var, aw6 aw6Var) {
        this(mw6Var, new WindowInsets(aw6Var.c));
    }
}
