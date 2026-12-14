package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class bp extends AutoCompleteTextView {
    public static final int[] n = {R.attr.popupBackground};
    public final cp k;
    public final zq l;
    public final eh0 m;

    public bp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.ai.edge.litertlm.R.attr.autoCompleteTextViewStyle);
        wc6.a(this, getContext());
        os5 os5VarJ = os5.j(getContext(), attributeSet, n, com.google.ai.edge.litertlm.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) os5VarJ.b).hasValue(0)) {
            setDropDownBackgroundDrawable(os5VarJ.d(0));
        }
        os5VarJ.l();
        cp cpVar = new cp(this);
        this.k = cpVar;
        cpVar.e(attributeSet, com.google.ai.edge.litertlm.R.attr.autoCompleteTextViewStyle);
        zq zqVar = new zq(this);
        this.l = zqVar;
        zqVar.g(attributeSet, com.google.ai.edge.litertlm.R.attr.autoCompleteTextViewStyle);
        zqVar.b();
        eh0 eh0Var = new eh0(this);
        this.m = eh0Var;
        eh0Var.N(attributeSet, com.google.ai.edge.litertlm.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerG = eh0Var.G(keyListener);
        if (keyListenerG == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerG);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.a();
        }
        zq zqVar = this.l;
        if (zqVar != null) {
            zqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.l.e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.l.f();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        z78.b(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.m.U(inputConnectionOnCreateInputConnection, editorInfo);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        zq zqVar = this.l;
        if (zqVar != null) {
            zqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        zq zqVar = this.l;
        if (zqVar != null) {
            zqVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(a88.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.m.m0(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.m.G(keyListener));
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        zq zqVar = this.l;
        zqVar.i(colorStateList);
        zqVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        zq zqVar = this.l;
        zqVar.j(mode);
        zqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        zq zqVar = this.l;
        if (zqVar != null) {
            zqVar.h(context, i);
        }
    }
}
