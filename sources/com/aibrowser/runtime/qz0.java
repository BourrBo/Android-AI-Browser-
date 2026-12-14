package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qz0 extends j14 {
    public final /* synthetic */ byte c = 1;
    public final Object d;

    public qz0(String str) {
        super(Integer.valueOf(str.length()), "the predefined string ".concat(str));
        this.d = str;
    }

    @Override // com.aibrowser.runtime.j14
    public final k14 a(Object obj, CharSequence charSequence, int i, int i2) {
        byte b = this.c;
        Object obj2 = this.d;
        charSequence.getClass();
        switch (b) {
            case 0:
                String str = (String) obj2;
                if (qp2.o(charSequence.subSequence(i, i2).toString(), str)) {
                    return null;
                }
                return new tp1(str);
            default:
                int i3 = i2 - i;
                if (i3 < 1) {
                    return new f14(1, (byte) 1);
                }
                if (i3 > 9) {
                    return new f14(9, (byte) 2);
                }
                sx sxVar = (sx) obj2;
                int iCharAt = 0;
                while (i < i2) {
                    iCharAt = (iCharAt * 10) + (charSequence.charAt(i) - '0');
                    i++;
                }
                Object objO = sxVar.o(obj, new e91(iCharAt, i3));
                if (objO == null) {
                    return null;
                }
                return new j3(objO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz0(pu4 pu4Var, String str) {
        super(null, str);
        pu4Var.getClass();
        str.getClass();
        this.d = pu4Var;
    }
}
