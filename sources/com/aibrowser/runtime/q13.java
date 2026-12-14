package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q13 extends y13 {
    public abstract Object a();

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('(');
        if (this instanceof t13) {
            string = "\"" + ((Object) ((t13) this).a) + '\"';
        } else {
            string = a().toString();
        }
        return l8.j(sb, string, ')');
    }
}
