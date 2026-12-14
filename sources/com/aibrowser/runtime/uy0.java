package com.aibrowser.runtime;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uy0 extends t1 {
    public final int k;
    public final int l;
    public final PendingIntent m;
    public final String n;
    public static final uy0 o = new uy0(0);
    public static final Parcelable.Creator<uy0> CREATOR = new gj7(3);

    public uy0(int i, int i2, PendingIntent pendingIntent, String str) {
        this.k = i;
        this.l = i2;
        this.m = pendingIntent;
        this.n = str;
    }

    public static String a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return "INVALID_ACCOUNT";
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RESOLUTION_REQUIRED";
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "NETWORK_ERROR";
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "INTERNAL_ERROR";
            case lo8.a /* 9 */:
                return "SERVICE_INVALID";
            case lo8.b /* 10 */:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case xb8.e /* 15 */:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return ps4.i("UNKNOWN_ERROR_CODE(", i, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uy0)) {
            return false;
        }
        uy0 uy0Var = (uy0) obj;
        return this.l == uy0Var.l && es8.a(this.m, uy0Var.m) && es8.a(this.n, uy0Var.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.l), this.m, this.n});
    }

    public final String toString() {
        d14 d14Var = new d14(this, (byte) 1);
        d14Var.b0("statusCode", a(this.l));
        d14Var.b0("resolution", this.m);
        d14Var.b0("message", this.n);
        return d14Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE = xr7.e(parcel, 20293);
        xr7.g(parcel, 1, 4);
        parcel.writeInt(this.k);
        xr7.g(parcel, 2, 4);
        parcel.writeInt(this.l);
        xr7.a(parcel, 3, this.m, i);
        xr7.b(parcel, 4, this.n);
        xr7.f(parcel, iE);
    }

    public uy0(int i) {
        this(1, i, null, null);
    }

    public uy0(int i, PendingIntent pendingIntent) {
        this(1, i, pendingIntent, null);
    }
}
