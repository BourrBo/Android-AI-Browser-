package com.aibrowser.runtime;

import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b50 implements o64 {
    public final /* synthetic */ byte a;

    @Override // com.aibrowser.runtime.o64
    public final void a(ba1 ba1Var) {
        switch (this.a) {
            case 0:
                Stack stack = (Stack) ba1Var.m;
                Object objPop = stack.pop();
                Object objPop2 = stack.pop();
                if ((objPop2 instanceof Boolean) && (objPop instanceof Boolean)) {
                    stack.push(Boolean.valueOf(b(((Boolean) objPop2).booleanValue(), ((Boolean) objPop).booleanValue())));
                    return;
                } else {
                    if (!(objPop2 instanceof Integer) || !(objPop instanceof Integer)) {
                        throw new ClassCastException("Operands must be bool/bool or int/int");
                    }
                    stack.push(Integer.valueOf(c(((Integer) objPop2).intValue(), ((Integer) objPop).intValue())));
                    return;
                }
            default:
                Stack stack2 = (Stack) ba1Var.m;
                stack2.push(Boolean.valueOf(d((Number) stack2.pop(), (Number) stack2.pop())));
                return;
        }
    }

    public abstract boolean b(boolean z, boolean z2);

    public abstract int c(int i, int i2);

    public abstract boolean d(Number number, Number number2);
}
