package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.aibrowser.runtime.cr;
import com.aibrowser.runtime.eo3;
import com.aibrowser.runtime.f4;
import com.aibrowser.runtime.fn3;
import com.aibrowser.runtime.g4;
import com.aibrowser.runtime.gn3;
import com.aibrowser.runtime.jy4;
import com.aibrowser.runtime.m4;
import com.aibrowser.runtime.mn3;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItemView extends cr implements eo3, View.OnClickListener, m4 {
    public int A;
    public final int B;
    public mn3 r;
    public CharSequence s;
    public Drawable t;
    public fn3 u;
    public f4 v;
    public g4 w;
    public boolean x;
    public boolean y;
    public final int z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.x = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jy4.c, 0, 0);
        this.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.B = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.A = -1;
        setSaveEnabled(false);
    }

    @Override // com.aibrowser.runtime.m4
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // com.aibrowser.runtime.m4
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.r.getIcon() == null;
    }

    @Override // com.aibrowser.runtime.eo3
    public final void c(mn3 mn3Var) {
        this.r = mn3Var;
        setIcon(mn3Var.getIcon());
        setTitle(mn3Var.getTitleCondensed());
        setId(mn3Var.a);
        setVisibility(mn3Var.isVisible() ? 0 : 8);
        setEnabled(mn3Var.isEnabled());
        if (mn3Var.hasSubMenu() && this.v == null) {
            this.v = new f4(this);
        }
    }

    public final boolean f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void g() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.s);
        if (this.t != null && ((this.r.y & 4) != 4 || (!this.x && !this.y))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.s : null);
        CharSequence charSequence = this.r.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.r.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.r.r;
        if (TextUtils.isEmpty(charSequence2)) {
            setTooltipText(z3 ? null : this.r.e);
        } else {
            setTooltipText(charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // com.aibrowser.runtime.eo3
    public mn3 getItemData() {
        return this.r;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fn3 fn3Var = this.u;
        if (fn3Var != null) {
            fn3Var.b(this.r);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.x = f();
        g();
    }

    @Override // com.aibrowser.runtime.cr, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.A) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.z;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.t == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.t.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f4 f4Var;
        if (this.r.hasSubMenu() && (f4Var = this.v) != null && f4Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.y != z) {
            this.y = z;
            mn3 mn3Var = this.r;
            if (mn3Var != null) {
                gn3 gn3Var = mn3Var.n;
                gn3Var.k = true;
                gn3Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.t = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.B;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        g();
    }

    public void setItemInvoker(fn3 fn3Var) {
        this.u = fn3Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.A = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(g4 g4Var) {
        this.w = g4Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.s = charSequence;
        g();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}
