package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class at5 {
    public final ac0 a;
    public final ac0 b;
    public final f30 c;

    public at5(ac0 ac0Var, ac0 ac0Var2, f30 f30Var) {
        this.a = ac0Var;
        this.b = ac0Var2;
        this.c = f30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof at5)) {
            return false;
        }
        at5 at5Var = (at5) obj;
        return this.a == at5Var.a && this.b == at5Var.b && this.c == at5Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((hashCode() + (hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SiteProtectionActions(onBlockTrackers=" + this.a + ", onBlockThirdPartyCookies=" + this.b + ", onReset=" + this.c + ")";
    }
}
