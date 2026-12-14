package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jq extends eh0 {
    public final iq p;
    public Drawable q;
    public ColorStateList r;
    public PorterDuff.Mode s;
    public boolean t;
    public boolean u;

    public jq(iq iqVar) {
        super((View) iqVar, (byte) 1);
        this.r = null;
        this.s = null;
        this.t = false;
        this.u = false;
        this.p = iqVar;
    }

    @Override // com.aibrowser.runtime.eh0
    public final void N(AttributeSet attributeSet, int i) {
        super.N(attributeSet, R.attr.seekBarStyle);
        iq iqVar = this.p;
        Context context = iqVar.getContext();
        int[] iArr = jy4.g;
        os5 os5VarJ = os5.j(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        Context context2 = iqVar.getContext();
        TypedArray typedArray2 = (TypedArray) os5VarJ.b;
        WeakHashMap weakHashMap = xr6.a;
        ur6.b(iqVar, context2, iArr, attributeSet, typedArray2, R.attr.seekBarStyle, 0);
        Drawable drawableE = os5VarJ.e(0);
        if (drawableE != null) {
            iqVar.setThumb(drawableE);
        }
        Drawable drawableD = os5VarJ.d(1);
        Drawable drawable = this.q;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.q = drawableD;
        if (drawableD != null) {
            drawableD.setCallback(iqVar);
            drawableD.setLayoutDirection(iqVar.getLayoutDirection());
            if (drawableD.isStateful()) {
                drawableD.setState(iqVar.getDrawableState());
            }
            q0();
        }
        iqVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.s = jn1.b(typedArray.getInt(3, -1), this.s);
            this.u = true;
        }
        if (typedArray.hasValue(2)) {
            this.r = os5VarJ.c(2);
            this.t = true;
        }
        os5VarJ.l();
        q0();
    }

    public final void q0() {
        Drawable drawable = this.q;
        if (drawable != null) {
            if (this.t || this.u) {
                Drawable drawableMutate = drawable.mutate();
                this.q = drawableMutate;
                if (this.t) {
                    drawableMutate.setTintList(this.r);
                }
                if (this.u) {
                    this.q.setTintMode(this.s);
                }
                if (this.q.isStateful()) {
                    this.q.setState(this.p.getDrawableState());
                }
            }
        }
    }

    public final void r0(Canvas canvas) {
        if (this.q != null) {
            iq iqVar = this.p;
            int max = iqVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.q.getIntrinsicWidth();
                int intrinsicHeight = this.q.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.q.setBounds(-i, -i2, i, i2);
                float width = ((iqVar.getWidth() - iqVar.getPaddingLeft()) - iqVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(iqVar.getPaddingLeft(), iqVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.q.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
