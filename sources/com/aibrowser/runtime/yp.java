package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static yp c;
    public m55 a;

    public static synchronized yp a() {
        try {
            if (c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            yp ypVar = new yp();
            c = ypVar;
            ypVar.a = m55.c();
            m55 m55Var = c.a;
            lc lcVar = new lc((byte) 1);
            synchronized (m55Var) {
                m55Var.e = lcVar;
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}
