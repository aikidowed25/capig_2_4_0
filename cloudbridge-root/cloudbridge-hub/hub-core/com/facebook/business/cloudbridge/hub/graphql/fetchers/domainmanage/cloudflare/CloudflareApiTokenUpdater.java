/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareApiTokenUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareTokenAndZoneIdSaveResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationStatus;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator.CloudflareValidator;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareApiTokenUpdater;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "cloudflareValidator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/validator/CloudflareValidator;", "domainUpdater", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/validator/CloudflareValidator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;)V", "cleanToken", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareTokenAndZoneIdSaveResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeErrorResult", "cloudflareValidationResult", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationResult;", "update", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareApiTokenUpdater {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final CloudflareValidator cloudflareValidator;
    @NotNull
    private final DomainUpdater domainUpdater;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final List<String> expectedPermissions;

    @Inject
    public CloudflareApiTokenUpdater(@NotNull ConfigDao configDao, @NotNull CloudflareValidator cloudflareValidator, @NotNull DomainUpdater domainUpdater) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)cloudflareValidator, (String)"cloudflareValidator");
        Intrinsics.checkNotNullParameter((Object)domainUpdater, (String)"domainUpdater");
        this.configDao = configDao;
        this.cloudflareValidator = cloudflareValidator;
        this.domainUpdater = domainUpdater;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object update(@NotNull String var1_1, @NotNull Continuation<? super CloudflareTokenAndZoneIdSaveResult> $completion) {
        if (!($completion instanceof update.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareApiTokenUpdater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.update(null, (Continuation<? super CloudflareTokenAndZoneIdSaveResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(((CharSequence)token).length() == 0)) break;
                $continuation.label = 1;
                v0 = this.cleanToken((Continuation<? super CloudflareTokenAndZoneIdSaveResult>)$continuation);
                if (v0 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                return v0;
            }
        }
        cloudflareValidationResult = this.cloudflareValidator.isTokenValid(token);
        if (cloudflareValidationResult.getStatus() != CloudflareValidationStatus.SUCCESS) {
            return this.makeErrorResult(cloudflareValidationResult);
        }
        $continuation.L$0 = this;
        $continuation.L$1 = token;
        $continuation.L$2 = cloudflareValidationResult;
        $continuation.label = 2;
        v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
        ** if (v1 != var14_5) goto lbl34
lbl33:
        // 1 sources

        return var14_5;
lbl34:
        // 1 sources

        ** GOTO lbl43
        {
            case 2: {
                cloudflareValidationResult = (CloudflareValidationResult)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (CloudflareApiTokenUpdater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                if (((CharSequence)(cloudflareDomain = (cloudflareConfig = (CloudflareConfig)v1).getDomain())).length() > 0) {
                    domainEntity = this.domainUpdater.getDomainEntity(token, cloudflareDomain);
                    domainZoneId = domainEntity.getId();
                    domainPermissions = domainEntity.getPermissions();
                    requiredPermissionsGranted = domainPermissions.containsAll((Collection)CloudflareApiTokenUpdater.expectedPermissions);
                    zoneId = cloudflareConfig.getZoneId();
                    if (!Intrinsics.areEqual((Object)zoneId, (Object)domainZoneId) || !requiredPermissionsGranted) {
                        newCloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.TOKEN_NOT_VALID, "This token lacks permissions required above, please update your token first");
                        return this.makeErrorResult(newCloudflareValidationResult);
                    }
                }
                $continuation.L$0 = cloudflareValidationResult;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(token){
                    final /* synthetic */ String $token;
                    {
                        this.$token = $token;
                        super(1);
                    }

                    public final CloudflareConfig invoke(CloudflareConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudflareConfig.copy$default((CloudflareConfig)it, (String)this.$token, null, (boolean)false, (boolean)false, null, null, (boolean)false, (boolean)false, (int)254, null);
                    }
                }, (Continuation)$continuation);
                ** if (v2 != var14_5) goto lbl59
lbl58:
                // 1 sources

                return var14_5;
lbl59:
                // 1 sources

                ** GOTO lbl66
            }
            case 3: {
                cloudflareValidationResult = (CloudflareValidationResult)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl66:
                    // 2 sources

                    var3_6 = new CloudflareTokenAndZoneIdSaveResult(cloudflareValidationResult.getStatus().name(), cloudflareValidationResult.getMessage());
                }
                catch (Exception e) {
                    CloudflareApiTokenUpdater.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Exception occurred while updating the token: " + this.$e.getMessage();
                        }
                    });
                    var3_6 = new CloudflareTokenAndZoneIdSaveResult("unknown-error", "Unknown error occurred. Please try again");
                }
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object cleanToken(@NotNull Continuation<? super CloudflareTokenAndZoneIdSaveResult> $completion) {
        if (!($completion instanceof cleanToken.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareApiTokenUpdater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.cleanToken((Continuation<? super CloudflareTokenAndZoneIdSaveResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)cleanToken.2.INSTANCE, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return new CloudflareTokenAndZoneIdSaveResult("SUCCESS", null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final CloudflareTokenAndZoneIdSaveResult makeErrorResult(CloudflareValidationResult cloudflareValidationResult) {
        return new CloudflareTokenAndZoneIdSaveResult(cloudflareValidationResult.getStatus().name(), cloudflareValidationResult.getMessage());
    }

    static {
        Object[] objectArray = new String[]{"#zone_settings:read", "#zone_settings:edit", "#dns_records:read", "#dns_records:edit", "#ssl:read", "#ssl:edit", "#zone:edit", "#zone:read", "#cache_purge:edit"};
        expectedPermissions = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareApiTokenUpdater$Companion;", "", "()V", "expectedPermissions", "", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

