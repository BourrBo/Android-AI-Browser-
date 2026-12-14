package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class dq extends ImageView {
    public final cp k;
    public final yf l;
    public boolean m;

    public dq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = false;
        wc6.a(this, getContext());
        cp cpVar = new cp(this);
        this.k = cpVar;
        cpVar.e(attributeSet, i);
        yf yfVar = new yf(this);
        this.l = yfVar;
        yfVar.i(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        cp cpVar = this.k;
        if (cpVar != null) {
            cpVar.a();
        }
        yf yfVar = this.l;
        if (yfVar != null) {
            yfVar.a();
        }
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

    public ColorStateList getSupportImageTintList() {
        wy0 wy0Var;
        yf yfVar = this.l;
        if (yfVar == null || (wy0Var = (wy0) yfVar.n) == null) {
            return null;
        }
        return (ColorStateList) wy0Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        wy0 wy0Var;
        yf yfVar = this.l;
        if (yfVar == null || (wy0Var = (wy0) yfVar.n) == null) {
            return null;
        }
        return (PorterDuff.Mode) wy0Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.l.m).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        yf yfVar = this.l;
        if (yfVar != null) {
            yfVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        yf yfVar = this.l;
        if (yfVar != null && drawable != null && !this.m) {
            yfVar.l = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (yfVar != null) {
            yfVar.a();
            if (this.m) {
                return;
            }
            ImageView imageView = (ImageView) yfVar.m;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(yfVar.l);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.m = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        yf yfVar = this.l;
        if (yfVar != null) {
            ImageView imageView = (ImageView) yfVar.m;
            if (i != 0) {
                Drawable drawableA = a88.a(imageView.getContext(), i);
                if (drawableA != null) {
                    jn1.a(drawableA);
                }
                imageView.setImageDrawable(drawableA);
            } else {
                imageView.setImageDrawable(null);
            }
            yfVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        yf yfVar = this.l;
        if (yfVar != null) {
            yfVar.a();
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        yf yfVar = this.l;
        if (yfVar != null) {
            wy0 wy0Var = (wy0) yfVar.n;
            if (wy0Var == null) {
                wy0Var = new wy0();
                yfVar.n = wy0Var;
            }
            wy0Var.c = colorStateList;
            wy0Var.b = true;
            yfVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        yf yfVar = this.l;
        if (yfVar != null) {
            wy0 wy0Var = (wy0) yfVar.n;
            if (wy0Var == null) {
                wy0Var = new wy0();
                yfVar.n = wy0Var;
            }
            wy0Var.d = mode;
            wy0Var.a = true;
            yfVar.a();
        }
    }
}
