package com.aibrowser.runtime;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nw6 extends vp2 {
    public final Window d;
    public final nv5 e;

    public nw6(Window window, nv5 nv5Var) {
        this.d = window;
        this.e = nv5Var;
    }

    public final void G(int i) {
        View decorView = this.d.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void H(int i) {
        View decorView = this.d.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // com.aibrowser.runtime.vp2
    public final void m() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    G(4);
                } else if (i == 2) {
                    G(2);
                } else if (i == 8) {
                    ((nv5) this.e.l).e();
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.vp2
    public final void v(boolean z) {
        if (!z) {
            H(16);
            return;
        }
        Window window = this.d;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        G(16);
    }

    @Override // com.aibrowser.runtime.vp2
    public final void w(boolean z) {
        if (!z) {
            H(8192);
            return;
        }
        Window window = this.d;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        G(8192);
    }

    @Override // com.aibrowser.runtime.vp2
    public final void x() {
        this.d.getDecorView().setTag(356039078, 2);
        H(2048);
        G(4096);
    }

    @Override // com.aibrowser.runtime.vp2
    public final void y() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    H(4);
                    this.d.clearFlags(1024);
                } else if (i == 2) {
                    H(2);
                } else if (i == 8) {
                    ((nv5) this.e.l).j();
                }
            }
        }
    }
}
