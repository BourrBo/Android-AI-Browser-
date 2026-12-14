package com.aibrowser.runtime;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wr6 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static n01 b(View view, n01 n01Var) {
        ContentInfo contentInfoG = n01Var.a.g();
        Objects.requireNonNull(contentInfoG);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? n01Var : new n01(new sj3(contentInfoPerformReceiveContent));
    }
}
