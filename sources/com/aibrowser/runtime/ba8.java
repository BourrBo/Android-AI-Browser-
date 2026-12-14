package com.aibrowser.runtime;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ba8 {
    public static final /* synthetic */ int a = 0;

    public static String a(int i) {
        String upperCase = Integer.toString(i, 16).toUpperCase(Locale.US);
        int length = upperCase.length();
        if (length == 1) {
            return "uni000".concat(upperCase);
        }
        if (length != 2) {
            return length != 3 ? "uni".concat(upperCase) : "uni0".concat(upperCase);
        }
        return "uni00".concat(upperCase);
    }
}
