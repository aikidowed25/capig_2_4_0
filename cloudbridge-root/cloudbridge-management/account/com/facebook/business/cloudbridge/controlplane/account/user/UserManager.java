/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EdgeDTO
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantId
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserCreationResult
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.email.SendEmailResponse
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.HttpException
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.CharRange
 *  kotlin.ranges.IntRange
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user;

import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.controlplane.account.dos.OtpValidationResultDO;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountConfig;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.UserAttributes;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManagerKt;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserCreationResult;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.email.SendEmailResponse;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.HttpException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\"J*\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u00182\b\u0010&\u001a\u0004\u0018\u00010\u0018H\u0086@\u00a2\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u001e\u0010,\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\"J\u0016\u0010.\u001a\u00020/2\u0006\u0010+\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u00100\u001a\u00020/2\u0006\u00101\u001a\u000202H\u0086@\u00a2\u0006\u0002\u00103J\u0018\u00104\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u00105\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u00106\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u001e\u00107\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00182\u0006\u00108\u001a\u000209H\u0086@\u00a2\u0006\u0002\u0010:J \u0010;\u001a\u00020\u001d2\u0006\u00108\u001a\u0002092\u0006\u0010<\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u0018H\u0002J\u0016\u0010>\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010)J\b\u0010?\u001a\u00020\u0018H\u0002J\u000e\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u0014J\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020D0CH\u0086@\u00a2\u0006\u0002\u0010EJ\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010G\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J4\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0I0C2\u0006\u0010J\u001a\u00020\u00182\b\u0010K\u001a\u0004\u0018\u00010\u00182\u0006\u0010L\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010MJ\u0018\u0010N\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010)J \u0010O\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010P\u001a\u00020QH\u0086@\u00a2\u0006\u0002\u0010RJ\u0016\u0010S\u001a\u00020D2\u0006\u0010+\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010T\u001a\u00020D2\u0006\u0010$\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020V0C2\u0006\u0010$\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0016\u0010W\u001a\u00020D2\u0006\u0010X\u001a\u00020YH\u0082@\u00a2\u0006\u0002\u0010ZJ\u0014\u0010[\u001a\b\u0012\u0004\u0012\u00020D0CH\u0086@\u00a2\u0006\u0002\u0010EJ\"\u0010\\\u001a\b\u0012\u0004\u0012\u00020D0C2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180CH\u0082@\u00a2\u0006\u0002\u0010^J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010G\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u0018\u0010`\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010)J\u000e\u0010a\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0018J\u000e\u0010b\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0018J\u0010\u0010c\u001a\u00020\u00182\u0006\u0010d\u001a\u00020\u0014H\u0002JN\u0010e\u001a\u00020f2\u0006\u0010$\u001a\u00020\u00182\u0006\u0010P\u001a\u00020Q2\u0006\u0010g\u001a\u00020\u00182\u0006\u0010h\u001a\u00020\u00182\b\b\u0002\u0010i\u001a\u00020\u001d2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010j\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010kJ\u0016\u0010l\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010)J\u0016\u0010m\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010)J\u001e\u0010n\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00182\u0006\u0010o\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\"J\u001e\u0010p\u001a\u00020q2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010r\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\"J&\u0010s\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010t\u001a\u00020\u00182\u0006\u00108\u001a\u000209H\u0086@\u00a2\u0006\u0002\u0010uR\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006v"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "", "accountManager", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "clock", "Ljava/time/Clock;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Ljava/time/Clock;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;)V", "EMAIL_ADDRESS_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "PASSWORD_PATTERN", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "otpExpiry", "", "otpMaxRetryTimes", "", "otpResendCooldown", "tokenExpiry", "tokenVerifyPath", "", "change2FAStatus", "", "userID", "status", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "username", "newPassword", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeRoleForUser", "userId", "roleToRevoke", "roleToAdd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check2FAStatus", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIfUserExists", "email", "checkPassword", "password", "createUser", "Lcom/facebook/business/cloudbridge/datamodel/user/UserCreationResult;", "createUserFromAuthBackup", "userAuth", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserAuth;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEmptyUser", "deleteUser", "disableOTPForUser", "disableTokenForUser", "context", "Lio/vertx/ext/web/RoutingContext;", "(Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failContext", "statusCode", "msg", "generateOTPForUser", "generateOneTimePassword", "generateToken", "tokenLength", "getAdminUsersForPartner", "", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdminUsersForTenant", "tenantId", "getAllUsers", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "filterText", "exclusiveCursor", "limit", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingOTPForUserIfAny", "getInvitationLink", "emailType", "Lcom/facebook/business/cloudbridge/email/EmailType;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/email/EmailType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "getUserById", "getUserDirectRoles", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "getUserInternal", "account", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;", "(Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsersForPartner", "getUsersForRoles", "roleNames", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUsersForTenant", "getVerifyTokenForUser", "isValidEmail", "isValidPassword", "pluralize", "count", "sendEmail", "Lcom/facebook/business/cloudbridge/email/SendEmailResponse;", "partnerName", "tenantAccountName", "skipActiveUser", "additionalEmailText", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/email/EmailType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setOTPSendTimeForUser", "userHasReachedOTPRateLimit", "userHasRole", "roleName", "verifyOTPForUser", "Lcom/facebook/business/cloudbridge/controlplane/account/dos/OtpValidationResultDO;", "inputOtp", "verifyTokenForUser", "inputToken", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserManager.kt\ncom/facebook/business/cloudbridge/controlplane/account/user/UserManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,591:1\n1557#2:592\n1628#2,3:593\n774#2:596\n865#2,2:597\n1557#2:600\n1628#2,3:601\n1557#2:614\n1628#2,3:615\n774#2:618\n865#2,2:619\n1557#2:621\n1628#2,3:622\n1557#2:625\n1628#2,3:626\n1#3:599\n120#4,10:604\n*S KotlinDebug\n*F\n+ 1 UserManager.kt\ncom/facebook/business/cloudbridge/controlplane/account/user/UserManager\n*L\n123#1:592\n123#1:593,3\n124#1:596\n124#1:597,2\n348#1:600\n348#1:601,3\n531#1:614\n531#1:615,3\n532#1:618\n532#1:619,2\n542#1:621\n542#1:622,3\n570#1:625\n570#1:626,3\n440#1:604,10\n*E\n"})
public class UserManager {
    @NotNull
    private final AccountManagementService accountManager;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final Clock clock;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final Mutex mutex;
    private final long tokenExpiry;
    private final long otpExpiry;
    private final int otpMaxRetryTimes;
    private final long otpResendCooldown;
    @NotNull
    private final String tokenVerifyPath;
    private final Pattern EMAIL_ADDRESS_PATTERN;
    private final Pattern PASSWORD_PATTERN;

    @Inject
    public UserManager(@NotNull AccountManagementService accountManager, @NotNull DomainHelper domainHelper, @NotNull Clock clock, @NotNull SMTPEmailService smtpEmailService) {
        Intrinsics.checkNotNullParameter((Object)accountManager, (String)"accountManager");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        this.accountManager = accountManager;
        this.domainHelper = domainHelper;
        this.clock = clock;
        this.smtpEmailService = smtpEmailService;
        this.mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.tokenExpiry = 86400000L;
        this.otpExpiry = 600000L;
        this.otpMaxRetryTimes = 3;
        this.otpResendCooldown = 60000L;
        this.tokenVerifyPath = "auth/verify/?token=";
        this.EMAIL_ADDRESS_PATTERN = Pattern.compile("[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}\\@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");
        this.PASSWORD_PATTERN = Pattern.compile("^[a-zA-Z0-9~!@#$%^&*_+=-]{12,64}$");
    }

    public /* synthetic */ UserManager(AccountManagementService accountManagementService, DomainHelper domainHelper, Clock clock, SMTPEmailService sMTPEmailService, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            Clock clock2 = Clock.systemUTC();
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"systemUTC(...)");
            clock = clock2;
        }
        this(accountManagementService, domainHelper, clock, sMTPEmailService);
    }

    public final boolean isValidEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        return this.EMAIL_ADDRESS_PATTERN.matcher(email).matches();
    }

    public final boolean isValidPassword(@NotNull String password) {
        Intrinsics.checkNotNullParameter((Object)password, (String)"password");
        return this.PASSWORD_PATTERN.matcher(password).matches();
    }

    @Nullable
    public final Object getAllUsers(@NotNull String filterText, @Nullable String exclusiveCursor, int limit, @NotNull Continuation<? super List<EdgeDTO<User>>> $completion) {
        return this.accountManager.getAllAccounts(filterText, exclusiveCursor, limit, $completion);
    }

    @Nullable
    public final Object getUsersForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<User>> $completion) {
        String viewRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.VIEW, new TenantId(tenantId));
        String manageRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.MANAGE, new TenantId(tenantId));
        String adminRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, new TenantId(tenantId));
        Object[] objectArray = new String[]{viewRoleName, manageRoleName, adminRoleName};
        return this.getUsersForRoles(CollectionsKt.listOf((Object[])objectArray), $completion);
    }

    @Nullable
    public final Object getAdminUsersForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<User>> $completion) {
        String adminRoleName = AdvertiserRole.Companion.buildAdvertiserRoleName(RoleAction.ADMIN, new TenantId(tenantId));
        return this.getUsersForRoles(CollectionsKt.listOf((Object)adminRoleName), $completion);
    }

    @Nullable
    public final Object getUsersForPartner(@NotNull Continuation<? super List<User>> $completion) {
        String viewRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.VIEW);
        String manageRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.MANAGE);
        String adminRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.ADMIN);
        Object[] objectArray = new String[]{viewRoleName, manageRoleName, adminRoleName};
        return this.getUsersForRoles(CollectionsKt.listOf((Object[])objectArray), $completion);
    }

    @Nullable
    public final Object getAdminUsersForPartner(@NotNull Continuation<? super List<User>> $completion) {
        String adminRoleName = AgencyRole.Companion.buildAgencyRoleName(RoleAction.ADMIN);
        return this.getUsersForRoles(CollectionsKt.listOf((Object)adminRoleName), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getUserById(@NotNull String var1_1, @NotNull Continuation<? super User> $completion) {
        if (!($completion instanceof getUserById.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserById(null, (Continuation<? super User>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserById((String)userId, (Continuation<? super AccountConfig>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)v0;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getUserInternal(account, (Continuation<? super User>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUserInternal(AccountConfig var1_1, Continuation<? super User> $completion) {
        if (!($completion instanceof getUserInternal.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$getUserInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = account;
                $continuation.label = 1;
                v0 = this.accountManager.getDirectlyAppliedRolesForUser(account.getAccountId(), (Continuation<? super List<? extends Role>>)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                account = (AccountConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var6_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var11_13 = (Role)item$iv$iv;
                    var13_15 = destination$iv$iv;
                    $i$a$-map-UserManager$getUserInternal$roles$1 = false;
                    var13_15.add(Role.Companion.convert(role));
                }
                $this$filter$iv = (List)destination$iv$iv;
                $i$f$filter = false;
                $this$mapTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    role = (Role)element$iv$iv;
                    $i$a$-filter-UserManager$getUserInternal$roles$2 = false;
                    if (!(role instanceof AgencyRole != false || role instanceof AdvertiserRole != false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                roles = (List)destination$iv$iv;
                return new User(account.getAccountId(), account.getUsername(), account.getStatus(), roles, account.getTemporarilyLocked());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getUser(@NotNull String var1_1, @NotNull Continuation<? super User> $completion) {
        if (!($completion instanceof getUser.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUser(null, (Continuation<? super User>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.getUserInternal(account, (Continuation<? super User>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object changeRoleForUser(@NotNull String var1_1, @Nullable String var2_2, @Nullable String var3_3, @NotNull Continuation<? super Unit> $completion) {
        block12: {
            block11: {
                if (!($completion instanceof changeRoleForUser.1)) ** GOTO lbl-1000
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
                        final /* synthetic */ UserManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.changeRoleForUser(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var5_8 = roleToRevoke;
                        if (var5_8 == null || StringsKt.isBlank((CharSequence)var5_8) != false) break block11;
                        $continuation.L$0 = this;
                        $continuation.L$1 = userId;
                        $continuation.L$2 = roleToRevoke;
                        $continuation.L$3 = roleToAdd;
                        $continuation.label = 1;
                        v0 = this.userHasRole(userId, roleToRevoke, (Continuation<? super Boolean>)$continuation);
                        if (v0 == var8_7) {
                            return var8_7;
                        }
                        ** GOTO lbl30
                    }
                    case 1: {
                        roleToAdd = (String)$continuation.L$3;
                        roleToRevoke = (String)$continuation.L$2;
                        userId = (String)$continuation.L$1;
                        this = (UserManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl30:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        $continuation.L$0 = this;
                        $continuation.L$1 = userId;
                        $continuation.L$2 = roleToAdd;
                        $continuation.L$3 = null;
                        $continuation.label = 2;
                        v1 = this.accountManager.detachRoleToUser(userId, roleToRevoke, (Continuation<? super Unit>)$continuation);
                        if (v1 == var8_7) {
                            return var8_7;
                        }
                        break block11;
                    }
                    case 2: {
                        roleToAdd = (String)$continuation.L$2;
                        userId = (String)$continuation.L$1;
                        this = (UserManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
                        break block11;
                    }
                }
                throw new ElementNotFoundException("The user does not contain the role: " + roleToRevoke);
            }
            if ((var5_8 = (CharSequence)roleToAdd) == null || StringsKt.isBlank((CharSequence)var5_8) != false) break block12;
            $continuation.L$0 = null;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 3;
            v2 = this.accountManager.attachRoleToUser(userId, roleToAdd, (Continuation<? super Unit>)$continuation);
            if (v2 == var8_7) {
                return var8_7;
            }
            ** GOTO lbl61
            {
                case 3: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl61:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createUser(@NotNull String var1_1, @NotNull Continuation<? super UserCreationResult> $completion) {
        if (!($completion instanceof createUser.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createUser(null, (Continuation<? super UserCreationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.label = 1;
                v0 = this.getUser(email, (Continuation<? super User>)$continuation);
                ** if (v0 != var8_5) goto lbl20
lbl19:
                // 1 sources

                return var8_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                email = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    user = (User)v0;
                    var3_6 = new UserCreationResult(user.getId(), true);
                    ** GOTO lbl56
                }
                catch (ElementNotFoundException var4_7) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = email;
                    $continuation.label = 2;
                    v1 = this.accountManager.createUser(email, (Continuation<? super Unit>)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl44
                }
            }
            case 2: {
                email = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.accountManager.getUserByUserName(email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl54
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                accounts = (List)v2;
                var3_6 = new UserCreationResult(((AccountConfig)accounts.get(0)).getAccountId(), false);
lbl56:
                // 2 sources

                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createUserFromAuthBackup(@NotNull UserAuth var1_1, @NotNull Continuation<? super UserCreationResult> $completion) {
        if (!($completion instanceof createUserFromAuthBackup.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createUserFromAuthBackup(null, (Continuation<? super UserCreationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = userAuth;
                $continuation.label = 1;
                v0 = this.getUser(userAuth.getEmail(), (Continuation<? super User>)$continuation);
                ** if (v0 != var8_5) goto lbl20
lbl19:
                // 1 sources

                return var8_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                userAuth = (UserAuth)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    user = (User)v0;
                    var3_6 = new UserCreationResult(user.getId(), true);
                    ** GOTO lbl56
                }
                catch (ElementNotFoundException var4_7) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = userAuth;
                    $continuation.label = 2;
                    v1 = this.accountManager.createUserFromAuthBackup(userAuth, (Continuation<? super Unit>)$continuation);
                    if (v1 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl44
                }
            }
            case 2: {
                userAuth = (UserAuth)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.accountManager.getUserByUserName(userAuth.getEmail(), (Continuation<? super List<AccountConfig>>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl54
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl54:
                // 2 sources

                accounts = (List)v2;
                var3_6 = new UserCreationResult(((AccountConfig)accounts.get(0)).getAccountId(), false);
lbl56:
                // 2 sources

                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getInvitationLink(@NotNull String var1_1, @NotNull EmailType var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getInvitationLink.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInvitationLink(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = emailType;
                $continuation.label = 1;
                v0 = this.domainHelper.getControlPlaneDomain((Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                emailType = (EmailType)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                host = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = emailType;
                $continuation.L$3 = host;
                $continuation.label = 2;
                v1 = this.getVerifyTokenForUser(email, (Continuation<? super String>)$continuation);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                host = (String)$continuation.L$3;
                emailType = (EmailType)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                v2 = (String)v1;
                if (v2 == null) {
                    return null;
                }
                token = v2;
                var6_9 = "https://%s/%s%s&et=%s&email=%s";
                var7_10 = new Object[]{host, this.tokenVerifyPath, token, emailType.getShorthand(), email};
                v3 = String.format(var6_9, Arrays.copyOf(var7_10, var7_10.length));
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"format(...)");
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object sendEmail(@NotNull String var1_1, @NotNull EmailType var2_2, @NotNull String var3_3, @NotNull String var4_4, boolean var5_5, @Nullable String var6_6, @NotNull String var7_7, @NotNull Continuation<? super SendEmailResponse> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CASE]], but top level block is 15[SWITCH]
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

    public static /* synthetic */ Object sendEmail$default(UserManager userManager, String string, EmailType emailType, String string2, String string3, boolean bl, String string4, String string5, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEmail");
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            string4 = null;
        }
        if ((n & 0x40) != 0) {
            string5 = "";
        }
        return userManager.sendEmail(string, emailType, string2, string3, bl, string4, string5, (Continuation<? super SendEmailResponse>)continuation);
    }

    @NotNull
    public final String generateToken(int tokenLength) {
        UUID uuid = UUID.randomUUID();
        ByteBuffer byteBuffer = ByteBuffer.wrap(new byte[tokenLength]);
        Intrinsics.checkNotNullExpressionValue((Object)byteBuffer, (String)"wrap(...)");
        ByteBuffer byteBuffer2 = byteBuffer;
        byteBuffer2.putLong(uuid.getMostSignificantBits());
        byteBuffer2.putLong(uuid.getLeastSignificantBits());
        String string = Base64.getUrlEncoder().withoutPadding().encodeToString(byteBuffer2.array());
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodeToString(...)");
        return string;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getVerifyTokenForUser(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getVerifyTokenForUser.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getVerifyTokenForUser(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                token = this.generateToken(16);
                tokenTimestamp = String.valueOf(this.clock.millis());
                $continuation.L$0 = this;
                $continuation.L$1 = token;
                $continuation.L$2 = tokenTimestamp;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl28
            }
            case 1: {
                tokenTimestamp = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                var7_9 = new Pair[]{TuplesKt.to((Object)"token", (Object)CollectionsKt.listOf((Object)token)), TuplesKt.to((Object)"tokenTimestamp", (Object)CollectionsKt.listOf((Object)tokenTimestamp))};
                $continuation.L$0 = token;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.accountManager.addAttributesToUser(account.getAccountId(), new UserAttributes(MapsKt.mapOf((Pair[])var7_9)), (Continuation<? super Boolean>)$continuation);
                if (v1 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                return (result = ((Boolean)v1).booleanValue()) != false ? token : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object disableTokenForUser(@NotNull String var1_1, @NotNull RoutingContext var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof disableTokenForUser.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.disableTokenForUser(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = context;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                ** if (v0 != var10_6) goto lbl20
lbl19:
                // 1 sources

                return var10_6;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                context = (RoutingContext)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                var5_9 = new String[]{"token", "tokenTimestamp"};
                $continuation.L$0 = this;
                $continuation.L$1 = context;
                $continuation.label = 2;
                v1 = this.accountManager.removeAttributesFromUser(account.getAccountId(), CollectionsKt.listOf((Object[])var5_9), (Continuation<? super Boolean>)$continuation);
                ** if (v1 != var10_6) goto lbl36
lbl35:
                // 1 sources

                return var10_6;
lbl36:
                // 1 sources

                ** GOTO lbl44
            }
            case 2: {
                context = (RoutingContext)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl44:
                    // 2 sources

                    var4_8 = (Boolean)v1;
                }
                catch (ElementNotFoundException var5_10) {
                    msg = "The email address entered is not associated with an account.";
                    statusCode = HttpResponseStatus.BAD_REQUEST.code();
                    var4_8 = this.failContext(context, statusCode, msg);
                }
                return Boxing.boxBoolean((boolean)(var4_8 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object verifyTokenForUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull RoutingContext var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof verifyTokenForUser.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.verifyTokenForUser(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = inputToken;
                $continuation.L$2 = context;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                ** if (v0 != var13_7) goto lbl21
lbl20:
                // 1 sources

                return var13_7;
lbl21:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                context = (RoutingContext)$continuation.L$2;
                inputToken = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                var7_10 = new String[]{"token", "tokenTimestamp"};
                $continuation.L$0 = this;
                $continuation.L$1 = inputToken;
                $continuation.L$2 = context;
                $continuation.label = 2;
                v1 = this.accountManager.getAttributesForUser(account.getAccountId(), CollectionsKt.listOf((Object[])var7_10), (Continuation<? super UserAttributes>)$continuation);
                ** if (v1 != var13_7) goto lbl39
lbl38:
                // 1 sources

                return var13_7;
lbl39:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                context = (RoutingContext)$continuation.L$2;
                inputToken = (String)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    attributes = (UserAttributes)v1;
                    v2 = attributes.getMap().get("token");
                    token = v2 != null ? v2.get(0) : null;
                    v3 = attributes.getMap().get("tokenTimestamp");
                    v4 = v3 != null && (v3 = v3.get(0)) != null && (v3 = v3.toString()) != null ? Boxing.boxLong((long)Long.parseLong((String)v3)) : (tokenTimestamp = null);
                    if (token == null) {
                        msg = "An account has already been created using this email address.";
                        statusCode = HttpResponseStatus.UNAUTHORIZED.code();
                        v5 = this.failContext(context, statusCode, msg);
                    } else if (Intrinsics.areEqual((Object)inputToken, (Object)token)) {
                        v6 = this.clock.millis();
                        v7 = tokenTimestamp;
                        Intrinsics.checkNotNull((Object)v7);
                        if (v6 - v7 < this.tokenExpiry) {
                            v5 = true;
                        } else {
                            msg = "The provided token has expired after 24 hours.";
                            statusCode = HttpResponseStatus.BAD_REQUEST.code();
                            v5 = this.failContext(context, statusCode, msg);
                        }
                    } else {
                        msg = "Invalid token or email address. Please use the latest invite link.";
                        statusCode = HttpResponseStatus.UNAUTHORIZED.code();
                        v5 = this.failContext(context, statusCode, msg);
                    }
                    return Boxing.boxBoolean((boolean)v5);
                }
                catch (ElementNotFoundException var5_9) {
                    msg = "The email address entered is not associated with an account.";
                    statusCode = HttpResponseStatus.BAD_REQUEST.code();
                    return Boxing.boxBoolean((boolean)this.failContext(context, statusCode, msg));
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final String generateOneTimePassword() {
        void $this$mapTo$iv$iv;
        List charPool = CollectionsKt.plus((Collection)CollectionsKt.plus((Iterable)((Iterable)new CharRange('0', '9')), (Iterable)((Iterable)new CharRange('a', 'z'))), (Iterable)((Iterable)new CharRange('A', 'Z')));
        SecureRandom generator = new SecureRandom();
        Iterable $this$map$iv = (Iterable)new IntRange(1, 6);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            int item$iv$iv;
            int n = item$iv$iv = ((IntIterator)iterator).nextInt();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Character.valueOf(((Character)charPool.get(generator.nextInt(charPool.size()))).charValue()));
        }
        return CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object setOTPSendTimeForUser(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setOTPSendTimeForUser.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$setOTPSendTimeForUser(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.accountManager.addAttributesToUser(account.getAccountId(), new UserAttributes(MapsKt.mapOf((Pair)TuplesKt.to((Object)"otpSendTimestamp", (Object)CollectionsKt.listOf((Object)String.valueOf(this.clock.millis()))))), (Continuation<? super Boolean>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object userHasReachedOTPRateLimit(String var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof userHasReachedOTPRateLimit.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$userHasReachedOTPRateLimit(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.accountManager.getAttributesForUser(account.getAccountId(), CollectionsKt.listOf((Object)"otpSendTimestamp"), (Continuation<? super UserAttributes>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl33
            }
            case 2: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                v2 = lastOtpSendTime = (v3 = (attributes = (UserAttributes)v1).getMap().get("otpSendTimestamp")) != null && (v3 = (String)CollectionsKt.firstOrNull(v3)) != null ? StringsKt.toLongOrNull((String)v3) : null;
                if (v2 != null) {
                    ((Number)v2).longValue();
                    $i$a$-let-UserManager$userHasReachedOTPRateLimit$2 = false;
                    v4 = this.clock.millis() - lastOtpSendTime < this.otpResendCooldown;
                } else {
                    v4 = false;
                }
                return Boxing.boxBoolean((boolean)v4);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getExistingOTPForUserIfAny(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getExistingOTPForUserIfAny.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$getExistingOTPForUserIfAny(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                var5_7 = new String[]{"otp", "otpTimestamp"};
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.accountManager.getAttributesForUser(account.getAccountId(), CollectionsKt.listOf((Object[])var5_7), (Continuation<? super UserAttributes>)$continuation);
                if (v1 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                attributes = (UserAttributes)v1;
                v2 = attributes.getMap().get("otp");
                storedOtp = v2 != null ? (String)CollectionsKt.firstOrNull(v2) : null;
                v3 = attributes.getMap().get("otpTimestamp");
                lastOtpCreationTime = v3 != null && (v3 = (String)CollectionsKt.firstOrNull(v3)) != null ? StringsKt.toLongOrNull((String)v3) : null;
                var7_10 = storedOtp;
                if (var7_10 == null || var7_10.length() == 0 || lastOtpCreationTime == null) {
                    return null;
                }
                if (this.clock.millis() - lastOtpCreationTime >= this.otpExpiry) {
                    return null;
                }
                return storedOtp;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object generateOTPForUser(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof generateOTPForUser.1)) ** GOTO lbl-1000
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
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$generateOTPForUser(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.accountManager.getUserByUserName((String)email, (Continuation<? super List<AccountConfig>>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                account = (AccountConfig)((List)v0).get(0);
                otp = this.generateOneTimePassword();
                otpTimestamp = String.valueOf(this.clock.millis());
                var6_9 = new Pair[]{TuplesKt.to((Object)"otp", (Object)CollectionsKt.listOf((Object)otp)), TuplesKt.to((Object)"otpTimestamp", (Object)CollectionsKt.listOf((Object)otpTimestamp)), TuplesKt.to((Object)"otpRemainingAttempts", (Object)CollectionsKt.listOf((Object)String.valueOf(this.otpMaxRetryTimes)))};
                $continuation.L$0 = this;
                $continuation.L$1 = account;
                $continuation.label = 2;
                v1 = this.accountManager.addAttributesToUser(account.getAccountId(), new UserAttributes(MapsKt.mapOf((Pair[])var6_9)), (Continuation<? super Boolean>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl38
            }
            case 2: {
                account = (AccountConfig)$continuation.L$1;
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl38:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.accountManager.getAttributesForUser(account.getAccountId(), CollectionsKt.listOf((Object)"otp"), (Continuation<? super UserAttributes>)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl48
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                if ((v3 = (attributes = (UserAttributes)v2).getMap().get("otp")) == null || (v3 = v3.get(0)) == null) {
                    throw new Exception("Failed to generate OTP");
                }
                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object disableOTPForUser(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof disableOTPForUser.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.disableOTPForUser(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$disableOTPForUser_u24lambda_u248 = var3_6;
                $i$a$-runCatching-UserManager$disableOTPForUser$2 = false;
                $continuation.L$0 = email;
                $continuation.L$1 = $this$disableOTPForUser_u24lambda_u248;
                $continuation.label = 1;
                v0 = $this$disableOTPForUser_u24lambda_u248.accountManager.getUserByUserName(email, (Continuation<? super List<AccountConfig>>)$continuation);
                ** if (v0 != var10_5) goto lbl24
lbl23:
                // 1 sources

                return var10_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-UserManager$disableOTPForUser$2 = false;
                $this$disableOTPForUser_u24lambda_u248 = (UserManager)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                v1 = (AccountConfig)CollectionsKt.firstOrNull((List)((List)v0));
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                account = v1;
                var6_12 = new String[]{"otp", "otpTimestamp", "otpRemainingAttempts"};
                $continuation.L$0 = email;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = $this$disableOTPForUser_u24lambda_u248.accountManager.removeAttributesFromUser(account.getAccountId(), CollectionsKt.listOf((Object[])var6_12), (Continuation<? super Boolean>)$continuation);
                ** if (v2 != var10_5) goto lbl44
lbl43:
                // 1 sources

                return var10_5;
lbl44:
                // 1 sources

                ** GOTO lbl53
            }
            case 2: {
                $i$a$-runCatching-UserManager$disableOTPForUser$2 = false;
                email = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl53:
                    // 2 sources

                    var4_7 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v2)));
                }
                catch (Throwable $i$a$-runCatching-UserManager$disableOTPForUser$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-UserManager$disableOTPForUser$2));
                }
                var3_6 = var4_7;
                v3 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v3 != null) {
                    ex = var4_7 = v3;
                    $i$a$-onFailure-UserManager$disableOTPForUser$3 = false;
                    UserManagerKt.access$getLogger$p().error((Throwable)ex, (Function0)new Function0<Object>(email){
                        final /* synthetic */ String $email;
                        {
                            this.$email = $email;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Unexpected error while disabling OTP for user: " + this.$email;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object verifyOTPForUser(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super OtpValidationResultDO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    @Nullable
    public final Object changePassword(@NotNull String username, @NotNull String newPassword, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.accountManager.updateAccountPassword(username, newPassword, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object checkPassword(@NotNull String username, @NotNull String password, @NotNull Continuation<? super Boolean> $completion) {
        return this.accountManager.checkAccountPassword(username, password, $completion);
    }

    @Nullable
    public final Object change2FAStatus(@NotNull String userID, boolean status, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.accountManager.addAttributesToUser(userID, new UserAttributes(MapsKt.mapOf((Pair)TuplesKt.to((Object)"2FA_ENABLE", (Object)CollectionsKt.listOf((Object)String.valueOf(status))))), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object check2FAStatus(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof check2FAStatus.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.check2FAStatus(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.accountManager.getAttributesForUser(var1_1, CollectionsKt.listOf((Object)"2FA_ENABLE"), (Continuation<? super UserAttributes>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                attributes = (UserAttributes)v0;
                v1 = attributes.getMap().get("2FA_ENABLE");
                return Boxing.boxBoolean((boolean)Boolean.parseBoolean(String.valueOf(v1 != null ? v1.get(0) : null)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object deleteUser(@NotNull String userId, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.accountManager.deleteUser(userId, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getUserDirectRoles(@NotNull String var1_1, @NotNull Continuation<? super List<? extends Role>> $completion) {
        if (!($completion instanceof getUserDirectRoles.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getUserDirectRoles(null, (Continuation<? super List<? extends Role>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.accountManager.getDirectlyAppliedRolesForUser((String)userId, (Continuation<? super List<? extends Role>>)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var5_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var10_13 = (Role)item$iv$iv;
                    var12_15 = destination$iv$iv;
                    $i$a$-map-UserManager$getUserDirectRoles$2 = false;
                    var12_15.add(Role.Companion.convert(role));
                }
                $this$filter$iv = (List)destination$iv$iv;
                $i$f$filter = false;
                $this$mapTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    role = (Role)element$iv$iv;
                    $i$a$-filter-UserManager$getUserDirectRoles$3 = false;
                    if (!(role instanceof AgencyRole != false || role instanceof AdvertiserRole != false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String pluralize(int count) {
        return count > 1 ? "s" : "";
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUsersForRoles(List<String> var1_1, Continuation<? super List<User>> $completion) {
        if (!($completion instanceof getUsersForRoles.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return UserManager.access$getUsersForRoles(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                map = new ConcurrentHashMap<String, User>();
                $this$map$iv = (Iterable)roleNames;
                $i$f$map = false;
                var7_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_14 = (String)item$iv$iv;
                    var14_16 = destination$iv$iv;
                    $i$a$-map-UserManager$getUsersForRoles$jobs$1 = false;
                    var14_16.add(BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)roleName, map, null){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        int label;
                        final /* synthetic */ UserManager this$0;
                        final /* synthetic */ String $roleName;
                        final /* synthetic */ ConcurrentHashMap<String, User> $map;
                        {
                            this.this$0 = $receiver;
                            this.$roleName = $roleName;
                            this.$map = $map;
                            super(2, $completion);
                        }

                        /*
                         * Exception decompiling
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            /*
                             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                             * 
                             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 9[WHILELOOP]
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                             *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                             *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                             *     at org.benf.cfr.reader.bytecode.analysis.types.MethodPrototype.dumpAppropriatelyCastedArgumentString(MethodPrototype.java:562)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.MemberFunctionInvokation.dumpInner(MemberFunctionInvokation.java:63)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredIter.dump(StructuredIter.java:50)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredCase.dump(StructuredCase.java:94)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredSwitch.dump(StructuredSwitch.java:59)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                             *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                             *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                             *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                             *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                             *     at org.benf.cfr.reader.Main.main(Main.java:54)
                             */
                            throw new IllegalStateException("Decompilation failed");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null));
                }
                jobs = (List)destination$iv$iv;
                $continuation.L$0 = map;
                $continuation.label = 1;
                v0 = AwaitKt.joinAll((Collection)jobs, (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl37
            }
            case 1: {
                map = (ConcurrentHashMap<String, User>)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                v1 = map.values();
                Intrinsics.checkNotNullExpressionValue(v1, (String)"<get-values>(...)");
                return CollectionsKt.toList((Iterable)v1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean failContext(RoutingContext context, int statusCode, String msg) {
        UserManagerKt.access$getLogger$p().warn((Function0)new Function0<Object>(msg){
            final /* synthetic */ String $msg;
            {
                this.$msg = $msg;
                super(0);
            }

            public final Object invoke() {
                return this.$msg;
            }
        });
        HttpException e = new HttpException(statusCode, msg);
        context.fail(e.getStatusCode(), (Throwable)e);
        return false;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object userHasRole(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof userHasRole.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.userHasRole(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = roleName;
                $continuation.label = 1;
                v0 = this.getUserDirectRoles((String)userId, (Continuation<? super List<? extends Role>>)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                roleName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                roles = (List)v0;
                $this$map$iv = roles;
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_15 = (Role)item$iv$iv;
                    var14_17 = destination$iv$iv;
                    $i$a$-map-UserManager$userHasRole$2 = false;
                    var14_17.add(role.getName());
                }
                return Boxing.boxBoolean((boolean)((List)destination$iv$iv).contains(roleName));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object checkIfUserExists(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkIfUserExists.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkIfUserExists(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getUser((String)email, (Continuation<? super User>)$continuation);
                ** if (v0 != var7_5) goto lbl18
lbl17:
                // 1 sources

                return var7_5;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    var3_6 = true;
                }
                catch (ElementNotFoundException var4_7) {
                    var3_6 = false;
                }
                return Boxing.boxBoolean((boolean)(var3_6 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteEmptyUser(@Nullable String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteEmptyUser.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ UserManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteEmptyUser(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = (CharSequence)email;
                if (var3_6 == null || StringsKt.isBlank((CharSequence)var3_6) != false) ** GOTO lbl43
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getUser((String)email, (Continuation<? super User>)$continuation);
                ** if (v0 != var6_5) goto lbl21
lbl20:
                // 1 sources

                return var6_5;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                this = (UserManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                user = (User)v0;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.deleteUser(user.getId(), (Continuation<? super Unit>)$continuation);
                ** if (v1 != var6_5) goto lbl34
lbl33:
                // 1 sources

                return var6_5;
lbl34:
                // 1 sources

                ** GOTO lbl43
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (ElementNotFoundException var3_7) {
                    // empty catch block
                }
lbl43:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getUserInternal(UserManager $this, AccountConfig account, Continuation $completion) {
        return $this.getUserInternal(account, (Continuation<? super User>)$completion);
    }

    public static final /* synthetic */ Object access$setOTPSendTimeForUser(UserManager $this, String email, Continuation $completion) {
        return $this.setOTPSendTimeForUser(email, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$userHasReachedOTPRateLimit(UserManager $this, String email, Continuation $completion) {
        return $this.userHasReachedOTPRateLimit(email, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getExistingOTPForUserIfAny(UserManager $this, String email, Continuation $completion) {
        return $this.getExistingOTPForUserIfAny(email, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$generateOTPForUser(UserManager $this, String email, Continuation $completion) {
        return $this.generateOTPForUser(email, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getUsersForRoles(UserManager $this, List roleNames, Continuation $completion) {
        return $this.getUsersForRoles(roleNames, (Continuation<? super List<User>>)$completion);
    }

    public static final /* synthetic */ AccountManagementService access$getAccountManager$p(UserManager $this) {
        return $this.accountManager;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EmailType.values().length];
            try {
                nArray[EmailType.ADVANCED_MATCHING_ENABLED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.FB_LOGIN_ID_ENABLED.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.OTP.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.USER_INVITATION.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.ACCOUNT_INVITATION.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.RESET_PASSWORD.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EmailType.TEST.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

