/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.mfa;

import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.mfa.MFAUtilsKt;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t"}, d2={"mfaStatusCheck", "", "username", "", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class MFAUtilsKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object mfaStatusCheck(@Nullable String var0, @NotNull ConfigAccessor var1_1, @NotNull UserManager var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof mfaStatusCheck.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MFAUtilsKt.mfaStatusCheck(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = username;
                $continuation.L$1 = userManager;
                $continuation.label = 1;
                v0 = configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                userManager = (UserManager)$continuation.L$1;
                username = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                twoFAStatus = partnerConfig.getTwoFactorAuthenticationEnabled();
                var7_9 = username;
                if (!(var7_9 == null || StringsKt.isBlank((CharSequence)var7_9) != false)) ** GOTO lbl32
                v1 = false;
                ** GOTO lbl62
lbl32:
                // 1 sources

                $continuation.L$0 = userManager;
                $continuation.L$1 = null;
                $continuation.Z$0 = twoFAStatus;
                $continuation.label = 2;
                v2 = userManager.getUser(username, (Continuation<? super User>)$continuation);
                ** if (v2 != var11_6) goto lbl39
lbl38:
                // 1 sources

                return var11_6;
lbl39:
                // 1 sources

                ** GOTO lbl47
            }
            case 2: {
                twoFAStatus = $continuation.Z$0;
                userManager = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                id = ((User)v2).getId();
                $continuation.L$0 = null;
                $continuation.Z$0 = twoFAStatus;
                $continuation.label = 3;
                v3 = userManager.check2FAStatus(id, (Continuation<? super Boolean>)$continuation);
                ** if (v3 != var11_6) goto lbl54
lbl53:
                // 1 sources

                return var11_6;
lbl54:
                // 1 sources

                ** GOTO lbl61
            }
            case 3: {
                twoFAStatus = $continuation.Z$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl61:
                    // 2 sources

                    v1 = (Boolean)v3;
lbl62:
                    // 2 sources

                    var7_10 = v1;
                }
                catch (ElementNotFoundException var8_11) {
                    var7_10 = false;
                }
                enabledByUser = var7_10;
                return Boxing.boxBoolean((boolean)(twoFAStatus != false && enabledByUser != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

