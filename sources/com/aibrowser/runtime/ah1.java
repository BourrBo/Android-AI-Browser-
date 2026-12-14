package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ah1 extends RuntimeException {
    public final uw0 k;

    public ah1(uw0 uw0Var) {
        this.k = uw0Var;
        if (uw0Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = uw0Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ww0 ww0Var = (ww0) list.get(i);
            int i3 = ww0Var.a;
            int i4 = 0;
            while (true) {
                if (i4 >= 9) {
                    i4 = -1;
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                if (ww0Var.a == 100) {
                    int i5 = i + 2;
                    if (i5 < size && ((ww0) list.get(i5)).a == 1000) {
                        break;
                    } else {
                        ns0.w0(arrayList);
                    }
                } else {
                    arrayList.add(ww0Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            stackTraceElementArr[i6] = new StackTraceElement("$$compose", ps4.h(((ww0) arrayList.get(i6)).a, "m$"), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        uw0 uw0Var = this.k;
        if (!uw0Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        df3 df3VarF = qp2.F();
        List list = uw0Var.a;
        list.getClass();
        u65 u65Var = new u65(list);
        int iA = u65Var.a();
        for (int i = 0; i < iA; i++) {
            ((ww0) u65Var.get(i)).getClass();
        }
        df3 df3VarT = qp2.t(df3VarF);
        df3VarT.getClass();
        u65 u65Var2 = new u65(df3VarT);
        int iA2 = u65Var2.a();
        for (int i2 = 0; i2 < iA2; i2++) {
            String str = (String) u65Var2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
