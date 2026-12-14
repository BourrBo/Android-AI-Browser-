package com.aibrowser.runtime;

import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aj implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ aj(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindFocus;
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ActionMode actionMode = ((bj) obj).h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                break;
            case 1:
                bv0.e((bv0) obj);
                break;
            case 2:
                Iterator it = ((a72) obj).n.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    zu3.c();
                    break;
                }
                break;
            case 3:
                ((f8) obj).a();
                break;
            case 4:
                View view = (View) obj;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            default:
                jb6 jb6Var = (jb6) obj;
                kr krVar = jb6Var.b;
                Boolean bool = null;
                jb6Var.n = null;
                nu3 nu3Var = jb6Var.m;
                View view2 = jb6Var.a;
                if (view2.isFocused() || (viewFindFocus = view2.getRootView().findFocus()) == null || !viewFindFocus.onCheckIsTextEditor()) {
                    Object[] objArr = nu3Var.k;
                    int i = nu3Var.m;
                    Boolean boolValueOf = null;
                    for (int i2 = 0; i2 < i; i2++) {
                        ib6 ib6Var = (ib6) objArr[i2];
                        int iOrdinal = ib6Var.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if (iOrdinal != 2 && iOrdinal != 3) {
                                bv1.p();
                                break;
                            } else if (!qp2.o(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(ib6Var == ib6.m);
                            }
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                    }
                    nu3Var.g();
                    if (qp2.o(bool, Boolean.TRUE)) {
                        ((InputMethodManager) ((b73) krVar.m).getValue()).restartInput((View) krVar.l);
                    }
                    if (boolValueOf != null) {
                        if (boolValueOf.booleanValue()) {
                            ((nv5) ((nv5) krVar.n).l).j();
                        } else {
                            ((nv5) ((nv5) krVar.n).l).e();
                        }
                    }
                    if (qp2.o(bool, Boolean.FALSE)) {
                        ((InputMethodManager) ((b73) krVar.m).getValue()).restartInput((View) krVar.l);
                    }
                } else {
                    nu3Var.g();
                }
                break;
        }
    }
}
