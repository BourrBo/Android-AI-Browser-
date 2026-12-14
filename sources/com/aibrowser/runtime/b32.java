package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b32 extends kq3 implements n32, ViewTreeObserver.OnGlobalFocusChangeListener {
    public final a32 A;
    public ViewTreeObserver y;
    public final a32 z;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.aibrowser.runtime.a32] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aibrowser.runtime.a32] */
    public b32() {
        final byte b = 0;
        this.z = new k82(this) { // from class: com.aibrowser.runtime.a32
            public final /* synthetic */ b32 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b2 = b;
                nm6 nm6Var = nm6.a;
                b32 b32Var = this.l;
                gl0 gl0Var = (gl0) obj;
                switch (b2) {
                    case 0:
                        View viewA = ij8.a(b32Var);
                        if (!viewA.isFocused() && !viewA.hasFocus()) {
                            h32 focusOwner = ((sd) t60.R(b32Var)).getFocusOwner();
                            View viewA2 = hf8.a(b32Var);
                            Integer numC = e32.c(gl0Var.a);
                            int[] iArr = new int[2];
                            viewA2.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewA.getLocationOnScreen(iArr2);
                            w32 w32VarB = oj8.b(((k32) focusOwner).c);
                            Rect rect = null;
                            c15 c15VarC = w32VarB != null ? oj8.c(w32VarB) : null;
                            if (c15VarC != null) {
                                int i = (int) c15VarC.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) c15VarC.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) c15VarC.c) + i2) - i3, (((int) c15VarC.d) + i5) - i6);
                            }
                            if (!e32.b(viewA, numC, rect)) {
                                gl0Var.b = true;
                            }
                        }
                        break;
                    default:
                        ij8.a(b32Var);
                        break;
                }
                return nm6Var;
            }
        };
        final byte b2 = 1;
        this.A = new k82(this) { // from class: com.aibrowser.runtime.a32
            public final /* synthetic */ b32 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                byte b3 = b2;
                nm6 nm6Var = nm6.a;
                b32 b32Var = this.l;
                gl0 gl0Var = (gl0) obj;
                switch (b3) {
                    case 0:
                        View viewA = ij8.a(b32Var);
                        if (!viewA.isFocused() && !viewA.hasFocus()) {
                            h32 focusOwner = ((sd) t60.R(b32Var)).getFocusOwner();
                            View viewA2 = hf8.a(b32Var);
                            Integer numC = e32.c(gl0Var.a);
                            int[] iArr = new int[2];
                            viewA2.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            viewA.getLocationOnScreen(iArr2);
                            w32 w32VarB = oj8.b(((k32) focusOwner).c);
                            Rect rect = null;
                            c15 c15VarC = w32VarB != null ? oj8.c(w32VarB) : null;
                            if (c15VarC != null) {
                                int i = (int) c15VarC.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) c15VarC.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) c15VarC.c) + i2) - i3, (((int) c15VarC.d) + i5) - i6);
                            }
                            if (!e32.b(viewA, numC, rect)) {
                                gl0Var.b = true;
                            }
                        }
                        break;
                    default:
                        ij8.a(b32Var);
                        break;
                }
                return nm6Var;
            }
        };
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        ViewTreeObserver viewTreeObserver = hf8.a(this).getViewTreeObserver();
        this.y = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.y = null;
        hf8.a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final w32 e1() {
        boolean z;
        if (!this.k.x) {
            rl2.b("visitLocalDescendants called on an unattached node");
        }
        kq3 kq3Var = this.k;
        if ((kq3Var.n & 1024) != 0) {
            boolean z2 = false;
            for (kq3 kq3Var2 = kq3Var.p; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                if ((kq3Var2.m & 1024) != 0) {
                    kq3 kq3VarM = kq3Var2;
                    nu3 nu3Var = null;
                    while (kq3VarM != null) {
                        if (kq3VarM instanceof w32) {
                            w32 w32Var = (w32) kq3VarM;
                            if (z2) {
                                return w32Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (kq3VarM.m & 1024) != 0 && (kq3VarM instanceof ic1)) {
                            int i = 0;
                            for (kq3 kq3Var3 = ((ic1) kq3VarM).z; kq3Var3 != null; kq3Var3 = kq3Var3.p) {
                                if ((kq3Var3.m & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        kq3VarM = kq3Var3;
                                    } else {
                                        if (nu3Var == null) {
                                            nu3Var = new nu3(0, new kq3[16]);
                                        }
                                        if (kq3VarM != null) {
                                            nu3Var.b(kq3VarM);
                                            kq3VarM = null;
                                        }
                                        nu3Var.b(kq3Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        kq3VarM = t60.M(nu3Var);
                    }
                }
            }
        }
        lw.r("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        if (t60.Q(this).x == null) {
            return;
        }
        View viewA = ij8.a(this);
        h32 focusOwner = ((sd) t60.R(this)).getFocusOwner();
        q84 q84VarR = t60.R(this);
        boolean z2 = true;
        if (view != null && !view.equals(q84VarR)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z = false;
                    break;
                } else {
                    if (parent == viewA.getParent()) {
                        z = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z = false;
            break;
        }
        if (view2 != null && !view2.equals(q84VarR)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z2 = false;
                    break;
                } else if (parent2 == viewA.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (z && z2) {
            return;
        }
        if (z2) {
            w32 w32VarE1 = e1();
            if (w32VarE1.j1().a()) {
                return;
            }
            mj8.d(w32VarE1);
            return;
        }
        if (z && e1().j1().b()) {
            ((k32) focusOwner).b(8, false, false);
        }
    }

    @Override // com.aibrowser.runtime.n32
    public final void r(l32 l32Var) {
        l32Var.d(false);
        l32Var.e(this.z);
        l32Var.a(this.A);
    }
}
