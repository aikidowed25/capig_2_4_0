/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig
 *  graphql.GraphQLError
 *  graphql.execution.DataFetcherResult
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.cloudbridge.plugin;

import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig;
import com.facebook.cloudbridge.plugin.MetaDfcaPluginMutation;
import com.facebook.cloudbridge.plugin.PluginMutation;
import com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO;
import graphql.GraphQLError;
import graphql.execution.DataFetcherResult;
import io.vertx.ext.web.RoutingContext;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/cloudbridge/plugin/MetaDfcaPluginMutation;", "Lcom/facebook/cloudbridge/plugin/PluginMutation;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "updateImpl", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "pluginInstalled", "", "isDryRun", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(ZZLio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
public final class MetaDfcaPluginMutation
extends PluginMutation {
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public MetaDfcaPluginMutation(@NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        super(authzEngine);
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    protected Object updateImpl(boolean var1_1, boolean var2_2, @NotNull RoutingContext var3_3, @NotNull Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> $completion) {
        if (!($completion instanceof updateImpl.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ MetaDfcaPluginMutation this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateImpl(false, false, null, (Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.Z$0 = pluginInstalled;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                ** if (v0 != var10_7) goto lbl20
lbl19:
                // 1 sources

                return var10_7;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                pluginInstalled = $continuation.Z$0;
                this = (MetaDfcaPluginMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                configPerSGPlugin = partnerConfig.getConfigPerSignalsGatewayPlugin();
                metaDfcaPluginConfig = new SignalsGatewayPluginConfig(pluginInstalled != false, false, null, 6, null);
                configPerSGPlugin.put("META_DFCA_PLUGIN", metaDfcaPluginConfig);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Function1)new Function1<PartnerConfig, PartnerConfig>((Map<String, SignalsGatewayPluginConfig>)configPerSGPlugin){
                    final /* synthetic */ Map<String, SignalsGatewayPluginConfig> $configPerSGPlugin;
                    {
                        this.$configPerSGPlugin = $configPerSGPlugin;
                        super(1);
                    }

                    public final PartnerConfig invoke(PartnerConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return PartnerConfig.copy$default((PartnerConfig)config, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, (boolean)false, this.$configPerSGPlugin, null, null, (int)14335, null);
                    }
                }, (Continuation)$continuation);
                ** if (v1 != var10_7) goto lbl38
lbl37:
                // 1 sources

                return var10_7;
lbl38:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl44:
                    // 2 sources

                    v2 = DataFetcherResult.newResult().data((Object)new UpdatePluginResultDTO(true, null, 2, null)).build();
                    Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"build(...)");
                    return v2;
                }
                catch (Exception var5_9) {
                    v3 = DataFetcherResult.newResult().data((Object)new UpdatePluginResultDTO(false, null, 2, null)).error((GraphQLError)new InternalServerSGException("Custom Audiences API plugin status could not be updated. Please try again.", null, 2, null)).build();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"build(...)");
                    return v3;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

