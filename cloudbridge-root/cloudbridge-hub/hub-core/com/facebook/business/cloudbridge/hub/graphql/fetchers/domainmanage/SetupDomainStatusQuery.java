/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ExternalCertificateHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SetupDomainStatusQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementHandler;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 !2\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001!B7\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u001f\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@\u00a2\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "encryptionProcessor", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;", "cloudflareFallbackDomainCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;", "domainManagementHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementHandler;", "externalCertificateHandler", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareFallbackDomainCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainManagementHandler;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ExternalCertificateHandler;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getCreateCertificateStep", "certificateId", "", "setSetupCompleteIfApplicable", "", "statusDetails", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupDetails", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "status", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStatusTypes;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSetupDomainStatusQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetupDomainStatusQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n774#2:156\n865#2,2:157\n774#2:159\n865#2,2:160\n774#2:162\n865#2,2:163\n774#2:165\n865#2,2:166\n774#2:168\n865#2,2:169\n*S KotlinDebug\n*F\n+ 1 SetupDomainStatusQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery\n*L\n82#1:156\n82#1:157,2\n91#1:159\n91#1:160,2\n98#1:162\n98#1:163,2\n105#1:165\n105#1:166,2\n138#1:168\n138#1:169,2\n*E\n"})
public class SetupDomainStatusQuery
implements DataFetcher<CompletionStage<List<? extends SetupDomainStepStatus>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final CloudflareEncryptionProcessor encryptionProcessor;
    @NotNull
    private final CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator;
    @NotNull
    private final DomainManagementHandler domainManagementHandler;
    @NotNull
    private final ExternalCertificateHandler externalCertificateHandler;
    @NotNull
    private final DataFetcher<CompletionStage<List<SetupDomainStepStatus>>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public SetupDomainStatusQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull CloudflareEncryptionProcessor encryptionProcessor, @NotNull CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, @NotNull DomainManagementHandler domainManagementHandler, @NotNull ExternalCertificateHandler externalCertificateHandler) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)encryptionProcessor, (String)"encryptionProcessor");
        Intrinsics.checkNotNullParameter((Object)cloudflareFallbackDomainCreator, (String)"cloudflareFallbackDomainCreator");
        Intrinsics.checkNotNullParameter((Object)domainManagementHandler, (String)"domainManagementHandler");
        Intrinsics.checkNotNullParameter((Object)externalCertificateHandler, (String)"externalCertificateHandler");
        this.scopes = scopes;
        this.configDao = configDao;
        this.encryptionProcessor = encryptionProcessor;
        this.cloudflareFallbackDomainCreator = cloudflareFallbackDomainCreator;
        this.domainManagementHandler = domainManagementHandler;
        this.externalCertificateHandler = externalCertificateHandler;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends SetupDomainStepStatus>>, Object>(this, null){
            Object L$0;
            int label;
            final /* synthetic */ SetupDomainStatusQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = SetupDomainStatusQuery.access$setupDetails(this.this$0, (Continuation)this);
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        statusDetails = (List)v0;
                        this.L$0 = statusDetails;
                        this.label = 2;
                        v1 = SetupDomainStatusQuery.access$setSetupCompleteIfApplicable(this.this$0, statusDetails, (Continuation)this);
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        statusDetails = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl24:
                        // 2 sources

                        return statusDetails;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<SetupDomainStepStatus>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object setupDetails(Continuation<? super List<SetupDomainStepStatus>> $completion) {
        if (!($completion instanceof setupDetails.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ SetupDomainStatusQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SetupDomainStatusQuery.access$setupDetails(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.domainManagementHandler.updateCloudflareDomainIfApplicable((Continuation<? super Unit>)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v1 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v1;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                setEncryptionModeStep = this.encryptionProcessor.getEncryptionStatusStep((String)var3_6, zoneId);
                $continuation.L$0 = this;
                $continuation.L$1 = setEncryptionModeStep;
                $continuation.label = 3;
                v2 = this.externalCertificateHandler.getCertificateId((Continuation<? super String>)$continuation);
                if (v2 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl48
            }
            case 3: {
                setEncryptionModeStep = (SetupDomainStepStatus)$continuation.L$1;
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                certificateId = (String)v2;
                createCertificateStep = this.getCreateCertificateStep(certificateId);
                $continuation.L$0 = this;
                $continuation.L$1 = setEncryptionModeStep;
                $continuation.L$2 = certificateId;
                $continuation.L$3 = createCertificateStep;
                $continuation.label = 4;
                v3 = this.externalCertificateHandler.getCreateDNSRecordsStep(certificateId, (Continuation<? super SetupDomainStepStatus>)$continuation);
                if (v3 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl66
            }
            case 4: {
                createCertificateStep = (SetupDomainStepStatus)$continuation.L$3;
                certificateId = (String)$continuation.L$2;
                setEncryptionModeStep = (SetupDomainStepStatus)$continuation.L$1;
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl66:
                // 2 sources

                createDNSRecordsStep = (SetupDomainStepStatus)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = setEncryptionModeStep;
                $continuation.L$2 = certificateId;
                $continuation.L$3 = createCertificateStep;
                $continuation.L$4 = createDNSRecordsStep;
                $continuation.label = 5;
                v4 = this.cloudflareFallbackDomainCreator.getCreateFallbackDomainStep((Continuation<? super SetupDomainStepStatus>)$continuation);
                if (v4 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl85
            }
            case 5: {
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$4;
                createCertificateStep = (SetupDomainStepStatus)$continuation.L$3;
                certificateId = (String)$continuation.L$2;
                setEncryptionModeStep = (SetupDomainStepStatus)$continuation.L$1;
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl85:
                // 2 sources

                createFallbackDomainStep = (SetupDomainStepStatus)v4;
                $continuation.L$0 = setEncryptionModeStep;
                $continuation.L$1 = createCertificateStep;
                $continuation.L$2 = createDNSRecordsStep;
                $continuation.L$3 = createFallbackDomainStep;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v5 = this.externalCertificateHandler.getActivateCertificateStep(certificateId, (Continuation<? super SetupDomainStepStatus>)$continuation);
                if (v5 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl103
            }
            case 6: {
                createFallbackDomainStep = (SetupDomainStepStatus)$continuation.L$3;
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$2;
                createCertificateStep = (SetupDomainStepStatus)$continuation.L$1;
                setEncryptionModeStep = (SetupDomainStepStatus)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl103:
                // 2 sources

                activateCertificateStep = (SetupDomainStepStatus)v5;
                var11_14 = new SetupDomainStepStatus[]{setEncryptionModeStep, createCertificateStep, createDNSRecordsStep, createFallbackDomainStep, activateCertificateStep};
                return CollectionsKt.listOf((Object[])var11_14);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object status(@NotNull Continuation<? super SetupDomainStatusTypes> $completion) {
        if (!($completion instanceof status.1)) ** GOTO lbl-1000
        var17_2 = $completion;
        if ((var17_2.label & -2147483648) != 0) {
            var17_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ SetupDomainStatusQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.status((Continuation<? super SetupDomainStatusTypes>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.setupDetails((Continuation<? super List<SetupDomainStepStatus>>)$continuation);
                if (v0 == var18_4) {
                    return var18_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                statusDetails = (List)v0;
                $this$filter$iv = statusDetails;
                $i$f$filter = false;
                var6_9 = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SetupDomainStepStatus)element$iv$iv;
                    $i$a$-filter-SetupDomainStatusQuery$status$stepsSuccessful$1 = false;
                    if (!(it.getStatus() == SetupDomainStatusTypes.SUCCESS)) continue;
                    destination$iv$iv /* !! */ .add(element$iv$iv);
                }
                stepsSuccessful = (List)destination$iv$iv /* !! */ ;
                if (((Collection)stepsSuccessful).isEmpty() == false && stepsSuccessful.size() == statusDetails.size()) {
                    return SetupDomainStatusTypes.SUCCESS;
                }
                $this$filter$iv = statusDetails;
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SetupDomainStepStatus)element$iv$iv;
                    $i$a$-filter-SetupDomainStatusQuery$status$stepsFailed$1 = false;
                    if (!(it.getStatus() == SetupDomainStatusTypes.FAILED)) continue;
                    destination$iv$iv /* !! */ .add(element$iv$iv);
                }
                stepsFailed = (List)destination$iv$iv /* !! */ ;
                if (((Collection)stepsFailed).isEmpty() == false) {
                    return SetupDomainStatusTypes.FAILED;
                }
                $this$filter$iv = statusDetails;
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (E element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SetupDomainStepStatus)element$iv$iv;
                    $i$a$-filter-SetupDomainStatusQuery$status$stepsWithStatusNotAvailable$1 = false;
                    if (!(it.getStatus() == SetupDomainStatusTypes.STATUS_NOT_AVAILABLE)) continue;
                    destination$iv$iv /* !! */ .add(element$iv$iv);
                }
                stepsWithStatusNotAvailable = (List)destination$iv$iv /* !! */ ;
                if (((Collection)stepsWithStatusNotAvailable).isEmpty() == false) {
                    return SetupDomainStatusTypes.STATUS_NOT_AVAILABLE;
                }
                $this$filter$iv = statusDetails;
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SetupDomainStepStatus)element$iv$iv;
                    $i$a$-filter-SetupDomainStatusQuery$status$stepsNotStarted$1 = false;
                    if (!(it.getStatus() == SetupDomainStatusTypes.NOT_STARTED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                stepsNotStarted = (List)destination$iv$iv;
                if (((Collection)stepsNotStarted).isEmpty() == false && stepsNotStarted.size() == statusDetails.size()) {
                    return SetupDomainStatusTypes.NOT_STARTED;
                }
                return SetupDomainStatusTypes.IN_PROGRESS;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final SetupDomainStepStatus getCreateCertificateStep(String certificateId) {
        SetupDomainStepStatus createCertificateStep = new SetupDomainStepStatus(SetupDomainStep.CREATE_CERTIFICATE, null, null, 6, null);
        CharSequence charSequence = certificateId;
        createCertificateStep.setStatus(charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? SetupDomainStatusTypes.NOT_STARTED : SetupDomainStatusTypes.SUCCESS);
        return createCertificateStep;
    }

    /*
     * Unable to fully structure code
     */
    private final Object setSetupCompleteIfApplicable(List<SetupDomainStepStatus> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setSetupCompleteIfApplicable.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ SetupDomainStatusQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SetupDomainStatusQuery.access$setSetupCompleteIfApplicable(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$filter$iv = (Iterable)statusDetails;
                $i$f$filter = false;
                var6_8 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SetupDomainStepStatus)element$iv$iv;
                    $i$a$-filter-SetupDomainStatusQuery$setSetupCompleteIfApplicable$stepsSuccessful$1 = false;
                    if (!(it.getStatus() == SetupDomainStatusTypes.SUCCESS)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                stepsSuccessful = (List)destination$iv$iv;
                if (!(((Collection)stepsSuccessful).isEmpty() == false) || stepsSuccessful.size() != statusDetails.size()) break;
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                domain = ((CloudflareConfig)v0).getDomain();
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(domain){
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
                if (v1 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl47
            }
            case 2: {
                this = (SetupDomainStatusQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)setSetupCompleteIfApplicable.3.INSTANCE, (Continuation)$continuation);
                if (v2 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl56
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl56:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<List<SetupDomainStepStatus>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$setupDetails(SetupDomainStatusQuery $this, Continuation $completion) {
        return $this.setupDetails((Continuation<? super List<SetupDomainStepStatus>>)$completion);
    }

    public static final /* synthetic */ Object access$setSetupCompleteIfApplicable(SetupDomainStatusQuery $this, List statusDetails, Continuation $completion) {
        return $this.setSetupCompleteIfApplicable(statusDetails, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SetupDomainStatusQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

