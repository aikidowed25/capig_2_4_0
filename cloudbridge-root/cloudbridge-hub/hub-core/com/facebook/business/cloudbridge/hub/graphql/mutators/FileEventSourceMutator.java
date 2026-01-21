/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService$CloudStorageProvider
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/FileEventSourceMutator;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "updateFileEventSourceHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "updateRunOnceHandler", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FileEventSourceMutator {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final ClusterSecretService secretService;

    @Inject
    public FileEventSourceMutator(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configDao, @NotNull ClusterSecretService secretService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        this.scopes = scopes;
        this.configDao = configDao;
        this.secretService = secretService;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final TenantAwareConfigDao getConfigDao() {
        return this.configDao;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateFileEventSourceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ FileEventSourceMutator this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("enabled");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        enabled = (Boolean)v1;
                        v2 = inputAsMap.get("bucket");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        bucket = (String)v2;
                        v3 = inputAsMap.get("region");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        region = (String)v3;
                        v4 = inputAsMap.get("accessKey");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        accessKey = (String)v4;
                        v5 = inputAsMap.get("secretKey");
                        Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.String");
                        secretKey = (String)v5;
                        v6 = inputAsMap.get("tenantId");
                        Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.String");
                        tenantId = (String)v6;
                        v7 = inputAsMap.get("filePrefixPattern");
                        Intrinsics.checkNotNull(v7, (String)"null cannot be cast to non-null type kotlin.String");
                        filePrefixPattern = (String)v7;
                        v8 /* !! */  = inputAsMap.get("cloudStorageProvider");
                        if (v8 /* !! */  == null) {
                            v8 /* !! */  = "UNSET";
                        }
                        storageProvider = CloudStorageService.CloudStorageProvider.valueOf((String)((String)v8 /* !! */ ));
                        clientSecret = (String)inputAsMap.get("clientSecret");
                        tenantPath = storageProvider == CloudStorageService.CloudStorageProvider.CENTRAILIZED ? "/automatic/upload/" + tenantId : "";
                        this.L$0 = tenantId;
                        this.L$1 = clientSecret;
                        this.label = 1;
                        v9 = this.this$0.getConfigDao().forTenant(tenantId).mutateConfig(Reflection.getOrCreateKotlinClass(FileEventSourceTenantAwareConfig.class), (Function1)new Function1<FileEventSourceTenantAwareConfig, FileEventSourceTenantAwareConfig>(secretKey, region, bucket, accessKey, enabled != false, filePrefixPattern, storageProvider, (String)tenantPath){
                            final /* synthetic */ String $secretKey;
                            final /* synthetic */ String $region;
                            final /* synthetic */ String $bucket;
                            final /* synthetic */ String $accessKey;
                            final /* synthetic */ boolean $enabled;
                            final /* synthetic */ String $filePrefixPattern;
                            final /* synthetic */ CloudStorageService.CloudStorageProvider $storageProvider;
                            final /* synthetic */ String $tenantPath;
                            {
                                this.$secretKey = $secretKey;
                                this.$region = $region;
                                this.$bucket = $bucket;
                                this.$accessKey = $accessKey;
                                this.$enabled = $enabled;
                                this.$filePrefixPattern = $filePrefixPattern;
                                this.$storageProvider = $storageProvider;
                                this.$tenantPath = $tenantPath;
                                super(1);
                            }

                            public final FileEventSourceTenantAwareConfig invoke(FileEventSourceTenantAwareConfig config) {
                                String string;
                                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                                String it = string = this.$secretKey;
                                boolean bl = false;
                                String string2 = ((CharSequence)it).length() > 0 ? string : null;
                                if (string2 == null) {
                                    string2 = config.getCustomizedS3Config().getSecretKey();
                                }
                                String string3 = string2;
                                CustomizedS3Config customizedS3Config = new CustomizedS3Config(this.$region, this.$bucket, this.$accessKey, string3);
                                return FileEventSourceTenantAwareConfig.copy$default((FileEventSourceTenantAwareConfig)config, (boolean)this.$enabled, (String)this.$filePrefixPattern, (CustomizedS3Config)customizedS3Config, null, null, (CloudStorageService.CloudStorageProvider)this.$storageProvider, (boolean)false, (String)this.$tenantPath, (int)88, null);
                            }
                        }, (Continuation)this);
                        if (v9 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl48
                    }
                    case 1: {
                        clientSecret = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
lbl48:
                        // 2 sources

                        if (!((var14_15 = (CharSequence)clientSecret) == null || StringsKt.isBlank((CharSequence)var14_15) != false)) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 2;
                            v10 = FileEventSourceMutator.access$getSecretService$p(this.this$0).createOrReplaceSecret(tenantId + "-file-event-secret", MapsKt.mapOf((Pair)TuplesKt.to((Object)"file-key", (Object)StringsKt.trimIndent((String)clientSecret))), (Continuation)this);
                            if (v10 == var15_2) {
                                return var15_2;
                            }
                        }
                        ** GOTO lbl59
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl59:
                        // 2 sources

                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateRunOnceHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            final /* synthetic */ FileEventSourceMutator this$0;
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
                        Object object3 = this.this$0.getConfigDao().mutateConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Function1)updateRunOnceHandler.1.INSTANCE, (Continuation)this);
                        if (object3 != object2) return Boxing.boxBoolean((boolean)true);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ ClusterSecretService access$getSecretService$p(FileEventSourceMutator $this) {
        return $this.secretService;
    }
}

