package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class au1 implements zz2 {
    public final Enum[] a;
    public final o36 b;

    public au1(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.a = enumArr;
        this.b = new o36(new bl(this, str, (byte) 5));
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.a;
        int iP0 = ix.P0(r5, enumArr);
        if (iP0 != -1) {
            heVar.F(d(), iP0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strA = d().a();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strA);
        sb.append(", must be one of ");
        sb.append(string);
        throw new un5(sb.toString());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        int iV = t91Var.v(d());
        Enum[] enumArr = this.a;
        if (iV >= 0 && iV < enumArr.length) {
            return enumArr[iV];
        }
        throw new un5(iV + " is not among valid " + d().a() + " enum values, values size is " + enumArr.length);
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) this.b.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + d().a() + '>';
    }
}
