package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tq extends Spinner {
    public static final int[] s = {R.attr.spinnerMode};
    public final cp k;
    public final Context l;
    public final kq m;
    public SpinnerAdapter n;
    public final boolean o;
    public final sq p;
    public int q;
    public final Rect r;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public tq(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
        this.r = new Rect();
        wc6.a(this, getContext());
        int[] iArr = jy4.u;
        os5 os5VarJ = os5.j(context, attributeSet, iArr, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        this.k = new cp(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.l = new f11(context, resourceId);
        } else {
            this.l = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s, com.google.ai.edge.litertlm.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        mq mqVar = new mq(this);
                        this.p = mqVar;
                        mqVar.m = typedArray.getString(2);
                    } else if (i == 1) {
                        qq qqVar = new qq(this, this.l, attributeSet);
                        os5 os5VarJ2 = os5.j(this.l, attributeSet, iArr, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
                        this.q = ((TypedArray) os5VarJ2.b).getLayoutDimension(3, -2);
                        qqVar.k(os5VarJ2.d(1));
                        qqVar.J = typedArray.getString(2);
                        os5VarJ2.l();
                        this.p = qqVar;
                        this.m = new kq(this, this, qqVar);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.google.ai.edge.litertlm.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    os5VarJ.l();
                    this.o = true;
                    spinnerAdapter = this.n;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.n = null;
                    }
                    this.k.e(attributeSet, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            mq mqVar2 = new mq(this);
            this.p = mqVar2;
            mqVar2.m = typedArray.getString(2);
        } else if (i == 1) {
            qq qqVar2 = new qq(this, this.l, attributeSet);
            os5 os5VarJ3 = os5.j(this.l, attributeSet, iArr, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
            this.q = ((TypedArray) os5VarJ3.b).getLayoutDimension(3, -2);
            qqVar2.k(os5VarJ3.d(1));
            qqVar2.J = typedArray.getString(2);
            os5VarJ3.l();
            this.p = qqVar2;
            this.m = new kq(this, this, qqVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.google.ai.edge.litertlm.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        os5VarJ.l();
        this.o = true;
        spinnerAdapter = this.n;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.n = null;
        }
        this.k.e(attributeSet, com.google.ai.edge.litertlm.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.r;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        sq sqVar = this.p;
        return sqVar != null ? sqVar.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        sq sqVar = this.p;
        return sqVar != null ? sqVar.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.p != null ? this.q : super.getDropDownWidth();
    }

    public final sq getInternalPopup() {
        return this.p;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        sq sqVar = this.p;
        return sqVar != null ? sqVar.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.l;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        sq sqVar = this.p;
        return sqVar != null ? sqVar.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        cp cpVar = this.k;
        if (cpVar != null) {
            return cpVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        cp cpVar = this.k;
        if (cpVar != null) {
            return cpVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sq sqVar = this.p;
        if (sqVar == null || !sqVar.b()) {
            return;
        }
        sqVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.p == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        rq rqVar = (rq) parcelable;
        super.onRestoreInstanceState(rqVar.getSuperState());
        if (!rqVar.k || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new lq(this, (byte) 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        rq rqVar = new rq(super.onSaveInstanceState());
        sq sqVar = this.p;
        rqVar.k = sqVar != null && sqVar.b();
        return rqVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kq kqVar = this.m;
        if (kqVar == null || !kqVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        sq sqVar = this.p;
        if (sqVar == null) {
            return super.performClick();
        }
        if (sqVar.b()) {
            return true;
        }
        sqVar.n(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.o) {
            this.n = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        sq sqVar = this.p;
        if (sqVar != null) {
            Context context = this.l;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            nq nqVar = new nq();
            nqVar.a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                nqVar.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                if (!Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                    themedSpinnerAdapter.setDropDownViewTheme(theme);
                }
            }
            sqVar.p(nqVar);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.g(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        sq sqVar = this.p;
        if (sqVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            sqVar.m(i);
            sqVar.d(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        sq sqVar = this.p;
        if (sqVar != null) {
            sqVar.l(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.p != null) {
            this.q = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        sq sqVar = this.p;
        if (sqVar != null) {
            sqVar.k(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(a88.a(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        sq sqVar = this.p;
        if (sqVar != null) {
            sqVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.j(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.k(mode);
        }
    }
}
