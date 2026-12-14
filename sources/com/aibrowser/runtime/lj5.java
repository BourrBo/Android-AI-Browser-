package com.aibrowser.runtime;

import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lj5 implements sa2 {
    public static final lj5 a;
    private static final nn5 descriptor;

    static {
        lj5 lj5Var = new lj5();
        a = lj5Var;
        so4 so4Var = new so4("com.aibrowser.runtime.nj5", lj5Var, 20);
        so4Var.l("theme", true);
        so4Var.l("dynamicColor", true);
        so4Var.l("highContrast", true);
        so4Var.l("toolbarPlacement", true);
        so4Var.l("showHomeShortcuts", true);
        so4Var.l("showHomePrivacyCard", true);
        so4Var.l("showHomePrivacyDashboard", true);
        so4Var.l("appLanguage", true);
        so4Var.l("enabledExtensionIds", true);
        so4Var.l("httpsOnly", true);
        so4Var.l("safeBrowsing", true);
        so4Var.l("cookiePolicy", true);
        so4Var.l("blockTrackers", true);
        so4Var.l("fingerprintingProtection", true);
        so4Var.l("blockSuspiciousNavigation", true);
        so4Var.l("blockRiskyDownloads", true);
        so4Var.l("biometricAppLock", true);
        so4Var.l("clearSiteDataOnBackground", true);
        so4Var.l("customUserAgent", true);
        so4Var.l("siteProtections", true);
        descriptor = so4Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0186  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x019a  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:13:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:67:0x010b  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Code duplicated, block: B:77:0x0133  */
    /* JADX WARN: Code duplicated, block: B:82:0x0142  */
    /* JADX WARN: Code duplicated, block: B:83:0x0145  */
    /* JADX WARN: Code duplicated, block: B:88:0x0154  */
    /* JADX WARN: Code duplicated, block: B:89:0x0157  */
    /* JADX WARN: Code duplicated, block: B:94:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0178 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x017a  */
    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Map map;
        String str;
        boolean z7;
        nj5 nj5Var = (nj5) obj;
        nj5Var.getClass();
        boolean z8 = nj5Var.p;
        boolean z9 = nj5Var.o;
        boolean z10 = nj5Var.n;
        boolean z11 = nj5Var.m;
        p11 p11Var = nj5Var.l;
        boolean z12 = nj5Var.k;
        boolean z13 = nj5Var.j;
        Set set = nj5Var.i;
        mr mrVar = nj5Var.h;
        boolean z14 = nj5Var.g;
        boolean z15 = nj5Var.f;
        boolean z16 = nj5Var.e;
        ue6 ue6Var = nj5Var.d;
        boolean z17 = nj5Var.c;
        boolean z18 = nj5Var.b;
        vv vvVar = nj5Var.a;
        nn5 nn5Var = descriptor;
        he heVarK = heVar.k(nn5Var);
        b73[] b73VarArr = nj5.u;
        if (!heVarK.l0(nn5Var)) {
            z = z10;
            if (vvVar != vv.l) {
            }
            if (heVarK.l0(nn5Var) || !z18) {
                heVarK.A(nn5Var, 1, z18);
            }
            if (heVarK.l0(nn5Var) || z17) {
                heVarK.A(nn5Var, 2, z17);
            }
            if (heVarK.l0(nn5Var) || ue6Var != ue6.l) {
                heVarK.P(nn5Var, 3, (zz2) b73VarArr[3].getValue(), ue6Var);
            }
            if (heVarK.l0(nn5Var) || !z16) {
                heVarK.A(nn5Var, 4, z16);
            }
            if (heVarK.l0(nn5Var) || !z15) {
                heVarK.A(nn5Var, 5, z15);
            }
            if (heVarK.l0(nn5Var) || !z14) {
                heVarK.A(nn5Var, 6, z14);
            }
            if (heVarK.l0(nn5Var) || mrVar != mr.SYSTEM) {
                heVarK.P(nn5Var, 7, (zz2) b73VarArr[7].getValue(), mrVar);
            }
            if (heVarK.l0(nn5Var) || !qp2.o(set, sq1.k)) {
                heVarK.P(nn5Var, 8, (zz2) b73VarArr[8].getValue(), set);
            }
            if (heVarK.l0(nn5Var) || !z13) {
                heVarK.A(nn5Var, 9, z13);
            }
            if (heVarK.l0(nn5Var) || !z12) {
                heVarK.A(nn5Var, 10, z12);
            }
            if (heVarK.l0(nn5Var) || p11Var != p11.m) {
                heVarK.P(nn5Var, 11, (zz2) b73VarArr[11].getValue(), p11Var);
            }
            if (heVarK.l0(nn5Var)) {
                z2 = z11;
                if (!z2) {
                }
                if (heVarK.l0(nn5Var)) {
                    z3 = z;
                    if (!z3) {
                    }
                    if (heVarK.l0(nn5Var)) {
                        z4 = z9;
                        if (!z4) {
                        }
                        if (heVarK.l0(nn5Var)) {
                            if (!z5) {
                            }
                            z5 = z8;
                            z6 = nj5Var.q;
                            map = nj5Var.t;
                            str = nj5Var.s;
                            z7 = nj5Var.r;
                            if (z6) {
                                heVarK.A(nn5Var, 16, z6);
                            }
                            if (heVarK.l0(nn5Var) || z7) {
                                heVarK.A(nn5Var, 17, z7);
                            }
                            if (heVarK.l0(nn5Var) || !qp2.o(str, "")) {
                                heVarK.T(nn5Var, 18, str);
                            }
                            if (heVarK.l0(nn5Var) || !qp2.o(map, mq1.k)) {
                                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                            }
                            heVarK.V(nn5Var);
                        }
                        z5 = z8;
                        z5 = z8;
                        heVarK.A(nn5Var, 15, z5);
                        z5 = z8;
                        z6 = nj5Var.q;
                        map = nj5Var.t;
                        str = nj5Var.s;
                        z7 = nj5Var.r;
                        if (z6) {
                            heVarK.A(nn5Var, 16, z6);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.A(nn5Var, 17, z7);
                        } else {
                            heVarK.A(nn5Var, 17, z7);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.T(nn5Var, 18, str);
                        } else {
                            heVarK.T(nn5Var, 18, str);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        } else {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        }
                        heVarK.V(nn5Var);
                    }
                    z4 = z9;
                    heVarK.A(nn5Var, 14, z4);
                    if (heVarK.l0(nn5Var)) {
                        if (!z5) {
                        }
                        z5 = z8;
                        z6 = nj5Var.q;
                        map = nj5Var.t;
                        str = nj5Var.s;
                        z7 = nj5Var.r;
                        if (z6) {
                            heVarK.A(nn5Var, 16, z6);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.A(nn5Var, 17, z7);
                        } else {
                            heVarK.A(nn5Var, 17, z7);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.T(nn5Var, 18, str);
                        } else {
                            heVarK.T(nn5Var, 18, str);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        } else {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        }
                        heVarK.V(nn5Var);
                    }
                    z5 = z8;
                    z5 = z8;
                    heVarK.A(nn5Var, 15, z5);
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z3 = z;
                heVarK.A(nn5Var, 13, z3);
                if (heVarK.l0(nn5Var)) {
                    z4 = z9;
                    if (!z4) {
                    }
                    if (heVarK.l0(nn5Var)) {
                        if (!z5) {
                        }
                        z5 = z8;
                        z6 = nj5Var.q;
                        map = nj5Var.t;
                        str = nj5Var.s;
                        z7 = nj5Var.r;
                        if (z6) {
                            heVarK.A(nn5Var, 16, z6);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.A(nn5Var, 17, z7);
                        } else {
                            heVarK.A(nn5Var, 17, z7);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.T(nn5Var, 18, str);
                        } else {
                            heVarK.T(nn5Var, 18, str);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        } else {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        }
                        heVarK.V(nn5Var);
                    }
                    z5 = z8;
                    z5 = z8;
                    heVarK.A(nn5Var, 15, z5);
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z4 = z9;
                heVarK.A(nn5Var, 14, z4);
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z2 = z11;
            heVarK.A(nn5Var, 12, z2);
            if (heVarK.l0(nn5Var)) {
                z3 = z;
                if (!z3) {
                }
                if (heVarK.l0(nn5Var)) {
                    z4 = z9;
                    if (!z4) {
                    }
                    if (heVarK.l0(nn5Var)) {
                        if (!z5) {
                        }
                        z5 = z8;
                        z6 = nj5Var.q;
                        map = nj5Var.t;
                        str = nj5Var.s;
                        z7 = nj5Var.r;
                        if (z6) {
                            heVarK.A(nn5Var, 16, z6);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.A(nn5Var, 17, z7);
                        } else {
                            heVarK.A(nn5Var, 17, z7);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.T(nn5Var, 18, str);
                        } else {
                            heVarK.T(nn5Var, 18, str);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        } else {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        }
                        heVarK.V(nn5Var);
                    }
                    z5 = z8;
                    z5 = z8;
                    heVarK.A(nn5Var, 15, z5);
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z4 = z9;
                heVarK.A(nn5Var, 14, z4);
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z3 = z;
            heVarK.A(nn5Var, 13, z3);
            if (heVarK.l0(nn5Var)) {
                z4 = z9;
                if (!z4) {
                }
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z4 = z9;
            heVarK.A(nn5Var, 14, z4);
            if (heVarK.l0(nn5Var)) {
                if (!z5) {
                }
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z5 = z8;
            z5 = z8;
            heVarK.A(nn5Var, 15, z5);
            z5 = z8;
            z6 = nj5Var.q;
            map = nj5Var.t;
            str = nj5Var.s;
            z7 = nj5Var.r;
            if (z6) {
                heVarK.A(nn5Var, 16, z6);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.A(nn5Var, 17, z7);
            } else {
                heVarK.A(nn5Var, 17, z7);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.T(nn5Var, 18, str);
            } else {
                heVarK.T(nn5Var, 18, str);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            } else {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            }
            heVarK.V(nn5Var);
        }
        z = z10;
        heVarK.P(nn5Var, 0, (zz2) b73VarArr[0].getValue(), vvVar);
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 1, z18);
        } else {
            heVarK.A(nn5Var, 1, z18);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 2, z17);
        } else {
            heVarK.A(nn5Var, 2, z17);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.P(nn5Var, 3, (zz2) b73VarArr[3].getValue(), ue6Var);
        } else {
            heVarK.P(nn5Var, 3, (zz2) b73VarArr[3].getValue(), ue6Var);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 4, z16);
        } else {
            heVarK.A(nn5Var, 4, z16);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 5, z15);
        } else {
            heVarK.A(nn5Var, 5, z15);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 6, z14);
        } else {
            heVarK.A(nn5Var, 6, z14);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.P(nn5Var, 7, (zz2) b73VarArr[7].getValue(), mrVar);
        } else {
            heVarK.P(nn5Var, 7, (zz2) b73VarArr[7].getValue(), mrVar);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.P(nn5Var, 8, (zz2) b73VarArr[8].getValue(), set);
        } else {
            heVarK.P(nn5Var, 8, (zz2) b73VarArr[8].getValue(), set);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 9, z13);
        } else {
            heVarK.A(nn5Var, 9, z13);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 10, z12);
        } else {
            heVarK.A(nn5Var, 10, z12);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.P(nn5Var, 11, (zz2) b73VarArr[11].getValue(), p11Var);
        } else {
            heVarK.P(nn5Var, 11, (zz2) b73VarArr[11].getValue(), p11Var);
        }
        if (heVarK.l0(nn5Var)) {
            z2 = z11;
            if (!z2) {
            }
            if (heVarK.l0(nn5Var)) {
                z3 = z;
                if (!z3) {
                }
                if (heVarK.l0(nn5Var)) {
                    z4 = z9;
                    if (!z4) {
                    }
                    if (heVarK.l0(nn5Var)) {
                        if (!z5) {
                        }
                        z5 = z8;
                        z6 = nj5Var.q;
                        map = nj5Var.t;
                        str = nj5Var.s;
                        z7 = nj5Var.r;
                        if (z6) {
                            heVarK.A(nn5Var, 16, z6);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.A(nn5Var, 17, z7);
                        } else {
                            heVarK.A(nn5Var, 17, z7);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.T(nn5Var, 18, str);
                        } else {
                            heVarK.T(nn5Var, 18, str);
                        }
                        if (heVarK.l0(nn5Var)) {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        } else {
                            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                        }
                        heVarK.V(nn5Var);
                    }
                    z5 = z8;
                    z5 = z8;
                    heVarK.A(nn5Var, 15, z5);
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z4 = z9;
                heVarK.A(nn5Var, 14, z4);
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z3 = z;
            heVarK.A(nn5Var, 13, z3);
            if (heVarK.l0(nn5Var)) {
                z4 = z9;
                if (!z4) {
                }
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z4 = z9;
            heVarK.A(nn5Var, 14, z4);
            if (heVarK.l0(nn5Var)) {
                if (!z5) {
                }
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z5 = z8;
            z5 = z8;
            heVarK.A(nn5Var, 15, z5);
            z5 = z8;
            z6 = nj5Var.q;
            map = nj5Var.t;
            str = nj5Var.s;
            z7 = nj5Var.r;
            if (z6) {
                heVarK.A(nn5Var, 16, z6);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.A(nn5Var, 17, z7);
            } else {
                heVarK.A(nn5Var, 17, z7);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.T(nn5Var, 18, str);
            } else {
                heVarK.T(nn5Var, 18, str);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            } else {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            }
            heVarK.V(nn5Var);
        }
        z2 = z11;
        heVarK.A(nn5Var, 12, z2);
        if (heVarK.l0(nn5Var)) {
            z3 = z;
            if (!z3) {
            }
            if (heVarK.l0(nn5Var)) {
                z4 = z9;
                if (!z4) {
                }
                if (heVarK.l0(nn5Var)) {
                    if (!z5) {
                    }
                    z5 = z8;
                    z6 = nj5Var.q;
                    map = nj5Var.t;
                    str = nj5Var.s;
                    z7 = nj5Var.r;
                    if (z6) {
                        heVarK.A(nn5Var, 16, z6);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.A(nn5Var, 17, z7);
                    } else {
                        heVarK.A(nn5Var, 17, z7);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.T(nn5Var, 18, str);
                    } else {
                        heVarK.T(nn5Var, 18, str);
                    }
                    if (heVarK.l0(nn5Var)) {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    } else {
                        heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    }
                    heVarK.V(nn5Var);
                }
                z5 = z8;
                z5 = z8;
                heVarK.A(nn5Var, 15, z5);
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z4 = z9;
            heVarK.A(nn5Var, 14, z4);
            if (heVarK.l0(nn5Var)) {
                if (!z5) {
                }
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z5 = z8;
            z5 = z8;
            heVarK.A(nn5Var, 15, z5);
            z5 = z8;
            z6 = nj5Var.q;
            map = nj5Var.t;
            str = nj5Var.s;
            z7 = nj5Var.r;
            if (z6) {
                heVarK.A(nn5Var, 16, z6);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.A(nn5Var, 17, z7);
            } else {
                heVarK.A(nn5Var, 17, z7);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.T(nn5Var, 18, str);
            } else {
                heVarK.T(nn5Var, 18, str);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            } else {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            }
            heVarK.V(nn5Var);
        }
        z3 = z;
        heVarK.A(nn5Var, 13, z3);
        if (heVarK.l0(nn5Var)) {
            z4 = z9;
            if (!z4) {
            }
            if (heVarK.l0(nn5Var)) {
                if (!z5) {
                }
                z5 = z8;
                z6 = nj5Var.q;
                map = nj5Var.t;
                str = nj5Var.s;
                z7 = nj5Var.r;
                if (z6) {
                    heVarK.A(nn5Var, 16, z6);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.A(nn5Var, 17, z7);
                } else {
                    heVarK.A(nn5Var, 17, z7);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.T(nn5Var, 18, str);
                } else {
                    heVarK.T(nn5Var, 18, str);
                }
                if (heVarK.l0(nn5Var)) {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                } else {
                    heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                }
                heVarK.V(nn5Var);
            }
            z5 = z8;
            z5 = z8;
            heVarK.A(nn5Var, 15, z5);
            z5 = z8;
            z6 = nj5Var.q;
            map = nj5Var.t;
            str = nj5Var.s;
            z7 = nj5Var.r;
            if (z6) {
                heVarK.A(nn5Var, 16, z6);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.A(nn5Var, 17, z7);
            } else {
                heVarK.A(nn5Var, 17, z7);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.T(nn5Var, 18, str);
            } else {
                heVarK.T(nn5Var, 18, str);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            } else {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            }
            heVarK.V(nn5Var);
        }
        z4 = z9;
        heVarK.A(nn5Var, 14, z4);
        if (heVarK.l0(nn5Var)) {
            if (!z5) {
            }
            z5 = z8;
            z6 = nj5Var.q;
            map = nj5Var.t;
            str = nj5Var.s;
            z7 = nj5Var.r;
            if (z6) {
                heVarK.A(nn5Var, 16, z6);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.A(nn5Var, 17, z7);
            } else {
                heVarK.A(nn5Var, 17, z7);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.T(nn5Var, 18, str);
            } else {
                heVarK.T(nn5Var, 18, str);
            }
            if (heVarK.l0(nn5Var)) {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            } else {
                heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
            }
            heVarK.V(nn5Var);
        }
        z5 = z8;
        z5 = z8;
        heVarK.A(nn5Var, 15, z5);
        z5 = z8;
        z6 = nj5Var.q;
        map = nj5Var.t;
        str = nj5Var.s;
        z7 = nj5Var.r;
        if (z6) {
            heVarK.A(nn5Var, 16, z6);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.A(nn5Var, 17, z7);
        } else {
            heVarK.A(nn5Var, 17, z7);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.T(nn5Var, 18, str);
        } else {
            heVarK.T(nn5Var, 18, str);
        }
        if (heVarK.l0(nn5Var)) {
            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
        } else {
            heVarK.P(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
        }
        heVarK.V(nn5Var);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        int i;
        nn5 nn5Var = descriptor;
        kx0 kx0VarA = t91Var.a(nn5Var);
        b73[] b73VarArr = nj5.u;
        Set set = null;
        p11 p11Var = null;
        Map map = null;
        vv vvVar = null;
        ue6 ue6Var = null;
        mr mrVar = null;
        String strJ = null;
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
        boolean zY5 = false;
        boolean zY6 = false;
        boolean zY7 = false;
        boolean zY8 = false;
        boolean zY9 = false;
        boolean zY10 = false;
        boolean zY11 = false;
        boolean zY12 = false;
        boolean zY13 = false;
        while (z) {
            int iL = kx0VarA.l(nn5Var);
            switch (iL) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    vvVar = (vv) kx0VarA.o(nn5Var, 0, (zz2) b73VarArr[0].getValue(), vvVar);
                    i2 |= 1;
                    continue;
                case 1:
                    zY = kx0VarA.y(nn5Var, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    zY2 = kx0VarA.y(nn5Var, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    ue6Var = (ue6) kx0VarA.o(nn5Var, 3, (zz2) b73VarArr[3].getValue(), ue6Var);
                    i2 |= 8;
                    continue;
                case 4:
                    zY3 = kx0VarA.y(nn5Var, 4);
                    i2 |= 16;
                    continue;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    zY4 = kx0VarA.y(nn5Var, 5);
                    i2 |= 32;
                    continue;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    zY5 = kx0VarA.y(nn5Var, 6);
                    i2 |= 64;
                    continue;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    mrVar = (mr) kx0VarA.o(nn5Var, 7, (zz2) b73VarArr[7].getValue(), mrVar);
                    i2 |= 128;
                    continue;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    set = (Set) kx0VarA.o(nn5Var, 8, (zz2) b73VarArr[8].getValue(), set);
                    i2 |= 256;
                    continue;
                case lo8.a /* 9 */:
                    zY6 = kx0VarA.y(nn5Var, 9);
                    i2 |= 512;
                    continue;
                case lo8.b /* 10 */:
                    zY7 = kx0VarA.y(nn5Var, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    p11Var = (p11) kx0VarA.o(nn5Var, 11, (zz2) b73VarArr[11].getValue(), p11Var);
                    i2 |= 2048;
                    continue;
                case lo8.c /* 12 */:
                    zY8 = kx0VarA.y(nn5Var, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    zY9 = kx0VarA.y(nn5Var, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    zY10 = kx0VarA.y(nn5Var, 14);
                    i2 |= 16384;
                    continue;
                case xb8.e /* 15 */:
                    zY11 = kx0VarA.y(nn5Var, 15);
                    i = 32768;
                    break;
                case 16:
                    zY12 = kx0VarA.y(nn5Var, 16);
                    i = 65536;
                    break;
                case 17:
                    zY13 = kx0VarA.y(nn5Var, 17);
                    i = 131072;
                    break;
                case 18:
                    strJ = kx0VarA.j(nn5Var, 18);
                    i = 262144;
                    break;
                case 19:
                    map = (Map) kx0VarA.o(nn5Var, 19, (zz2) b73VarArr[19].getValue(), map);
                    i = 524288;
                    break;
                default:
                    throw new pm6(iL);
            }
            i2 |= i;
        }
        kx0VarA.r(nn5Var);
        return new nj5(i2, vvVar, zY, zY2, ue6Var, zY3, zY4, zY5, mrVar, set, zY6, zY7, p11Var, zY8, zY9, zY10, zY11, zY12, zY13, strJ, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.sa2
    public final zz2[] c() {
        b73[] b73VarArr = nj5.u;
        f60 f60Var = f60.a;
        return new zz2[]{b73VarArr[0].getValue(), f60Var, f60Var, b73VarArr[3].getValue(), f60Var, f60Var, f60Var, b73VarArr[7].getValue(), b73VarArr[8].getValue(), f60Var, f60Var, b73VarArr[11].getValue(), f60Var, f60Var, f60Var, f60Var, f60Var, f60Var, e06.a, b73VarArr[19].getValue()};
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return descriptor;
    }
}
