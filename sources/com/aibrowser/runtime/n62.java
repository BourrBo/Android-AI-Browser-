package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n62 extends t60 implements ns6, g44, jc5, e72 {
    public final Activity Y;
    public final Context Z;
    public final Handler a0;
    public final a72 b0;
    public final /* synthetic */ o62 c0;

    public n62(o62 o62Var) {
        this.c0 = o62Var;
        Handler handler = new Handler();
        this.Y = o62Var;
        this.Z = o62Var;
        this.a0 = handler;
        this.b0 = new a72();
    }

    @Override // com.aibrowser.runtime.t60
    public final View J(int i) {
        return this.c0.findViewById(i);
    }

    @Override // com.aibrowser.runtime.t60
    public final boolean K() {
        Window window = this.c0.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // com.aibrowser.runtime.g44
    public final f44 a() {
        return this.c0.a();
    }

    @Override // com.aibrowser.runtime.ns6
    public final ms6 f() {
        return this.c0.f();
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        return (gm2) this.c0.n.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.c0.G;
    }

    @Override // com.aibrowser.runtime.e72
    public final void b() {
    }
}
