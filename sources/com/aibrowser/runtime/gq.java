package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gq extends RadioButton {
    public final ip k;
    public final cp l;
    public final zq m;
    public bq n;

    public gq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        wc6.a(this, getContext());
        ip ipVar = new ip(this);
        this.k = ipVar;
        ipVar.c(attributeSet, R.attr.radioButtonStyle);
        cp cpVar = new cp(this);
        this.l = cpVar;
        cpVar.e(attributeSet, R.attr.radioButtonStyle);
        zq zqVar = new zq(this);
        this.m = zqVar;
        zqVar.g(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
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

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cp cpVar = this.l;
        if (cpVar != null) {
            cpVar.a();
        }
        zq zqVar = this.m;
        if (zqVar != null) {
            zqVar.b();
        }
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

    public ColorStateList getSupportButtonTintList() {
        ip ipVar = this.k;
        if (ipVar != null) {
            return ipVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ip ipVar = this.k;
        if (ipVar != null) {
            if (ipVar.e) {
                ipVar.e = false;
            } else {
                ipVar.e = true;
                ipVar.a();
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

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((yg8) getEmojiTextViewHelper().b.l).a(inputFilterArr));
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

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        ip ipVar = this.k;
        if (ipVar != null) {
            ipVar.a = colorStateList;
            ipVar.c = true;
            ipVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        ip ipVar = this.k;
        if (ipVar != null) {
            ipVar.b = mode;
            ipVar.d = true;
            ipVar.a();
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a88.a(getContext(), i));
    }
}
