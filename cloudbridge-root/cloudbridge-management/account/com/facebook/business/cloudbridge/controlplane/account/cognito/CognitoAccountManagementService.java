/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EdgeDTO
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyAsync
 *  com.facebook.business.cloudbridge.commons.coroutine.LazyAsyncKt
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.datamodels.user.User
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.PropertyReference1
 *  kotlin.jvm.internal.PropertyReference1Impl
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KProperty
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.core.util.PaginatorUtils
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminAddUserToGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminAddUserToGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminCreateUserRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminCreateUserRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminDeleteUserRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminDeleteUserRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminGetUserRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminGetUserRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminRemoveUserFromGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminRemoveUserFromGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminSetUserPasswordRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminSetUserPasswordRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AttributeType
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AuthFlowType
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.CognitoIdentityProviderException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.CreateGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.CreateGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.DeleteGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.DeleteGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.GetGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.GetGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.GroupExistsException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersInGroupRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersInGroupRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersResponse
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.MessageActionType
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.NotAuthorizedException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.ResourceNotFoundException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.UserNotFoundException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.UserStatusType
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.UserType
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.coroutine.LazyAsync;
import com.facebook.business.cloudbridge.commons.coroutine.LazyAsyncKt;
import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountConfig;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.UserAttributes;
import com.facebook.business.cloudbridge.controlplane.account.role.NoSuchRoleException;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.vertx.core.json.JsonObject;
import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.core.util.PaginatorUtils;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminAddUserToGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminCreateUserRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminDeleteUserRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminGetUserRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminRemoveUserFromGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminSetUserPasswordRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AttributeType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AuthFlowType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.CognitoIdentityProviderException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.CreateGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.DeleteGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.GetGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.GroupExistsException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersInGroupRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.ListUsersResponse;
import software.amazon.awssdk.services.cognitoidentityprovider.model.MessageActionType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.NotAuthorizedException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.ResourceNotFoundException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.UserNotFoundException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.UserStatusType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.UserType;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\"J\u001e\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\"J\u0016\u0010(\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020 2\u0006\u0010!\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u0010+\u001a\u00020 2\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010,\u001a\u00020 2\u0006\u0010-\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u000200H\u0096@\u00a2\u0006\u0002\u00101J\u0016\u00102\u001a\u00020\r2\u0006\u0010-\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u00103\u001a\u00020 2\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u00104\u001a\u00020 2\u0006\u00105\u001a\u000206H\u0086@\u00a2\u0006\u0002\u00107J\u0016\u00108\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u001e\u00109\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\"J\u0010\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0002J4\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0?0\u00172\u0006\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010\r2\u0006\u0010C\u001a\u00020DH\u0096@\u00a2\u0006\u0002\u0010EJ\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020=0\u00172\u0006\u0010!\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010)J$\u0010G\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\r2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0096@\u00a2\u0006\u0002\u0010IJ\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u0010L\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010M\u001a\u00020;2\u0006\u0010\u001b\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020;0\u00172\u0006\u0010&\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010O\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020P0\u0017H\u0002J\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020;0\u00172\u0006\u0010$\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J\u0016\u0010R\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010)J$\u0010S\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u0017H\u0096@\u00a2\u0006\u0002\u0010IJ\u001e\u0010T\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010\"J\u001e\u0010U\u001a\u00020 2\u0006\u0010&\u001a\u00020\r2\u0006\u0010V\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\"J\u001e\u0010W\u001a\b\u0012\u0004\u0012\u00020@0\u0017*\b\u0012\u0004\u0012\u00020=0\u0017H\u0082@\u00a2\u0006\u0002\u0010XR!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR \u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Z"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAccountManagementService;", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "cognitoClient", "Lsoftware/amazon/awssdk/services/cognitoidentityprovider/CognitoIdentityProviderClient;", "cognitoCredentialsManager", "Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager;", "userDbDao", "Lcom/facebook/business/cloudbridge/dao/user/UserDbDao;", "userAuthAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;", "(Lsoftware/amazon/awssdk/services/cognitoidentityprovider/CognitoIdentityProviderClient;Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager;Lcom/facebook/business/cloudbridge/dao/user/UserDbDao;Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;)V", "appClientId", "Lkotlinx/coroutines/Deferred;", "", "getAppClientId", "()Lkotlinx/coroutines/Deferred;", "appClientId$delegate", "Lcom/facebook/business/cloudbridge/commons/coroutine/LazyAsync;", "userPoolId", "getUserPoolId", "userPoolId$delegate", "userRolesCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "addAttributesToUser", "", "userId", "attributes", "Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addUserToGroup", "", "groupName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachRoleToUser", "roleName", "checkAccountPassword", "userName", "userPassword", "checkIfGroupExists", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGroup", "createRole", "createUser", "email", "createUserFromAuthBackup", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUserHelper", "deleteRole", "deleteTenantGroup", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUser", "detachRoleToUser", "getAccountConfig", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;", "user", "Lsoftware/amazon/awssdk/services/cognitoidentityprovider/model/UserType;", "getAllAccounts", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "filterText", "exclusiveCursor", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllUsersForGroup", "getAttributesForUser", "attributeFilterList", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDirectlyAppliedRolesForUser", "getDirectlyAppliedRolesForUserImpl", "getRoleByName", "getUserById", "getUserByUserName", "getUserEmailFromCognitoAttributes", "Lsoftware/amazon/awssdk/services/cognitoidentityprovider/model/AttributeType;", "getUsersForRole", "invalidateCacheForUser", "removeAttributesFromUser", "removeUserFromGroup", "updateAccountPassword", "newPassword", "toUserList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCognitoAccountManagementService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CognitoAccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAccountManagementService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,496:1\n1#2:497\n756#3,10:498\n1628#3,3:508\n1628#3,3:511\n1863#3,2:514\n774#3:516\n865#3,2:517\n1557#3:519\n1628#3,3:520\n774#3:523\n865#3,2:524\n1755#3,3:526\n1557#3:543\n1628#3,3:544\n487#4,7:529\n487#4,7:536\n*S KotlinDebug\n*F\n+ 1 CognitoAccountManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAccountManagementService\n*L\n123#1:498,10\n125#1:508,3\n134#1:511,3\n279#1:514,2\n299#1:516\n299#1:517,2\n300#1:519\n300#1:520,3\n316#1:523\n316#1:524,2\n319#1:526,3\n413#1:543\n413#1:544,3\n369#1:529,7\n389#1:536,7\n*E\n"})
public final class CognitoAccountManagementService
implements AccountManagementService {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final CognitoIdentityProviderClient cognitoClient;
    @NotNull
    private final CognitoCredentialsManager cognitoCredentialsManager;
    @NotNull
    private final UserDbDao userDbDao;
    @NotNull
    private final UserAuthAccessPatterns userAuthAccessPatterns;
    @NotNull
    private final LazyAsync userPoolId$delegate;
    @NotNull
    private final LazyAsync appClientId$delegate;
    @NotNull
    private final AsyncLoadingCache<String, List<Role>> userRolesCache;
    @NotNull
    private static final String PARTNER_USERS_GROUP_NAME = "agency";
    private static final int COGNITO_MAX_PAGE_SIZE = 60;
    private static final long MAX_CACHE_SIZE = 20000L;
    @NotNull
    private static final Duration CACHE_EXPIRE_DURATION;
    @NotNull
    private static final Duration CACHE_REFRESH_DURATION;
    @NotNull
    private static final KLogger logger;

    @Inject
    public CognitoAccountManagementService(@NotNull CognitoIdentityProviderClient cognitoClient, @NotNull CognitoCredentialsManager cognitoCredentialsManager, @NotNull UserDbDao userDbDao, @NotNull UserAuthAccessPatterns userAuthAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)cognitoClient, (String)"cognitoClient");
        Intrinsics.checkNotNullParameter((Object)cognitoCredentialsManager, (String)"cognitoCredentialsManager");
        Intrinsics.checkNotNullParameter((Object)userDbDao, (String)"userDbDao");
        Intrinsics.checkNotNullParameter((Object)userAuthAccessPatterns, (String)"userAuthAccessPatterns");
        this.cognitoClient = cognitoClient;
        this.cognitoCredentialsManager = cognitoCredentialsManager;
        this.userDbDao = userDbDao;
        this.userAuthAccessPatterns = userAuthAccessPatterns;
        this.userPoolId$delegate = LazyAsyncKt.lazyAsync((Function1)((Function1)new Function1<Continuation<? super String>, Object>(this, null){
            int label;
            final /* synthetic */ CognitoAccountManagementService this$0;
            {
                this.this$0 = $receiver;
                super(1, $completion);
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
                        Object object3 = CognitoAccountManagementService.access$getCognitoCredentialsManager$p(this.this$0).getUserPoolId((Continuation<? super String>)((Continuation)this));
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

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super String> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
        this.appClientId$delegate = LazyAsyncKt.lazyAsync((Function1)((Function1)new Function1<Continuation<? super String>, Object>(this, null){
            int label;
            final /* synthetic */ CognitoAccountManagementService this$0;
            {
                this.this$0 = $receiver;
                super(1, $completion);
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
                        Object object3 = CognitoAccountManagementService.access$getCognitoCredentialsManager$p(this.this$0).getAdminAppClientId((Continuation<? super String>)((Continuation)this));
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

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super String> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
        Caffeine caffeine = Caffeine.newBuilder().maximumSize(20000L).expireAfterWrite(CACHE_EXPIRE_DURATION).refreshAfterWrite(CACHE_REFRESH_DURATION);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"refreshAfterWrite(...)");
        this.userRolesCache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ CognitoAccountManagementService this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String userId, Continuation<? super List<? extends Role>> $completion) {
                return CognitoAccountManagementService.access$getDirectlyAppliedRolesForUserImpl(this.this$0, userId, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    private final Deferred<String> getUserPoolId() {
        return this.userPoolId$delegate.getValue((Object)this, $$delegatedProperties[0]);
    }

    private final Deferred<String> getAppClientId() {
        return this.appClientId$delegate.getValue((Object)this, $$delegatedProperties[1]);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object getAllAccounts(@NotNull String var1_1, @Nullable String var2_2, int var3_3, @NotNull Continuation<? super List<EdgeDTO<User>>> $completion) {
        if (!($completion instanceof getAllAccounts.1)) ** GOTO lbl-1000
        var24_5 = $completion;
        if ((var24_5.label & -2147483648) != 0) {
            var24_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllAccounts(null, null, 0, (Continuation<? super List<EdgeDTO<User>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                usersRequestBuilder = new Ref.ObjectRef();
                var21_9 = ListUsersRequest.builder();
                var20_10 = usersRequestBuilder;
                $continuation.L$0 = this;
                $continuation.L$1 = filterText;
                $continuation.L$2 = exclusiveCursor;
                $continuation.L$3 = usersRequestBuilder;
                $continuation.L$4 = var20_10;
                $continuation.L$5 = var21_9;
                $continuation.I$0 = limit;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var25_7) {
                    return var25_7;
                }
                ** GOTO lbl37
            }
            case 1: {
                limit = $continuation.I$0;
                var21_9 = (ListUsersRequest.Builder)$continuation.L$5;
                var20_10 = (Ref.ObjectRef)$continuation.L$4;
                usersRequestBuilder = (Ref.ObjectRef)$continuation.L$3;
                exclusiveCursor = (String)$continuation.L$2;
                filterText = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                var22_11 = v0;
                var20_10.element = var21_9.userPoolId((String)var22_11).limit(Boxing.boxInt((int)limit));
                if (((CharSequence)filterText).length() > 0) {
                    emailPrefixFilter = "email ^= \"" + filterText + "\"";
                    usersRequestBuilder.element = ((ListUsersRequest.Builder)usersRequestBuilder.element).filter(emailPrefixFilter);
                }
                cognitoCursor = new Ref.ObjectRef();
                userIdCursor = new Ref.ObjectRef();
                if (exclusiveCursor != null) {
                    var8_14 = this;
                    var20_10 = usersRequestBuilder;
                    try {
                        $i$a$-runCatching-CognitoAccountManagementService$getAllAccounts$2 = false;
                        cursorObj = new JsonObject(exclusiveCursor);
                        cognitoCursor.element = cursorObj.getString("cognitoCursor");
                        userIdCursor.element = cursorObj.getString("userId");
                        var9_19 = Result.constructor-impl((Object)((ListUsersRequest.Builder)usersRequestBuilder.element).paginationToken((String)cognitoCursor.element));
                    }
                    catch (Throwable $i$a$-runCatching-CognitoAccountManagementService$getAllAccounts$2) {
                        var9_19 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CognitoAccountManagementService$getAllAccounts$2));
                    }
                    var8_14 = var9_19;
                    if (Result.exceptionOrNull-impl((Object)var8_14) != null) {
                        $i$a$-getOrElse-CognitoAccountManagementService$getAllAccounts$3 = false;
                        throw new IllegalArgumentException("Invalid cursor format");
                    }
                    var20_10.element = var8_14;
                }
                response = this.cognitoClient.listUsers((ListUsersRequest)((ListUsersRequest.Builder)usersRequestBuilder.element).build());
                userEdgeList = new ArrayList<E>();
                v1 = response.users();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"users(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = usersRequestBuilder;
                $continuation.L$2 = cognitoCursor;
                $continuation.L$3 = userIdCursor;
                $continuation.L$4 = response;
                $continuation.L$5 = userEdgeList;
                $continuation.I$0 = limit;
                $continuation.label = 2;
                v2 = this.toUserList(v1, (Continuation<? super List<User>>)$continuation);
                if (v2 == var25_7) {
                    return var25_7;
                }
                ** GOTO lbl91
            }
            case 2: {
                limit = $continuation.I$0;
                userEdgeList = (List)$continuation.L$5;
                response = (ListUsersResponse)$continuation.L$4;
                userIdCursor = (Ref.ObjectRef)$continuation.L$3;
                cognitoCursor = (Ref.ObjectRef)$continuation.L$2;
                usersRequestBuilder = (Ref.ObjectRef)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl91:
                // 2 sources

                page = (List)v2;
                if (userIdCursor.element != null) {
                    $this$dropWhile$iv = page;
                    $i$f$dropWhile = false;
                    yielding$iv = false;
                    list$iv = new ArrayList<T>();
                    for (T item$iv : $this$dropWhile$iv) {
                        if (yielding$iv) {
                            list$iv.add(item$iv);
                            continue;
                        }
                        it = (User)item$iv;
                        $i$a$-dropWhile-CognitoAccountManagementService$getAllAccounts$4 = false;
                        if (Intrinsics.areEqual((Object)it.getId(), (Object)userIdCursor.element) == false) continue;
                        list$iv.add(item$iv);
                        yielding$iv = true;
                    }
                    page = CollectionsKt.drop((Iterable)list$iv, (int)1);
                }
                $this$mapTo$iv = page;
                $i$f$mapTo = false;
                for (T item$iv : $this$mapTo$iv) {
                    var15_25 = (User)item$iv /* !! */ ;
                    var20_10 = userEdgeList;
                    $i$a$-mapTo-CognitoAccountManagementService$getAllAccounts$5 = false;
                    v3 = new JsonObject().put("cognitoCursor", cognitoCursor.element).put("userId", (Object)it.getId()).encode();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"encode(...)");
                    var20_10.add(new EdgeDTO((Object)it, v3));
                }
                (Collection)userEdgeList;
                paginationToken = new Ref.ObjectRef();
                paginationToken.element = response.paginationToken();
                if (page.size() >= limit || !PaginatorUtils.isOutputTokenAvailable((Object)paginationToken.element)) ** GOTO lbl162
                nextPageResponse = this.cognitoClient.listUsers((ListUsersRequest)((ListUsersRequest.Builder)usersRequestBuilder.element).paginationToken((String)paginationToken.element).build());
                item$iv /* !! */  = nextPageResponse.users();
                Intrinsics.checkNotNullExpressionValue(item$iv /* !! */ , (String)"users(...)");
                $continuation.L$0 = userEdgeList;
                $continuation.L$1 = paginationToken;
                $continuation.L$2 = nextPageResponse;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v4 = this.toUserList((List<UserType>)item$iv /* !! */ , (Continuation<? super List<User>>)$continuation);
                if (v4 == var25_7) {
                    return var25_7;
                }
                ** GOTO lbl146
            }
            case 3: {
                nextPageResponse = (ListUsersResponse)$continuation.L$2;
                paginationToken = (Ref.ObjectRef)$continuation.L$1;
                userEdgeList = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl146:
                // 2 sources

                nextPage = (List)v4;
                $this$mapTo$iv = nextPage;
                $i$f$mapTo = false;
                for (T item$iv : $this$mapTo$iv) {
                    $i$a$-dropWhile-CognitoAccountManagementService$getAllAccounts$4 = (User)item$iv;
                    var20_10 = userEdgeList;
                    $i$a$-mapTo-CognitoAccountManagementService$getAllAccounts$6 = false;
                    v5 = new JsonObject().put("cognitoCursor", paginationToken.element).put("userId", (Object)it.getId()).encode();
                    Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"encode(...)");
                    var20_10.add(new EdgeDTO((Object)it, v5));
                }
                (Collection)userEdgeList;
                paginationToken.element = nextPageResponse.paginationToken();
lbl162:
                // 2 sources

                return userEdgeList;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object toUserList(List<UserType> $this$toUserList, Continuation<? super List<User>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends User>>, Object>($this$toUserList, this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<UserType> $this_toUserList;
            final /* synthetic */ CognitoAccountManagementService this$0;
            {
                this.$this_toUserList = $receiver;
                this.this$0 = $receiver2;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        var3_4 = this.$this_toUserList;
                        var4_5 = this.this$0;
                        $i$f$map = false;
                        var6_8 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var11_13 = (UserType)item$iv$iv;
                            var13_15 = destination$iv$iv;
                            $i$a$-map-CognitoAccountManagementService$toUserList$2$1 = false;
                            var13_15.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super User>, Object>(var4_5, (UserType)user, null){
                                Object L$0;
                                int label;
                                final /* synthetic */ CognitoAccountManagementService this$0;
                                final /* synthetic */ UserType $user;
                                {
                                    this.this$0 = $receiver;
                                    this.$user = $user;
                                    super(2, $completion);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object var1_1) {
                                    var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)var1_1);
                                            account = CognitoAccountManagementService.access$getAccountConfig(this.this$0, this.$user);
                                            this.L$0 = account;
                                            this.label = 1;
                                            v0 = this.this$0.getDirectlyAppliedRolesForUser(account.getAccountId(), (Continuation<? super List<? extends Role>>)((Continuation)this));
                                            if (v0 == var4_2) {
                                                return var4_2;
                                            }
                                            ** GOTO lbl16
                                        }
                                        case 1: {
                                            account = (AccountConfig)this.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = $result;
lbl16:
                                            // 2 sources

                                            roles = (List)v0;
                                            return new User(account.getAccountId(), account.getUsername(), account.getStatus(), roles, account.getTemporarilyLocked());
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super User> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        this.label = 1;
                        v0 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
                        if (v0 == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        $this$sortedBy$iv = (Iterable)v0;
                        $i$f$sortedBy = false;
                        return CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(){

                            public final int compare(T a, T b) {
                                User it = (User)a;
                                boolean bl = false;
                                Comparable comparable = (Comparable)((Object)it.getId());
                                it = (User)b;
                                Comparable comparable2 = comparable;
                                bl = false;
                                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)((Comparable)((Object)it.getId())));
                            }
                        });
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super List<User>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object checkAccountPassword(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkAccountPassword.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkAccountPassword(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = new Pair[]{TuplesKt.to((Object)"USERNAME", (Object)userName), TuplesKt.to((Object)"PASSWORD", (Object)userPassword)};
                authParams = MapsKt.mapOf((Pair[])var5_7);
                var8_9 = AdminInitiateAuthRequest.builder();
                $continuation.L$0 = this;
                $continuation.L$1 = userName;
                $continuation.L$2 = authParams;
                $continuation.L$3 = var8_9;
                $continuation.label = 1;
                v0 = this.getAppClientId().await((Continuation)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl31
            }
            case 1: {
                var8_9 = (AdminInitiateAuthRequest.Builder)$continuation.L$3;
                authParams = (Map)$continuation.L$2;
                userName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                var8_9 = var8_9.clientId((String)v0);
                $continuation.L$0 = this;
                $continuation.L$1 = userName;
                $continuation.L$2 = authParams;
                $continuation.L$3 = var8_9;
                $continuation.label = 2;
                v1 = this.getUserPoolId().await((Continuation)$continuation);
                if (v1 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl48
            }
            case 2: {
                var8_9 = (AdminInitiateAuthRequest.Builder)$continuation.L$3;
                authParams = (Map)$continuation.L$2;
                userName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                authRequest = (AdminInitiateAuthRequest)var8_9.userPoolId((String)v1).authParameters(authParams).authFlow(AuthFlowType.ADMIN_USER_PASSWORD_AUTH).build();
                try {
                    this.cognitoClient.adminInitiateAuth(authRequest);
                    var6_10 = true;
                }
                catch (NotAuthorizedException var7_11) {
                    var6_10 = false;
                }
                catch (UserNotFoundException var7_12) {
                    throw new ElementNotFoundException("Unable to find the user: " + userName);
                }
                return Boxing.boxBoolean((boolean)(var6_10 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object updateAccountPassword(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateAccountPassword.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateAccountPassword(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = AdminSetUserPasswordRequest.builder().username(userName).password((String)newPassword).permanent(Boxing.boxBoolean((boolean)true));
                $continuation.L$0 = this;
                $continuation.L$1 = userName;
                $continuation.L$2 = var5_7;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                var5_7 = (AdminSetUserPasswordRequest.Builder)$continuation.L$2;
                userName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                setPasswordRequest = (AdminSetUserPasswordRequest)var5_7.userPoolId((String)v0).build();
                this.cognitoClient.adminSetUserPassword(setPasswordRequest);
                CognitoAccountManagementService.logger.debug((Function0)new Function0<Object>(userName){
                    final /* synthetic */ String $userName;
                    {
                        this.$userName = $userName;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Updated password for user: " + this.$userName;
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getUserByUserName(@NotNull String var1_1, @NotNull Continuation<? super List<AccountConfig>> $completion) {
        if (!($completion instanceof getUserByUserName.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserByUserName(null, (Continuation<? super List<AccountConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_6 = AdminGetUserRequest.builder().username(userName);
                $continuation.L$0 = this;
                $continuation.L$1 = userName;
                $continuation.L$2 = var6_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                var6_6 = (AdminGetUserRequest.Builder)$continuation.L$2;
                userName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                userRequest = (AdminGetUserRequest)var6_6.userPoolId((String)v0).build();
                try {
                    user = this.cognitoClient.adminGetUser(userRequest);
                    v1 = user.username();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"username(...)");
                    var5_10 = user.userAttributes();
                    Intrinsics.checkNotNullExpressionValue((Object)var5_10, (String)"userAttributes(...)");
                    return CollectionsKt.listOf((Object)new AccountConfig(v1, this.getUserEmailFromCognitoAttributes(var5_10), user.userStatus() == UserStatusType.CONFIRMED ? UserStatus.ACTIVATED : UserStatus.PENDING, false, 8, null));
                }
                catch (CognitoIdentityProviderException e) {
                    msg = "Unable to find the user: " + userName;
                    CognitoAccountManagementService.logger.debug((Function0)new Function0<Object>(e){
                        final /* synthetic */ CognitoIdentityProviderException $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$e.awsErrorDetails().errorMessage();
                        }
                    });
                    throw new ElementNotFoundException(msg);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getUserById(@NotNull String var1_1, @NotNull Continuation<? super AccountConfig> $completion) {
        if (!($completion instanceof getUserById.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserById(null, (Continuation<? super AccountConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getUserByUserName((String)userId, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return CollectionsKt.first((List)((List)v0));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object createRole(@NotNull String roleName, @NotNull Continuation<? super Unit> $completion) {
        Role role = Role.Companion.convert(new Role(roleName));
        if (role instanceof AgencyRole) {
            Object object = this.createGroup(PARTNER_USERS_GROUP_NAME, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        if (role instanceof AdvertiserRole) {
            Object object = this.createGroup(((AdvertiserRole)role).getTenantId().getId(), $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getRoleByName(@NotNull String var1_1, @NotNull Continuation<? super Role> $completion) {
        if (!($completion instanceof getRoleByName.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getRoleByName(null, (Continuation<? super Role>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                role = Role.Companion.convert(new Role(roleName));
                if (!(role instanceof AgencyRole)) break;
                $continuation.L$0 = roleName;
                $continuation.L$1 = role;
                $continuation.label = 1;
                v0 = this.checkIfGroupExists("agency", (Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                role = (Role)$continuation.L$1;
                roleName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    return role;
                }
                ** GOTO lbl44
            }
        }
        if (!(role instanceof AdvertiserRole)) ** GOTO lbl44
        $continuation.L$0 = roleName;
        $continuation.L$1 = role;
        $continuation.label = 2;
        v1 = this.checkIfGroupExists(((AdvertiserRole)role).getTenantId().getId(), (Continuation<? super Boolean>)$continuation);
        if (v1 == var6_5) {
            return var6_5;
        }
        ** GOTO lbl42
        {
            case 2: {
                role = (Role)$continuation.L$1;
                roleName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if (((Boolean)v1).booleanValue()) {
                    return role;
                }
lbl44:
                // 4 sources

                throw new NoSuchRoleException("Could not find role: " + roleName);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object attachRoleToUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[SWITCH], 7[CASE]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteRole(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteRole.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteRole(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.getUsersForRole(roleName, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                usersForRole = (List)v0;
                $this$forEach$iv = usersForRole;
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl28:
                // 3 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    user = (AccountConfig)element$iv;
                    $i$a$-forEach-CognitoAccountManagementService$deleteRole$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleName;
                    $continuation.L$2 = var6_9;
                    $continuation.label = 2;
                    v1 = this.detachRoleToUser(user.getAccountId(), roleName, (Continuation<? super Unit>)$continuation);
                    if (v1 != var12_5) continue;
                    return var12_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-CognitoAccountManagementService$deleteRole$2 = false;
                var6_9 = (Iterator<T>)$continuation.L$2;
                roleName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl28
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object invalidateCacheForUser(@NotNull String userId, @NotNull Continuation<? super Unit> $completion) {
        this.userRolesCache.synchronous().invalidate((Object)userId);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    @Nullable
    public Object getUsersForRole(@NotNull String var1_1, @NotNull Continuation<? super List<AccountConfig>> $completion) {
        if (!($completion instanceof getUsersForRole.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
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
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUsersForRole(null, (Continuation<? super List<AccountConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                role = Role.Companion.convert(new Role(roleName));
                if (!(role instanceof AgencyRole)) ** GOTO lbl28
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 1;
                v0 = this.getAllUsersForGroup("agency", (Continuation<? super List<UserType>>)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                roleName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (List)v0;
                ** GOTO lbl51
            }
lbl28:
            // 1 sources

            if (!(role instanceof AdvertiserRole)) {
                throw new NoSuchRoleException("Could not find role: " + roleName);
            }
            try {
                $continuation.L$0 = this;
                $continuation.L$1 = roleName;
                $continuation.label = 2;
                v2 = this.getAllUsersForGroup(((AdvertiserRole)role).getTenantId().getId(), (Continuation<? super List<UserType>>)$continuation);
            }
            catch (ResourceNotFoundException var6_9) {
                throw new NoSuchRoleException("Could not find role: " + roleName);
            }
            v3 = v2;
            if (v2 == var17_5) {
                return var17_5;
            }
            ** GOTO lbl49
            case 2: {
                roleName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl49:
                    // 2 sources

                    var5_7 = (List)v3;
                }
                v1 = var5_7;
lbl51:
                // 2 sources

                usersInGroup = v1;
                $this$filter$iv = usersInGroup;
                $i$f$filter = false;
                var6_10 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                var9_14 = $this$filterTo$iv$iv.iterator();
lbl58:
                // 3 sources

                while (var9_14.hasNext()) {
                    element$iv$iv = var9_14.next();
                    it = (UserType)element$iv$iv;
                    $i$a$-filter-CognitoAccountManagementService$getUsersForRole$2 = false;
                    var13_18 = it.username();
                    Intrinsics.checkNotNullExpressionValue((Object)var13_18, (String)"username(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = roleName;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var9_14;
                    $continuation.L$4 = element$iv$iv;
                    $continuation.label = 3;
                    v4 = this.userDbDao.getById((Serializable)var13_18, (Continuation)$continuation);
                    if (v4 == var17_5) {
                        return var17_5;
                    }
                    ** GOTO lbl86
                }
                break;
            }
            case 3: {
                $i$f$filter = false;
                $i$f$filterTo = false;
                $i$a$-filter-CognitoAccountManagementService$getUsersForRole$2 = false;
                element$iv$iv = $continuation.L$4;
                var9_14 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                roleName = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl86:
                // 2 sources

                if (!((v5 = (com.facebook.business.cloudbridge.datamodels.user.User)v4) != null && (v5 = v5.getRoles()) != null ? v5.contains(roleName) : false)) ** GOTO lbl58
                destination$iv$iv.add(element$iv$iv);
                ** GOTO lbl58
            }
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        var9_14 = $this$mapTo$iv$iv.iterator();
        while (true) {
            if (!var9_14.hasNext()) {
                return (List)destination$iv$iv;
            }
            item$iv$iv = var9_14.next();
            it = (UserType)item$iv$iv;
            var14_19 = destination$iv$iv;
            $i$a$-map-CognitoAccountManagementService$getUsersForRole$3 = false;
            var14_19.add(this.getAccountConfig(it));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDirectlyAppliedRolesForUser(@NotNull String var1_1, @NotNull Continuation<? super List<? extends Role>> $completion) {
        if (!($completion instanceof getDirectlyAppliedRolesForUser.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDirectlyAppliedRolesForUser(null, (Continuation<? super List<? extends Role>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this.userRolesCache.get((Object)userId);
                Intrinsics.checkNotNullExpressionValue((Object)var3_6, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var3_6, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"await(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object detachRoleToUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof detachRoleToUser.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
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
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.detachRoleToUser(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                role = Role.Companion.convert(new Role(roleName));
                if (role instanceof AgencyRole) {
                    v0 = "agency";
                } else if (role instanceof AdvertiserRole) {
                    v0 = ((AdvertiserRole)role).getTenantId().getId();
                } else {
                    throw new NoSuchRoleException("Could not find role: " + roleName);
                }
                groupName = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleName;
                $continuation.L$3 = groupName;
                $continuation.label = 1;
                v1 = this.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                if (v1 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl37
            }
            case 1: {
                groupName = (String)$continuation.L$3;
                roleName = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                if ((v2 = (com.facebook.business.cloudbridge.datamodels.user.User)v1) == null) {
                    v2 = new com.facebook.business.cloudbridge.datamodels.user.User(userId, CollectionsKt.emptyList());
                }
                user = v2;
                v3 = user.getRoles();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getRoles(...)");
                $this$filter$iv = v3;
                $i$f$filter = false;
                var9_12 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-CognitoAccountManagementService$detachRoleToUser$newRoles$1 = false;
                    if (!(Intrinsics.areEqual((Object)it, (Object)roleName) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                newRoles = (List)destination$iv$iv;
                $this$any$iv = newRoles;
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl60
                v4 = false;
                ** GOTO lbl68
lbl60:
                // 2 sources

                for (E element$iv : $this$any$iv) {
                    it = (String)element$iv;
                    $i$a$-any-CognitoAccountManagementService$detachRoleToUser$2 = false;
                    Intrinsics.checkNotNull((Object)it);
                    if (!StringsKt.contains$default((CharSequence)it, (CharSequence)groupName, (boolean)false, (int)2, null)) continue;
                    v4 = true;
                    ** GOTO lbl68
                }
                v4 = false;
lbl68:
                // 3 sources

                if (!v4) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = userId;
                    $continuation.L$2 = roleName;
                    $continuation.L$3 = user;
                    $continuation.L$4 = newRoles;
                    $continuation.label = 2;
                    v5 = this.removeUserFromGroup(userId, groupName, (Continuation<? super Unit>)$continuation);
                    ** if (v5 != var18_6) goto lbl80
lbl79:
                    // 1 sources

                    return var18_6;
                }
lbl80:
                // 3 sources

                ** GOTO lbl94
            }
            case 2: {
                newRoles = (List)$continuation.L$4;
                user = (com.facebook.business.cloudbridge.datamodels.user.User)$continuation.L$3;
                roleName = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
                }
                catch (ResourceNotFoundException var7_10) {
                    throw new NoSuchRoleException("Could not find role: " + roleName);
                }
lbl94:
                // 2 sources

                user.setRoles(newRoles);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v6 = this.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                if (v6 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl110
            }
            case 3: {
                userId = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl110:
                // 2 sources

                this.userRolesCache.synchronous().invalidate((Object)userId);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object createUser(@NotNull String email, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.createUserHelper(email, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createUserFromAuthBackup(@NotNull UserAuth var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createUserFromAuthBackup.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createUserFromAuthBackup(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userAuth;
                $continuation.label = 1;
                v0 = this.createUserHelper(userAuth.getEmail(), (Continuation<? super String>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                userAuth = (UserAuth)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                userId = (String)v0;
                this.userAuthAccessPatterns.store(UserAuth.copy$default((UserAuth)userAuth, (String)userId, null, (int)0, null, null, (int)0, (int)62, null));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createUserHelper(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof createUserHelper.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$createUserHelper(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = new AttributeType[]{AttributeType.builder().name("email").value((String)email).build(), AttributeType.builder().name("email_verified").value("True").build()};
                emailAttributes = CollectionsKt.listOf((Object[])var4_6);
                var6_8 = AdminCreateUserRequest.builder().username((String)email).messageAction(MessageActionType.SUPPRESS).userAttributes((Collection)emailAttributes);
                $continuation.L$0 = this;
                $continuation.L$1 = var6_8;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                var6_8 = (AdminCreateUserRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                createUserRequest = (AdminCreateUserRequest)var6_8.userPoolId((String)v0).build();
                user = this.cognitoClient.adminCreateUser(createUserRequest).user();
                $continuation.L$0 = user;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.userDbDao.saveOrUpdate((Object)new com.facebook.business.cloudbridge.datamodels.user.User(user.username(), CollectionsKt.emptyList()), (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl40
            }
            case 2: {
                user = (UserType)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                v2 = user.username();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"username(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getAttributesForUser(@NotNull String var1_1, @NotNull List<String> var2_2, @NotNull Continuation<? super UserAttributes> $completion) {
        if (!($completion instanceof getAttributesForUser.1)) ** GOTO lbl-1000
        var13_4 = $completion;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAttributesForUser(null, null, (Continuation<? super UserAttributes>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = attributeFilterList;
                $continuation.label = 1;
                v0 = this.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                if (v0 == var15_6) {
                    return var15_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                attributeFilterList = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                var5_7 = v1 != null ? v1.getAttributes() : null;
                v2 = attributeMap = var5_7 == null ? (Map)new LinkedHashMap<K, V>() : var5_7;
                if (attributeFilterList.isEmpty()) {
                    v3 = attributeMap;
                } else {
                    $this$filterKeys$iv = attributeMap;
                    $i$f$filterKeys = false;
                    result$iv = new LinkedHashMap<K, V>();
                    for (Map.Entry<K, V> entry$iv : $this$filterKeys$iv.entrySet()) {
                        it = (String)entry$iv.getKey();
                        $i$a$-filterKeys-CognitoAccountManagementService$getAttributesForUser$2 = false;
                        if (!attributeFilterList.contains(it)) continue;
                        result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                    }
                    v3 = result$iv;
                }
                var14_15 = v3;
                return new UserAttributes((Map<String, List<String>>)var14_15);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object addAttributesToUser(@NotNull String var1_1, @NotNull UserAttributes var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof addAttributesToUser.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.addAttributesToUser(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$addAttributesToUser_u24lambda_u2411 = var4_7;
                $i$a$-runCatching-CognitoAccountManagementService$addAttributesToUser$2 = false;
                $continuation.L$0 = userId;
                $continuation.L$1 = attributes;
                $continuation.L$2 = $this$addAttributesToUser_u24lambda_u2411;
                $continuation.label = 1;
                v0 = $this$addAttributesToUser_u24lambda_u2411.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                ** if (v0 != var10_6) goto lbl25
lbl24:
                // 1 sources

                return var10_6;
lbl25:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                $i$a$-runCatching-CognitoAccountManagementService$addAttributesToUser$2 = false;
                $this$addAttributesToUser_u24lambda_u2411 = (CognitoAccountManagementService)$continuation.L$2;
                attributes = (UserAttributes)$continuation.L$1;
                userId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl35:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                user.getAttributes().putAll(attributes.getMap());
                $continuation.L$0 = userId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = $this$addAttributesToUser_u24lambda_u2411.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                ** if (v1 != var10_6) goto lbl45
lbl44:
                // 1 sources

                return var10_6;
lbl45:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                $i$a$-runCatching-CognitoAccountManagementService$addAttributesToUser$2 = false;
                userId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl53:
                    // 2 sources

                    $this$addAttributesToUser_u24lambda_u2411 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)true));
                }
                catch (Throwable $i$a$-runCatching-CognitoAccountManagementService$addAttributesToUser$2) {
                    $this$addAttributesToUser_u24lambda_u2411 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CognitoAccountManagementService$addAttributesToUser$2));
                }
                var4_7 = $this$addAttributesToUser_u24lambda_u2411;
                v2 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v2 == null) {
                    v3 = var4_7;
                } else {
                    it = v2;
                    $i$a$-getOrElse-CognitoAccountManagementService$addAttributesToUser$3 = false;
                    CognitoAccountManagementService.logger.debug(it, (Function0)new Function0<Object>(userId, it){
                        final /* synthetic */ String $userId;
                        final /* synthetic */ Throwable $it;
                        {
                            this.$userId = $userId;
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to add attributes to user " + this.$userId + ": " + this.$it.getMessage();
                        }
                    });
                    v3 = Boxing.boxBoolean((boolean)false);
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object removeAttributesFromUser(@NotNull String var1_1, @NotNull List<String> var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof removeAttributesFromUser.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.removeAttributesFromUser(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$removeAttributesFromUser_u24lambda_u2414 = var4_7;
                $i$a$-runCatching-CognitoAccountManagementService$removeAttributesFromUser$2 = false;
                $continuation.L$0 = userId;
                $continuation.L$1 = attributes;
                $continuation.L$2 = $this$removeAttributesFromUser_u24lambda_u2414;
                $continuation.label = 1;
                v0 = $this$removeAttributesFromUser_u24lambda_u2414.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                ** if (v0 != var18_6) goto lbl25
lbl24:
                // 1 sources

                return var18_6;
lbl25:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                $i$a$-runCatching-CognitoAccountManagementService$removeAttributesFromUser$2 = false;
                $this$removeAttributesFromUser_u24lambda_u2414 = (CognitoAccountManagementService)$continuation.L$2;
                attributes = (List)$continuation.L$1;
                userId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl35:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                user = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                v1 = user.getAttributes();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getAttributes(...)");
                var8_12 = v1;
                var9_13 = user;
                $i$f$filterKeys = false;
                result$iv = new LinkedHashMap<K, V>();
                for (Map.Entry<K, V> entry$iv : $this$filterKeys$iv.entrySet()) {
                    it = (String)entry$iv.getKey();
                    $i$a$-filterKeys-CognitoAccountManagementService$removeAttributesFromUser$2$1 = false;
                    if (!(attributes.contains(it) == false)) continue;
                    result$iv.put(entry$iv.getKey(), entry$iv.getValue());
                }
                var9_13.setAttributes((Map)result$iv);
                $continuation.L$0 = userId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = $this$removeAttributesFromUser_u24lambda_u2414.userDbDao.saveOrUpdate((Object)user, (Continuation)$continuation);
                ** if (v2 != var18_6) goto lbl58
lbl57:
                // 1 sources

                return var18_6;
lbl58:
                // 1 sources

                ** GOTO lbl66
            }
            case 2: {
                $i$a$-runCatching-CognitoAccountManagementService$removeAttributesFromUser$2 = false;
                userId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl66:
                    // 2 sources

                    $this$removeAttributesFromUser_u24lambda_u2414 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)true));
                }
                catch (Throwable $i$a$-runCatching-CognitoAccountManagementService$removeAttributesFromUser$2) {
                    $this$removeAttributesFromUser_u24lambda_u2414 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CognitoAccountManagementService$removeAttributesFromUser$2));
                }
                var4_7 = $this$removeAttributesFromUser_u24lambda_u2414;
                v3 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v3 == null) {
                    v4 = var4_7;
                } else {
                    it = v3;
                    $i$a$-getOrElse-CognitoAccountManagementService$removeAttributesFromUser$3 = false;
                    CognitoAccountManagementService.logger.debug(it, (Function0)new Function0<Object>(userId, it){
                        final /* synthetic */ String $userId;
                        final /* synthetic */ Throwable $it;
                        {
                            this.$userId = $userId;
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to remove attributes from user " + this.$userId + ": " + this.$it.getMessage();
                        }
                    });
                    v4 = Boxing.boxBoolean((boolean)false);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object deleteUser(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteUser.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteUser(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_6 = AdminDeleteUserRequest.builder().username(userId);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = var5_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                var5_6 = (AdminDeleteUserRequest.Builder)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                deleteUserRequest = (AdminDeleteUserRequest)var5_6.userPoolId((String)v0).build();
                this.cognitoClient.adminDeleteUser(deleteUserRequest);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.userDbDao.delete((Object)new com.facebook.business.cloudbridge.datamodels.user.User(userId), (Continuation)$continuation);
                ** if (v1 != var8_5) goto lbl39
lbl38:
                // 1 sources

                return var8_5;
lbl39:
                // 1 sources

                ** GOTO lbl47
            }
            case 2: {
                userId = (String)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                $continuation.L$0 = userId;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.invalidateCacheForUser(userId, (Continuation<? super Unit>)$continuation);
                ** if (v2 != var8_5) goto lbl53
lbl52:
                // 1 sources

                return var8_5;
lbl53:
                // 1 sources

                ** GOTO lbl63
            }
            case 3: {
                userId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
                }
                catch (UserNotFoundException var4_8) {
                    throw new ElementNotFoundException("Unable to find the user " + userId);
                }
lbl63:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getDirectlyAppliedRolesForUserImpl(String var1_1, Continuation<? super List<? extends Role>> $completion) {
        if (!($completion instanceof getDirectlyAppliedRolesForUserImpl.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$getDirectlyAppliedRolesForUserImpl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.userDbDao.getById((Serializable)userId, (Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = (com.facebook.business.cloudbridge.datamodels.user.User)v0;
                v2 = v1 != null ? v1.getRoles() : null;
                if (v2 == null) {
                    v2 = CollectionsKt.emptyList();
                }
                userRoleNames = v2;
                $this$map$iv = userRoleNames;
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var11_14 = (String)item$iv$iv;
                    var13_16 = destination$iv$iv;
                    $i$a$-map-CognitoAccountManagementService$getDirectlyAppliedRolesForUserImpl$2 = false;
                    Intrinsics.checkNotNull((Object)roleName);
                    var13_16.add(new Role((String)roleName));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final AccountConfig getAccountConfig(UserType user) {
        UserStatusType userStatusType = user.userStatus();
        UserStatus status = (userStatusType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[userStatusType.ordinal()]) == 1 ? UserStatus.ACTIVATED : UserStatus.PENDING;
        String string = user.username();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"username(...)");
        List list = user.attributes();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"attributes(...)");
        return new AccountConfig(string, this.getUserEmailFromCognitoAttributes(list), status, false, 8, null);
    }

    private final String getUserEmailFromCognitoAttributes(List<AttributeType> attributes) {
        Object v0;
        block1: {
            Iterable iterable = attributes;
            for (Object t : iterable) {
                AttributeType it = (AttributeType)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.name(), (Object)"email")) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        Intrinsics.checkNotNull(v0);
        String string = ((AttributeType)v0).value();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"value(...)");
        return string;
    }

    /*
     * Unable to fully structure code
     */
    private final Object createGroup(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof createGroup.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$createGroup(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_6 = CreateGroupRequest.builder().groupName((String)groupName);
                $continuation.L$0 = this;
                $continuation.L$1 = var5_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var5_6 = (CreateGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                createGroupRequest = (CreateGroupRequest)var5_6.userPoolId((String)v0).build();
                try {
                    this.cognitoClient.createGroup(createGroupRequest);
                }
                catch (GroupExistsException var4_8) {
                    // empty catch block
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteTenantGroup(@NotNull TenantId var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteTenantGroup.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteTenantGroup(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_6 = DeleteGroupRequest.builder().groupName(tenantId.getId());
                $continuation.L$0 = this;
                $continuation.L$1 = var5_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var5_6 = (DeleteGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                deleteGroupRequest = (DeleteGroupRequest)var5_6.userPoolId((String)v0).build();
                try {
                    this.cognitoClient.deleteGroup(deleteGroupRequest);
                }
                catch (ResourceNotFoundException var4_8) {
                    // empty catch block
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkIfGroupExists(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkIfGroupExists.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$checkIfGroupExists(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_6 = GetGroupRequest.builder().groupName((String)groupName);
                $continuation.L$0 = this;
                $continuation.L$1 = var6_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var6_6 = (GetGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                getGroupRequest = (GetGroupRequest)var6_6.userPoolId((String)v0).build();
                try {
                    this.cognitoClient.getGroup(getGroupRequest);
                    var4_8 = true;
                }
                catch (ResourceNotFoundException var5_9) {
                    var4_8 = false;
                }
                return Boxing.boxBoolean((boolean)(var4_8 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object addUserToGroup(String var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof addUserToGroup.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$addUserToGroup(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = AdminAddUserToGroupRequest.builder().groupName((String)groupName).username((String)userId);
                $continuation.L$0 = this;
                $continuation.L$1 = var5_7;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                var5_7 = (AdminAddUserToGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                addUserToGroupRequest = (AdminAddUserToGroupRequest)var5_7.userPoolId((String)v0).build();
                this.cognitoClient.adminAddUserToGroup(addUserToGroupRequest);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object removeUserFromGroup(String var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeUserFromGroup.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$removeUserFromGroup(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = AdminRemoveUserFromGroupRequest.builder().groupName((String)groupName).username((String)userId);
                $continuation.L$0 = this;
                $continuation.L$1 = var5_7;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                var5_7 = (AdminRemoveUserFromGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                removeUserFromGroupRequest = (AdminRemoveUserFromGroupRequest)var5_7.userPoolId((String)v0).build();
                this.cognitoClient.adminRemoveUserFromGroup(removeUserFromGroupRequest);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAllUsersForGroup(String var1_1, Continuation<? super List<UserType>> $completion) {
        if (!($completion instanceof getAllUsersForGroup.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CognitoAccountManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CognitoAccountManagementService.access$getAllUsersForGroup(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = ListUsersInGroupRequest.builder().groupName((String)groupName);
                $continuation.L$0 = this;
                $continuation.L$1 = var4_6;
                $continuation.label = 1;
                v0 = this.getUserPoolId().await((Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var4_6 = (ListUsersInGroupRequest.Builder)$continuation.L$1;
                this = (CognitoAccountManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                usersInGroupRequest = (ListUsersInGroupRequest)var4_6.userPoolId((String)v0).build();
                v1 = this.cognitoClient.listUsersInGroup(usersInGroupRequest).users();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"users(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getAllRolesForUser(@NotNull String userId, @NotNull Continuation<? super List<? extends Role>> $completion) {
        return AccountManagementService.DefaultImpls.getAllRolesForUser(this, userId, $completion);
    }

    public static final /* synthetic */ Object access$toUserList(CognitoAccountManagementService $this, List $receiver, Continuation $completion) {
        return $this.toUserList($receiver, (Continuation<? super List<User>>)$completion);
    }

    public static final /* synthetic */ AccountConfig access$getAccountConfig(CognitoAccountManagementService $this, UserType user) {
        return $this.getAccountConfig(user);
    }

    public static final /* synthetic */ Object access$createUserHelper(CognitoAccountManagementService $this, String email, Continuation $completion) {
        return $this.createUserHelper(email, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getDirectlyAppliedRolesForUserImpl(CognitoAccountManagementService $this, String userId, Continuation $completion) {
        return $this.getDirectlyAppliedRolesForUserImpl(userId, (Continuation<? super List<? extends Role>>)$completion);
    }

    public static final /* synthetic */ Object access$createGroup(CognitoAccountManagementService $this, String groupName, Continuation $completion) {
        return $this.createGroup(groupName, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$checkIfGroupExists(CognitoAccountManagementService $this, String groupName, Continuation $completion) {
        return $this.checkIfGroupExists(groupName, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$addUserToGroup(CognitoAccountManagementService $this, String userId, String groupName, Continuation $completion) {
        return $this.addUserToGroup(userId, groupName, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$removeUserFromGroup(CognitoAccountManagementService $this, String userId, String groupName, Continuation $completion) {
        return $this.removeUserFromGroup(userId, groupName, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getAllUsersForGroup(CognitoAccountManagementService $this, String groupName, Continuation $completion) {
        return $this.getAllUsersForGroup(groupName, (Continuation<? super List<UserType>>)$completion);
    }

    public static final /* synthetic */ CognitoCredentialsManager access$getCognitoCredentialsManager$p(CognitoAccountManagementService $this) {
        return $this.cognitoCredentialsManager;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CognitoAccountManagementService.class, "userPoolId", "getUserPoolId()Lkotlinx/coroutines/Deferred;", 0))), Reflection.property1((PropertyReference1)((PropertyReference1)new PropertyReference1Impl(CognitoAccountManagementService.class, "appClientId", "getAppClientId()Lkotlinx/coroutines/Deferred;", 0)))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        Duration duration = Duration.ofDays(5L);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ofDays(...)");
        CACHE_EXPIRE_DURATION = duration;
        Duration duration2 = Duration.ofMinutes(30L);
        Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"ofMinutes(...)");
        CACHE_REFRESH_DURATION = duration2;
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAccountManagementService$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "CACHE_REFRESH_DURATION", "COGNITO_MAX_PAGE_SIZE", "", "MAX_CACHE_SIZE", "", "PARTNER_USERS_GROUP_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[UserStatusType.values().length];
            try {
                nArray[UserStatusType.CONFIRMED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

