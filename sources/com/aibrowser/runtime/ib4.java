package com.aibrowser.runtime;

import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib4 extends eb4 {
    public static final u95 r = new u95((byte) 2);
    public final ln2 q;

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    public ib4(vh0 vh0Var) {
        int i;
        char cJ;
        char cJ2;
        char cJ3;
        super(vh0Var);
        String str = new String(this.k.i(), "ISO-8859-1");
        mn2 mn2Var = new mn2();
        yf yfVar = new yf(str, mn2Var);
        StringBuilder sb = (StringBuilder) yfVar.n;
        while (yfVar.h()) {
            sb.setLength(0);
            char cB = yfVar.b();
            if (cB == 0 || cB == ' ') {
                i = 2;
            } else if (cB == '%') {
                i = 3;
            } else if (cB != '\t') {
                i = (cB == '\n' || cB == '\f' || cB == '\r') ? 1 : 4;
            } else {
                i = 2;
            }
            int iX = ps4.x(i);
            if (iX == 0) {
                char cB2 = yfVar.b();
                sb.append(cB2);
                if (cB2 == '\r') {
                    int i2 = yfVar.l;
                    String str2 = (String) yfVar.m;
                    if ((i2 < str2.length() - 1 ? str2.charAt(yfVar.l + 1) : (char) 4) == '\n') {
                        sb.append(yfVar.j());
                    }
                }
                yfVar.j();
            } else if (iX == 1) {
                sb.append(yfVar.b());
                while (yfVar.h() && ((cJ3 = yfVar.j()) == 0 || cJ3 == '\t' || cJ3 == ' ')) {
                    sb.append(cJ3);
                }
            } else if (iX != 2) {
                char cB3 = yfVar.b();
                sb.append(cB3);
                if (cB3 == '{' || cB3 == '}') {
                    mn2Var.a(sb);
                    yfVar.j();
                } else {
                    while (yfVar.h() && (cJ = yfVar.j()) != 0 && cJ != 4 && cJ != ' ' && cJ != '{' && cJ != '}' && cJ != '\t' && cJ != '\n' && cJ != '\f' && cJ != '\r') {
                        sb.append(cJ);
                    }
                    mn2Var.a(sb);
                }
            } else {
                sb.append(yfVar.b());
                while (yfVar.h() && (cJ2 = yfVar.j()) != '\n' && cJ2 != '\f' && cJ2 != '\r') {
                    sb.append(cJ2);
                }
            }
        }
        this.q = mn2Var.a;
    }

    @Override // com.aibrowser.runtime.eb4
    public final float[] f(float[] fArr) {
        ba1 ba1Var = new ba1(r);
        Stack stack = (Stack) ba1Var.m;
        for (int i = 0; i < fArr.length; i++) {
            rh0 rh0Var = this.m;
            if (rh0Var == null) {
                rh0Var = (rh0) G().l0(ci0.n1);
                this.m = rh0Var;
            }
            stack.push(Float.valueOf(eb4.c(fArr[i], ((ei0) rh0Var.j0(i * 2)).f0(), ((ei0) rh0Var.j0((i * 2) + 1)).f0())));
        }
        this.q.a(ba1Var);
        int i2 = i();
        int size = stack.size();
        if (size < i2) {
            lw.r(ps4.j("The type 4 function returned ", size, " values but the Range entry indicates that ", i2, " values be returned."));
            return null;
        }
        float[] fArr2 = new float[i2];
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            rh0 rh0VarK = k();
            float fZ = ba1Var.z();
            fArr2[i3] = fZ;
            fArr2[i3] = eb4.c(fZ, ((ei0) rh0VarK.j0(i3 * 2)).f0(), ((ei0) rh0VarK.j0((i3 * 2) + 1)).f0());
        }
        return fArr2;
    }

    @Override // com.aibrowser.runtime.eb4
    public final int h() {
        return 4;
    }
}
