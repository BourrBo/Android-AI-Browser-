package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ld extends kq3 implements o70, km5, s03, z53, dh6 {
    public final b6 y = new b6(this, (byte) 2);
    public final /* synthetic */ sd z;

    public ld(sd sdVar) {
        this.z = sdVar;
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean F(KeyEvent keyEvent) {
        x22 x22VarA;
        int[] iArr = e32.a;
        long jA = ko8.a(keyEvent);
        int i = m03.O;
        if (m03.a(jA, ho8.k())) {
            x22VarA = x22.a(2);
        } else if (m03.a(jA, ho8.j())) {
            x22VarA = x22.a(1);
        } else if (m03.a(jA, ho8.p())) {
            x22VarA = x22.a(ko8.e(keyEvent) ? 2 : 1);
        } else if (m03.a(jA, ho8.f())) {
            x22VarA = x22.a(4);
        } else if (m03.a(jA, ho8.e())) {
            x22VarA = x22.a(3);
        } else if (m03.a(jA, ho8.g()) || m03.a(jA, ho8.n())) {
            x22VarA = x22.a(5);
        } else if (m03.a(jA, ho8.d()) || m03.a(jA, ho8.m())) {
            x22VarA = x22.a(6);
        } else if (m03.a(jA, ho8.c()) || m03.a(jA, ho8.h()) || m03.a(jA, ho8.l())) {
            x22VarA = x22.a(7);
        } else {
            x22VarA = (m03.a(jA, ho8.a()) || m03.a(jA, ho8.i())) ? x22.a(8) : null;
        }
        if (x22VarA != null && jo8.a(ko8.b(keyEvent), 2)) {
            sd sdVar = this.z;
            w32 w32VarF = ((k32) sdVar.getFocusOwner()).f();
            if (w32VarF != null && w32VarF.y && sdVar.t(x22VarA.d())) {
                sdVar.getPlayNavigationSoundEffect$ui().invoke(x22VarA, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            Boolean boolE = ((k32) sdVar.getFocusOwner()).e(x22VarA.d(), sdVar.getEmbeddedViewFocusRect(), new f0(x22VarA, (byte) 6));
            if (boolE == null) {
                return true;
            }
            if (boolE.booleanValue()) {
                sdVar.getPlayNavigationSoundEffect$ui().invoke(x22VarA, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                return true;
            }
            if (jj8.a(x22VarA.d())) {
                Integer numC = e32.c(x22VarA.d());
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = sdVar.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, sdVar.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(sdVar)) {
                    return ((k32) sdVar.getFocusOwner()).h(x22VarA.d());
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.A(um4VarF.k, um4VarF.l, mq1.k, this.y, new kd(um4VarF, (byte) 0));
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return "com.aibrowser.runtime.sw6";
    }

    @Override // com.aibrowser.runtime.o70
    public final Object x0(qz3 qz3Var, f8 f8Var, h11 h11Var) {
        long jR = qz3Var.R(0L);
        c15 c15Var = (c15) f8Var.a();
        c15 c15VarK = c15Var != null ? c15Var.k(jR) : null;
        if (c15VarK != null) {
            this.z.requestRectangleOnScreen(new Rect((int) c15VarK.a, (int) c15VarK.b, (int) c15VarK.c, (int) c15VarK.d), false);
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
    }
}
