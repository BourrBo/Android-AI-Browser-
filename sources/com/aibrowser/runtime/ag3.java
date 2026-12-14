package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ag3 implements ir5 {
    public final Handler E;
    public Rect G;
    public boolean H;
    public final fq I;
    public final Context k;
    public ListAdapter l;
    public nn1 m;
    public int p;
    public int q;
    public boolean s;
    public boolean t;
    public boolean u;
    public xf3 x;
    public View y;
    public AdapterView.OnItemClickListener z;
    public final int n = -2;
    public int o = -2;
    public final short r = 1002;
    public int v = 0;
    public final int w = Integer.MAX_VALUE;
    public final wf3 A = new wf3(this, (byte) 1);
    public final zf3 B = new zf3(this);
    public final yf3 C = new yf3(this);
    public final wf3 D = new wf3(this, (byte) 0);
    public final Rect F = new Rect();

    public ag3(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.k = context;
        this.E = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jy4.o, i, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.q = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.s = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        fq fqVar = new fq(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, jy4.s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            fqVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        fqVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : a88.a(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.I = fqVar;
        fqVar.setInputMethodMode(1);
    }

    public nn1 a(Context context, boolean z) {
        return new nn1(context, z);
    }

    @Override // com.aibrowser.runtime.ir5
    public final boolean b() {
        return this.I.isShowing();
    }

    public final int c() {
        return this.p;
    }

    public final void d(int i) {
        this.p = i;
    }

    @Override // com.aibrowser.runtime.ir5
    public final void dismiss() {
        fq fqVar = this.I;
        fqVar.dismiss();
        fqVar.setContentView(null);
        this.m = null;
        this.E.removeCallbacks(this.A);
    }

    public final Drawable f() {
        return this.I.getBackground();
    }

    @Override // com.aibrowser.runtime.ir5
    public final void h() {
        int i;
        int iMakeMeasureSpec;
        int paddingBottom;
        nn1 nn1Var;
        nn1 nn1Var2 = this.m;
        Context context = this.k;
        fq fqVar = this.I;
        if (nn1Var2 == null) {
            nn1 nn1VarA = a(context, !this.H);
            this.m = nn1VarA;
            nn1VarA.setAdapter(this.l);
            this.m.setOnItemClickListener(this.z);
            this.m.setFocusable(true);
            this.m.setFocusableInTouchMode(true);
            this.m.setOnItemSelectedListener(new vf3(this));
            this.m.setOnScrollListener(this.C);
            fqVar.setContentView(this.m);
        }
        Drawable background = fqVar.getBackground();
        Rect rect = this.F;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.s) {
                this.q = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int maxAvailableHeight = fqVar.getMaxAvailableHeight(this.y, this.q, fqVar.getInputMethodMode() == 2);
        int i3 = this.n;
        if (i3 == -1) {
            paddingBottom = maxAvailableHeight + i;
        } else {
            int i4 = this.o;
            if (i4 != -2) {
                iMakeMeasureSpec = i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA = this.m.a(iMakeMeasureSpec, maxAvailableHeight);
            paddingBottom = iA + (iA > 0 ? this.m.getPaddingBottom() + this.m.getPaddingTop() + i : 0);
        }
        boolean z = fqVar.getInputMethodMode() == 2;
        fqVar.setWindowLayoutType(this.r);
        if (fqVar.isShowing()) {
            if (this.y.isAttachedToWindow()) {
                int width = this.o;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.y.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i5 = this.o;
                    if (z) {
                        fqVar.setWidth(i5 == -1 ? -1 : 0);
                        fqVar.setHeight(0);
                    } else {
                        fqVar.setWidth(i5 == -1 ? -1 : 0);
                        fqVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                fqVar.setOutsideTouchable(true);
                int i6 = width;
                View view = this.y;
                int i7 = this.p;
                int i8 = this.q;
                int i9 = i6 < 0 ? -1 : i6;
                if (i3 < 0) {
                    i3 = -1;
                }
                fqVar.update(view, i7, i8, i9, i3);
                return;
            }
            return;
        }
        int width2 = this.o;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.y.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        fqVar.setWidth(width2);
        fqVar.setHeight(i3);
        fqVar.setIsClippedToScreen(true);
        fqVar.setOutsideTouchable(true);
        fqVar.setTouchInterceptor(this.B);
        if (this.u) {
            fqVar.setOverlapAnchor(this.t);
        }
        fqVar.setEpicenterBounds(this.G);
        fqVar.showAsDropDown(this.y, this.p, this.q, this.v);
        this.m.setSelection(-1);
        if ((!this.H || this.m.isInTouchMode()) && (nn1Var = this.m) != null) {
            nn1Var.setListSelectionHidden(true);
            nn1Var.requestLayout();
        }
        if (this.H) {
            return;
        }
        this.E.post(this.D);
    }

    @Override // com.aibrowser.runtime.ir5
    public final nn1 j() {
        return this.m;
    }

    public final void k(Drawable drawable) {
        this.I.setBackgroundDrawable(drawable);
    }

    public final void l(int i) {
        this.q = i;
        this.s = true;
    }

    public final int o() {
        if (this.s) {
            return this.q;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        xf3 xf3Var = this.x;
        if (xf3Var == null) {
            this.x = new xf3(this);
        } else {
            ListAdapter listAdapter2 = this.l;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(xf3Var);
            }
        }
        this.l = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.x);
        }
        nn1 nn1Var = this.m;
        if (nn1Var != null) {
            nn1Var.setAdapter(this.l);
        }
    }

    public final void q(int i) {
        Drawable background = this.I.getBackground();
        if (background == null) {
            this.o = i;
            return;
        }
        Rect rect = this.F;
        background.getPadding(rect);
        this.o = rect.left + rect.right + i;
    }
}
