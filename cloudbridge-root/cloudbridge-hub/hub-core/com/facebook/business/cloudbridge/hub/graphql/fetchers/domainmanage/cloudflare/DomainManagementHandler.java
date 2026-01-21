/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareStepResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementHandler;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "cloudflareEncryptionProcessor", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;", "cloudflareFallbackDomainCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;", "externalCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;)V", "handleDomainManagement", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCloudflareDomainIfApplicable", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainManagementHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final CloudflareEncryptionProcessor cloudflareEncryptionProcessor;
    @NotNull
    private final CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator;
    @NotNull
    private final ExternalCertificateHandler externalCertificateHandler;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String DOMAIN_FOR_CERTIFICATE_PREFIX = "cf-";

    @Inject
    public DomainManagementHandler(@NotNull ConfigDao configDao, @NotNull CloudflareEncryptionProcessor cloudflareEncryptionProcessor, @NotNull CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, @NotNull ExternalCertificateHandler externalCertificateHandler) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)cloudflareEncryptionProcessor, (String)"cloudflareEncryptionProcessor");
        Intrinsics.checkNotNullParameter((Object)cloudflareFallbackDomainCreator, (String)"cloudflareFallbackDomainCreator");
        Intrinsics.checkNotNullParameter((Object)externalCertificateHandler, (String)"externalCertificateHandler");
        this.configDao = configDao;
        this.cloudflareEncryptionProcessor = cloudflareEncryptionProcessor;
        this.cloudflareFallbackDomainCreator = cloudflareFallbackDomainCreator;
        this.externalCertificateHandler = externalCertificateHandler;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object handleDomainManagement(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleDomainManagement.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DomainManagementHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleDomainManagement((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                if (StringsKt.isBlank((CharSequence)zoneId) || cloudflareConfig.isMigrated()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = token;
                $continuation.L$2 = zoneId;
                $continuation.label = 2;
                v1 = this.updateCloudflareDomainIfApplicable((Continuation<? super Unit>)$continuation);
                if (v1 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl41
            }
            case 2: {
                zoneId = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                if ((cloudflareValidationResult = this.cloudflareEncryptionProcessor.setEncryptionModeToFull(token, zoneId)).getStatus() != CloudflareValidationStatus.SUCCESS) {
                    DomainManagementHandler.logger.error((Function0)handleDomainManagement.2.INSTANCE);
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = token;
                $continuation.L$2 = zoneId;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl58
            }
            case 3: {
                zoneId = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl58:
                // 2 sources

                domain = ((CloudflareConfig)v2).getDomain();
                $continuation.L$0 = this;
                $continuation.L$1 = token;
                $continuation.L$2 = zoneId;
                $continuation.L$3 = domain;
                $continuation.label = 4;
                v3 = this.externalCertificateHandler.configureCertificate(domain, (Continuation<? super Unit>)$continuation);
                if (v3 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl75
            }
            case 4: {
                domain = (String)$continuation.L$3;
                zoneId = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl75:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v4 = this.cloudflareFallbackDomainCreator.createFallbackDomain(token, zoneId, domain, (Continuation<? super CloudflareStepResult>)$continuation);
                if (v4 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl89
            }
            case 5: {
                domain = (String)$continuation.L$1;
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl89:
                // 2 sources

                if (!Intrinsics.areEqual((Object)(createFallbackDomainResult = (CloudflareStepResult)v4).getStatus(), (Object)"SUCCESS")) break;
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 6;
                v5 = this.externalCertificateHandler.performCertificateActivationCheck(domain, (Continuation<? super Boolean>)$continuation);
                if (v5 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl102
            }
            case 6: {
                domain = (String)$continuation.L$1;
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl102:
                // 2 sources

                if (!(isActive = ((Boolean)v5).booleanValue())) break;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 7;
                v6 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(domain){
                    final /* synthetic */ String $domain;
                    {
                        this.$domain = $domain;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, (String)this.$domain, null, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1022, null);
                    }
                }, (Continuation)$continuation);
                if (v6 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl114
            }
            case 7: {
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl114:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 8;
                v7 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)handleDomainManagement.4.INSTANCE, (Continuation)$continuation);
                if (v7 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl123
            }
            case 8: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl123:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateCloudflareDomainIfApplicable(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCloudflareDomainIfApplicable.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DomainManagementHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCloudflareDomainIfApplicable((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DomainManagementHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(domainConfig = (DomainConfig)v0).getPrimaryDomainName())) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(domainConfig){
                    final /* synthetic */ DomainConfig $domainConfig;
                    {
                        this.$domainConfig = $domainConfig;
                        super(1);
                    }

                    public final CloudflareConfig invoke(CloudflareConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudflareConfig.copy$default((CloudflareConfig)it, null, null, (boolean)false, (boolean)false, (String)this.$domainConfig.getPrimaryDomainName(), null, (boolean)false, (boolean)false, (int)239, null);
                    }
                }, (Continuation)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementHandler$Companion;", "", "()V", "DOMAIN_FOR_CERTIFICATE_PREFIX", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

