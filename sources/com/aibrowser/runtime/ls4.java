package com.aibrowser.runtime;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ls4 extends ra2 {
    private static final ls4 DEFAULT_INSTANCE;
    private static volatile oi4 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private el3 preferences_ = el3.l;

    static {
        ls4 ls4Var = new ls4();
        DEFAULT_INSTANCE = ls4Var;
        ra2.j(ls4.class, ls4Var);
    }

    public static js4 n() {
        return (js4) ((ka2) DEFAULT_INSTANCE.c(5));
    }

    public static ls4 o(FileInputStream fileInputStream) {
        ls4 ls4Var = DEFAULT_INSTANCE;
        xr0 xr0Var = new xr0(fileInputStream);
        ow1 ow1VarA = ow1.a();
        ra2 ra2VarI = ls4Var.i();
        try {
            lx4 lx4Var = lx4.c;
            lx4Var.getClass();
            ld5 ld5VarA = lx4Var.a(ra2VarI.getClass());
            zr0 zr0Var = (zr0) xr0Var.l;
            if (zr0Var == null) {
                zr0Var = new zr0(xr0Var);
            }
            ld5VarA.f(ra2VarI, zr0Var, ow1VarA);
            ld5VarA.c(ra2VarI);
            if (ra2.f(ra2VarI, true)) {
                return (ls4) ra2VarI;
            }
            throw new aq2(new jm6().getMessage());
        } catch (aq2 e) {
            if (e.k) {
                throw new aq2(e.getMessage(), e);
            }
            throw e;
        } catch (jm6 e2) {
            throw new aq2(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof aq2) {
                throw ((aq2) e3.getCause());
            }
            throw new aq2(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof aq2) {
                throw ((aq2) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // com.aibrowser.runtime.ra2
    public final Object c(int i) {
        oi4 la2Var;
        switch (ps4.x(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wy4(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ks4.a});
            case 3:
                return new ls4();
            case 4:
                return new js4(DEFAULT_INSTANCE);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                oi4 oi4Var = PARSER;
                if (oi4Var != null) {
                    return oi4Var;
                }
                synchronized (ls4.class) {
                    try {
                        la2Var = PARSER;
                        if (la2Var == null) {
                            la2Var = new la2();
                            PARSER = la2Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return la2Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map l() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    public final el3 m() {
        el3 el3Var = this.preferences_;
        if (el3Var.k) {
            return el3Var;
        }
        el3 el3VarC = el3Var.c();
        this.preferences_ = el3VarC;
        return el3VarC;
    }
}
