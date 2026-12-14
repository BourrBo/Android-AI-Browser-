package com.aibrowser.runtime;

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gj7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ gj7(byte b) {
        this.a = b;
    }

    public static void a(fb2 fb2Var, Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        int i2 = fb2Var.k;
        xr7.g(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = fb2Var.l;
        xr7.g(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = fb2Var.m;
        xr7.g(parcel, 3, 4);
        parcel.writeInt(i4);
        xr7.b(parcel, 4, fb2Var.n);
        IBinder iBinder = fb2Var.o;
        if (iBinder != null) {
            int iE2 = xr7.e(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            xr7.f(parcel, iE2);
        }
        xr7.c(parcel, 6, fb2Var.p, i);
        Bundle bundle = fb2Var.q;
        if (bundle != null) {
            int iE3 = xr7.e(parcel, 7);
            parcel.writeBundle(bundle);
            xr7.f(parcel, iE3);
        }
        xr7.a(parcel, 8, fb2Var.r, i);
        xr7.c(parcel, 10, fb2Var.s, i);
        xr7.c(parcel, 11, fb2Var.t, i);
        boolean z = fb2Var.u;
        xr7.g(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = fb2Var.v;
        xr7.g(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = fb2Var.w;
        xr7.g(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        xr7.b(parcel, 15, fb2Var.x);
        xr7.f(parcel, iE);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iH = 0;
        String strB = null;
        String strB2 = null;
        String strB3 = null;
        String strB4 = null;
        String strB5 = null;
        String strB6 = null;
        String strB7 = null;
        String strB8 = null;
        String strB9 = null;
        PendingIntent pendingIntent = null;
        String strB10 = null;
        switch (this.a) {
            case 0:
                int iL = ur7.l(parcel);
                while (parcel.dataPosition() < iL) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iH = ur7.h(parcel, i);
                    } else if (c != 2) {
                        ur7.k(parcel, i);
                    } else {
                        strB = ur7.b(parcel, i);
                    }
                }
                ur7.e(parcel, iL);
                return new Scope(iH, strB);
            case 1:
                int iL2 = ur7.l(parcel);
                int iH2 = 0;
                boolean zF = false;
                boolean zF2 = false;
                int iH3 = 0;
                int iH4 = 0;
                while (parcel.dataPosition() < iL2) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iH2 = ur7.h(parcel, i2);
                    } else if (c2 == 2) {
                        zF = ur7.f(parcel, i2);
                    } else if (c2 == 3) {
                        zF2 = ur7.f(parcel, i2);
                    } else if (c2 == 4) {
                        iH3 = ur7.h(parcel, i2);
                    } else if (c2 != 5) {
                        ur7.k(parcel, i2);
                    } else {
                        iH4 = ur7.h(parcel, i2);
                    }
                }
                ur7.e(parcel, iL2);
                return new v95(iH2, zF, zF2, iH3, iH4);
            case 2:
                int iL3 = ur7.l(parcel);
                PendingIntent pendingIntent2 = null;
                uy0 uy0Var = null;
                while (parcel.dataPosition() < iL3) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iH = ur7.h(parcel, i3);
                    } else if (c3 == 2) {
                        strB10 = ur7.b(parcel, i3);
                    } else if (c3 == 3) {
                        pendingIntent2 = (PendingIntent) ur7.a(parcel, i3, PendingIntent.CREATOR);
                    } else if (c3 != 4) {
                        ur7.k(parcel, i3);
                    } else {
                        uy0Var = (uy0) ur7.a(parcel, i3, uy0.CREATOR);
                    }
                }
                ur7.e(parcel, iL3);
                return new Status(iH, strB10, pendingIntent2, uy0Var);
            case 3:
                int iL4 = ur7.l(parcel);
                int iH5 = 0;
                String strB11 = null;
                while (parcel.dataPosition() < iL4) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iH = ur7.h(parcel, i4);
                    } else if (c4 == 2) {
                        iH5 = ur7.h(parcel, i4);
                    } else if (c4 == 3) {
                        pendingIntent = (PendingIntent) ur7.a(parcel, i4, PendingIntent.CREATOR);
                    } else if (c4 != 4) {
                        ur7.k(parcel, i4);
                    } else {
                        strB11 = ur7.b(parcel, i4);
                    }
                }
                ur7.e(parcel, iL4);
                return new uy0(iH, iH5, pendingIntent, strB11);
            case 4:
                int iL5 = ur7.l(parcel);
                long jI = -1;
                while (parcel.dataPosition() < iL5) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        strB9 = ur7.b(parcel, i5);
                    } else if (c5 == 2) {
                        iH = ur7.h(parcel, i5);
                    } else if (c5 != 3) {
                        ur7.k(parcel, i5);
                    } else {
                        jI = ur7.i(parcel, i5);
                    }
                }
                ur7.e(parcel, iL5);
                return new tx1(iH, jI, strB9);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                int iL6 = ur7.l(parcel);
                float fG = 0.0f;
                int iH6 = 0;
                int iH7 = 0;
                int iH8 = 0;
                int iH9 = 0;
                while (parcel.dataPosition() < iL6) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 2) {
                        iH6 = ur7.h(parcel, i6);
                    } else if (c6 == 3) {
                        iH7 = ur7.h(parcel, i6);
                    } else if (c6 == 4) {
                        iH8 = ur7.h(parcel, i6);
                    } else if (c6 == 5) {
                        iH9 = ur7.h(parcel, i6);
                    } else if (c6 != 6) {
                        ur7.k(parcel, i6);
                    } else {
                        fG = ur7.g(parcel, i6);
                    }
                }
                ur7.e(parcel, iL6);
                return new tw7(iH6, iH7, iH8, iH9, fG);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                int iL7 = ur7.l(parcel);
                Bundle bundle = null;
                tx1[] tx1VarArr = null;
                yy0 yy0Var = null;
                while (parcel.dataPosition() < iL7) {
                    int i7 = parcel.readInt();
                    char c7 = (char) i7;
                    if (c7 == 1) {
                        int iJ = ur7.j(parcel, i7);
                        int iDataPosition = parcel.dataPosition();
                        if (iJ == 0) {
                            bundle = null;
                        } else {
                            Bundle bundle2 = parcel.readBundle();
                            parcel.setDataPosition(iDataPosition + iJ);
                            bundle = bundle2;
                        }
                    } else if (c7 == 2) {
                        tx1VarArr = (tx1[]) ur7.c(parcel, i7, tx1.CREATOR);
                    } else if (c7 == 3) {
                        iH = ur7.h(parcel, i7);
                    } else if (c7 != 4) {
                        ur7.k(parcel, i7);
                    } else {
                        yy0Var = (yy0) ur7.a(parcel, i7, yy0.CREATOR);
                    }
                }
                ur7.e(parcel, iL7);
                ub8 ub8Var = new ub8();
                ub8Var.k = bundle;
                ub8Var.l = tx1VarArr;
                ub8Var.m = iH;
                ub8Var.n = yy0Var;
                return ub8Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                int iL8 = ur7.l(parcel);
                boolean zF3 = false;
                boolean zF4 = false;
                int iH10 = 0;
                v95 v95Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < iL8) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            v95Var = (v95) ur7.a(parcel, i8, v95.CREATOR);
                            break;
                        case 2:
                            zF3 = ur7.f(parcel, i8);
                            break;
                        case 3:
                            zF4 = ur7.f(parcel, i8);
                            break;
                        case 4:
                            int iJ2 = ur7.j(parcel, i8);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iJ2 != 0) {
                                int[] iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iJ2);
                                iArr = iArrCreateIntArray;
                            } else {
                                iArr = null;
                            }
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            iH10 = ur7.h(parcel, i8);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iJ3 = ur7.j(parcel, i8);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iJ3 != 0) {
                                int[] iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition3 + iJ3);
                                iArr2 = iArrCreateIntArray2;
                            } else {
                                iArr2 = null;
                            }
                            break;
                        default:
                            ur7.k(parcel, i8);
                            break;
                    }
                }
                ur7.e(parcel, iL8);
                return new yy0(v95Var, zF3, zF4, iArr, iH10, iArr2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                int iL9 = ur7.l(parcel);
                float fG2 = 0.0f;
                int iH11 = 0;
                boolean zF5 = false;
                int iH12 = 0;
                int iH13 = 0;
                xp8[] xp8VarArr = null;
                tw7 tw7Var = null;
                tw7 tw7Var2 = null;
                tw7 tw7Var3 = null;
                String strB12 = null;
                String strB13 = null;
                while (parcel.dataPosition() < iL9) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 2:
                            xp8VarArr = (xp8[]) ur7.c(parcel, i9, xp8.CREATOR);
                            break;
                        case 3:
                            tw7Var = (tw7) ur7.a(parcel, i9, tw7.CREATOR);
                            break;
                        case 4:
                            tw7Var2 = (tw7) ur7.a(parcel, i9, tw7.CREATOR);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            tw7Var3 = (tw7) ur7.a(parcel, i9, tw7.CREATOR);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB12 = ur7.b(parcel, i9);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            fG2 = ur7.g(parcel, i9);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            strB13 = ur7.b(parcel, i9);
                            break;
                        case lo8.a /* 9 */:
                            iH11 = ur7.h(parcel, i9);
                            break;
                        case lo8.b /* 10 */:
                            zF5 = ur7.f(parcel, i9);
                            break;
                        case 11:
                            iH12 = ur7.h(parcel, i9);
                            break;
                        case lo8.c /* 12 */:
                            iH13 = ur7.h(parcel, i9);
                            break;
                        default:
                            ur7.k(parcel, i9);
                            break;
                    }
                }
                ur7.e(parcel, iL9);
                return new ve8(xp8VarArr, tw7Var, tw7Var2, tw7Var3, strB12, fG2, strB13, iH11, zF5, iH12, iH13);
            case lo8.a /* 9 */:
                int iL10 = ur7.l(parcel);
                Bundle bundle3 = new Bundle();
                Scope[] scopeArr = fb2.y;
                tx1[] tx1VarArr2 = fb2.z;
                tx1[] tx1VarArr3 = tx1VarArr2;
                int iH14 = 0;
                int iH15 = 0;
                int iH16 = 0;
                boolean zF6 = false;
                int iH17 = 0;
                boolean zF7 = false;
                String strB14 = null;
                IBinder iBinder = null;
                Account account = null;
                String strB15 = null;
                while (parcel.dataPosition() < iL10) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            iH14 = ur7.h(parcel, i10);
                            break;
                        case 2:
                            iH15 = ur7.h(parcel, i10);
                            break;
                        case 3:
                            iH16 = ur7.h(parcel, i10);
                            break;
                        case 4:
                            strB14 = ur7.b(parcel, i10);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            int iJ4 = ur7.j(parcel, i10);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iJ4 != 0) {
                                IBinder strongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition4 + iJ4);
                                iBinder = strongBinder;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) ur7.c(parcel, i10, Scope.CREATOR);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            int iJ5 = ur7.j(parcel, i10);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iJ5 != 0) {
                                Bundle bundle4 = parcel.readBundle();
                                parcel.setDataPosition(iDataPosition5 + iJ5);
                                bundle3 = bundle4;
                            } else {
                                bundle3 = null;
                            }
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            account = (Account) ur7.a(parcel, i10, Account.CREATOR);
                            break;
                        case lo8.a /* 9 */:
                        default:
                            ur7.k(parcel, i10);
                            break;
                        case lo8.b /* 10 */:
                            tx1VarArr2 = (tx1[]) ur7.c(parcel, i10, tx1.CREATOR);
                            break;
                        case 11:
                            tx1VarArr3 = (tx1[]) ur7.c(parcel, i10, tx1.CREATOR);
                            break;
                        case lo8.c /* 12 */:
                            zF6 = ur7.f(parcel, i10);
                            break;
                        case '\r':
                            iH17 = ur7.h(parcel, i10);
                            break;
                        case 14:
                            zF7 = ur7.f(parcel, i10);
                            break;
                        case xb8.e /* 15 */:
                            strB15 = ur7.b(parcel, i10);
                            break;
                    }
                }
                ur7.e(parcel, iL10);
                return new fb2(iH14, iH15, iH16, strB14, iBinder, scopeArr, bundle3, account, tx1VarArr2, tx1VarArr3, zF6, iH17, zF7, strB15);
            case lo8.b /* 10 */:
                int iL11 = ur7.l(parcel);
                while (parcel.dataPosition() < iL11) {
                    ur7.k(parcel, parcel.readInt());
                }
                ur7.e(parcel, iL11);
                return new hk8();
            case 11:
                int iL12 = ur7.l(parcel);
                while (true) {
                    String[] strArr = null;
                    while (true) {
                        if (parcel.dataPosition() >= iL12) {
                            ur7.e(parcel, iL12);
                            return new tm8(iH, strArr);
                        }
                        int i11 = parcel.readInt();
                        char c8 = (char) i11;
                        if (c8 == 1) {
                            iH = ur7.h(parcel, i11);
                        } else if (c8 != 2) {
                            ur7.k(parcel, i11);
                        } else {
                            int iJ6 = ur7.j(parcel, i11);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iJ6 == 0) {
                            }
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition6 + iJ6);
                            strArr = strArrCreateStringArray;
                        }
                        break;
                    }
                }
                break;
            case lo8.c /* 12 */:
                int iL13 = ur7.l(parcel);
                int iH18 = 0;
                int iH19 = 0;
                String strB16 = null;
                String strB17 = null;
                byte[] bArr = null;
                Point[] pointArr = null;
                dn8 dn8Var = null;
                jn8 jn8Var = null;
                kn8 kn8Var = null;
                nn8 nn8Var = null;
                ln8 ln8Var = null;
                fn8 fn8Var = null;
                xm8 xm8Var = null;
                zm8 zm8Var = null;
                bn8 bn8Var = null;
                while (parcel.dataPosition() < iL13) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iH18 = ur7.h(parcel, i12);
                            break;
                        case 2:
                            strB16 = ur7.b(parcel, i12);
                            break;
                        case 3:
                            strB17 = ur7.b(parcel, i12);
                            break;
                        case 4:
                            int iJ7 = ur7.j(parcel, i12);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iJ7 != 0) {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition7 + iJ7);
                                bArr = bArrCreateByteArray;
                            } else {
                                bArr = null;
                            }
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            pointArr = (Point[]) ur7.c(parcel, i12, Point.CREATOR);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            iH19 = ur7.h(parcel, i12);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            dn8Var = (dn8) ur7.a(parcel, i12, dn8.CREATOR);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            jn8Var = (jn8) ur7.a(parcel, i12, jn8.CREATOR);
                            break;
                        case lo8.a /* 9 */:
                            kn8Var = (kn8) ur7.a(parcel, i12, kn8.CREATOR);
                            break;
                        case lo8.b /* 10 */:
                            nn8Var = (nn8) ur7.a(parcel, i12, nn8.CREATOR);
                            break;
                        case 11:
                            ln8Var = (ln8) ur7.a(parcel, i12, ln8.CREATOR);
                            break;
                        case lo8.c /* 12 */:
                            fn8Var = (fn8) ur7.a(parcel, i12, fn8.CREATOR);
                            break;
                        case '\r':
                            xm8Var = (xm8) ur7.a(parcel, i12, xm8.CREATOR);
                            break;
                        case 14:
                            zm8Var = (zm8) ur7.a(parcel, i12, zm8.CREATOR);
                            break;
                        case xb8.e /* 15 */:
                            bn8Var = (bn8) ur7.a(parcel, i12, bn8.CREATOR);
                            break;
                        default:
                            ur7.k(parcel, i12);
                            break;
                    }
                }
                ur7.e(parcel, iL13);
                return new pn8(iH18, strB16, strB17, bArr, pointArr, iH19, dn8Var, jn8Var, kn8Var, nn8Var, ln8Var, fn8Var, xm8Var, zm8Var, bn8Var);
            case 13:
                int iL14 = ur7.l(parcel);
                int iH20 = 0;
                int iH21 = 0;
                int iH22 = 0;
                int iH23 = 0;
                int iH24 = 0;
                int iH25 = 0;
                boolean zF8 = false;
                String strB18 = null;
                while (parcel.dataPosition() < iL14) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iH20 = ur7.h(parcel, i13);
                            break;
                        case 2:
                            iH21 = ur7.h(parcel, i13);
                            break;
                        case 3:
                            iH22 = ur7.h(parcel, i13);
                            break;
                        case 4:
                            iH23 = ur7.h(parcel, i13);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            iH24 = ur7.h(parcel, i13);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            iH25 = ur7.h(parcel, i13);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            zF8 = ur7.f(parcel, i13);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            strB18 = ur7.b(parcel, i13);
                            break;
                        default:
                            ur7.k(parcel, i13);
                            break;
                    }
                }
                ur7.e(parcel, iL14);
                return new vm8(iH20, iH21, iH22, iH23, iH24, iH25, zF8, strB18);
            case 14:
                int iL15 = ur7.l(parcel);
                String strB19 = null;
                String strB20 = null;
                String strB21 = null;
                String strB22 = null;
                String strB23 = null;
                vm8 vm8Var = null;
                vm8 vm8Var2 = null;
                while (parcel.dataPosition() < iL15) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            strB19 = ur7.b(parcel, i14);
                            break;
                        case 2:
                            strB20 = ur7.b(parcel, i14);
                            break;
                        case 3:
                            strB21 = ur7.b(parcel, i14);
                            break;
                        case 4:
                            strB22 = ur7.b(parcel, i14);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            strB23 = ur7.b(parcel, i14);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            vm8Var = (vm8) ur7.a(parcel, i14, vm8.CREATOR);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            vm8Var2 = (vm8) ur7.a(parcel, i14, vm8.CREATOR);
                            break;
                        default:
                            ur7.k(parcel, i14);
                            break;
                    }
                }
                ur7.e(parcel, iL15);
                return new xm8(strB19, strB20, strB21, strB22, strB23, vm8Var, vm8Var2);
            case xb8.e /* 15 */:
                int iL16 = ur7.l(parcel);
                hn8 hn8Var = null;
                String strB24 = null;
                String strB25 = null;
                jn8[] jn8VarArr = null;
                dn8[] dn8VarArr = null;
                String[] strArr2 = null;
                tm8[] tm8VarArr = null;
                while (parcel.dataPosition() < iL16) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            hn8Var = (hn8) ur7.a(parcel, i15, hn8.CREATOR);
                            break;
                        case 2:
                            strB24 = ur7.b(parcel, i15);
                            break;
                        case 3:
                            strB25 = ur7.b(parcel, i15);
                            break;
                        case 4:
                            jn8VarArr = (jn8[]) ur7.c(parcel, i15, jn8.CREATOR);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            dn8VarArr = (dn8[]) ur7.c(parcel, i15, dn8.CREATOR);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iJ8 = ur7.j(parcel, i15);
                            int iDataPosition8 = parcel.dataPosition();
                            if (iJ8 != 0) {
                                String[] strArrCreateStringArray2 = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition8 + iJ8);
                                strArr2 = strArrCreateStringArray2;
                            } else {
                                strArr2 = null;
                            }
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            tm8VarArr = (tm8[]) ur7.c(parcel, i15, tm8.CREATOR);
                            break;
                        default:
                            ur7.k(parcel, i15);
                            break;
                    }
                }
                ur7.e(parcel, iL16);
                return new zm8(hn8Var, strB24, strB25, jn8VarArr, dn8VarArr, strArr2, tm8VarArr);
            case 16:
                int iL17 = ur7.l(parcel);
                String strB26 = null;
                String strB27 = null;
                String strB28 = null;
                String strB29 = null;
                String strB30 = null;
                String strB31 = null;
                String strB32 = null;
                String strB33 = null;
                String strB34 = null;
                String strB35 = null;
                String strB36 = null;
                String strB37 = null;
                String strB38 = null;
                String strB39 = null;
                while (parcel.dataPosition() < iL17) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strB26 = ur7.b(parcel, i16);
                            break;
                        case 2:
                            strB27 = ur7.b(parcel, i16);
                            break;
                        case 3:
                            strB28 = ur7.b(parcel, i16);
                            break;
                        case 4:
                            strB29 = ur7.b(parcel, i16);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            strB30 = ur7.b(parcel, i16);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB31 = ur7.b(parcel, i16);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            strB32 = ur7.b(parcel, i16);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            strB33 = ur7.b(parcel, i16);
                            break;
                        case lo8.a /* 9 */:
                            strB34 = ur7.b(parcel, i16);
                            break;
                        case lo8.b /* 10 */:
                            strB35 = ur7.b(parcel, i16);
                            break;
                        case 11:
                            strB36 = ur7.b(parcel, i16);
                            break;
                        case lo8.c /* 12 */:
                            strB37 = ur7.b(parcel, i16);
                            break;
                        case '\r':
                            strB38 = ur7.b(parcel, i16);
                            break;
                        case 14:
                            strB39 = ur7.b(parcel, i16);
                            break;
                        default:
                            ur7.k(parcel, i16);
                            break;
                    }
                }
                ur7.e(parcel, iL17);
                return new bn8(strB26, strB27, strB28, strB29, strB30, strB31, strB32, strB33, strB34, strB35, strB36, strB37, strB38, strB39);
            case 17:
                int iL18 = ur7.l(parcel);
                String strB40 = null;
                String strB41 = null;
                while (parcel.dataPosition() < iL18) {
                    int i17 = parcel.readInt();
                    char c9 = (char) i17;
                    if (c9 == 1) {
                        iH = ur7.h(parcel, i17);
                    } else if (c9 == 2) {
                        strB8 = ur7.b(parcel, i17);
                    } else if (c9 == 3) {
                        strB40 = ur7.b(parcel, i17);
                    } else if (c9 != 4) {
                        ur7.k(parcel, i17);
                    } else {
                        strB41 = ur7.b(parcel, i17);
                    }
                }
                ur7.e(parcel, iL18);
                return new dn8(iH, strB8, strB40, strB41);
            case 18:
                int iL19 = ur7.l(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < iL19) {
                    int i18 = parcel.readInt();
                    char c10 = (char) i18;
                    if (c10 == 1) {
                        ur7.m(parcel, i18, 8);
                        d = parcel.readDouble();
                    } else if (c10 != 2) {
                        ur7.k(parcel, i18);
                    } else {
                        ur7.m(parcel, i18, 8);
                        d2 = parcel.readDouble();
                    }
                }
                ur7.e(parcel, iL19);
                return new fn8(d, d2);
            case 19:
                int iL20 = ur7.l(parcel);
                String strB42 = null;
                String strB43 = null;
                String strB44 = null;
                String strB45 = null;
                String strB46 = null;
                String strB47 = null;
                String strB48 = null;
                while (parcel.dataPosition() < iL20) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strB42 = ur7.b(parcel, i19);
                            break;
                        case 2:
                            strB43 = ur7.b(parcel, i19);
                            break;
                        case 3:
                            strB44 = ur7.b(parcel, i19);
                            break;
                        case 4:
                            strB45 = ur7.b(parcel, i19);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            strB46 = ur7.b(parcel, i19);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB47 = ur7.b(parcel, i19);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            strB48 = ur7.b(parcel, i19);
                            break;
                        default:
                            ur7.k(parcel, i19);
                            break;
                    }
                }
                ur7.e(parcel, iL20);
                return new hn8(strB42, strB43, strB44, strB45, strB46, strB47, strB48);
            case 20:
                int iL21 = ur7.l(parcel);
                while (parcel.dataPosition() < iL21) {
                    int i20 = parcel.readInt();
                    char c11 = (char) i20;
                    if (c11 == 1) {
                        iH = ur7.h(parcel, i20);
                    } else if (c11 != 2) {
                        ur7.k(parcel, i20);
                    } else {
                        strB7 = ur7.b(parcel, i20);
                    }
                }
                ur7.e(parcel, iL21);
                return new jn8(iH, strB7);
            case 21:
                int iL22 = ur7.l(parcel);
                String strB49 = null;
                while (parcel.dataPosition() < iL22) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 == 1) {
                        strB6 = ur7.b(parcel, i21);
                    } else if (c12 != 2) {
                        ur7.k(parcel, i21);
                    } else {
                        strB49 = ur7.b(parcel, i21);
                    }
                }
                ur7.e(parcel, iL22);
                return new kn8(strB6, strB49);
            case 22:
                int iL23 = ur7.l(parcel);
                String strB50 = null;
                while (parcel.dataPosition() < iL23) {
                    int i22 = parcel.readInt();
                    char c13 = (char) i22;
                    if (c13 == 1) {
                        strB5 = ur7.b(parcel, i22);
                    } else if (c13 != 2) {
                        ur7.k(parcel, i22);
                    } else {
                        strB50 = ur7.b(parcel, i22);
                    }
                }
                ur7.e(parcel, iL23);
                return new ln8(strB5, strB50);
            case 23:
                int iL24 = ur7.l(parcel);
                String strB51 = null;
                while (parcel.dataPosition() < iL24) {
                    int i23 = parcel.readInt();
                    char c14 = (char) i23;
                    if (c14 == 1) {
                        strB4 = ur7.b(parcel, i23);
                    } else if (c14 == 2) {
                        strB51 = ur7.b(parcel, i23);
                    } else if (c14 != 3) {
                        ur7.k(parcel, i23);
                    } else {
                        iH = ur7.h(parcel, i23);
                    }
                }
                ur7.e(parcel, iL24);
                return new nn8(strB4, iH, strB51);
            case 24:
                int iL25 = ur7.l(parcel);
                while (parcel.dataPosition() < iL25) {
                    int i24 = parcel.readInt();
                    if (((char) i24) != 2) {
                        ur7.k(parcel, i24);
                    } else {
                        strB3 = ur7.b(parcel, i24);
                    }
                }
                ur7.e(parcel, iL25);
                return new sn8(strB3);
            case 25:
                int iL26 = ur7.l(parcel);
                float fG3 = 0.0f;
                boolean zF9 = false;
                hk8[] hk8VarArr = null;
                tw7 tw7Var4 = null;
                tw7 tw7Var5 = null;
                String strB52 = null;
                String strB53 = null;
                while (parcel.dataPosition() < iL26) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 2:
                            hk8VarArr = (hk8[]) ur7.c(parcel, i25, hk8.CREATOR);
                            break;
                        case 3:
                            tw7Var4 = (tw7) ur7.a(parcel, i25, tw7.CREATOR);
                            break;
                        case 4:
                            tw7Var5 = (tw7) ur7.a(parcel, i25, tw7.CREATOR);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            strB52 = ur7.b(parcel, i25);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            fG3 = ur7.g(parcel, i25);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            strB53 = ur7.b(parcel, i25);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            zF9 = ur7.f(parcel, i25);
                            break;
                        default:
                            ur7.k(parcel, i25);
                            break;
                    }
                }
                ur7.e(parcel, iL26);
                return new xp8(hk8VarArr, tw7Var4, tw7Var5, strB52, fG3, strB53, zF9);
            case 26:
                int iL27 = ur7.l(parcel);
                String strB54 = null;
                Rect rect = null;
                ArrayList arrayListD = null;
                String strB55 = null;
                ArrayList arrayListD2 = null;
                while (parcel.dataPosition() < iL27) {
                    int i26 = parcel.readInt();
                    char c15 = (char) i26;
                    if (c15 == 1) {
                        strB54 = ur7.b(parcel, i26);
                    } else if (c15 == 2) {
                        rect = (Rect) ur7.a(parcel, i26, Rect.CREATOR);
                    } else if (c15 == 3) {
                        arrayListD = ur7.d(parcel, i26, Point.CREATOR);
                    } else if (c15 == 4) {
                        strB55 = ur7.b(parcel, i26);
                    } else if (c15 != 5) {
                        ur7.k(parcel, i26);
                    } else {
                        arrayListD2 = ur7.d(parcel, i26, jt8.CREATOR);
                    }
                }
                ur7.e(parcel, iL27);
                return new et8(strB54, rect, arrayListD, strB55, arrayListD2);
            case 27:
                int iL28 = ur7.l(parcel);
                float fG4 = 0.0f;
                float fG5 = 0.0f;
                Rect rect2 = null;
                String strB56 = null;
                String strB57 = null;
                ArrayList arrayListD3 = null;
                ArrayList arrayListD4 = null;
                while (parcel.dataPosition() < iL28) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            strB56 = ur7.b(parcel, i27);
                            break;
                        case 2:
                            rect2 = (Rect) ur7.a(parcel, i27, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListD3 = ur7.d(parcel, i27, Point.CREATOR);
                            break;
                        case 4:
                            strB57 = ur7.b(parcel, i27);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            fG4 = ur7.g(parcel, i27);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            fG5 = ur7.g(parcel, i27);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            arrayListD4 = ur7.d(parcel, i27, nt8.CREATOR);
                            break;
                        default:
                            ur7.k(parcel, i27);
                            break;
                    }
                }
                ur7.e(parcel, iL28);
                return new it8(fG4, fG5, rect2, strB56, strB57, arrayListD3, arrayListD4);
            case 28:
                int iL29 = ur7.l(parcel);
                float fG6 = 0.0f;
                float fG7 = 0.0f;
                Rect rect3 = null;
                String strB58 = null;
                String strB59 = null;
                ArrayList arrayListD5 = null;
                ArrayList arrayListD6 = null;
                while (parcel.dataPosition() < iL29) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            strB58 = ur7.b(parcel, i28);
                            break;
                        case 2:
                            rect3 = (Rect) ur7.a(parcel, i28, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListD5 = ur7.d(parcel, i28, Point.CREATOR);
                            break;
                        case 4:
                            strB59 = ur7.b(parcel, i28);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            arrayListD6 = ur7.d(parcel, i28, it8.CREATOR);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            fG6 = ur7.g(parcel, i28);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            fG7 = ur7.g(parcel, i28);
                            break;
                        default:
                            ur7.k(parcel, i28);
                            break;
                    }
                }
                ur7.e(parcel, iL29);
                return new jt8(fG6, fG7, rect3, strB58, strB59, arrayListD5, arrayListD6);
            default:
                int iL30 = ur7.l(parcel);
                ArrayList arrayListD7 = null;
                while (parcel.dataPosition() < iL30) {
                    int i29 = parcel.readInt();
                    char c16 = (char) i29;
                    if (c16 == 1) {
                        strB2 = ur7.b(parcel, i29);
                    } else if (c16 != 2) {
                        ur7.k(parcel, i29);
                    } else {
                        arrayListD7 = ur7.d(parcel, i29, et8.CREATOR);
                    }
                }
                ur7.e(parcel, iL30);
                return new kt8(strB2, arrayListD7);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new Scope[i];
            case 1:
                return new v95[i];
            case 2:
                return new Status[i];
            case 3:
                return new uy0[i];
            case 4:
                return new tx1[i];
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new tw7[i];
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ub8[i];
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new yy0[i];
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new ve8[i];
            case lo8.a /* 9 */:
                return new fb2[i];
            case lo8.b /* 10 */:
                return new hk8[i];
            case 11:
                return new tm8[i];
            case lo8.c /* 12 */:
                return new pn8[i];
            case 13:
                return new vm8[i];
            case 14:
                return new xm8[i];
            case xb8.e /* 15 */:
                return new zm8[i];
            case 16:
                return new bn8[i];
            case 17:
                return new dn8[i];
            case 18:
                return new fn8[i];
            case 19:
                return new hn8[i];
            case 20:
                return new jn8[i];
            case 21:
                return new kn8[i];
            case 22:
                return new ln8[i];
            case 23:
                return new nn8[i];
            case 24:
                return new sn8[i];
            case 25:
                return new xp8[i];
            case 26:
                return new et8[i];
            case 27:
                return new it8[i];
            case 28:
                return new jt8[i];
            default:
                return new kt8[i];
        }
    }
}
