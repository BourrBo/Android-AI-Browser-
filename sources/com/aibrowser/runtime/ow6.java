package com.aibrowser.runtime;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ow6 extends vp2 {
    public final WindowInsetsController d;
    public final Window e;

    public ow6(Window window, nv5 nv5Var) {
        this.d = window.getInsetsController();
        this.e = window;
    }

    public final void G(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // com.aibrowser.runtime.vp2
    public final void m() {
        this.d.hide(519);
    }

    @Override // com.aibrowser.runtime.vp2
    public void v(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                G(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.d;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // com.aibrowser.runtime.vp2
    public void w(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                G(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.d;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // com.aibrowser.runtime.vp2
    public void x() {
        Window window = this.e;
        if (window == null) {
            this.d.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        G(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    @Override // com.aibrowser.runtime.vp2
    public final void y() {
        this.d.show(519);
    }
}
