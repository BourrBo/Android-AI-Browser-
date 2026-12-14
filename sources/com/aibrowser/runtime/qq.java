package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qq extends ag3 implements sq {
    public CharSequence J;
    public nq K;
    public final Rect L;
    public int M;
    public final /* synthetic */ tq N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq(tq tqVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.N = tqVar;
        this.L = new Rect();
        this.y = tqVar;
        this.H = true;
        this.I.setFocusable(true);
        this.z = new oq(this);
    }

    @Override // com.aibrowser.runtime.sq
    public final CharSequence e() {
        return this.J;
    }

    @Override // com.aibrowser.runtime.sq
    public final void i(CharSequence charSequence) {
        this.J = charSequence;
    }

    @Override // com.aibrowser.runtime.sq
    public final void m(int i) {
        this.M = i;
    }

    @Override // com.aibrowser.runtime.sq
    public final void n(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        fq fqVar = this.I;
        boolean zIsShowing = fqVar.isShowing();
        r();
        fqVar.setInputMethodMode(2);
        h();
        nn1 nn1Var = this.m;
        nn1Var.setChoiceMode(1);
        nn1Var.setTextDirection(i);
        nn1Var.setTextAlignment(i2);
        tq tqVar = this.N;
        int selectedItemPosition = tqVar.getSelectedItemPosition();
        nn1 nn1Var2 = this.m;
        if (fqVar.isShowing() && nn1Var2 != null) {
            nn1Var2.setListSelectionHidden(false);
            nn1Var2.setSelection(selectedItemPosition);
            if (nn1Var2.getChoiceMode() != 0) {
                nn1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = tqVar.getViewTreeObserver()) == null) {
            return;
        }
        lq lqVar = new lq(this, (byte) 1);
        viewTreeObserver.addOnGlobalLayoutListener(lqVar);
        fqVar.setOnDismissListener(new pq(this, lqVar));
    }

    @Override // com.aibrowser.runtime.ag3, com.aibrowser.runtime.sq
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.K = (nq) listAdapter;
    }

    public final void r() {
        int i;
        fq fqVar = this.I;
        Drawable background = fqVar.getBackground();
        tq tqVar = this.N;
        Rect rect = tqVar.r;
        if (background != null) {
            background.getPadding(rect);
            i = tqVar.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = tqVar.getPaddingLeft();
        int paddingRight = tqVar.getPaddingRight();
        int width = tqVar.getWidth();
        int i2 = tqVar.q;
        if (i2 == -2) {
            int iA = tqVar.a(this.K, fqVar.getBackground());
            int i3 = (tqVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i3) {
                iA = i3;
            }
            q(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.p = tqVar.getLayoutDirection() == 1 ? (((width - paddingRight) - this.o) - this.M) + i : paddingLeft + this.M + i;
    }
}
