/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.commons.web.error.SGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.dos.OtpValidationResultDO
 *  com.facebook.business.cloudbridge.controlplane.account.dos.OtpValidationResultDO$Success
 *  com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserCreationResult
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.execution.DataFetcherResult
 *  graphql.execution.DataFetcherResult$Builder
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.dos.OtpValidationResultDO;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.UserCreationResult;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.account.AddUserResponseDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.ChangeRoleForUserResponseDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserTypeDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0016J.\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0016J0\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010%J&\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010*J\u0018\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00180\u00170\u0016J0\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00182\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010%J\u0012\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J*\u00101\u001a\u00020/2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$2\u0006\u00102\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010%J\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00170\u0016J\u001e\u00104\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u00106J&\u00107\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010:J\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00170\u0016J*\u0010<\u001a\u00020,2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010%J\u001e\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0082@\u00a2\u0006\u0002\u0010BJ\u0012\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J\u001e\u0010D\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u00106J\u001e\u0010F\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010GJ\u0012\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J*\u0010I\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$H\u0082@\u00a2\u0006\u0002\u0010KJ&\u0010L\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010M\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010*J\u001e\u0010N\u001a\u00020/2\u0006\u0010@\u001a\u00020A2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010OJ\u0018\u0010P\u001a\u00020A2\b\u0010Q\u001a\u0004\u0018\u00010\u001cH\u0082@\u00a2\u0006\u0002\u0010RJ\u0018\u0010S\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00180\u00170\u0016J0\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$H\u0082@\u00a2\u0006\u0002\u0010KJ\u0012\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J\u0016\u0010V\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010WJ\u0012\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u00170\u0016J*\u0010Y\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010$H\u0082@\u00a2\u0006\u0002\u0010KJ\u001e\u0010Z\u001a\u00020/2\u0006\u0010[\u001a\u00020A2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020^0]H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006_"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "accountUtils", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;)V", "logger", "Lmu/KLogger;", "addEmptyUser", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/AddUserResponseDTO;", "addEmptyUserInternal", "email", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "invitationText", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addUserWithRole", "addUserWithRoleInternal", "request", "", "(Ljava/util/Map;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attachRoleForUserInternal", "", "userId", "roleToAdd", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkRolesUpdateForUser", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/ChangeRoleForUserResponseDTO;", "bulkRolesUpdateForUserInternal", "changePassword", "", "changePasswordByEmail", "changePasswordByEmailInternal", "vertxRoutingContext", "changePasswordByLink", "changePasswordByLinkInternal", "userEmail", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePasswordInternal", "currentPassword", "newPassword", "(Lio/vertx/ext/web/RoutingContext;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeRoleForUser", "changeRoleForUserInternal", "checkIsLastAdminRole", "user", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "role", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;Lcom/facebook/business/cloudbridge/datamodel/role/Role;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkPassword", "checkPasswordInternal", "password", "createUser", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUser", "deleteUserInternal", "input", "(Lio/vertx/ext/web/RoutingContext;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detachRoleForUserInternal", "roleToRevoke", "isAuthorizedOnRole", "(Lcom/facebook/business/cloudbridge/datamodel/role/Role;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseAndValidateRole", "roleName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendInvitation", "sendInvitationInternal", "sendUserVerificationEmail", "sendUserVerificationEmailInternal", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserTwoFA", "updateUserTwoFAInternal", "userExistsInAccount", "candidateRole", "existingRoles", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,772:1\n774#2:773\n865#2,2:774\n774#2:776\n865#2,2:777\n1863#2,2:780\n1863#2,2:782\n1557#2:784\n1628#2,3:785\n1#3:779\n*S KotlinDebug\n*F\n+ 1 UserMutations.kt\ncom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations\n*L\n59#1:773\n59#1:774,2\n67#1:776\n67#1:777,2\n282#1:780,2\n644#1:782,2\n655#1:784\n655#1:785,3\n*E\n"})
public final class UserMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final AccountUtils accountUtils;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final KLogger logger;

    @Inject
    public UserMutations(@NotNull CloudBridgeScopes scopes, @NotNull TenantManager tenantManager, @NotNull UserManager userManager, @NotNull AuthzEngine authzEngine, @NotNull AccountUtils accountUtils, @NotNull ConfigAccessor configAccessor, @NotNull DomainHelper domainHelper, @NotNull SMTPEmailService smtpEmailService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)accountUtils, (String)"accountUtils");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        this.scopes = scopes;
        this.tenantManager = tenantManager;
        this.userManager = userManager;
        this.authzEngine = authzEngine;
        this.accountUtils = accountUtils;
        this.configAccessor = configAccessor;
        this.domainHelper = domainHelper;
        this.smtpEmailService = smtpEmailService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkIsLastAdminRole(UserDTO var1_1, Role var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkIsLastAdminRole.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$checkIsLastAdminRole(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(role instanceof AgencyRole) || ((AgencyRole)role).getAction() != RoleAction.ADMIN) break;
                $continuation.L$0 = user;
                $continuation.label = 1;
                v0 = this.userManager.getAdminUsersForPartner((Continuation)$continuation);
                if (v0 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                user = (UserDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                $this$filter$iv = (Iterable)v0;
                $i$f$filter = false;
                var7_11 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    u = (com.facebook.business.cloudbridge.datamodel.user.User)element$iv$iv;
                    $i$a$-filter-UserMutations$checkIsLastAdminRole$partnerUsers$1 = false;
                    if (!(u.getStatus() == UserStatus.ACTIVATED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                partnerUsers = (List)destination$iv$iv;
                if (partnerUsers.isEmpty() || partnerUsers.size() == 1 && Intrinsics.areEqual((Object)((com.facebook.business.cloudbridge.datamodel.user.User)partnerUsers.get(0)).getId(), (Object)user.getId())) {
                    return Boxing.boxBoolean((boolean)true);
                }
                ** GOTO lbl84
            }
        }
        if (!(role instanceof AdvertiserRole) || ((AdvertiserRole)role).getAction() != RoleAction.ADMIN) ** GOTO lbl84
        tenantId = ((AdvertiserRole)role).getTenantId().getId();
        $continuation.L$0 = this;
        $continuation.L$1 = user;
        $continuation.L$2 = tenantId;
        $continuation.label = 2;
        v1 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
        if (v1 == var18_6) {
            return var18_6;
        }
        ** GOTO lbl55
        {
            case 2: {
                tenantId = (String)$continuation.L$2;
                user = (UserDTO)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                tenant = (Tenant)v1;
                $continuation.L$0 = user;
                $continuation.L$1 = tenant;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.userManager.getAdminUsersForTenant(tenantId, (Continuation)$continuation);
                if (v2 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl69
            }
            case 3: {
                tenant = (Tenant)$continuation.L$1;
                user = (UserDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl69:
                // 2 sources

                $this$filter$iv = (Iterable)v2;
                $i$f$filter = false;
                $i$f$filterTo = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    u = (com.facebook.business.cloudbridge.datamodel.user.User)element$iv$iv;
                    $i$a$-filter-UserMutations$checkIsLastAdminRole$tenantUsers$1 = false;
                    if (!(u.getStatus() == UserStatus.ACTIVATED)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                tenantUsers = (List)destination$iv$iv;
                if (!tenant.getCanPartnerManage() && (tenantUsers.isEmpty() || tenantUsers.size() == 1 && Intrinsics.areEqual((Object)((com.facebook.business.cloudbridge.datamodel.user.User)tenantUsers.get(0)).getId(), (Object)user.getId()))) {
                    return Boxing.boxBoolean((boolean)true);
                }
lbl84:
                // 4 sources

                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object attachRoleForUserInternal(String var1_1, String var2_2, RoutingContext var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof attachRoleForUserInternal.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$attachRoleForUserInternal(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToAdd;
                $continuation.L$3 = ctx;
                $continuation.label = 1;
                v0 = this.parseAndValidateRole(roleToAdd, (Continuation<? super Role>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$3;
                roleToAdd = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                role = (Role)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToAdd;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.isAuthorizedOnRole(role, ctx, (Continuation<? super Boolean>)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl44
            }
            case 2: {
                roleToAdd = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    throw new ForbiddenSGException("You do not have the correct permissions to make this change.", null, 2, null);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.userManager.changeRoleForUser(userId, null, roleToAdd, (Continuation)$continuation);
                if (v2 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl57
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl57:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object detachRoleForUserInternal(String var1_1, String var2_2, RoutingContext var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof detachRoleForUserInternal.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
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
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$detachRoleForUserInternal(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToRevoke;
                $continuation.L$3 = ctx;
                $continuation.label = 1;
                v0 = this.parseAndValidateRole(roleToRevoke, (Continuation<? super Role>)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$3;
                roleToRevoke = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                role = (Role)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToRevoke;
                $continuation.L$3 = ctx;
                $continuation.L$4 = role;
                $continuation.label = 2;
                v1 = this.isAuthorizedOnRole(role, ctx, (Continuation<? super Boolean>)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl47
            }
            case 2: {
                role = (Role)$continuation.L$4;
                ctx = (RoutingContext)$continuation.L$3;
                roleToRevoke = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    throw new ForbiddenSGException("You do not have the correct permissions to make this change.", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToRevoke;
                $continuation.L$3 = role;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = AccountUtils.getUserById$default(this.accountUtils, userId, false, ctx, false, (Continuation)$continuation, 8, null);
                if (v2 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl66
            }
            case 3: {
                role = (Role)$continuation.L$3;
                roleToRevoke = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl66:
                // 2 sources

                if (UserStatus.Companion.fromInt((user = (UserDTO)v2).getStatus()) != UserStatus.ACTIVATED) ** GOTO lbl84
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = roleToRevoke;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = this.checkIsLastAdminRole(user, role, (Continuation<? super Boolean>)$continuation);
                if (v3 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl82
            }
            case 4: {
                roleToRevoke = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl82:
                // 2 sources

                if (((Boolean)v3).booleanValue()) {
                    throw new BadRequestSGException("You cannot remove this user because they are the last administrator for this account. Assign administrator permissions to another user, then try again.", null, 2, null);
                }
lbl84:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v4 = this.userManager.changeRoleForUser(userId, roleToRevoke, null, (Continuation)$continuation);
                if (v4 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl96
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl96:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object changeRoleForUserInternal(Map<String, ? extends Object> var1_1, RoutingContext var2_2, Continuation<? super ChangeRoleForUserResponseDTO> $completion) {
        if (!($completion instanceof changeRoleForUserInternal.1)) ** GOTO lbl-1000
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
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$changeRoleForUserInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                userId = (String)request.get("userId");
                var5_9 = userId;
                if (var5_9 == null || StringsKt.isBlank((CharSequence)var5_9) != false) {
                    throw new BadRequestSGException("User Id cannot be null or empty", null, 2, null);
                }
                roleToRevoke = (String)request.get("roleToRevoke");
                roleToAdd = (String)request.get("roleToAdd");
                var7_11 = roleToAdd;
                if ((var7_11 == null || StringsKt.isBlank((CharSequence)var7_11) != false) && ((var7_11 = (CharSequence)roleToRevoke) == null || StringsKt.isBlank((CharSequence)var7_11) != false)) {
                    throw new BadRequestSGException("Role to revoke and role to add cannot be both null or blank", null, 2, null);
                }
                var7_11 = roleToRevoke;
                if (var7_11 == null || StringsKt.isBlank((CharSequence)var7_11) != false) ** GOTO lbl43
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userId;
                $continuation.L$3 = roleToAdd;
                $continuation.label = 1;
                v0 = this.detachRoleForUserInternal(userId, roleToRevoke, ctx, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var11_6) goto lbl33
lbl32:
                // 1 sources

                return var11_6;
lbl33:
                // 1 sources

                ** GOTO lbl43
            }
            case 1: {
                roleToAdd = (String)$continuation.L$3;
                userId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl43:
                // 3 sources

                if ((var7_11 = (CharSequence)roleToAdd) == null || StringsKt.isBlank((CharSequence)var7_11) != false) ** GOTO lbl61
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userId;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.attachRoleForUserInternal(userId, roleToAdd, ctx, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var11_6) goto lbl52
lbl51:
                // 1 sources

                return var11_6;
lbl52:
                // 1 sources

                ** GOTO lbl61
            }
            case 2: {
                userId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl61:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = AccountUtils.getUserById$default(this.accountUtils, userId, false, ctx, false, (Continuation)$continuation, 8, null);
                ** if (v2 != var11_6) goto lbl69
lbl68:
                // 1 sources

                return var11_6;
lbl69:
                // 1 sources

                ** GOTO lbl75
            }
            case 3: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl75:
                    // 2 sources

                    var10_12 = (UserDTO)v2;
                    return new ChangeRoleForUserResponseDTO(var10_12);
                }
                catch (ElementNotFoundException var4_8) {
                    throw new NotFoundSGException("UserId/role name not found or incorrect", null, 2, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object parseAndValidateRole(String roleName, Continuation<? super Role> $completion) {
        Object $this$parseAndValidateRole_u24lambda_u242;
        Object object = roleName;
        if (object == null || StringsKt.isBlank((CharSequence)object)) {
            throw new BadRequestSGException("Role name cannot be empty.", null, 2, null);
        }
        object = this;
        try {
            $this$parseAndValidateRole_u24lambda_u242 = (UserMutations)object;
            boolean bl = false;
            $this$parseAndValidateRole_u24lambda_u242 = Result.constructor-impl((Object)Role.Companion.convert(new Role(roleName)));
        }
        catch (Throwable bl) {
            $this$parseAndValidateRole_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$parseAndValidateRole_u24lambda_u242;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable != null) {
            Throwable it = throwable;
            boolean bl = false;
            throw new BadRequestSGException("Invalid role: " + roleName + ".", null, 2, null);
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    private final Object isAuthorizedOnRole(Role var1_1, RoutingContext var2_2, Continuation<? super Boolean> $completion) {
        block11: {
            if (!($completion instanceof isAuthorizedOnRole.1)) ** GOTO lbl-1000
            var8_4 = $completion;
            if ((var8_4.label & -2147483648) != 0) {
                var8_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ UserMutations this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return UserMutations.access$isAuthorizedOnRole(this.this$0, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    roleStore = new RoutingContextRoleStore((RoutingContext)ctx);
                    if (!(role instanceof AgencyRole)) break;
                    $continuation.label = 1;
                    v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                    if (v0 == var9_6) {
                        return var9_6;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    return v0;
                }
            }
            if (!(role instanceof AdvertiserRole)) break block11;
            tenantId = ((AdvertiserRole)role).getTenantId().getId();
            $continuation.L$0 = this;
            $continuation.L$1 = roleStore;
            $continuation.L$2 = tenantId;
            $continuation.label = 2;
            v1 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
            if (v1 == var9_6) {
                return var9_6;
            }
            ** GOTO lbl39
            {
                case 2: {
                    tenantId = (String)$continuation.L$2;
                    roleStore = (RoutingContextRoleStore)$continuation.L$1;
                    this = (UserMutations)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl39:
                    // 2 sources

                    tenant = (Tenant)v1;
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 3;
                    v2 = AuthzEngine.isAuthorizedOnTenant$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (String)tenantId, (RoleStore)((RoleStore)roleStore), (boolean)tenant.getCanPartnerManage(), (boolean)false, (Continuation)$continuation, (int)16, null);
                    if (v2 == var9_6) {
                        return var9_6;
                    }
                    ** GOTO lbl51
                }
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl51:
                    // 2 sources

                    return v2;
                }
            }
        }
        return Boxing.boxBoolean((boolean)false);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<ChangeRoleForUserResponseDTO>> changeRoleForUser() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ChangeRoleForUserResponseDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$changeRoleForUserInternal(this.this$0, (Map)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ChangeRoleForUserResponseDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object addUserWithRoleInternal(Map<String, ? extends Object> var1_1, RoutingContext var2_2, Continuation<? super DataFetcherResult<AddUserResponseDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[CASE], 13[SWITCH]], but top level block is 2[TRYBLOCK]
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

    private final boolean userExistsInAccount(Role candidateRole, List<RoleDTO> existingRoles) {
        Iterable $this$forEach$iv = existingRoles;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            RoleDTO existingRole = (RoleDTO)element$iv;
            boolean bl = false;
            Role roleObj = Role.Companion.convert(new Role(existingRole.getName()));
            if (roleObj instanceof AgencyRole && candidateRole instanceof AgencyRole) {
                return true;
            }
            if (!(roleObj instanceof AdvertiserRole) || !(candidateRole instanceof AdvertiserRole) || !Intrinsics.areEqual((Object)((AdvertiserRole)roleObj).getTenantId().getId(), (Object)((AdvertiserRole)candidateRole).getTenantId().getId())) continue;
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    private final Object createUser(String var1_1, RoutingContext var2_2, Continuation<? super AddUserResponseDTO> $completion) {
        if (!($completion instanceof createUser.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$createUser(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.isBlank((CharSequence)email)) {
                    throw new BadRequestSGException("Email cannot be empty.", null, 2, null);
                }
                roleStore = new RoutingContextRoleStore(ctx);
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = ctx;
                $continuation.L$3 = roleStore;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v0 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl31
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$3;
                ctx = (RoutingContext)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl-1000
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = ctx;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.authzEngine.isAuthorizedOnHeadless((RoleStore)roleStore, (Continuation)$continuation);
                if (v1 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                ctx = (RoutingContext)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                if (((Boolean)v1).booleanValue()) ** GOTO lbl-1000
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = ctx;
                $continuation.label = 3;
                v2 = this.tenantManager.getTenantsForUser(UserUtilKt.getUserAccountId((User)ctx.user()), true, (Continuation)$continuation);
                if (v2 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl62
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 2 sources

                if (((Collection)v2).isEmpty() == false) lbl-1000:
                // 3 sources

                {
                    v3 = true;
                } else {
                    v3 = isUserAuthorized = false;
                }
                if (!isUserAuthorized) {
                    throw new BadRequestSGException("User does not have permissions", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = ctx;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v4 = this.userManager.createUser(StringsKt.trim((CharSequence)email).toString(), (Continuation)$continuation);
                if (v4 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl83
            }
            case 4: {
                ctx = (RoutingContext)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl83:
                // 2 sources

                result = (UserCreationResult)v4;
                userId = result.getUserId();
                userAlreadyExist = result.getUserAlreadyExist();
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = null;
                $continuation.Z$0 = userAlreadyExist;
                $continuation.label = 5;
                v5 = AccountUtils.getUserById$default(this.accountUtils, userId, false, ctx, false, (Continuation)$continuation, 8, null);
                if (v5 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl101
            }
            case 5: {
                userAlreadyExist = $continuation.Z$0;
                email = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl101:
                // 2 sources

                newUser = (UserDTO)v5;
                if (!userAlreadyExist) break;
                $continuation.L$0 = newUser;
                $continuation.L$1 = null;
                $continuation.Z$0 = userAlreadyExist;
                $continuation.label = 6;
                v6 = this.domainHelper.getControlPlaneDomain((Continuation)$continuation);
                if (v6 == var13_6) {
                    return var13_6;
                }
                ** GOTO lbl116
            }
            case 6: {
                userAlreadyExist = $continuation.Z$0;
                newUser = (UserDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl116:
                // 2 sources

                v7 = (String)v6;
                ** GOTO lbl133
            }
        }
        $continuation.L$0 = newUser;
        $continuation.L$1 = null;
        $continuation.Z$0 = userAlreadyExist;
        $continuation.label = 7;
        v8 = this.userManager.getInvitationLink(var1_1, EmailType.USER_INVITATION, (Continuation)$continuation);
        if (v8 == var13_6) {
            return var13_6;
        }
        ** GOTO lbl131
        {
            case 7: {
                userAlreadyExist = $continuation.Z$0;
                newUser = (UserDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl131:
                // 2 sources

                Intrinsics.checkNotNull((Object)v8);
                v7 = (String)v8;
lbl133:
                // 2 sources

                invitationLink = v7;
                return new AddUserResponseDTO(userAlreadyExist != false, invitationLink, newUser);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object addEmptyUserInternal(String var1_1, RoutingContext var2_2, String var3_3, Continuation<? super DataFetcherResult<AddUserResponseDTO>> $completion) {
        if (!($completion instanceof addEmptyUserInternal.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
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
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$addEmptyUserInternal(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = invitationText;
                $continuation.L$2 = errors;
                $continuation.label = 1;
                v0 = this.createUser((String)email, (RoutingContext)ctx, (Continuation<? super AddUserResponseDTO>)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl27
            }
            case 1: {
                errors = (List)$continuation.L$2;
                invitationText = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                addUserResult = (AddUserResponseDTO)v0;
                invitationLink = addUserResult.getInvitationLink();
                $continuation.L$0 = this;
                $continuation.L$1 = invitationText;
                $continuation.L$2 = errors;
                $continuation.L$3 = addUserResult;
                $continuation.L$4 = invitationLink;
                $continuation.label = 2;
                v1 = this.smtpEmailService.isSMTPSetupAndEnabled((Continuation)$continuation);
                if (v1 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl47
            }
            case 2: {
                invitationLink = (String)$continuation.L$4;
                addUserResult = (AddUserResponseDTO)$continuation.L$3;
                errors = (List)$continuation.L$2;
                invitationText = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                if (!((Boolean)v1).booleanValue() || addUserResult.getUserAlreadyExist()) ** GOTO lbl88
                $continuation.L$0 = this;
                $continuation.L$1 = invitationText;
                $continuation.L$2 = errors;
                $continuation.L$3 = addUserResult;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v2 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl65
            }
            case 3: {
                addUserResult = (AddUserResponseDTO)$continuation.L$3;
                errors = (List)$continuation.L$2;
                invitationText = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl65:
                // 2 sources

                partnerConfig = (PartnerConfig)v2;
                var10_12 = this.userManager;
                var11_13 = addUserResult.getUser().getId();
                var12_14 = EmailType.USER_INVITATION;
                var13_15 = partnerConfig.getPartnerDisplayName();
                $continuation.L$0 = errors;
                $continuation.L$1 = addUserResult;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = UserManager.sendEmail$default((UserManager)var10_12, (String)var11_13, (EmailType)var12_14, (String)var13_15, (String)"", (boolean)true, null, (String)invitationText, (Continuation)$continuation, (int)32, null);
                if (v3 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl84
            }
            case 4: {
                addUserResult = (AddUserResponseDTO)$continuation.L$1;
                errors = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl84:
                // 2 sources

                if (!(sendEmailResponse = (SendEmailResponse)v3).getSuccess()) {
                    errors.add(new BadRequestSGException("Failed to send the invitation email. Please update your SMTP configuration: " + sendEmailResponse.getStatusMessage() + ".", null, 2, null));
                }
                invitationLink = sendEmailResponse.getInvitationLink();
lbl88:
                // 2 sources

                addUserResponse = new AddUserResponseDTO(addUserResult.getUserAlreadyExist(), invitationLink, addUserResult.getUser());
                v4 = DataFetcherResult.newResult().data((Object)addUserResponse).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"build(...)");
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object addEmptyUserInternal$default(UserMutations userMutations, String string, RoutingContext routingContext, String string2, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = "";
        }
        return userMutations.addEmptyUserInternal(string, routingContext, string2, (Continuation<? super DataFetcherResult<AddUserResponseDTO>>)continuation);
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<AddUserResponseDTO>>> addUserWithRole() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<AddUserResponseDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$addUserWithRoleInternal(this.this$0, (Map)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<AddUserResponseDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<AddUserResponseDTO>>> addEmptyUser() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<AddUserResponseDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        Object object3 = env.getArgument("email");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.addEmptyUserInternal$default(this.this$0, (String)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), null, (Continuation)this, 4, null);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<AddUserResponseDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object changePasswordInternal(RoutingContext var1_1, String var2_2, String var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof changePasswordInternal.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$changePasswordInternal(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (ctx.user() == null) {
                    throw new BadRequestSGException("No logged in user available", null, 2, null);
                }
                var6_8 = ctx.user();
                Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"user(...)");
                username = UserUtilKt.getUserName((User)var6_8);
                if (StringsKt.isBlank((CharSequence)((CharSequence)currentPassword))) {
                    throw new BadRequestSGException("Current password cannot be empty.", null, 2, null);
                }
                if (StringsKt.isBlank((CharSequence)newPassword)) {
                    throw new BadRequestSGException("New password cannot be empty.", null, 2, null);
                }
                if (!this.userManager.isValidPassword(newPassword)) {
                    throw new BadRequestSGException("New password must be between 12 and 64 characters long and can only contain letters, numbers, and the following special characters: ~!@#$%^&*_+=-", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = newPassword;
                $continuation.L$2 = username;
                $continuation.label = 1;
                v0 = this.userManager.checkPassword(username, (String)currentPassword, (Continuation)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl37
            }
            case 1: {
                username = (String)$continuation.L$2;
                newPassword = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                if (!(isCurrentPasswordValid = ((Boolean)v0).booleanValue())) {
                    throw new BadRequestSGException("Current password is incorrect.", null, 2, null);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.userManager.changePassword(username, newPassword, (Continuation)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl50
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl50:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> changePassword() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("currentPassword");
                        Intrinsics.checkNotNull((Object)object3);
                        String string = (String)object3;
                        Object object4 = env.getArgument("newPassword");
                        Intrinsics.checkNotNull((Object)object4);
                        this.label = 1;
                        Object object5 = UserMutations.access$changePasswordInternal(this.this$0, routingContext, string, (String)object4, (Continuation)this);
                        if (object5 != object2) return object5;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return object5;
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

    private final Object checkPasswordInternal(RoutingContext ctx, String password, Continuation<? super Boolean> $completion) {
        if (ctx.user() == null) {
            throw new BadRequestSGException("no logged in user available", null, 2, null);
        }
        User user = ctx.user();
        Intrinsics.checkNotNullExpressionValue((Object)user, (String)"user(...)");
        String username = UserUtilKt.getUserName((User)user);
        if (StringsKt.isBlank((CharSequence)password)) {
            throw new BadRequestSGException("Password cannot be empty.", null, 2, null);
        }
        return this.userManager.checkPassword(username, password, $completion);
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> checkPassword() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("password");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$checkPasswordInternal(this.this$0, routingContext, (String)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object deleteUserInternal(RoutingContext var1_1, Map<String, ? extends Object> var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteUserInternal.1)) ** GOTO lbl-1000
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
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$deleteUserInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                userId = (String)input.get("userId");
                var5_9 = userId;
                if (var5_9 == null || StringsKt.isBlank((CharSequence)var5_9) != false) {
                    throw new BadRequestSGException("User Id cannot be null or empty", null, 2, null);
                }
                roleStore = new RoutingContextRoleStore(ctx);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userId;
                $continuation.L$3 = roleStore;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                ** if (v0 != var8_6) goto lbl27
lbl26:
                // 1 sources

                return var8_6;
lbl27:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                roleStore = (RoutingContextRoleStore)$continuation.L$3;
                userId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl57
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = userId;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.authzEngine.isAuthorizedOnHeadless((RoleStore)roleStore, (Continuation)$continuation);
                ** if (v1 != var8_6) goto lbl46
lbl45:
                // 1 sources

                return var8_6;
lbl46:
                // 1 sources

                ** GOTO lbl55
            }
            case 2: {
                userId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                if (!((Boolean)v1).booleanValue() && !Intrinsics.areEqual((Object)UserUtilKt.getUserAccountId((User)ctx.user()), (Object)userId)) {
                    throw new ForbiddenSGException("You do not have the correct permissions to delete user", null, 2, null);
                }
lbl57:
                // 3 sources

                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = this.accountUtils.isOnlyAdmin(userId, (Continuation<? super Boolean>)$continuation);
                ** if (v2 != var8_6) goto lbl65
lbl64:
                // 1 sources

                return var8_6;
lbl65:
                // 1 sources

                ** GOTO lbl73
            }
            case 3: {
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl73:
                // 2 sources

                if (((Boolean)v2).booleanValue()) {
                    throw new BadRequestSGException("Cannot delete the user since it is the only admin user of an account", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v3 = this.userManager.deleteUser(userId, (Continuation)$continuation);
                ** if (v3 != var8_6) goto lbl81
lbl80:
                // 1 sources

                return var8_6;
lbl81:
                // 1 sources

                ** GOTO lbl91
            }
            case 4: {
                this = (UserMutations)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
                }
                catch (ElementNotFoundException e) {
                    this.logger.warn((Function0)new Function0<Object>(e){
                        final /* synthetic */ ElementNotFoundException $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            String string = this.$e.getMessage();
                            if (string == null) {
                                string = "Could not find any user with the provided User ID";
                            }
                            return string;
                        }
                    });
                }
lbl91:
                // 3 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> deleteUser() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$deleteUserInternal(this.this$0, routingContext, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendUserVerificationEmailInternal(RoutingContext var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof sendUserVerificationEmailInternal.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$sendUserVerificationEmailInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (ctx.user() == null) {
                    throw new BadRequestSGException("No logged in user available.", null, 2, null);
                }
                userId = UserUtilKt.getUserAccountId((User)ctx.user());
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                partnerConfig = (PartnerConfig)v0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = UserManager.sendEmail$default((UserManager)this.userManager, (String)var3_6, (EmailType)EmailType.OTP, (String)partnerConfig.getPartnerDisplayName(), (String)"", (boolean)false, null, null, (Continuation)$continuation, (int)112, null);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> sendUserVerificationEmail() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        this.label = 1;
                        Object object3 = UserMutations.access$sendUserVerificationEmailInternal(this.this$0, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateUserTwoFAInternal(RoutingContext var1_1, Map<String, ? extends Object> var2_2, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateUserTwoFAInternal.1)) ** GOTO lbl-1000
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$updateUserTwoFAInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (ctx.user() == null) {
                    throw new BadRequestSGException("No logged in user available.", null, 2, null);
                }
                userId = UserUtilKt.getUserAccountId((User)ctx.user());
                v0 = (Boolean)input.get("enable");
                if (v0 == null) {
                    throw new BadRequestSGException("Two factor authentication enable field cannot be null", null, 2, null);
                }
                enable = v0;
                if (!enable) ** GOTO lbl58
                code = (String)input.get("code");
                var7_10 = code;
                if (var7_10 == null || StringsKt.isBlank((CharSequence)var7_10) != false) {
                    throw new BadRequestSGException("Code cannot be null or empty", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = code;
                $continuation.Z$0 = enable;
                $continuation.label = 1;
                v1 = this.userManager.getUserById(userId, (Continuation)$continuation);
                if (v1 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl40
            }
            case 1: {
                enable = $continuation.Z$0;
                code = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                user = (com.facebook.business.cloudbridge.datamodel.user.User)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = null;
                $continuation.Z$0 = enable;
                $continuation.label = 2;
                v2 = this.userManager.verifyOTPForUser(user.getEmail(), code, (Continuation)$continuation);
                if (v2 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl56
            }
            case 2: {
                enable = $continuation.Z$0;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl56:
                // 2 sources

                if (!Intrinsics.areEqual((Object)(validatedResult = (OtpValidationResultDO)v2), (Object)OtpValidationResultDO.Success.INSTANCE)) {
                    throw new BadRequestSGException("The code you entered is incorrect", null, 2, null);
                }
lbl58:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.Z$0 = enable;
                $continuation.label = 3;
                v3 = this.userManager.change2FAStatus(userId, enable != false, (Continuation)$continuation);
                if (v3 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl70
            }
            case 3: {
                enable = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl70:
                // 2 sources

                return Boxing.boxBoolean((boolean)(enable != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateUserTwoFA() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$updateUserTwoFAInternal(this.this$0, routingContext, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object changePasswordByEmailInternal(Map<String, ? extends Object> var1_1, RoutingContext var2_2, Continuation<? super Boolean> $completion) {
        block16: {
            if (!($completion instanceof changePasswordByEmailInternal.1)) ** GOTO lbl-1000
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
                    /* synthetic */ Object result;
                    final /* synthetic */ UserMutations this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return UserMutations.access$changePasswordByEmailInternal(this.this$0, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    userId = (String)request.get("userId");
                    var5_8 = userId;
                    if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false) {
                        throw new BadRequestSGException("User Id cannot be null or empty", null, 2, null);
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = request;
                    $continuation.L$2 = userId;
                    $continuation.label = 1;
                    v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (RoleStore)((RoleStore)new RoutingContextRoleStore((RoutingContext)vertxRoutingContext)), (boolean)false, (Continuation)$continuation, (int)4, null);
                    if (v0 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl30
                }
                case 1: {
                    userId = (String)$continuation.L$2;
                    request = (Map)$continuation.L$1;
                    this = (UserMutations)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) {
                        throw new ForbiddenSGException("You do not have the correct permissions to reset password", null, 2, null);
                    }
                    tenantId = (String)request.get("tenantId");
                    if (tenantId == null) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = userId;
                    $continuation.L$2 = null;
                    $continuation.label = 2;
                    v1 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                    if (v1 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl47
                }
                case 2: {
                    userId = (String)$continuation.L$1;
                    this = (UserMutations)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl47:
                    // 2 sources

                    v2 = ((Tenant)v1).getName();
                    break block16;
                }
            }
            v2 = "";
        }
        tenantName = v2;
        $continuation.L$0 = this;
        $continuation.L$1 = userId;
        $continuation.L$2 = tenantName;
        $continuation.label = 3;
        v3 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
        if (v3 == var11_6) {
            return var11_6;
        }
        ** GOTO lbl66
        {
            case 3: {
                tenantName = (String)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl66:
                // 2 sources

                partnerConfig = (PartnerConfig)v3;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v4 = UserManager.sendEmail$default((UserManager)this.userManager, (String)userId, (EmailType)EmailType.RESET_PASSWORD, (String)partnerConfig.getPartnerDisplayName(), (String)tenantName, (boolean)false, null, null, (Continuation)$continuation, (int)112, null);
                if (v4 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl78
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl78:
                // 2 sources

                if ((result = (SendEmailResponse)v4).getSuccess() || HttpStatusClass.SUCCESS.contains(result.getStatusCode())) {
                    return Boxing.boxBoolean((boolean)true);
                }
                throw new SGException(result.getStatusMessage(), result.getStatusCode(), "SendEmailException", null, null, 24, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> changePasswordByEmail() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$changePasswordByEmailInternal(this.this$0, (Map)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object changePasswordByLinkInternal(RoutingContext var1_1, String var2_2, Continuation<? super String> $completion) {
        if (!($completion instanceof changePasswordByLinkInternal.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$changePasswordByLinkInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                roleStore = new RoutingContextRoleStore((RoutingContext)ctx);
                $continuation.L$0 = this;
                $continuation.L$1 = userEmail;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.MANAGE, (RoleStore)((RoleStore)roleStore), (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                userEmail = (String)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new ForbiddenSGException("You do not have the correct permissions to reset password", null, 2, null);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.userManager.getInvitationLink(userEmail, EmailType.RESET_PASSWORD, (Continuation)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                if ((v2 = (String)v1) == null) {
                    v2 = "";
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> changePasswordByLink() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("email");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$changePasswordByLinkInternal(this.this$0, routingContext, (String)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendInvitationInternal(RoutingContext var1_1, Map<String, ? extends Object> var2_2, Continuation<? super DataFetcherResult<String>> $completion) {
        block37: {
            block36: {
                block35: {
                    if (!($completion instanceof sendInvitationInternal.1)) ** GOTO lbl-1000
                    var23_4 = $completion;
                    if ((var23_4.label & -2147483648) != 0) {
                        var23_4.label -= -2147483648;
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
                            Object L$6;
                            Object L$7;
                            /* synthetic */ Object result;
                            final /* synthetic */ UserMutations this$0;
                            int label;
                            {
                                this.this$0 = this$0;
                                super($completion);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return UserMutations.access$sendInvitationInternal(this.this$0, null, null, (Continuation)this);
                            }
                        };
                    }
                    $result = $continuation.result;
                    var24_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            errors = new ArrayList<E>();
                            email = (String)request.get("email");
                            v0 = request.get("userType");
                            Intrinsics.checkNotNull(v0, (String)"null cannot be cast to non-null type kotlin.String");
                            userTypeValue = (String)v0;
                            v1 = UserTypeDTO.Companion.from(userTypeValue);
                            if (v1 == null) {
                                throw new BadRequestSGException("Incorrect user type provided", null, 2, null);
                            }
                            userType = v1;
                            var8_11 = email;
                            if (var8_11 == null || StringsKt.isBlank((CharSequence)var8_11) != false) {
                                throw new BadRequestSGException("A user email is required.", null, 2, null);
                            }
                            if (!this.userManager.isValidEmail(email)) {
                                throw new BadRequestSGException("User email format is not correct", null, 2, null);
                            }
                            tenantId = (String)request.get("tenantId");
                            var10_12 = this;
                            $this$sendInvitationInternal_u24lambda_u245 = (UserMutations)var10_12;
                            $i$a$-runCatching-UserMutations$sendInvitationInternal$user$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = ctx;
                            $continuation.L$2 = errors;
                            $continuation.L$3 = email;
                            $continuation.L$4 = userType;
                            $continuation.L$5 = tenantId;
                            $continuation.label = 1;
                            v2 = $this$sendInvitationInternal_u24lambda_u245.userManager.getUser(email, (Continuation)$continuation);
                            ** if (v2 != var24_6) goto lbl43
lbl42:
                            // 1 sources

                            return var24_6;
lbl43:
                            // 1 sources

                            ** GOTO lbl56
                        }
                        case 1: {
                            $i$a$-runCatching-UserMutations$sendInvitationInternal$user$1 = false;
                            tenantId = (String)$continuation.L$5;
                            userType = (UserTypeDTO)$continuation.L$4;
                            email = (String)$continuation.L$3;
                            errors = (List)$continuation.L$2;
                            ctx = (RoutingContext)$continuation.L$1;
                            this = (UserMutations)$continuation.L$0;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v2 = $result;
lbl56:
                                // 2 sources

                                $this$sendInvitationInternal_u24lambda_u245 = Result.constructor-impl((Object)((com.facebook.business.cloudbridge.datamodel.user.User)v2));
                            }
                            catch (Throwable $i$a$-runCatching-UserMutations$sendInvitationInternal$user$1) {
                                $this$sendInvitationInternal_u24lambda_u245 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-UserMutations$sendInvitationInternal$user$1));
                            }
                            var10_12 = $this$sendInvitationInternal_u24lambda_u245;
                            if (Result.exceptionOrNull-impl((Object)var10_12) != null) {
                                $i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2 = false;
                                throw new BadRequestSGException("No user found with the provided email", null, 2, null);
                            }
                            user = (com.facebook.business.cloudbridge.datamodel.user.User)var10_12;
                            $this$forEach$iv = user.getRoles();
                            $i$f$forEach = false;
                            $i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2 = $this$forEach$iv.iterator();
lbl69:
                            // 2 sources

                            while ($i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2.hasNext()) {
                                element$iv = $i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2.next();
                                role = (Role)element$iv;
                                $i$a$-forEach-UserMutations$sendInvitationInternal$2 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = ctx;
                                $continuation.L$2 = errors;
                                $continuation.L$3 = email;
                                $continuation.L$4 = userType;
                                $continuation.L$5 = tenantId;
                                $continuation.L$6 = user;
                                $continuation.L$7 = $i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2;
                                $continuation.label = 2;
                                v3 = this.isAuthorizedOnRole((Role)role, ctx, (Continuation<? super Boolean>)$continuation);
                                if (v3 == var24_6) {
                                    return var24_6;
                                }
                                ** GOTO lbl100
                            }
                            break;
                        }
                        case 2: {
                            $i$f$forEach = false;
                            $i$a$-forEach-UserMutations$sendInvitationInternal$2 = false;
                            $i$a$-getOrElse-UserMutations$sendInvitationInternal$user$2 = (Iterator<T>)$continuation.L$7;
                            user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$6;
                            tenantId = (String)$continuation.L$5;
                            userType = (UserTypeDTO)$continuation.L$4;
                            email = (String)$continuation.L$3;
                            errors = (List)$continuation.L$2;
                            ctx = (RoutingContext)$continuation.L$1;
                            this = (UserMutations)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl100:
                            // 2 sources

                            if (((Boolean)v3).booleanValue()) ** GOTO lbl69
                            throw new ForbiddenSGException("You do not have the correct permissions to send this user an invitation.", null, 2, null);
                        }
                    }
                    $i$f$forEach = tenantId;
                    if ($i$f$forEach == null || StringsKt.isBlank((CharSequence)$i$f$forEach) != false) break block35;
                    $continuation.L$0 = this;
                    $continuation.L$1 = errors;
                    $continuation.L$2 = email;
                    $continuation.L$3 = tenantId;
                    $continuation.L$4 = user;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.label = 3;
                    v4 = this.userManager.getUsersForTenant(tenantId, (Continuation)$continuation);
                    if (v4 == var24_6) {
                        return var24_6;
                    }
                    ** GOTO lbl125
                    {
                        case 3: {
                            user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$4;
                            tenantId = (String)$continuation.L$3;
                            email = (String)$continuation.L$2;
                            errors = (List)$continuation.L$1;
                            this = (UserMutations)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl125:
                            // 2 sources

                            $this$map$iv = (Iterable)v4;
                            $i$f$map = false;
                            role = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                var19_29 = (com.facebook.business.cloudbridge.datamodel.user.User)item$iv$iv;
                                var21_31 = destination$iv$iv;
                                $i$a$-map-UserMutations$sendInvitationInternal$tenantName$users$1 = false;
                                var21_31.add(it.getEmail());
                            }
                            users = (List)destination$iv$iv;
                            if (!users.contains(email)) {
                                throw new NotFoundSGException("Could not find user for the tenantId provided", null, 2, null);
                            }
                            $continuation.L$0 = this;
                            $continuation.L$1 = errors;
                            $continuation.L$2 = email;
                            $continuation.L$3 = user;
                            $continuation.L$4 = null;
                            $continuation.label = 4;
                            v5 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                            if (v5 == var24_6) {
                                return var24_6;
                            }
                            ** GOTO lbl157
                        }
                        case 4: {
                            user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                            email = (String)$continuation.L$2;
                            errors = (List)$continuation.L$1;
                            this = (UserMutations)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v5 = $result;
lbl157:
                            // 2 sources

                            v6 = ((Tenant)v5).getName();
                            break block36;
                        }
                    }
                }
                if (userType == UserTypeDTO.ADVERTISER) {
                    throw new BadRequestSGException("tenantId cannot be null", null, 2, null);
                }
                v6 = tenantName = "";
            }
            if (user.getStatus() != UserStatus.ACTIVATED) break block37;
            $continuation.L$0 = errors;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.L$6 = null;
            $continuation.L$7 = null;
            $continuation.label = 5;
            v7 = this.domainHelper.getControlPlaneDomain((Continuation)$continuation);
            if (v7 == var24_6) {
                return var24_6;
            }
            ** GOTO lbl182
            {
                case 5: {
                    errors = (List)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl182:
                    // 2 sources

                    v8 = (String)v7;
                    ** GOTO lbl259
                }
            }
        }
        $continuation.L$0 = this;
        $continuation.L$1 = errors;
        $continuation.L$2 = email;
        $continuation.L$3 = user;
        $continuation.L$4 = tenantName;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.label = 6;
        v9 = this.smtpEmailService.isSMTPSetupAndEnabled((Continuation)$continuation);
        if (v9 == var24_6) {
            return var24_6;
        }
        ** GOTO lbl206
        {
            case 6: {
                tenantName = (String)$continuation.L$4;
                user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$3;
                email = (String)$continuation.L$2;
                errors = (List)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl206:
                // 2 sources

                if (!((Boolean)v9).booleanValue()) break;
                $continuation.L$0 = this;
                $continuation.L$1 = errors;
                $continuation.L$2 = user;
                $continuation.L$3 = tenantName;
                $continuation.L$4 = null;
                $continuation.label = 7;
                v10 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v10 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl224
            }
            case 7: {
                tenantName = (String)$continuation.L$3;
                user = (com.facebook.business.cloudbridge.datamodel.user.User)$continuation.L$2;
                errors = (List)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl224:
                // 2 sources

                partnerConfig = (PartnerConfig)v10;
                $continuation.L$0 = errors;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 8;
                v11 = UserManager.sendEmail$default((UserManager)this.userManager, (String)user.getId(), (EmailType)EmailType.USER_INVITATION, (String)partnerConfig.getPartnerDisplayName(), (String)tenantName, (boolean)false, null, null, (Continuation)$continuation, (int)112, null);
                if (v11 == var24_6) {
                    return var24_6;
                }
                ** GOTO lbl238
            }
            case 8: {
                errors = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl238:
                // 2 sources

                if (!(sendEmailResult = (SendEmailResponse)v11).getSuccess()) {
                    errors.add(new BadRequestSGException("Failed to send the invitation email. Please update your SMTP configuration: " + sendEmailResult.getStatusMessage() + ".", null, 2, null));
                }
                v8 = sendEmailResult.getInvitationLink();
                ** GOTO lbl259
            }
        }
        $continuation.L$0 = errors;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 9;
        v12 = this.userManager.getInvitationLink(email, EmailType.USER_INVITATION, (Continuation)$continuation);
        if (v12 == var24_6) {
            return var24_6;
        }
        ** GOTO lbl257
        {
            case 9: {
                errors = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v12 = $result;
lbl257:
                // 2 sources

                Intrinsics.checkNotNull((Object)v12);
                v8 = (String)v12;
lbl259:
                // 3 sources

                invitationLink = v8;
                v13 = DataFetcherResult.newResult().data((Object)invitationLink).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"build(...)");
                return v13;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<String>>> sendInvitation() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<String>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        RoutingContext routingContext = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$sendInvitationInternal(this.this$0, routingContext, (Map)object3, (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<String>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object bulkRolesUpdateForUserInternal(Map<String, ? extends Object> var1_1, RoutingContext var2_2, Continuation<? super DataFetcherResult<ChangeRoleForUserResponseDTO>> $completion) {
        if (!($completion instanceof bulkRolesUpdateForUserInternal.1)) ** GOTO lbl-1000
        var13_4 = $completion;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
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
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ UserMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserMutations.access$bulkRolesUpdateForUserInternal(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                userId = (String)request.get("userId");
                var6_10 = userId;
                if (var6_10 == null || StringsKt.isBlank((CharSequence)var6_10) != false) {
                    throw new BadRequestSGException("User Id cannot be null or empty", null, 2, null);
                }
                if (request.get("roleToRevoke") != null) {
                    v0 = request.get("roleToRevoke");
                    Intrinsics.checkNotNull(v0, (String)"null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                    v1 = (ArrayList)v0;
                } else {
                    v1 = rolesToRevoke = CollectionsKt.emptyList();
                }
                if (request.get("roleToAdd") != null) {
                    var8_11 = request.get("roleToAdd");
                    Intrinsics.checkNotNull(var8_11, (String)"null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                    v2 = (ArrayList)var8_11;
                } else {
                    v2 = rolesToAdd = CollectionsKt.emptyList();
                }
                if (rolesToRevoke.isEmpty() && rolesToAdd.isEmpty()) {
                    throw new BadRequestSGException("Roles to revoke and rolse to add cannot be both null or blank", null, 2, null);
                }
                var8_11 = rolesToRevoke.iterator();
                break;
            }
            case 1: {
                role = $continuation.L$6;
                var8_11 = (Iterator)$continuation.L$5;
                rolesToAdd = (List)$continuation.L$4;
                userId = (String)$continuation.L$3;
                errors = (List)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
            }
            case 2: {
                role = $continuation.L$5;
                var8_11 = (Iterator)$continuation.L$4;
                userId = (String)$continuation.L$3;
                errors = (List)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (UserMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
            }
            case 3: {
                var11_17 = (DataFetcherResult.Builder)$continuation.L$1;
                errors = (List)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl69:
                    // 2 sources

                    while (true) {
                        var14_18 = (UserDTO)v5;
                        v6 = var11_17.data((Object)new ChangeRoleForUserResponseDTO(var14_18)).errors(errors).build();
                        Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"build(...)");
                        return v6;
                    }
                }
                catch (ElementNotFoundException var5_9) {
                    throw new NotFoundSGException("UserId/role name not found or incorrect", null, 2, null);
                }
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        while (var8_11.hasNext()) {
            role = var8_11.next();
            try {
                if (!(StringsKt.isBlank((CharSequence)role.toString()) == false)) continue;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = errors;
                $continuation.L$3 = userId;
                $continuation.L$4 = rolesToAdd;
                $continuation.L$5 = var8_11;
                $continuation.L$6 = role;
                $continuation.label = 1;
                v3 = this.detachRoleForUserInternal(userId, role.toString(), ctx, (Continuation<? super Unit>)$continuation);
                if (v3 != var15_6) continue;
            }
            catch (Exception e) {
                errors.add(new BadRequestSGException("Failed to detach " + role + " to user: " + userId + ", reason: " + e.getMessage(), null, 2, null));
            }
            return var15_6;
        }
        var8_11 = rolesToAdd.iterator();
        while (var8_11.hasNext()) {
            role = var8_11.next();
            try {
                if (!(StringsKt.isBlank((CharSequence)role.toString()) == false)) continue;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = errors;
                $continuation.L$3 = userId;
                $continuation.L$4 = var8_11;
                $continuation.L$5 = role;
                $continuation.L$6 = null;
                $continuation.label = 2;
                v4 = this.attachRoleForUserInternal(userId, role.toString(), ctx, (Continuation<? super Unit>)$continuation);
                if (v4 != var15_6) continue;
            }
            catch (Exception e) {
                errors.add(new BadRequestSGException("Failed to attach " + role + " to user: " + userId + ", reason: " + e.getMessage(), null, 2, null));
            }
            return var15_6;
        }
        var11_17 = DataFetcherResult.newResult();
        $continuation.L$0 = errors;
        $continuation.L$1 = var11_17;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 3;
        ** while ((v5 = AccountUtils.getUserById$default((AccountUtils)this.accountUtils, (String)userId, (boolean)false, (RoutingContext)ctx, (boolean)false, (Continuation)$continuation, (int)8, null)) != var15_6)
lbl129:
        // 1 sources

        return var15_6;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<ChangeRoleForUserResponseDTO>>> bulkRolesUpdateForUser() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<ChangeRoleForUserResponseDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ UserMutations this$0;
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
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        this.label = 1;
                        Object object4 = UserMutations.access$bulkRolesUpdateForUserInternal(this.this$0, (Map)object3, VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<ChangeRoleForUserResponseDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$checkIsLastAdminRole(UserMutations $this, UserDTO user, Role role, Continuation $completion) {
        return $this.checkIsLastAdminRole(user, role, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$attachRoleForUserInternal(UserMutations $this, String userId, String roleToAdd, RoutingContext ctx, Continuation $completion) {
        return $this.attachRoleForUserInternal(userId, roleToAdd, ctx, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$detachRoleForUserInternal(UserMutations $this, String userId, String roleToRevoke, RoutingContext ctx, Continuation $completion) {
        return $this.detachRoleForUserInternal(userId, roleToRevoke, ctx, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$changeRoleForUserInternal(UserMutations $this, Map request, RoutingContext ctx, Continuation $completion) {
        return $this.changeRoleForUserInternal(request, ctx, (Continuation<? super ChangeRoleForUserResponseDTO>)$completion);
    }

    public static final /* synthetic */ Object access$parseAndValidateRole(UserMutations $this, String roleName, Continuation $completion) {
        return $this.parseAndValidateRole(roleName, (Continuation<? super Role>)$completion);
    }

    public static final /* synthetic */ Object access$isAuthorizedOnRole(UserMutations $this, Role role, RoutingContext ctx, Continuation $completion) {
        return $this.isAuthorizedOnRole(role, ctx, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$addUserWithRoleInternal(UserMutations $this, Map request, RoutingContext ctx, Continuation $completion) {
        return $this.addUserWithRoleInternal(request, ctx, (Continuation<? super DataFetcherResult<AddUserResponseDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$createUser(UserMutations $this, String email, RoutingContext ctx, Continuation $completion) {
        return $this.createUser(email, ctx, (Continuation<? super AddUserResponseDTO>)$completion);
    }

    public static final /* synthetic */ Object access$addEmptyUserInternal(UserMutations $this, String email, RoutingContext ctx, String invitationText, Continuation $completion) {
        return $this.addEmptyUserInternal(email, ctx, invitationText, (Continuation<? super DataFetcherResult<AddUserResponseDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$changePasswordInternal(UserMutations $this, RoutingContext ctx, String currentPassword, String newPassword, Continuation $completion) {
        return $this.changePasswordInternal(ctx, currentPassword, newPassword, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$checkPasswordInternal(UserMutations $this, RoutingContext ctx, String password, Continuation $completion) {
        return $this.checkPasswordInternal(ctx, password, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$deleteUserInternal(UserMutations $this, RoutingContext ctx, Map input, Continuation $completion) {
        return $this.deleteUserInternal(ctx, input, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$sendUserVerificationEmailInternal(UserMutations $this, RoutingContext ctx, Continuation $completion) {
        return $this.sendUserVerificationEmailInternal(ctx, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$updateUserTwoFAInternal(UserMutations $this, RoutingContext ctx, Map input, Continuation $completion) {
        return $this.updateUserTwoFAInternal(ctx, input, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$changePasswordByEmailInternal(UserMutations $this, Map request, RoutingContext vertxRoutingContext, Continuation $completion) {
        return $this.changePasswordByEmailInternal(request, vertxRoutingContext, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$changePasswordByLinkInternal(UserMutations $this, RoutingContext ctx, String userEmail, Continuation $completion) {
        return $this.changePasswordByLinkInternal(ctx, userEmail, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$sendInvitationInternal(UserMutations $this, RoutingContext ctx, Map request, Continuation $completion) {
        return $this.sendInvitationInternal(ctx, request, (Continuation<? super DataFetcherResult<String>>)$completion);
    }

    public static final /* synthetic */ Object access$bulkRolesUpdateForUserInternal(UserMutations $this, Map request, RoutingContext ctx, Continuation $completion) {
        return $this.bulkRolesUpdateForUserInternal(request, ctx, (Continuation<? super DataFetcherResult<ChangeRoleForUserResponseDTO>>)$completion);
    }
}

