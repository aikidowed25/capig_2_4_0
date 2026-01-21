/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.CustomEventMappingDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.CustomEventMappingFieldMapDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.CustomEventMappingMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fJ\u0017\u0010\u000f\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0010\u00a2\u0006\u0002\b\u00110\r0\fJ\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/CustomEventMappingMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "customEventMappingManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/CustomEventMappingManager;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;)V", "logger", "Lmu/KLogger;", "createCustomEventMappingHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingConfig;", "deleteCustomEventMappingHandler", "", "Lorg/jspecify/annotations/Nullable;", "updateCustomEventMappingMapHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/CustomEventMappingDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CustomEventMappingMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CustomEventMappingManager customEventMappingManager;
    @NotNull
    private final PipelineServiceIdGenerator idGenerator;
    @NotNull
    private final KLogger logger;

    @Inject
    public CustomEventMappingMutations(@NotNull CloudBridgeScopes scopes, @NotNull CustomEventMappingManager customEventMappingManager, @NotNull PipelineServiceIdGenerator idGenerator) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)customEventMappingManager, (String)"customEventMappingManager");
        Intrinsics.checkNotNullParameter((Object)idGenerator, (String)"idGenerator");
        this.scopes = scopes;
        this.customEventMappingManager = customEventMappingManager;
        this.idGenerator = idGenerator;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final DataFetcher<CompletionStage<CustomEventMappingConfig>> createCustomEventMappingHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CustomEventMappingConfig>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CustomEventMappingMutations this$0;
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
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("mappingName");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String mappingName = (String)v;
                        V v2 = inputAsMap.get("mappingType");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String mappingType = (String)v2;
                        V v3 = inputAsMap.get("mapAuthKey");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        String mapAuthKey = (String)v3;
                        V v4 = inputAsMap.get("mapUrl");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        String mapUrl = (String)v4;
                        V v5 = inputAsMap.get("examplePayload");
                        Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.String");
                        String examplePayload = (String)v5;
                        String mappingId = CustomEventMappingMutations.access$getIdGenerator$p(this.this$0).generateIdForEventMapping();
                        if (StringsKt.isBlank((CharSequence)examplePayload)) {
                            CustomEventMappingMutations.access$getLogger$p(this.this$0).info((Function0)new Function0<Object>(mappingType, mappingName){
                                final /* synthetic */ String $mappingType;
                                final /* synthetic */ String $mappingName;
                                {
                                    this.$mappingType = $mappingType;
                                    this.$mappingName = $mappingName;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to add " + this.$mappingType + " event mapping " + this.$mappingName + " with no example payload";
                                }
                            });
                            throw new IllegalArgumentException("Failed to add event mapping with no example payload");
                        }
                        CustomEventMappingMutations.access$getLogger$p(this.this$0).info((Function0)new Function0<Object>(mappingId){
                            final /* synthetic */ String $mappingId;
                            {
                                this.$mappingId = $mappingId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Adding event mapping: " + this.$mappingId + " custom event mapping";
                            }
                        });
                        CustomEventMappingManager customEventMappingManager = CustomEventMappingMutations.access$getCustomEventMappingManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = customEventMappingManager.createCustomEventMapping((String)var3_4, mappingId, mappingName, mappingType, mapAuthKey, mapUrl, examplePayload, (Continuation<? super CustomEventMappingConfig>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CustomEventMappingConfig> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<CustomEventMappingDTO>> updateCustomEventMappingMapHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CustomEventMappingDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CustomEventMappingMutations this$0;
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
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("mappingId");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String mappingId = (String)v;
                        V v2 = inputAsMap.get("newExternalToInternalMap");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
                        List inputList = (List)v2;
                        List newExternalToInternalMapDTO = new ArrayList<E>();
                        for (Map fieldMap : inputList) {
                            V v3 = fieldMap.get("externalField");
                            Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                            String externalField = (String)v3;
                            V v4 = fieldMap.get("internalField");
                            String internalField = v4 instanceof String ? (String)v4 : null;
                            newExternalToInternalMapDTO.add(new CustomEventMappingFieldMapDTO(externalField, internalField));
                        }
                        CustomEventMappingMutations.access$getLogger$p(this.this$0).info((Function0)new Function0<Object>(mappingId){
                            final /* synthetic */ String $mappingId;
                            {
                                this.$mappingId = $mappingId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Updating event mapping: " + this.$mappingId + " custom event mapping";
                            }
                        });
                        CustomEventMappingManager customEventMappingManager = CustomEventMappingMutations.access$getCustomEventMappingManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = customEventMappingManager.updateCustomEventMappingMap((String)var3_4, mappingId, newExternalToInternalMapDTO, (Continuation<? super CustomEventMappingDTO>)((Continuation)this));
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CustomEventMappingDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> deleteCustomEventMappingHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CustomEventMappingMutations this$0;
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
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("mappingId");
                        Intrinsics.checkNotNull((Object)object3);
                        String mappingId = (String)object3;
                        CustomEventMappingManager customEventMappingManager = CustomEventMappingMutations.access$getCustomEventMappingManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = mappingId;
                        this.label = 1;
                        Object object4 = customEventMappingManager.deleteCustomEventMapping(tenantId, mappingId, (Continuation<? super Unit>)((Continuation)this));
                        if (object4 != object2) return mappingId;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        String mappingId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return mappingId;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ PipelineServiceIdGenerator access$getIdGenerator$p(CustomEventMappingMutations $this) {
        return $this.idGenerator;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(CustomEventMappingMutations $this) {
        return $this.logger;
    }

    public static final /* synthetic */ CustomEventMappingManager access$getCustomEventMappingManager$p(CustomEventMappingMutations $this) {
        return $this.customEventMappingManager;
    }
}

