package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dk extends ViewGroup implements gy3, mw0, r84, u34 {
    public static final w1 K = new w1((byte) 18);
    public k82 A;
    public final zj B;
    public final zj C;
    public k82 D;
    public final int[] E;
    public int F;
    public int G;
    public final pg0 H;
    public boolean I;
    public final i63 J;
    public final xx3 k;
    public final View l;
    public final q84 m;
    public z72 n;
    public boolean o;
    public z72 p;
    public z72 q;
    public lq3 r;
    public k82 s;
    public wc1 t;
    public k82 u;
    public od3 v;
    public jc5 w;
    public final int[] x;
    public long y;
    public mw6 z;

    public dk(Context context, x92 x92Var, int i, xx3 xx3Var, View view, q84 q84Var) {
        super(context);
        this.k = xx3Var;
        this.l = view;
        this.m = q84Var;
        du3 du3Var = hx6.a;
        setTag(R.id.androidx_compose_ui_view_composition_context, x92Var);
        setSaveFromParentEnabled(false);
        addView(view);
        bs6 bs6Var = (bs6) this;
        ak akVar = new ak(bs6Var, (byte) 0);
        WeakHashMap weakHashMap = xr6.a;
        sv6.a(this, akVar);
        rr6.c(this, this);
        this.n = new t6((byte) 4);
        this.p = new t6((byte) 5);
        this.q = new t6((byte) 6);
        this.r = iq3.k;
        this.t = b91.h();
        this.x = new int[2];
        this.y = 0L;
        this.B = new zj(bs6Var, (byte) 0);
        this.C = new zj(bs6Var, (byte) 1);
        this.E = new int[2];
        this.F = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.H = new pg0((byte) 2);
        i63 i63Var = new i63(3);
        i63Var.y = bs6Var;
        lq3 lq3VarA = jm5.a(tn7.b(f41.a, xx3Var), true, new w1((byte) 19));
        hp4 hp4Var = new hp4();
        hp4Var.k = new yj(bs6Var, (byte) 2);
        m mVar = new m();
        m mVar2 = hp4Var.l;
        if (mVar2 != null) {
            mVar2.l = null;
        }
        hp4Var.l = mVar;
        mVar.l = hp4Var;
        setOnRequestDisallowInterceptTouchEvent$ui(mVar);
        lq3 lq3VarY0 = qp2.a0(qp2.G(lq3VarA.y0(hp4Var), new p6(bs6Var, i63Var, bs6Var, (byte) 2)), new xj(bs6Var, i63Var, (byte) 0)).y0(new n70(new yj(bs6Var, (byte) 0)));
        i63Var.e0(this.r.y0(lq3VarY0));
        this.s = new v(i63Var, lq3VarY0, (byte) 8);
        i63Var.a0(this.t);
        this.u = new f0(i63Var, (byte) 11);
        i63Var.W = new xj(bs6Var, i63Var, (byte) 1);
        i63Var.X = new yj(bs6Var, (byte) 1);
        i63Var.d0(new bk(bs6Var, i63Var));
        this.J = i63Var;
    }

    private final s84 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            rl2.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((sd) this.m).getSnapshotObserver();
    }

    public static qm2 j(qm2 qm2Var, int i, int i2, int i3, int i4) {
        int i5 = qm2Var.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = qm2Var.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = qm2Var.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = qm2Var.d - i4;
        return qm2.b(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    public static int l(int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(et2.o(i3, i, i2), 1073741824);
        }
        if (i3 != -2 || i2 == Integer.MAX_VALUE) {
            return (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    public static final void o(bs6 bs6Var) {
        if (bs6Var.o && bs6Var.isAttachedToWindow() && bs6Var.l.getParent() == bs6Var) {
            s84 snapshotObserver = bs6Var.getSnapshotObserver();
            snapshotObserver.a.d(bs6Var, K, bs6Var.n);
        }
    }

    @Override // com.aibrowser.runtime.fy3
    public final void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (this.l.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            by3 by3Var = this.k.a;
            by3 by3VarF1 = by3Var != null ? by3Var.f1() : null;
            if (by3VarF1 != null) {
                by3VarF1.A0(i6, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // com.aibrowser.runtime.u34
    public final mw6 b(View view, mw6 mw6Var) {
        this.z = new mw6(mw6Var);
        return k(mw6Var);
    }

    @Override // com.aibrowser.runtime.mw0
    public final void c() {
        this.q.a();
    }

    @Override // com.aibrowser.runtime.mw0
    public final void d() {
        this.p.a();
        removeAllViewsInLayout();
    }

    @Override // com.aibrowser.runtime.fy3
    public final boolean e(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // com.aibrowser.runtime.fy3
    public final void f(View view, View view2, int i, int i2) {
        pg0 pg0Var = this.H;
        if (i2 == 1) {
            pg0Var.c = i;
        } else {
            pg0Var.b = i;
        }
    }

    @Override // com.aibrowser.runtime.fy3
    public final void g(View view, int i) {
        pg0 pg0Var = this.H;
        if (i == 1) {
            pg0Var.c = 0;
        } else {
            pg0Var.b = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.E;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final wc1 getDensity() {
        return this.t;
    }

    public final View getInteropView() {
        return this.l;
    }

    public final i63 getLayoutNode() {
        return this.J;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final od3 getLifecycleOwner() {
        return this.v;
    }

    public final lq3 getModifier() {
        return this.r;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        pg0 pg0Var = this.H;
        return pg0Var.c | pg0Var.b;
    }

    public final k82 getOnDensityChanged$ui() {
        return this.u;
    }

    public final k82 getOnModifierChanged$ui() {
        return this.s;
    }

    public final k82 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.D;
    }

    public final z72 getRelease() {
        return this.q;
    }

    public final z72 getReset() {
        return this.p;
    }

    public final jc5 getSavedStateRegistryOwner() {
        return this.w;
    }

    public final z72 getUpdate() {
        return this.n;
    }

    public final View getView() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.gy3
    public final void h(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.l.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            by3 by3Var = this.k.a;
            by3 by3VarF1 = by3Var != null ? by3Var.f1() : null;
            long jA0 = by3VarF1 != null ? by3VarF1.A0(i6, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = rl3.U(Float.intBitsToFloat((int) (jA0 >> 32))) * (-1);
            iArr[1] = rl3.U(Float.intBitsToFloat((int) (jA0 & 4294967295L))) * (-1);
        }
    }

    @Override // com.aibrowser.runtime.fy3
    public final void i(int i, int i2, int[] iArr, int i3) {
        if (this.l.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32);
            int i4 = i3 == 0 ? 1 : 2;
            by3 by3Var = this.k.a;
            by3 by3VarF1 = by3Var != null ? by3Var.f1() : null;
            long jD0 = by3VarF1 != null ? by3VarF1.d0(jFloatToRawIntBits, i4) : 0L;
            iArr[0] = rl3.U(Float.intBitsToFloat((int) (jD0 >> 32))) * (-1);
            iArr[1] = rl3.U(Float.intBitsToFloat((int) (jD0 & 4294967295L))) * (-1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.I) {
            this.J.D();
            return null;
        }
        this.l.postOnAnimation(new ed(this.C, (byte) 2));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.l.isNestedScrollingEnabled();
    }

    public final mw6 k(mw6 mw6Var) {
        iw6 iw6Var = mw6Var.a;
        qm2 qm2VarI = iw6Var.i(-1);
        qm2 qm2Var = qm2.e;
        if (!qm2VarI.equals(qm2Var) || !iw6Var.j(-9).equals(qm2Var) || iw6Var.h() != null) {
            am2 am2Var = this.J.P.c;
            if (am2Var.l0.x) {
                long jQ0 = pj6.q0(am2Var.R(0L));
                int i = (int) (jQ0 >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jQ0 & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jP = fo2.n(am2Var).p();
                int i3 = (int) (jP >> 32);
                int i4 = (int) (jP & 4294967295L);
                long j = am2Var.m;
                long jQ1 = pj6.q0(am2Var.R((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jQ1 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & jQ1));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return mw6Var.a.r(i, i2, i5, i7);
                }
            }
        }
        return mw6Var;
    }

    public final void m() {
        View view = this.l;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.p.a();
        }
    }

    public final void n() {
        int i;
        int i2 = this.F;
        if (i2 == Integer.MIN_VALUE || (i = this.G) == Integer.MIN_VALUE) {
            return;
        }
        measure(i2, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.I) {
            this.J.D();
        } else {
            this.l.postOnAnimation(new ed(this.C, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.l.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.l;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.F = i;
        this.G = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.l.isNestedScrollingEnabled()) {
            return false;
        }
        qp2.U(this.k.c(), null, null, new ck(z, this, za8.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.l.isNestedScrollingEnabled()) {
            return false;
        }
        qp2.U(this.k.c(), null, null, new ef(this, za8.a(f * (-1.0f), f2 * (-1.0f)), null, (byte) 1), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        k82 k82Var = this.A;
        if (k82Var == null) {
            return true;
        }
        k82Var.A(rect != null ? new c15(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        k82 k82Var = this.D;
        if (k82Var != null) {
            k82Var.A(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(wc1 wc1Var) {
        if (wc1Var != this.t) {
            this.t = wc1Var;
            k82 k82Var = this.u;
            if (k82Var != null) {
                k82Var.A(wc1Var);
            }
        }
    }

    public final void setLifecycleOwner(od3 od3Var) {
        if (od3Var != this.v) {
            this.v = od3Var;
            setTag(R.id.view_tree_lifecycle_owner, od3Var);
        }
    }

    public final void setModifier(lq3 lq3Var) {
        if (lq3Var != this.r) {
            this.r = lq3Var;
            k82 k82Var = this.s;
            if (k82Var != null) {
                k82Var.A(lq3Var);
            }
        }
    }

    public final void setOnDensityChanged$ui(k82 k82Var) {
        this.u = k82Var;
    }

    public final void setOnModifierChanged$ui(k82 k82Var) {
        this.s = k82Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(k82 k82Var) {
        this.D = k82Var;
    }

    public final void setRelease(z72 z72Var) {
        this.q = z72Var;
    }

    public final void setReset(z72 z72Var) {
        this.p = z72Var;
    }

    public final void setSavedStateRegistryOwner(jc5 jc5Var) {
        if (jc5Var != this.w) {
            this.w = jc5Var;
            setTag(R.id.view_tree_saved_state_registry_owner, jc5Var);
        }
    }

    public final void setUpdate(z72 z72Var) {
        this.n = z72Var;
        this.o = true;
        this.B.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // com.aibrowser.runtime.r84
    public final boolean z() {
        return isAttachedToWindow();
    }
}
