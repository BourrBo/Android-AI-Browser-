package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hp extends CheckedTextView {
    public final ip k;
    public final cp l;
    public final zq m;
    public bq n;

    public hp(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        wc6.a(this, getContext());
        zq zqVar = new zq(this);
        this.m = zqVar;
        zqVar.g(attributeSet, R.attr.checkedTextViewStyle);
        zqVar.b();
        cp cpVar = new cp(this);
        this.l = cpVar;
        cpVar.e(attributeSet, R.attr.checkedTextViewStyle);
        this.k = new ip(this);
        Context context2 = getContext();
        int[] iArr = jy4.l;
        os5 os5VarJ = os5.j(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) os5VarJ.b;
        Context context3 = getContext();
        TypedArray typedArray2 = (TypedArray) os5VarJ.b;
        WeakHashMap weakHashMap = xr6.a;
        ur6.b(this, context3, iArr, attributeSet, typedArray2, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(a88.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(a88.a(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(a88.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(os5VarJ.c(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(jn1.b(typedArray.getInt(3, -1), null));
            }
            os5VarJ.l();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            os5VarJ.l();
            throw th;
        }
    }

    private bq getEmojiTextViewHelper() {
        bq bqVar = this.n;
        if (bqVar != null) {
            return bqVar;
        }
        bq bqVar2 = new bq(this);
        this.n = bqVar2;
        return bqVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        zq zqVar = this.m;
        if (zqVar != null) {
            zqVar.b();
        }
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.a();
        }
        ip ipVar = this.k;
        if (ipVar != null) {
            ipVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        cp cpVar = this.l;
        if (cpVar != null) {
            return cpVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        cp cpVar = this.l;
        if (cpVar != null) {
            return cpVar.d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        ip ipVar = this.k;
        if (ipVar != null) {
            return ipVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        ip ipVar = this.k;
        if (ipVar != null) {
            return ipVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.m.e();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.m.f();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        z78.b(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.g(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ip ipVar = this.k;
        if (ipVar != null) {
            if (ipVar.e) {
                ipVar.e = false;
            } else {
                ipVar.e = true;
                ipVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        zq zqVar = this.m;
        if (zqVar != null) {
            zqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        zq zqVar = this.m;
        if (zqVar != null) {
            zqVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.j(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.k(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ip ipVar = this.k;
        if (ipVar != null) {
            ipVar.a = colorStateList;
            ipVar.c = true;
            ipVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ip ipVar = this.k;
        if (ipVar != null) {
            ipVar.b = mode;
            ipVar.d = true;
            ipVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        zq zqVar = this.m;
        zqVar.i(colorStateList);
        zqVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        zq zqVar = this.m;
        zqVar.j(mode);
        zqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        zq zqVar = this.m;
        if (zqVar != null) {
            zqVar.h(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(a88.a(getContext(), i));
    }
}
