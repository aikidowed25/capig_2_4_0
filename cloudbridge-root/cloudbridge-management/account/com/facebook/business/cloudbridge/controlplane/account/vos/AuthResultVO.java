/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.auth.User
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.vos;

import io.vertx.ext.auth.User;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "", "()V", "AccountLocked", "IncorrectCredentials", "MfaCodeInvalid", "MfaRequired", "PasswordResetRequired", "Success", "UnexpectedError", "UserNotFound", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$AccountLocked;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$IncorrectCredentials;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$MfaCodeInvalid;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$MfaRequired;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$PasswordResetRequired;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$Success;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$UnexpectedError;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$UserNotFound;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public abstract class AuthResultVO {
    private AuthResultVO() {
    }

    public /* synthetic */ AuthResultVO(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$AccountLocked;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class AccountLocked
    extends AuthResultVO {
        @NotNull
        public static final AccountLocked INSTANCE = new AccountLocked();

        private AccountLocked() {
            super(null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$IncorrectCredentials;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class IncorrectCredentials
    extends AuthResultVO {
        @NotNull
        public static final IncorrectCredentials INSTANCE = new IncorrectCredentials();

        private IncorrectCredentials() {
            super(null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$MfaCodeInvalid;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class MfaCodeInvalid
    extends AuthResultVO {
        @Nullable
        private final String msg;

        public MfaCodeInvalid(@Nullable String msg) {
            super(null);
            this.msg = msg;
        }

        public /* synthetic */ MfaCodeInvalid(String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            this(string);
        }

        @Nullable
        public final String getMsg() {
            return this.msg;
        }

        @Nullable
        public final String component1() {
            return this.msg;
        }

        @NotNull
        public final MfaCodeInvalid copy(@Nullable String msg) {
            return new MfaCodeInvalid(msg);
        }

        public static /* synthetic */ MfaCodeInvalid copy$default(MfaCodeInvalid mfaCodeInvalid, String string, int n, Object object) {
            if ((n & 1) != 0) {
                string = mfaCodeInvalid.msg;
            }
            return mfaCodeInvalid.copy(string);
        }

        @NotNull
        public String toString() {
            return "MfaCodeInvalid(msg=" + this.msg + ")";
        }

        public int hashCode() {
            return this.msg == null ? 0 : this.msg.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MfaCodeInvalid)) {
                return false;
            }
            MfaCodeInvalid mfaCodeInvalid = (MfaCodeInvalid)other;
            return Intrinsics.areEqual((Object)this.msg, (Object)mfaCodeInvalid.msg);
        }

        public MfaCodeInvalid() {
            this(null, 1, null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$MfaRequired;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class MfaRequired
    extends AuthResultVO {
        @NotNull
        public static final MfaRequired INSTANCE = new MfaRequired();

        private MfaRequired() {
            super(null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$PasswordResetRequired;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class PasswordResetRequired
    extends AuthResultVO {
        @NotNull
        public static final PasswordResetRequired INSTANCE = new PasswordResetRequired();

        private PasswordResetRequired() {
            super(null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$Success;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "user", "Lio/vertx/ext/auth/User;", "(Lio/vertx/ext/auth/User;)V", "getUser", "()Lio/vertx/ext/auth/User;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Success
    extends AuthResultVO {
        @NotNull
        private final User user;

        public Success(@NotNull User user) {
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            super(null);
            this.user = user;
        }

        @NotNull
        public final User getUser() {
            return this.user;
        }

        @NotNull
        public final User component1() {
            return this.user;
        }

        @NotNull
        public final Success copy(@NotNull User user) {
            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
            return new Success(user);
        }

        public static /* synthetic */ Success copy$default(Success success, User user, int n, Object object) {
            if ((n & 1) != 0) {
                user = success.user;
            }
            return success.copy(user);
        }

        @NotNull
        public String toString() {
            return "Success(user=" + this.user + ")";
        }

        public int hashCode() {
            return this.user.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success)other;
            return Intrinsics.areEqual((Object)this.user, (Object)success.user);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$UnexpectedError;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class UnexpectedError
    extends AuthResultVO {
        @NotNull
        public static final UnexpectedError INSTANCE = new UnexpectedError();

        private UnexpectedError() {
            super(null);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO$UserNotFound;", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class UserNotFound
    extends AuthResultVO {
        @NotNull
        public static final UserNotFound INSTANCE = new UserNotFound();

        private UserNotFound() {
            super(null);
        }
    }
}

