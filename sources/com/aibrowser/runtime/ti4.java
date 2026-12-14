package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ti4 {
    public String a;
    public u92 b;
    public int c;
    public int d;

    public final int a() {
        u92 u92Var = this.b;
        String str = this.a;
        if (u92Var == null) {
            return str.length();
        }
        return u92Var.d() + (str.length() - (this.d - this.c));
    }

    public final void b(int i, String str, int i2) {
        if (i > i2) {
            sl2.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            sl2.a("start must be non-negative, but was " + i);
        }
        u92 u92Var = this.b;
        if (u92Var != null) {
            int i3 = this.c;
            int i4 = i - i3;
            int i5 = i2 - i3;
            if (i4 >= 0 && i5 <= u92Var.d()) {
                u92Var.e(i4, str, i5);
                return;
            }
            this.a = toString();
            this.b = null;
            this.c = -1;
            this.d = -1;
            b(i, str, i2);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i, 64);
        int iMin2 = Math.min(this.a.length() - i2, 64);
        int i6 = i - iMin;
        zj8.a(this.a, cArr, 0, i6, i);
        int i7 = iMax - iMin2;
        int i8 = iMin2 + i2;
        zj8.a(this.a, cArr, i7, i2, i8);
        yj8.a(str, cArr, iMin);
        this.b = new u92(cArr, str.length() + iMin, i7);
        this.c = i6;
        this.d = i8;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String toString() {
        u92 u92Var = this.b;
        String str = this.a;
        if (u92Var == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, this.c);
        u92Var.a(sb);
        String str2 = this.a;
        sb.append((CharSequence) str2, this.d, str2.length());
        return sb.toString();
    }
}
