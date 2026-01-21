/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.data.plugins.PartnerIntegrationPluginDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins.PartnerIntegrationPluginQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012J\u000e\u0010\u0015\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0016R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/plugins/PartnerIntegrationPluginQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "getFlags", "()Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PartnerIntegrationPluginDTO;", "partnerPlugins", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerIntegrationPluginQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public PartnerIntegrationPluginQuery(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeFlags flags, @NotNull DomainHelper domainHelper, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.scopes = scopes;
        this.flags = flags;
        this.domainHelper = domainHelper;
        this.configDao = configDao;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final CloudbridgeFlags getFlags() {
        return this.flags;
    }

    @NotNull
    public final ConfigDao getConfigDao() {
        return this.configDao;
    }

    /*
     * Unable to fully structure code
     */
    private final Object partnerPlugins(Continuation<? super PartnerIntegrationPluginDTO> $completion) {
        if (!($completion instanceof partnerPlugins.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerIntegrationPluginQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerIntegrationPluginQuery.access$partnerPlugins(this.this$0, (Continuation)this);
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
                v0 = this.flags.get("PARTNER_INTEGRATIONS", (Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PartnerIntegrationPluginQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("enabled");
                enabled = (int)(v1 != null ? v1 : true);
                $continuation.L$0 = this;
                $continuation.I$0 = enabled;
                $continuation.label = 2;
                v2 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                enabled = $continuation.I$0;
                this = (PartnerIntegrationPluginQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                hostUrl = (String)v2;
                $continuation.L$0 = hostUrl;
                $continuation.I$0 = enabled;
                $continuation.label = 3;
                v3 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v3 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl49
            }
            case 3: {
                enabled = $continuation.I$0;
                hostUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl49:
                // 2 sources

                partnerConfig = (PartnerConfig)v3;
                partnerIntegrationsConfig = partnerConfig.getPartnerIntegrationsConfig();
                partnerEnabledIntegration = partnerIntegrationsConfig.getEnabled();
                isEnabled = enabled != 0 && partnerEnabledIntegration != false;
                content = partnerIntegrationsConfig.getContent();
                return new PartnerIntegrationPluginDTO(isEnabled != false, hostUrl, content);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<PartnerIntegrationPluginDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PartnerIntegrationPluginDTO>, Object>(this, null){
            int label;
            final /* synthetic */ PartnerIntegrationPluginQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = PartnerIntegrationPluginQuery.access$partnerPlugins(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PartnerIntegrationPluginDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$partnerPlugins(PartnerIntegrationPluginQuery $this, Continuation $completion) {
        return $this.partnerPlugins((Continuation<? super PartnerIntegrationPluginDTO>)$completion);
    }
}

