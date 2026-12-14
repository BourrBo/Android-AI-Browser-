package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gx2 extends wn8 {
    public final su4 a;
    public final gw4 b;
    public final nx2 c;
    public final ev3 d;
    public final ri1 e;
    public final String f;

    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    public gx2(su4 su4Var, gw4 gw4Var, nx2 nx2Var, ev3 ev3Var, ri1 ri1Var) {
        String string;
        String string2;
        ev3Var.getClass();
        this.a = su4Var;
        this.b = gw4Var;
        this.c = nx2Var;
        this.d = ev3Var;
        this.e = ri1Var;
        if (nx2Var.i()) {
            string2 = ev3Var.getString(nx2Var.o.m).concat(ev3Var.getString(nx2Var.o.n));
        } else {
            nw1 nw1Var = ux2.a;
            tw2 tw2VarB = ux2.b(gw4Var, ev3Var, ri1Var, true);
            if (tw2VarB == null) {
                bv1.y("No field signature for property: ", su4Var);
                throw null;
            }
            String str = tw2VarB.b;
            String str2 = tw2VarB.c;
            StringBuilder sb = new StringBuilder(rv2.a(str));
            f91 f91VarQ = su4Var.q();
            f91VarQ.getClass();
            if (qp2.o(su4Var.e(), vf1.d) && (f91VarQ instanceof hg1)) {
                jv4 jv4Var = ((hg1) f91VarQ).o;
                pa2 pa2Var = tx2.g;
                pa2Var.getClass();
                Integer num = (Integer) fm7.a(jv4Var, pa2Var);
                string = "$".concat(gv3.a.e(num != null ? ev3Var.getString(num.intValue()) : "main", "_"));
            } else if (qp2.o(su4Var.e(), vf1.a) && (f91VarQ instanceof ie4)) {
                jg1 jg1Var = ((tg1) su4Var).O;
                if (jg1Var instanceof ax2) {
                    ax2 ax2Var = (ax2) jg1Var;
                    if (ax2Var.l != null) {
                        StringBuilder sb2 = new StringBuilder("$");
                        String str3 = ax2Var.k.a;
                        if (str3 == null) {
                            iw2.a(10);
                            throw null;
                        }
                        sb2.append(cv3.e(j06.E0('/', str3, str3)).b());
                        string = sb2.toString();
                    } else {
                        string = "";
                    }
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
            sb.append(string);
            sb.append("()");
            sb.append(str2);
            string2 = sb.toString();
        }
        this.f = string2;
    }

    @Override // com.aibrowser.runtime.wn8
    public final String a() {
        return this.f;
    }
}
