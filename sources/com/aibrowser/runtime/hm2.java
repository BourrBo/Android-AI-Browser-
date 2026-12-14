package com.aibrowser.runtime;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm2 {
    public final jo4 a;
    public final s6 b;
    public final Object c = new Object();
    public final nu3 d = new nu3(0, new xt6[16]);
    public boolean e;

    public hm2(jo4 jo4Var, s6 s6Var) {
        this.a = jo4Var;
        this.b = s6Var;
    }

    public final g14 a(EditorInfo editorInfo) {
        synchronized (this.c) {
            if (this.e) {
                return null;
            }
            InputConnection inputConnectionA = this.a.a(editorInfo);
            rm1 rm1Var = new rm1(this, (byte) 5);
            g14 h14Var = Build.VERSION.SDK_INT >= 34 ? new h14(inputConnectionA, rm1Var) : new g14(inputConnectionA, rm1Var);
            this.d.b(new xt6(h14Var));
            return h14Var;
        }
    }

    public final boolean b() {
        return !this.e;
    }
}
