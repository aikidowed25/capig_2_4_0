/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.GraphQLError
 *  graphql.execution.DataFetcherResult
 *  graphql.execution.ResultPath
 *  graphql.execution.instrumentation.InstrumentationState
 *  graphql.execution.instrumentation.SimplePerformantInstrumentation
 *  graphql.execution.instrumentation.parameters.InstrumentationFieldFetchParameters
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.GraphQLDirective
 *  io.micrometer.core.instrument.Counter
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.jvm.internal.SpreadBuilder
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.commons.web.error.NotSupportedSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.GraphQLError;
import graphql.execution.DataFetcherResult;
import graphql.execution.ResultPath;
import graphql.execution.instrumentation.InstrumentationState;
import graphql.execution.instrumentation.SimplePerformantInstrumentation;
import graphql.execution.instrumentation.parameters.InstrumentationFieldFetchParameters;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.GraphQLDirective;
import io.micrometer.core.instrument.Counter;
import io.vertx.ext.web.RoutingContext;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J.\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/HeadlessInstrumentation;", "Lgraphql/execution/instrumentation/SimplePerformantInstrumentation;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/capig/extension/service/meters/Meters;)V", "getHeadlessAPICounter", "Lio/micrometer/core/instrument/Counter;", "path", "", "supported", "instrumentDataFetcher", "Lgraphql/schema/DataFetcher;", "dataFetcher", "parameters", "Lgraphql/execution/instrumentation/parameters/InstrumentationFieldFetchParameters;", "state", "Lgraphql/execution/instrumentation/InstrumentationState;", "isAPISupported", "Lgraphql/GraphQLError;", "env", "Lgraphql/schema/DataFetchingEnvironment;", "isHeadless", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHeadlessInstrumentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadlessInstrumentation.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/HeadlessInstrumentation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,107:1\n1755#2,3:108\n37#3,2:111\n*S KotlinDebug\n*F\n+ 1 HeadlessInstrumentation.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/HeadlessInstrumentation\n*L\n88#1:108,3\n68#1:111,2\n*E\n"})
public final class HeadlessInstrumentation
extends SimplePerformantInstrumentation {
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final Meters meters;

    @Inject
    public HeadlessInstrumentation(@NotNull AuthzEngine authzEngine, @NotNull Meters meters) {
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        this.authzEngine = authzEngine;
        this.meters = meters;
    }

    private final Counter getHeadlessAPICounter(String path, String supported) {
        String[] stringArray = new String[]{"path", path, "supported", supported};
        return this.meters.counter("headless_api_calls", stringArray);
    }

    @NotNull
    public DataFetcher<?> instrumentDataFetcher(@Nullable DataFetcher<?> dataFetcher, @Nullable InstrumentationFieldFetchParameters parameters, @Nullable InstrumentationState state) {
        return arg_0 -> HeadlessInstrumentation.instrumentDataFetcher$lambda$1(this, dataFetcher, arg_0);
    }

    private final GraphQLError isAPISupported(DataFetchingEnvironment env) {
        boolean headlessReady;
        block4: {
            List list = env.getExecutionStepInfo().getFieldDefinition().getDirectives();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getDirectives(...)");
            Iterable $this$any$iv = list;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                v1 = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    GraphQLDirective it = (GraphQLDirective)element$iv;
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)"HeadlessReady")) continue;
                    v1 = true;
                    break block4;
                }
                v1 = headlessReady = false;
            }
        }
        if (!headlessReady) {
            ResultPath path = env.getExecutionStepInfo().getPath();
            return (GraphQLError)new NotSupportedSGException(path + " is not supported to be called by graphql API directly. Incompatible or breaking changes will be rolled into future versions of the API.", null, 2, null);
        }
        return null;
    }

    private final boolean isHeadless(DataFetchingEnvironment env) {
        RoutingContext ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
        RoutingContextRoleStore roleStore = new RoutingContextRoleStore(ctx);
        boolean isHeadless2 = (Boolean)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(this, roleStore, null){
            int label;
            final /* synthetic */ HeadlessInstrumentation this$0;
            final /* synthetic */ RoutingContextRoleStore $roleStore;
            {
                this.this$0 = $receiver;
                this.$roleStore = $roleStore;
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
                        Object object3 = HeadlessInstrumentation.access$getAuthzEngine$p(this.this$0).isAuthorizedOnHeadless((RoleStore)this.$roleStore, (Continuation)this);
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

            public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        return ctx.user() == null && isHeadless2;
    }

    private static final DataFetcherResult instrumentDataFetcher$lambda$1$lambda$0(HeadlessInstrumentation this$0, DataFetchingEnvironment $env, Object res) {
        DataFetcherResult dataFetcherResult;
        if (res instanceof DataFetcherResult) {
            DataFetcherResult result;
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            List list = ((DataFetcherResult)res).getErrors();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getErrors(...)");
            Collection $this$toTypedArray$iv = list;
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            spreadBuilder.addSpread((Object)thisCollection$iv.toArray(new GraphQLError[0]));
            Intrinsics.checkNotNull((Object)$env);
            GraphQLError graphQLError = this$0.isAPISupported($env);
            Intrinsics.checkNotNull((Object)graphQLError);
            spreadBuilder.add((Object)graphQLError);
            List errors = CollectionsKt.listOf((Object[])spreadBuilder.toArray((Object[])new GraphQLError[spreadBuilder.size()]));
            dataFetcherResult = result = DataFetcherResult.newResult().data(((DataFetcherResult)res).getData()).errors(errors).build();
        } else {
            DataFetcherResult result;
            Intrinsics.checkNotNull((Object)$env);
            GraphQLError graphQLError = this$0.isAPISupported($env);
            Intrinsics.checkNotNull((Object)graphQLError);
            List errors = CollectionsKt.listOf((Object)graphQLError);
            dataFetcherResult = result = DataFetcherResult.newResult().data(res).errors(errors).build();
        }
        return dataFetcherResult;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static final Object instrumentDataFetcher$lambda$1(HeadlessInstrumentation this$0, DataFetcher $dataFetcher, DataFetchingEnvironment env) {
        void var3_4;
        CompletionStage<DataFetcherResult> completionStage;
        Intrinsics.checkNotNull((Object)env);
        if (!this$0.isHeadless(env)) {
            DataFetcher dataFetcher = $dataFetcher;
            if (dataFetcher == null) return null;
            completionStage = dataFetcher.get(env);
            return completionStage;
        }
        if (this$0.isAPISupported(env) == null) {
            DataFetcher dataFetcher = $dataFetcher;
            Object data = dataFetcher != null ? dataFetcher.get(env) : null;
            ResultPath path = env.getExecutionStepInfo().getPath();
            if (data instanceof CompletionStage) {
                String string = path.toString();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
                if (!StringsKt.startsWith$default((String)string, (String)"/__", (boolean)false, (int)2, null)) {
                    String string2 = path.toString();
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
                    Counter counter = this$0.getHeadlessAPICounter(string2, "supported");
                    counter.increment();
                }
            }
            completionStage = data;
            return completionStage;
        }
        DataFetcher dataFetcher = $dataFetcher;
        Object data = dataFetcher != null ? dataFetcher.get(env) : null;
        ResultPath path = env.getExecutionStepInfo().getPath();
        if (data instanceof CompletionStage) {
            String string = path.toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            if (!StringsKt.startsWith$default((String)string, (String)"/__", (boolean)false, (int)2, null)) {
                CompletionStage<DataFetcherResult> updatedData;
                String string3 = path.toString();
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toString(...)");
                Counter counter = this$0.getHeadlessAPICounter(string3, "unsupported");
                counter.increment();
                completionStage = updatedData = ((CompletionStage)data).thenApply(arg_0 -> HeadlessInstrumentation.instrumentDataFetcher$lambda$1$lambda$0(this$0, env, arg_0));
                return completionStage;
            }
        }
        completionStage = var3_4;
        return completionStage;
    }

    public static final /* synthetic */ AuthzEngine access$getAuthzEngine$p(HeadlessInstrumentation $this) {
        return $this.authzEngine;
    }
}

