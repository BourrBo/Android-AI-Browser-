package com.aibrowser.runtime;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ih {
    public static final gh a() {
        return new gh(new Path());
    }

    public static final gh b(Path path) {
        return new gh(path);
    }

    public static final void c(String str) {
        throw new IllegalStateException(str);
    }
}
