package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vq implements Runnable {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public vq(TextView textView, Typeface typeface, int i) {
        this.m = textView;
        this.n = typeface;
        this.l = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Object obj = this.m;
        int i = this.l;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                TextView textView = (TextView) obj;
                Typeface typeface = (Typeface) obj2;
                rj3 rj3Var = xq.a;
                String fontVariationSettings = textView.getFontVariationSettings();
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    xq.a(textView, null);
                }
                textView.setTypeface(typeface, i);
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    xq.a(textView, fontVariationSettings);
                }
                break;
            default:
                q40 q40Var = ((h40) obj2).j0;
                k40 n40Var = q40Var.c;
                if (n40Var == null) {
                    n40Var = new n40();
                    q40Var.c = n40Var;
                }
                n40Var.a(i, (CharSequence) obj);
                break;
        }
    }

    public vq(h40 h40Var, int i, CharSequence charSequence) {
        this.n = h40Var;
        this.l = i;
        this.m = charSequence;
    }
}
