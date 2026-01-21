/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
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
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CertificateStatusTypeDTO;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fJ\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\fJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\r0\fJ\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\fJ\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\fJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\fJ\u0012\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\fJ\u0017\u0010\u0017\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0018\u00a2\u0006\u0002\b\u00190\r0\fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/CertificateMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "domainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "changeDomainSetupOptions", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainSetupTypeDTO;", "deletePartnerCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateStatusTypeDTO;", "deleteTenantCertificate", "requestHubCertificate", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CertificateCreationResultDTO;", "requestNativeCertificate", "requestTenantNativeCertificate", "requestWildcardCertificate", "setIs1PCDNDomainNeededMutation", "", "Lorg/jspecify/annotations/Nullable;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CertificateMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DomainHandler domainHandler;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public CertificateMutations(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull DomainHandler domainHandler, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)domainHandler, (String)"domainHandler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.scopes = scopes;
        this.configDao = configDao;
        this.domainHandler = domainHandler;
        this.clusterMetadata = clusterMetadata;
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestNativeCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateCreationResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("domainName");
                        Intrinsics.checkNotNull((Object)v0);
                        domainName = (String)v0;
                        var5_5 = new String[]{"."};
                        prefix = (String)StringsKt.split$default((CharSequence)domainName, (String[])var5_5, (boolean)false, (int)0, (int)6, null).get(0);
                        if (!Intrinsics.areEqual((Object)prefix, (Object)"localhost")) ** GOTO lbl14
                        v1 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Cannot use localhost as prefix! ");
                        ** GOTO lbl23
lbl14:
                        // 1 sources

                        this.label = 1;
                        v2 = CertificateMutations.access$getDomainHandler$p(this.this$0).requestCert(domainName, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl22:
                        // 2 sources

                        v1 = (CertificateCreationResultDTO)v2;
lbl23:
                        // 2 sources

                        return v1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateCreationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestWildcardCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateCreationResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("domainName");
                        Intrinsics.checkNotNull((Object)v0);
                        domainName = (String)v0;
                        v1 = env.getArgument("cdnDomainName");
                        Intrinsics.checkNotNull((Object)v1);
                        cdnDomainName = (String)v1;
                        var6_6 = new String[]{"."};
                        domainPrefix = (String)StringsKt.split$default((CharSequence)domainName, (String[])var6_6, (boolean)false, (int)0, (int)6, null).get(0);
                        var7_8 = new String[]{"."};
                        cdnPrefix = (String)StringsKt.split$default((CharSequence)cdnDomainName, (String[])var7_8, (boolean)false, (int)0, (int)6, null).get(0);
                        if (!Intrinsics.areEqual((Object)domainPrefix, (Object)"localhost") && !Intrinsics.areEqual((Object)cdnPrefix, (Object)"localhost")) ** GOTO lbl19
                        v2 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Cannot use localhost as prefix! ");
                        ** GOTO lbl28
lbl19:
                        // 1 sources

                        this.label = 1;
                        v3 = CertificateMutations.access$getDomainHandler$p(this.this$0).requestWildcardCert(domainName, cdnDomainName, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                        if (v3 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl27
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl27:
                        // 2 sources

                        v2 = (CertificateCreationResultDTO)v3;
lbl28:
                        // 2 sources

                        return v2;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateCreationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deleteTenantCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateStatusTypeDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)object3);
                        String tenantId = (String)object3;
                        this.label = 1;
                        Object object4 = CertificateMutations.access$getDomainHandler$p(this.this$0).deleteTenantCertificate(tenantId, (Continuation<? super CertificateStatusTypeDTO>)((Continuation)this));
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateStatusTypeDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateStatusTypeDTO>> deletePartnerCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateStatusTypeDTO>, Object>(this, null){
            int label;
            final /* synthetic */ CertificateMutations this$0;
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
                        Object object3 = CertificateMutations.access$getDomainHandler$p(this.this$0).deleteCertificate((Continuation<? super CertificateStatusTypeDTO>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateStatusTypeDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DomainSetupTypeDTO>> changeDomainSetupOptions() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DomainSetupTypeDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("domainSetupOption");
                        Intrinsics.checkNotNull((Object)object3);
                        String domainName = (String)object3;
                        this.L$0 = domainName;
                        this.label = 1;
                        Object object4 = CertificateMutations.access$getConfigDao$p(this.this$0).mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(domainName){
                            final /* synthetic */ String $domainName;
                            {
                                this.$domainName = $domainName;
                                super(1);
                            }

                            public final DomainConfig invoke(DomainConfig it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return DomainConfig.copy$default((DomainConfig)it, null, null, null, (String)DomainSetupTypeDTO.Companion.from(this.$domainName).toString(), null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1015, null);
                            }
                        }, (Continuation)this);
                        if (object4 != object2) return DomainSetupTypeDTO.Companion.from(domainName);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        String domainName = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return DomainSetupTypeDTO.Companion.from(domainName);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DomainSetupTypeDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestTenantNativeCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateCreationResultDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("tenantId");
                        Intrinsics.checkNotNull((Object)v0);
                        tenantId = (String)v0;
                        v1 = env.getArgument("domainName");
                        Intrinsics.checkNotNull((Object)v1);
                        domainName = (String)v1;
                        var6_6 = new String[]{"."};
                        prefix = (String)StringsKt.split$default((CharSequence)domainName, (String[])var6_6, (boolean)false, (int)0, (int)6, null).get(0);
                        this.L$0 = tenantId;
                        this.L$1 = domainName;
                        this.L$2 = prefix;
                        this.label = 1;
                        v2 = CertificateMutations.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)this);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        prefix = (String)this.L$2;
                        domainName = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl28:
                        // 2 sources

                        domainSetupOption = ((DomainConfig)v2).getDomainSetUpOption();
                        if (!Intrinsics.areEqual((Object)prefix, (Object)"localhost")) ** GOTO lbl32
                        v3 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Cannot use localhost as prefix! ");
                        ** GOTO lbl50
lbl32:
                        // 1 sources

                        if (!(((CharSequence)tenantId).length() == 0) && !(((CharSequence)domainName).length() == 0)) ** GOTO lbl35
                        v3 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Tenant id or domain cannot be empty!");
                        ** GOTO lbl50
lbl35:
                        // 1 sources

                        if (DomainSetupTypeDTO.Companion.from(domainSetupOption) == DomainSetupTypeDTO.ACM || DomainSetupTypeDTO.Companion.from(domainSetupOption) == DomainSetupTypeDTO.GCP_LB) ** GOTO lbl38
                        v3 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, CertificateMutations.access$getClusterMetadata$p(this.this$0).getClusterType() == ClusterType.GCP_GKE ? "Agency domain is not set up by GCP Certificate Manager. Please use IngressDomainMutation!" : "Agency domain is not set up by AWS Certificate Manager. Please use IngressDomainMutation!");
                        ** GOTO lbl50
lbl38:
                        // 1 sources

                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 2;
                        v4 = CertificateMutations.access$getDomainHandler$p(this.this$0).requestTenantCert(tenantId, domainName, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                        if (v4 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl49
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl49:
                        // 2 sources

                        v3 = (CertificateCreationResultDTO)v4;
lbl50:
                        // 4 sources

                        return v3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateCreationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CertificateCreationResultDTO>> requestHubCertificate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CertificateCreationResultDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("hubDomainName");
                        Intrinsics.checkNotNull((Object)v0);
                        hubDomainName = (String)v0;
                        if (Intrinsics.areEqual((Object)hubDomainName, (Object)".") || Intrinsics.areEqual((Object)hubDomainName, (Object)"")) {
                            new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "User does not provide a hub domain. ");
                        }
                        if (!Intrinsics.areEqual((Object)(prefix = (String)StringsKt.split$default((CharSequence)hubDomainName, (String[])(var5_5 = new String[]{"."}), (boolean)false, (int)0, (int)6, null).get(0)), (Object)"localhost")) ** GOTO lbl15
                        v1 = new CertificateCreationResultDTO(CertificateStatusTypeDTO.NOT_CREATED, "Cannot use localhost as prefix! ");
                        ** GOTO lbl24
lbl15:
                        // 1 sources

                        this.label = 1;
                        v2 = CertificateMutations.access$getDomainHandler$p(this.this$0).requestHubCert(hubDomainName, (Continuation<? super CertificateCreationResultDTO>)((Continuation)this));
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl23
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl23:
                        // 2 sources

                        v1 = (CertificateCreationResultDTO)v2;
lbl24:
                        // 2 sources

                        return v1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CertificateCreationResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> setIs1PCDNDomainNeededMutation() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            boolean Z$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CertificateMutations this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("is1PCDNDomainNeededMutation");
                        Intrinsics.checkNotNull((Object)object3);
                        boolean is1PCDNDomainNeeded = (Boolean)object3;
                        this.Z$0 = is1PCDNDomainNeeded;
                        this.label = 1;
                        Object object4 = CertificateMutations.access$getConfigDao$p(this.this$0).mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>(is1PCDNDomainNeeded){
                            final /* synthetic */ boolean $is1PCDNDomainNeeded;
                            {
                                this.$is1PCDNDomainNeeded = $is1PCDNDomainNeeded;
                                super(1);
                            }

                            public final DomainConfig invoke(DomainConfig it) {
                                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                return DomainConfig.copy$default((DomainConfig)it, null, null, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)this.$is1PCDNDomainNeeded, (int)511, null);
                            }
                        }, (Continuation)this);
                        if (object4 != object2) return Boxing.boxBoolean((is1PCDNDomainNeeded ? 1 : 0) != 0);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        boolean is1PCDNDomainNeeded = this.Z$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return Boxing.boxBoolean((is1PCDNDomainNeeded ? 1 : 0) != 0);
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

    public static final /* synthetic */ DomainHandler access$getDomainHandler$p(CertificateMutations $this) {
        return $this.domainHandler;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(CertificateMutations $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(CertificateMutations $this) {
        return $this.clusterMetadata;
    }
}

