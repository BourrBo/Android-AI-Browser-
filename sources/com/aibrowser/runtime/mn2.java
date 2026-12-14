package com.aibrowser.runtime;

import java.util.Stack;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mn2 {
    public static final Pattern c = Pattern.compile("[\\+\\-]?\\d+");
    public static final Pattern d = Pattern.compile("[\\-]?\\d*\\.\\d*([Ee]\\-?\\d+)?");
    public final ln2 a;
    public final Stack b;

    public mn2() {
        ln2 ln2Var = new ln2();
        this.a = ln2Var;
        Stack stack = new Stack();
        this.b = stack;
        stack.push(ln2Var);
    }

    public final void a(CharSequence charSequence) {
        String string = charSequence.toString();
        boolean zEquals = "{".equals(string);
        Stack stack = this.b;
        if (zEquals) {
            ln2 ln2Var = new ln2();
            ((ln2) stack.peek()).a.add(ln2Var);
            stack.push(ln2Var);
            return;
        }
        if ("}".equals(string)) {
            stack.pop();
            return;
        }
        if (c.matcher(string).matches()) {
            ln2 ln2Var2 = (ln2) stack.peek();
            if (string.startsWith("+")) {
                string = string.substring(1);
            }
            ln2Var2.a.add(Integer.valueOf(Integer.parseInt(string)));
            return;
        }
        if (!d.matcher(string).matches()) {
            ((ln2) stack.peek()).a.add(string);
            return;
        }
        ((ln2) stack.peek()).a.add(Float.valueOf(Float.parseFloat(string)));
    }
}
