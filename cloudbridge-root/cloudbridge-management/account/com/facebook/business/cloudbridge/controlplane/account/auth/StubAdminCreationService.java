/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/auth/StubAdminCreationService;", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "()V", "checkAdminExist", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSetupInstructionsUrl", "verifyInvite", "invite", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class StubAdminCreationService
implements BootstrapSystemAdminService {
    @Override
    @Nullable
    public Object verifyInvite(@NotNull String invite, @NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)Intrinsics.areEqual((Object)invite, (Object)"impact"));
    }

    @Override
    @Nullable
    public Object create(@NotNull String email, @NotNull String password, @NotNull Continuation<? super User> $completion) {
        if (Intrinsics.areEqual((Object)email, (Object)"testEmailSuccess@test.com")) {
            return new User("testId", email, UserStatus.ACTIVATED, CollectionsKt.emptyList(), false, 16, null);
        }
        throw new NullPointerException();
    }

    @Override
    @Nullable
    public Object checkAdminExist(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)true);
    }

    @Override
    @Nullable
    public Object getSetupInstructionsUrl(@NotNull Continuation<? super String> $completion) {
        return "";
    }
}

