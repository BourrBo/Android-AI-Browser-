package com.aibrowser.runtime;

import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.google.ai.edge.litertlm.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cq4 extends k0 {
    public static final ov3 N = new ov3((byte) 18);
    public final WindowManager.LayoutParams A;
    public eq4 B;
    public p53 C;
    public final hi4 D;
    public final hi4 E;
    public zn2 F;
    public final pd1 G;
    public final Rect H;
    public final ew5 I;
    public lo J;
    public final hi4 K;
    public boolean L;
    public final int[] M;
    public z72 t;
    public fq4 u;
    public String v;
    public final View w;
    public final boolean x;
    public final pc2 y;
    public final WindowManager z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(z72 z72Var, fq4 fq4Var, String str, View view, wc1 wc1Var, eq4 eq4Var, UUID uuid, boolean z) {
        super(view.getContext());
        pc2 dq4Var = Build.VERSION.SDK_INT >= 30 ? new dq4((byte) 28) : new pc2((byte) 28);
        this.t = z72Var;
        this.u = fq4Var;
        this.v = str;
        this.w = view;
        this.x = z;
        this.y = dq4Var;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.z = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        fq4 fq4Var2 = this.u;
        boolean zB = uh.b(view);
        boolean z2 = fq4Var2.b;
        int i = fq4Var2.a;
        if (z2 && zB) {
            i |= 8192;
        } else if (z2 && !zB) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = this.u.f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.A = layoutParams;
        this.B = eq4Var;
        this.C = p53.k;
        this.D = ip2.A(null);
        this.E = ip2.A(null);
        this.G = zv5.b(new p73(this, (byte) 15));
        this.H = new Rect();
        this.I = new ew5(new nh(this, (byte) 2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, qu2.q(view));
        setTag(R.id.view_tree_view_model_store_owner, ao2.s(view));
        setTag(R.id.view_tree_saved_state_registry_owner, hw2.i(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(wc1Var.m0(8.0f));
        setOutlineProvider(new ph1((byte) 2));
        this.K = ip2.A(al7.a);
        this.M = new int[2];
    }

    private final o82 getContent() {
        return (o82) this.K.getValue();
    }

    private final zn2 getDisplayBounds() {
        int i = this.u.a & 512;
        View view = this.w;
        Rect rect = this.H;
        pc2 pc2Var = this.y;
        if (i == 0) {
            pc2Var.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            pc2Var.i(view, rect);
        }
        return new zn2(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final o53 getParentLayoutCoordinates() {
        return (o53) this.E.getValue();
    }

    public static final boolean m(cq4 cq4Var) {
        o53 parentLayoutCoordinates = cq4Var.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.s()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || cq4Var.m1getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(o82 o82Var) {
        this.K.setValue(o82Var);
    }

    private final void setParentLayoutCoordinates(o53 o53Var) {
        this.E.setValue(o53Var);
    }

    @Override // com.aibrowser.runtime.k0
    public final void a(int i, z92 z92Var) {
        z92Var.X(-857613600);
        int i2 = (z92Var.h(this) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            getContent().invoke(z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new aq4(this, i, (byte) 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.u.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                z72 z72Var = this.t;
                if (z72Var != null) {
                    z72Var.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.A;
    }

    public final p53 getParentLayoutDirection() {
        return this.C;
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw */
    public final eo2 m1getPopupContentSizebOM6tXw() {
        return (eo2) this.D.getValue();
    }

    public final eq4 getPositionProvider() {
        return this.B;
    }

    @Override // com.aibrowser.runtime.k0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.L;
    }

    public final String getTestTag() {
        return this.v;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // com.aibrowser.runtime.k0
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        super.h(z, i, i2, i3, i4);
        this.u.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.A;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.y.getClass();
        this.z.updateViewLayout(this, layoutParams);
    }

    @Override // com.aibrowser.runtime.k0
    public final void i(int i, int i2) {
        this.u.getClass();
        zn2 displayBounds = getDisplayBounds();
        super.i(View.MeasureSpec.makeMeasureSpec(displayBounds.c(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.b(), Integer.MIN_VALUE));
    }

    public final void n(ox0 ox0Var, o82 o82Var) {
        setParentCompositionContext(ox0Var);
        setContent(o82Var);
        this.L = true;
    }

    public final void o(z72 z72Var, fq4 fq4Var, String str, p53 p53Var) {
        int i;
        this.t = z72Var;
        this.v = str;
        if (!qp2.o(this.u, fq4Var)) {
            fq4Var.getClass();
            this.u = fq4Var;
            boolean zB = uh.b(this.w);
            boolean z = fq4Var.b;
            int i2 = fq4Var.a;
            if (z && zB) {
                i2 |= 8192;
            } else if (z && !zB) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.A;
            layoutParams.flags = i2;
            this.y.getClass();
            this.z.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = p53Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                bv1.p();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    @Override // com.aibrowser.runtime.k0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I.e();
        if (!this.u.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        lo loVar = this.J;
        if (loVar == null) {
            lo loVar2 = new lo(this.t, (byte) 0);
            this.J = loVar2;
            loVar = loVar2;
        }
        g3.g(this, loVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ew5 ew5Var = this.I;
        c44 c44Var = ew5Var.h;
        if (c44Var != null) {
            c44Var.a();
        }
        ew5Var.a();
        if (Build.VERSION.SDK_INT >= 33) {
            g3.h(this, this.J);
        }
        this.J = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.u.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            z72 z72Var = this.t;
            if (z72Var != null) {
                z72Var.a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            z72 z72Var2 = this.t;
            if (z72Var2 != null) {
                z72Var2.a();
            }
        }
        return true;
    }

    public final void p() {
        o53 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.s()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jP = parentLayoutCoordinates.p();
            long jD = this.x ? parentLayoutCoordinates.D(0L) : parentLayoutCoordinates.e(0L);
            zn2 zn2VarA = ao2.a((((long) Math.round(Float.intBitsToFloat((int) (jD >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jD & 4294967295L))))), jP);
            if (zn2VarA.equals(this.F)) {
                return;
            }
            this.F = zn2VarA;
            r();
        }
    }

    public final void q(o53 o53Var) {
        setParentLayoutCoordinates(o53Var);
        p();
    }

    public final void r() {
        eo2 eo2VarM1getPopupContentSizebOM6tXw;
        final zn2 zn2Var = this.F;
        if (zn2Var == null || (eo2VarM1getPopupContentSizebOM6tXw = m1getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = eo2VarM1getPopupContentSizebOM6tXw.a;
        zn2 displayBounds = getDisplayBounds();
        final long jB = (((long) displayBounds.b()) & 4294967295L) | (((long) displayBounds.c()) << 32);
        final l15 l15Var = new l15();
        l15Var.k = 0L;
        this.I.d(this, N, new z72() { // from class: com.aibrowser.runtime.bq4
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                cq4 cq4Var = this;
                l15Var.k = cq4Var.B.M(zn2Var, jB, cq4Var.C, j);
                return nm6.a;
            }
        });
        long j2 = l15Var.k;
        WindowManager.LayoutParams layoutParams = this.A;
        layoutParams.x = (int) (j2 >> 32);
        layoutParams.y = (int) (j2 & 4294967295L);
        boolean z = this.u.e;
        pc2 pc2Var = this.y;
        if (z) {
            pc2Var.getClass();
            setSystemGestureExclusionRects(qp2.Y(new Rect(0, 0, (int) (jB >> 32), (int) (jB & 4294967295L))));
        }
        pc2Var.getClass();
        this.z.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(p53 p53Var) {
        this.C = p53Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA */
    public final void m2setPopupContentSizefhxjrPA(eo2 eo2Var) {
        this.D.setValue(eo2Var);
    }

    public final void setPositionProvider(eq4 eq4Var) {
        this.B = eq4Var;
    }

    public final void setTestTag(String str) {
        this.v = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public k0 getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
