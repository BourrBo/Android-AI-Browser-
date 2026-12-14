package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wv7 {
    public final gn8 a;
    public final Boolean b;
    public final zq8 c;

    public /* synthetic */ wv7(os5 os5Var) {
        this.a = (gn8) os5Var.a;
        this.b = (Boolean) os5Var.b;
        this.c = (zq8) os5Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wv7)) {
            return false;
        }
        wv7 wv7Var = (wv7) obj;
        return es8.a(this.a, wv7Var.a) && es8.a(null, null) && es8.a(this.b, wv7Var.b) && es8.a(null, null) && es8.a(this.c, wv7Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, this.b, null, this.c});
    }
}
