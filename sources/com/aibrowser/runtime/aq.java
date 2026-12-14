package com.aibrowser.runtime;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aq extends EditText {
    public final cp k;
    public final zq l;
    public final sc6 m;
    public final eh0 n;
    public zp o;
    public yq p;

    public aq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        wc6.a(this, getContext());
        cp cpVar = new cp(this);
        this.k = cpVar;
        cpVar.e(attributeSet, R.attr.editTextStyle);
        zq zqVar = new zq(this);
        this.l = zqVar;
        zqVar.g(attributeSet, R.attr.editTextStyle);
        zqVar.b();
        this.m = new sc6();
        eh0 eh0Var = new eh0(this);
        this.n = eh0Var;
        eh0Var.N(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerG = eh0Var.G(keyListener);
        if (keyListenerG == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerG);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    private zp getSuperCaller() {
        zp zpVar = this.o;
        if (zpVar != null) {
            return zpVar;
        }
        zp zpVar2 = new zp(this);
        this.o = zpVar2;
        return zpVar2;
    }

    public final n01 b(n01 n01Var) {
        this.m.getClass();
        return sc6.a(this, n01Var);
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

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().e;
    }

    public yq getFontVariationSettingsManager() {
        yq yqVar = this.p;
        if (yqVar != null) {
            return yqVar;
        }
        yq yqVar2 = new yq(this, new dp(this, (byte) 1));
        this.p = yqVar2;
        return yqVar2;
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

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return getFontVariationSettingsManager().c;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrC;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.l.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && inputConnectionOnCreateInputConnection != null) {
            ug8.a(editorInfo, getText());
        }
        z78.b(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && i <= 30 && (strArrC = xr6.c(this)) != null) {
            editorInfo.contentMimeTypes = strArrC;
            inputConnectionOnCreateInputConnection = new dm2(inputConnectionOnCreateInputConnection, new em2() { // from class: com.aibrowser.runtime.cm2
                @Override // com.aibrowser.runtime.em2
                public final boolean b(sj3 sj3Var, int i2, Bundle bundle) {
                    k01 u95Var;
                    if ((i2 & 1) != 0) {
                        try {
                            ((InputContentInfo) ((u95) sj3Var.l).l).requestPermission();
                            InputContentInfo inputContentInfo = (InputContentInfo) ((u95) sj3Var.l).l;
                            bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                            bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
                        } catch (Exception e) {
                            Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                            return false;
                        }
                    }
                    u95 u95Var2 = (u95) sj3Var.l;
                    u95 u95Var3 = (u95) sj3Var.l;
                    ClipData clipData = new ClipData(((InputContentInfo) u95Var2.l).getDescription(), new ClipData.Item(((InputContentInfo) u95Var3.l).getContentUri()));
                    if (Build.VERSION.SDK_INT >= 31) {
                        u95Var = new u95(clipData, 2);
                    } else {
                        l01 l01Var = new l01();
                        l01Var.l = clipData;
                        l01Var.m = (byte) 2;
                        u95Var = l01Var;
                    }
                    u95Var.s(((InputContentInfo) u95Var3.l).getLinkUri());
                    u95Var.setExtras(bundle);
                    return xr6.d(this.k, u95Var.mo15build()) == null;
                }
            });
        }
        return this.n.U(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        k01 u95Var;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && xr6.c(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                activity.requestDragAndDropPermissions(dragEvent);
                int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                beginBatchEdit();
                try {
                    Selection.setSelection((Spannable) getText(), offsetForPosition);
                    ClipData clipData = dragEvent.getClipData();
                    if (Build.VERSION.SDK_INT >= 31) {
                        u95Var = new u95(clipData, 3);
                    } else {
                        l01 l01Var = new l01();
                        l01Var.l = clipData;
                        l01Var.m = (byte) 3;
                        u95Var = l01Var;
                    }
                    xr6.d(this, u95Var.mo15build());
                    return true;
                } finally {
                    endBatchEdit();
                }
            }
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        l01 l01Var;
        k01 k01Var;
        int i2;
        u95 u95Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31 || xr6.c(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i3 >= 31) {
                u95Var = new u95(primaryClip, 1);
            } else {
                l01Var = new l01();
                l01Var.l = primaryClip;
                l01Var.m = (byte) 1;
            }
            if (i == 16908322) {
                k01Var = l01Var;
                k01Var = u95Var;
                i2 = 0;
            } else {
                k01Var = l01Var;
                k01Var = u95Var;
                i2 = 1;
            }
            k01Var.w(i2);
            xr6.d(this, k01Var.mo15build());
        }
        return true;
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

    public void setEmojiCompatEnabled(boolean z) {
        this.n.m0(z);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().a(str);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.n.G(keyListener));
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

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        super.setTextClassifier(textClassifier);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        yq fontVariationSettingsManager = getFontVariationSettingsManager();
        fontVariationSettingsManager.c = typeface;
        fontVariationSettingsManager.d = typeface;
        fontVariationSettingsManager.b.accept(typeface);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }
}
