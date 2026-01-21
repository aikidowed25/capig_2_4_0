/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.GraphQLAppliedDirective
 *  graphql.schema.GraphQLAppliedDirectiveArgument
 *  graphql.schema.GraphQLFieldDefinition
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthErrorHandler;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthorizationHandler;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.DefaultValueProvider;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.GraphQLAppliedDirective;
import graphql.schema.GraphQLAppliedDirectiveArgument;
import graphql.schema.GraphQLFieldDefinition;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ0\u0010\u000f\u001a\u0002H\u0010\"\u0006\b\u0000\u0010\u0010\u0018\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u0002H\u0010H\u0082\b\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J@\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0002J \u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%0$2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030$J\u001a\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0002J.\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J(\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010%0$2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010+\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDataFetcher;", "", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "authorizationHandler", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthorizationHandler;", "defaultValueProvider", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/DefaultValueProvider;", "errorHandler", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthErrorHandler;", "getDirectiveArg", "T", "directive", "Lgraphql/schema/GraphQLAppliedDirective;", "argName", "", "defaultValue", "(Lgraphql/schema/GraphQLAppliedDirective;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getDirectiveArgNullable", "performAuthorization", "Ljava/util/concurrent/CompletableFuture;", "", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "permission", "accessLevel", "allowMetaAccess", "", "allowPartnerAccess", "resourceType", "wrap", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "originalDataFetcher", "wrapResult", "result", "wrapWithAuthDirective", "wrapWithParentDirective", "parentDirective", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAuthDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthDataFetcher.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDataFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n118#1,14:152\n118#1,14:166\n118#1,14:180\n118#1,14:194\n118#1,14:208\n1#2:222\n*S KotlinDebug\n*F\n+ 1 AuthDataFetcher.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDataFetcher\n*L\n51#1:152,14\n58#1:166,14\n59#1:180,14\n60#1:194,14\n62#1:208,14\n*E\n"})
public final class AuthDataFetcher {
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthorizationHandler authorizationHandler;
    @NotNull
    private final DefaultValueProvider defaultValueProvider;
    @NotNull
    private final AuthErrorHandler errorHandler;

    public AuthDataFetcher(@NotNull AuthManager authManager, @NotNull DataMigrationAuthManager dataMigrationAuthManager, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.authManager = authManager;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
        this.scopes = scopes;
        this.authorizationHandler = new AuthorizationHandler(this.authManager, this.dataMigrationAuthManager);
        this.defaultValueProvider = new DefaultValueProvider();
        this.errorHandler = new AuthErrorHandler(this.defaultValueProvider);
    }

    @NotNull
    public final DataFetcher<CompletionStage<Object>> wrap(@NotNull DataFetcher<?> originalDataFetcher) {
        Intrinsics.checkNotNullParameter(originalDataFetcher, (String)"originalDataFetcher");
        return arg_0 -> AuthDataFetcher.wrap$lambda$1(this, originalDataFetcher, arg_0);
    }

    @NotNull
    public final DataFetcher<CompletionStage<Object>> wrapWithParentDirective(@NotNull DataFetcher<?> originalDataFetcher, @NotNull GraphQLAppliedDirective parentDirective) {
        Intrinsics.checkNotNullParameter(originalDataFetcher, (String)"originalDataFetcher");
        Intrinsics.checkNotNullParameter((Object)parentDirective, (String)"parentDirective");
        return arg_0 -> AuthDataFetcher.wrapWithParentDirective$lambda$2(this, originalDataFetcher, parentDirective, arg_0);
    }

    /*
     * WARNING - void declaration
     */
    private final CompletionStage<Object> wrapWithAuthDirective(DataFetcher<?> originalDataFetcher, DataFetchingEnvironment environment, GraphQLAppliedDirective directive) {
        Object object;
        String resourceType;
        boolean allowPartnerAccess;
        boolean allowMetaAccess;
        String accessLevel;
        String permission;
        block65: {
            Boolean defaultValue$iv;
            block63: {
                block64: {
                    Object object2;
                    void argName$iv;
                    Object object3;
                    Object defaultValue$iv2;
                    block62: {
                        block60: {
                            block61: {
                                Object object4;
                                void argName$iv2;
                                Object object5;
                                AuthDataFetcher argName$iv3;
                                Object defaultValue$iv3;
                                block59: {
                                    block57: {
                                        block58: {
                                            Object object6;
                                            Object object7;
                                            AuthDataFetcher argName$iv4;
                                            String defaultValue$iv4;
                                            block56: {
                                                block54: {
                                                    block55: {
                                                        Object object8;
                                                        GraphQLAppliedDirectiveArgument it$iv;
                                                        Object object9;
                                                        AuthDataFetcher argName$iv5;
                                                        String defaultValue$iv5;
                                                        block53: {
                                                            block51: {
                                                                block52: {
                                                                    Object object10;
                                                                    AuthDataFetcher authDataFetcher = this;
                                                                    String string = "permission";
                                                                    defaultValue$iv5 = "ADMIN";
                                                                    boolean $i$f$getDirectiveArg = false;
                                                                    if (directive == null) break block51;
                                                                    GraphQLAppliedDirectiveArgument graphQLAppliedDirectiveArgument = directive.getArgument((String)((Object)argName$iv5));
                                                                    object9 = graphQLAppliedDirectiveArgument;
                                                                    if (object9 == null) break block52;
                                                                    Intrinsics.checkNotNull((Object)object9);
                                                                    it$iv = graphQLAppliedDirectiveArgument;
                                                                    boolean bl = false;
                                                                    Object value$iv = it$iv.getValue();
                                                                    if (value$iv instanceof String) {
                                                                        object10 = value$iv;
                                                                    } else {
                                                                        KClass kClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                        if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                                                            Boolean bl2;
                                                                            Object object11 = value$iv;
                                                                            if (!((object11 != null && (object11 = object11.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object11)) : (bl2 = null)) instanceof String)) {
                                                                                bl2 = null;
                                                                            }
                                                                            object10 = (String)((Object)bl2);
                                                                        } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            Object object12 = value$iv;
                                                                            object10 = object12 != null ? object12.toString() : null;
                                                                            if (!(object10 instanceof String)) {
                                                                                object10 = null;
                                                                            }
                                                                        } else {
                                                                            object10 = null;
                                                                        }
                                                                    }
                                                                    object9 = object10;
                                                                    if (object10 != null) break block53;
                                                                }
                                                                object9 = defaultValue$iv5;
                                                                break block53;
                                                            }
                                                            object9 = defaultValue$iv5;
                                                        }
                                                        if (Intrinsics.areEqual((Object)(permission = object9), (Object)"NONE")) {
                                                            return this.wrapResult(originalDataFetcher.get(environment));
                                                        }
                                                        argName$iv5 = this;
                                                        defaultValue$iv5 = "accessLevel";
                                                        defaultValue$iv4 = "PARTNER";
                                                        boolean $i$f$getDirectiveArg = false;
                                                        if (directive == null) break block54;
                                                        it$iv = directive.getArgument((String)((Object)argName$iv4));
                                                        object7 = it$iv;
                                                        if (object7 == null) break block55;
                                                        Intrinsics.checkNotNull((Object)object7);
                                                        GraphQLAppliedDirectiveArgument it$iv2 = it$iv;
                                                        boolean bl = false;
                                                        Object value$iv = it$iv2.getValue();
                                                        if (value$iv instanceof String) {
                                                            object8 = value$iv;
                                                        } else {
                                                            KClass kClass = Reflection.getOrCreateKotlinClass(String.class);
                                                            if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                                                Boolean bl3;
                                                                Object object13 = value$iv;
                                                                if (!((object13 != null && (object13 = object13.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object13)) : (bl3 = null)) instanceof String)) {
                                                                    bl3 = null;
                                                                }
                                                                object8 = (String)((Object)bl3);
                                                            } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                                                                Object object14 = value$iv;
                                                                object8 = object14 != null ? object14.toString() : null;
                                                                if (!(object8 instanceof String)) {
                                                                    object8 = null;
                                                                }
                                                            } else {
                                                                object8 = null;
                                                            }
                                                        }
                                                        object7 = object8;
                                                        if (object8 != null) break block56;
                                                    }
                                                    object7 = defaultValue$iv4;
                                                    break block56;
                                                }
                                                object7 = defaultValue$iv4;
                                            }
                                            accessLevel = object7;
                                            argName$iv4 = this;
                                            defaultValue$iv4 = "allowMetaAccess";
                                            defaultValue$iv3 = false;
                                            boolean $i$f$getDirectiveArg = false;
                                            if (directive == null) break block57;
                                            GraphQLAppliedDirectiveArgument it$iv2 = directive.getArgument((String)((Object)argName$iv3));
                                            object5 = it$iv2;
                                            if (object5 == null) break block58;
                                            Intrinsics.checkNotNull((Object)object5);
                                            GraphQLAppliedDirectiveArgument it$iv = it$iv2;
                                            boolean bl = false;
                                            Object value$iv = it$iv.getValue();
                                            if (value$iv instanceof Boolean) {
                                                object6 = value$iv;
                                            } else {
                                                KClass kClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                                    Object object15 = value$iv;
                                                    if (!((object15 != null && (object15 = object15.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object15)) : (object6 = null)) instanceof Boolean)) {
                                                        object6 = null;
                                                    }
                                                } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                                                    Object object16 = value$iv;
                                                    String string = object16 != null ? object16.toString() : null;
                                                    if (!(string instanceof Boolean)) {
                                                        string = null;
                                                    }
                                                    object6 = (Boolean)((Object)string);
                                                } else {
                                                    object6 = null;
                                                }
                                            }
                                            object5 = object6;
                                            if (object6 != null) break block59;
                                        }
                                        object5 = defaultValue$iv3;
                                        break block59;
                                    }
                                    object5 = defaultValue$iv3;
                                }
                                allowMetaAccess = (Boolean)object5;
                                argName$iv3 = this;
                                defaultValue$iv3 = "allowPartnerAccess";
                                defaultValue$iv2 = false;
                                boolean $i$f$getDirectiveArg = false;
                                if (directive == null) break block60;
                                GraphQLAppliedDirectiveArgument it$iv = directive.getArgument((String)argName$iv2);
                                object3 = it$iv;
                                if (object3 == null) break block61;
                                Intrinsics.checkNotNull((Object)object3);
                                GraphQLAppliedDirectiveArgument it$iv3 = it$iv;
                                boolean bl = false;
                                Object value$iv = it$iv3.getValue();
                                if (value$iv instanceof Boolean) {
                                    object4 = value$iv;
                                } else {
                                    KClass kClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                                    if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        Object object17 = value$iv;
                                        if (!((object17 != null && (object17 = object17.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object17)) : (object4 = null)) instanceof Boolean)) {
                                            object4 = null;
                                        }
                                    } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                                        Object object18 = value$iv;
                                        String string = object18 != null ? object18.toString() : null;
                                        if (!(string instanceof Boolean)) {
                                            string = null;
                                        }
                                        object4 = (Boolean)((Object)string);
                                    } else {
                                        object4 = null;
                                    }
                                }
                                object3 = object4;
                                if (object4 != null) break block62;
                            }
                            object3 = defaultValue$iv2;
                            break block62;
                        }
                        object3 = defaultValue$iv2;
                    }
                    allowPartnerAccess = (Boolean)object3;
                    resourceType = this.getDirectiveArgNullable(directive, "resourceType");
                    defaultValue$iv2 = this;
                    String $i$f$getDirectiveArg = "throwOnFailure";
                    defaultValue$iv = true;
                    boolean $i$f$getDirectiveArg2 = false;
                    if (directive == null) break block63;
                    GraphQLAppliedDirectiveArgument graphQLAppliedDirectiveArgument = directive.getArgument((String)argName$iv);
                    object = graphQLAppliedDirectiveArgument;
                    if (object == null) break block64;
                    Intrinsics.checkNotNull((Object)object);
                    GraphQLAppliedDirectiveArgument it$iv = graphQLAppliedDirectiveArgument;
                    boolean bl = false;
                    Object value$iv = it$iv.getValue();
                    if (value$iv instanceof Boolean) {
                        object2 = value$iv;
                    } else {
                        KClass kClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                        if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            Object object19 = value$iv;
                            if (!((object19 != null && (object19 = object19.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object19)) : (object2 = null)) instanceof Boolean)) {
                                object2 = null;
                            }
                        } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                            Object object20 = value$iv;
                            String string = object20 != null ? object20.toString() : null;
                            if (!(string instanceof Boolean)) {
                                string = null;
                            }
                            object2 = (Boolean)((Object)string);
                        } else {
                            object2 = null;
                        }
                    }
                    object = object2;
                    if (object2 != null) break block65;
                }
                object = defaultValue$iv;
                break block65;
            }
            object = defaultValue$iv;
        }
        boolean throwOnFailure = (Boolean)object;
        CompletionStage completionStage = ((CompletableFuture)this.performAuthorization(environment, permission, accessLevel, allowMetaAccess, allowPartnerAccess, resourceType).thenCompose(arg_0 -> AuthDataFetcher.wrapWithAuthDirective$lambda$3((Function1)new Function1<Unit, CompletionStage<Object>>(this, originalDataFetcher, environment){
            final /* synthetic */ AuthDataFetcher this$0;
            final /* synthetic */ DataFetcher<?> $originalDataFetcher;
            final /* synthetic */ DataFetchingEnvironment $environment;
            {
                this.this$0 = $receiver;
                this.$originalDataFetcher = $originalDataFetcher;
                this.$environment = $environment;
                super(1);
            }

            public final CompletionStage<Object> invoke(Unit it) {
                return AuthDataFetcher.access$wrapResult(this.this$0, this.$originalDataFetcher.get(this.$environment));
            }
        }, arg_0))).exceptionally(arg_0 -> AuthDataFetcher.wrapWithAuthDirective$lambda$4(this, environment, throwOnFailure, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)completionStage, (String)"exceptionally(...)");
        return completionStage;
    }

    private final CompletableFuture<Unit> performAuthorization(DataFetchingEnvironment environment, String permission, String accessLevel, boolean allowMetaAccess, boolean allowPartnerAccess, String resourceType) {
        return FutureKt.asCompletableFuture((Deferred)BuildersKt.async$default((CoroutineScope)this.scopes.newScope("AuthDataFetcher"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, environment, permission, accessLevel, allowMetaAccess, allowPartnerAccess, resourceType, null){
            int label;
            final /* synthetic */ AuthDataFetcher this$0;
            final /* synthetic */ DataFetchingEnvironment $environment;
            final /* synthetic */ String $permission;
            final /* synthetic */ String $accessLevel;
            final /* synthetic */ boolean $allowMetaAccess;
            final /* synthetic */ boolean $allowPartnerAccess;
            final /* synthetic */ String $resourceType;
            {
                this.this$0 = $receiver;
                this.$environment = $environment;
                this.$permission = $permission;
                this.$accessLevel = $accessLevel;
                this.$allowMetaAccess = $allowMetaAccess;
                this.$allowPartnerAccess = $allowPartnerAccess;
                this.$resourceType = $resourceType;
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
                        Object object3 = AuthDataFetcher.access$getAuthorizationHandler$p(this.this$0).checkAuthorization(this.$environment, this.$permission, this.$accessLevel, this.$allowMetaAccess, this.$allowPartnerAccess, this.$resourceType, (Continuation<? super Unit>)((Continuation)this));
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null));
    }

    private final CompletionStage<Object> wrapResult(Object result) {
        CompletionStage completionStage;
        if (result instanceof CompletionStage) {
            Intrinsics.checkNotNull((Object)result, (String)"null cannot be cast to non-null type java.util.concurrent.CompletionStage<kotlin.Any?>");
            completionStage = (CompletionStage)result;
        } else {
            CompletableFuture<Object> completableFuture = CompletableFuture.completedFuture(result);
            Intrinsics.checkNotNullExpressionValue(completableFuture, (String)"completedFuture(...)");
            completionStage = completableFuture;
        }
        return completionStage;
    }

    private final /* synthetic */ <T> T getDirectiveArg(GraphQLAppliedDirective directive, String argName, T defaultValue) {
        Object object;
        block10: {
            block8: {
                block9: {
                    Object object2;
                    boolean $i$f$getDirectiveArg = false;
                    if (directive == null) break block8;
                    object = directive.getArgument(argName);
                    if (object == null) break block9;
                    GraphQLAppliedDirectiveArgument it = (GraphQLAppliedDirectiveArgument)object;
                    boolean bl = false;
                    Object value = it.getValue();
                    Intrinsics.reifiedOperationMarker((int)3, (String)"T");
                    if (value instanceof Object) {
                        object2 = value;
                    } else {
                        Intrinsics.reifiedOperationMarker((int)4, (String)"T");
                        KClass kClass = Reflection.getOrCreateKotlinClass(Object.class);
                        if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                            Object object3 = value;
                            Boolean bl2 = object3 != null && (object3 = object3.toString()) != null ? Boolean.valueOf(Boolean.parseBoolean((String)object3)) : null;
                            Intrinsics.reifiedOperationMarker((int)2, (String)"T");
                            object2 = bl2;
                        } else if (Intrinsics.areEqual((Object)kClass, (Object)Reflection.getOrCreateKotlinClass(String.class))) {
                            Object object4 = value;
                            String string = object4 != null ? object4.toString() : null;
                            Intrinsics.reifiedOperationMarker((int)2, (String)"T");
                            object2 = string;
                        } else {
                            object2 = null;
                        }
                    }
                    object = object2;
                    if (object2 != null) break block10;
                }
                object = defaultValue;
                break block10;
            }
            object = defaultValue;
        }
        return object;
    }

    private final String getDirectiveArgNullable(GraphQLAppliedDirective directive, String argName) {
        String string;
        if (directive != null) {
            GraphQLAppliedDirectiveArgument graphQLAppliedDirectiveArgument = directive.getArgument(argName);
            if (graphQLAppliedDirectiveArgument != null) {
                GraphQLAppliedDirectiveArgument it = graphQLAppliedDirectiveArgument;
                boolean bl = false;
                Object value = it.getValue();
                if (value instanceof String) {
                    string = (String)value;
                } else {
                    Object object = value;
                    string = object != null ? object.toString() : null;
                }
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        return string;
    }

    private static final CompletionStage wrap$lambda$1(AuthDataFetcher this$0, DataFetcher $originalDataFetcher, DataFetchingEnvironment environment) {
        Object v1;
        block1: {
            GraphQLFieldDefinition fieldDefinition = environment.getFieldDefinition();
            List list = fieldDefinition.getAppliedDirectives();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getAppliedDirectives(...)");
            Iterable iterable = list;
            for (Object t : iterable) {
                GraphQLAppliedDirective it = (GraphQLAppliedDirective)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)"Auth")) continue;
                v1 = t;
                break block1;
            }
            v1 = null;
        }
        GraphQLAppliedDirective authDirective = v1;
        Intrinsics.checkNotNull((Object)environment);
        return this$0.wrapWithAuthDirective($originalDataFetcher, environment, authDirective);
    }

    private static final CompletionStage wrapWithParentDirective$lambda$2(AuthDataFetcher this$0, DataFetcher $originalDataFetcher, GraphQLAppliedDirective $parentDirective, DataFetchingEnvironment environment) {
        Intrinsics.checkNotNull((Object)environment);
        return this$0.wrapWithAuthDirective($originalDataFetcher, environment, $parentDirective);
    }

    private static final CompletionStage wrapWithAuthDirective$lambda$3(Function1 $tmp0, Object p0) {
        return (CompletionStage)$tmp0.invoke(p0);
    }

    private static final Object wrapWithAuthDirective$lambda$4(AuthDataFetcher this$0, DataFetchingEnvironment $environment, boolean $throwOnFailure, Throwable authException) {
        AuthErrorHandler authErrorHandler = this$0.errorHandler;
        Intrinsics.checkNotNull((Object)authException, (String)"null cannot be cast to non-null type java.lang.Exception{ kotlin.TypeAliasesKt.Exception }");
        return authErrorHandler.handleAuthFailure($environment, (Exception)authException, $throwOnFailure);
    }

    public static final /* synthetic */ CompletionStage access$wrapResult(AuthDataFetcher $this, Object result) {
        return $this.wrapResult(result);
    }

    public static final /* synthetic */ AuthorizationHandler access$getAuthorizationHandler$p(AuthDataFetcher $this) {
        return $this.authorizationHandler;
    }
}

