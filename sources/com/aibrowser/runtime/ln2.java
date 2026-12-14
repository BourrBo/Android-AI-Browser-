package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ln2 {
    public final ArrayList a = new ArrayList();

    public final void a(ba1 ba1Var) {
        Stack stack = (Stack) ba1Var.m;
        for (Object obj : this.a) {
            if (obj instanceof String) {
                String str = (String) obj;
                o64 o64Var = (o64) ((HashMap) ((u95) ba1Var.l).l).get(str);
                if (o64Var == null) {
                    lw.w("Unknown operator or name: ".concat(str));
                    return;
                }
                o64Var.a(ba1Var);
            } else {
                stack.push(obj);
            }
        }
        while (!stack.isEmpty() && (stack.peek() instanceof ln2)) {
            ((ln2) stack.pop()).a(ba1Var);
        }
    }
}
