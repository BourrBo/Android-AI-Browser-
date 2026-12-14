package com.aibrowser.runtime;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class cw6 extends bw6 {
    public cw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
    }

    @Override // com.aibrowser.runtime.iw6
    public mw6 a() {
        return mw6.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw6)) {
            return false;
        }
        cw6 cw6Var = (cw6) obj;
        return Objects.equals(this.c, cw6Var.c) && Objects.equals(this.g, cw6Var.g) && aw6.L(this.h, cw6Var.h);
    }

    @Override // com.aibrowser.runtime.iw6
    public wi1 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new wi1(displayCutout);
    }

    @Override // com.aibrowser.runtime.iw6
    public int hashCode() {
        return this.c.hashCode();
    }

    public cw6(mw6 mw6Var, cw6 cw6Var) {
        super(mw6Var, cw6Var);
    }
}
