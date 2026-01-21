/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult;", "", "()V", "Failure", "Success", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult$Failure;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult$Success;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public abstract class AuthResult {
    private AuthResult() {
    }

    public /* synthetic */ AuthResult(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult$Failure;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
    public static final class Failure
    extends AuthResult {
        @NotNull
        private final Exception exception;

        public Failure(@NotNull Exception exception) {
            Intrinsics.checkNotNullParameter((Object)exception, (String)"exception");
            super(null);
            this.exception = exception;
        }

        @NotNull
        public final Exception getException() {
            return this.exception;
        }

        @NotNull
        public final Exception component1() {
            return this.exception;
        }

        @NotNull
        public final Failure copy(@NotNull Exception exception) {
            Intrinsics.checkNotNullParameter((Object)exception, (String)"exception");
            return new Failure(exception);
        }

        public static /* synthetic */ Failure copy$default(Failure failure, Exception exception, int n, Object object) {
            if ((n & 1) != 0) {
                exception = failure.exception;
            }
            return failure.copy(exception);
        }

        @NotNull
        public String toString() {
            return "Failure(exception=" + this.exception + ")";
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure)other;
            return Intrinsics.areEqual((Object)this.exception, (Object)failure.exception);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult$Success;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthResult;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
    public static final class Success
    extends AuthResult {
        @NotNull
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }
}

