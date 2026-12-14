package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ds7 {
    public static final ov3 a = new ov3(19);
    public static final wt4 b = new wt4();

    public static boolean a(char c) {
        if (c == 160 || c == 5760) {
            return true;
        }
        return (8192 <= c && c <= 8203) || c == 8239 || c == 8287 || c == 12288;
    }
}
