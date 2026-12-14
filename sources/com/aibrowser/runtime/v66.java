package com.aibrowser.runtime;

import android.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum v66 {
    Cut(gu7.a, R.string.cut, R.attr.actionModeCutDrawable),
    Copy(gu7.b, R.string.copy, R.attr.actionModeCopyDrawable),
    Paste(gu7.c, R.string.paste, R.attr.actionModePasteDrawable),
    SelectAll(gu7.d, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(gu7.e, R.string.autofill, 0);

    public final Object k;
    public final int l;
    public final int m;

    v66(Object obj, int i, int i2) {
        this.k = obj;
        this.l = i;
        this.m = i2;
    }

    public final int a() {
        return this.m;
    }

    public final Object b() {
        return this.k;
    }

    public final int c() {
        return this.l;
    }
}
