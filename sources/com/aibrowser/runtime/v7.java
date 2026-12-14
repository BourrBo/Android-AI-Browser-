package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v7 {
    public final z72 a;
    public final k82 b;
    public final z72 c;
    public final z72 d;
    public final z72 e;
    public final z72 f;
    public final z72 g;
    public final k82 h;
    public final o82 i;

    public v7(z72 z72Var, k82 k82Var, z72 z72Var2, z72 z72Var3, z72 z72Var4, z72 z72Var5, z72 z72Var6, k82 k82Var2, o82 o82Var) {
        z72Var.getClass();
        k82Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        z72Var5.getClass();
        z72Var6.getClass();
        k82Var2.getClass();
        o82Var.getClass();
        this.a = z72Var;
        this.b = k82Var;
        this.c = z72Var2;
        this.d = z72Var3;
        this.e = z72Var4;
        this.f = z72Var5;
        this.g = z72Var6;
        this.h = k82Var2;
        this.i = o82Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v7)) {
            return false;
        }
        v7 v7Var = (v7) obj;
        return qp2.o(this.a, v7Var.a) && qp2.o(this.b, v7Var.b) && qp2.o(this.c, v7Var.c) && qp2.o(this.d, v7Var.d) && qp2.o(this.e, v7Var.e) && qp2.o(this.f, v7Var.f) && qp2.o(this.g, v7Var.g) && qp2.o(this.h, v7Var.h) && qp2.o(this.i, v7Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + l8.c(l8.d(this.g, l8.d(this.f, l8.d(this.e, l8.d(this.d, l8.d(this.c, l8.c(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), 31), 31), 31, this.h);
    }

    public final String toString() {
        return "AiChatActions(onBack=" + this.a + ", onInputChange=" + this.b + ", onSend=" + this.c + ", onStop=" + this.d + ", onReadResponse=" + this.e + ", onStopReading=" + this.f + ", onVoiceInput=" + this.g + ", onOperationChange=" + this.h + ", onQuickPrompt=" + this.i + ")";
    }
}
