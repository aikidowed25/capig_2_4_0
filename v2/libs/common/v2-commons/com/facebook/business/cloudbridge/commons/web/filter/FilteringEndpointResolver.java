/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Future
 *  io.vertx.core.net.Address
 *  io.vertx.core.net.SocketAddress
 *  io.vertx.core.net.endpoint.ServerEndpoint
 *  io.vertx.core.spi.endpoint.EndpointBuilder
 *  io.vertx.core.spi.endpoint.EndpointResolver
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web.filter;

import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.filter.AddressRestrictedException;
import io.vertx.core.Future;
import io.vertx.core.net.Address;
import io.vertx.core.net.SocketAddress;
import io.vertx.core.net.endpoint.ServerEndpoint;
import io.vertx.core.spi.endpoint.EndpointBuilder;
import io.vertx.core.spi.endpoint.EndpointResolver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0005B-\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0012J\u0015\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0014\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00028\u0001H\u0016\u00a2\u0006\u0002\u0010\u0018J,\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001fH\u0016R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/commons/web/filter/FilteringEndpointResolver;", "S", "T", "", "Lio/vertx/core/net/endpoint/ServerEndpoint;", "Lio/vertx/core/spi/endpoint/EndpointResolver;", "Lio/vertx/core/net/SocketAddress;", "delegate", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "(Lio/vertx/core/spi/endpoint/EndpointResolver;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;)V", "addressOf", "server", "(Ljava/lang/Object;)Lio/vertx/core/net/SocketAddress;", "close", "", "dispose", "data", "(Ljava/lang/Iterable;)V", "endpoint", "state", "(Ljava/lang/Iterable;)Ljava/lang/Iterable;", "isValid", "", "(Ljava/lang/Iterable;)Z", "resolve", "Lio/vertx/core/Future;", "address", "builder", "Lio/vertx/core/spi/endpoint/EndpointBuilder;", "tryCast", "Lio/vertx/core/net/Address;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class FilteringEndpointResolver<S, T extends Iterable<? extends ServerEndpoint>>
implements EndpointResolver<SocketAddress, S, T, T> {
    @NotNull
    private final EndpointResolver<SocketAddress, S, T, T> delegate;
    @NotNull
    private final WebRequestScreener webRequestScreener;

    public FilteringEndpointResolver(@NotNull EndpointResolver<SocketAddress, S, T, T> delegate, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter(delegate, (String)"delegate");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.delegate = delegate;
        this.webRequestScreener = webRequestScreener;
    }

    @NotNull
    public Future<T> resolve(@NotNull SocketAddress address, @Nullable EndpointBuilder<T, S> builder) {
        Intrinsics.checkNotNullParameter((Object)address, (String)"address");
        Future future = this.delegate.resolve((Address)address, builder).map(arg_0 -> FilteringEndpointResolver.resolve$lambda$0((Function1)new Function1<T, T>(this, address){
            final /* synthetic */ FilteringEndpointResolver<S, T> this$0;
            final /* synthetic */ SocketAddress $address;
            {
                this.this$0 = $receiver;
                this.$address = $address;
                super(1);
            }

            /*
             * WARNING - void declaration
             */
            public final T invoke(T results) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                WebRequestScreener webRequestScreener = FilteringEndpointResolver.access$getWebRequestScreener$p(this.this$0);
                String string = this.$address.host();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"host(...)");
                boolean isHostBlocked = webRequestScreener.isHostRestricted(string);
                if (isHostBlocked) {
                    throw new AddressRestrictedException(this.$address.host() + " host is restricted");
                }
                Intrinsics.checkNotNull(results);
                T t = results;
                FilteringEndpointResolver<S, T> filteringEndpointResolver = this.this$0;
                boolean $i$f$filter = false;
                void var7_6 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList<E>();
                boolean $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    ServerEndpoint it = (ServerEndpoint)element$iv$iv;
                    boolean bl = false;
                    WebRequestScreener webRequestScreener2 = FilteringEndpointResolver.access$getWebRequestScreener$p(filteringEndpointResolver);
                    String string2 = it.address().host();
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"host(...)");
                    if (!webRequestScreener2.isHostRestricted(string2)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List blockedIps = (List)destination$iv$iv;
                if (!((Collection)blockedIps).isEmpty()) {
                    throw new AddressRestrictedException(blockedIps + " for " + this.$address.host() + " is restricted");
                }
                return results;
            }
        }, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"map(...)");
        return future;
    }

    @NotNull
    public SocketAddress tryCast(@NotNull Address address) {
        Intrinsics.checkNotNullParameter((Object)address, (String)"address");
        Address address2 = this.delegate.tryCast(address);
        Intrinsics.checkNotNullExpressionValue((Object)address2, (String)"tryCast(...)");
        return (SocketAddress)address2;
    }

    public void close() {
        this.delegate.close();
    }

    public void dispose(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, (String)"data");
        this.delegate.dispose(data);
    }

    public boolean isValid(@NotNull T state) {
        Intrinsics.checkNotNullParameter(state, (String)"state");
        return this.delegate.isValid(state);
    }

    @NotNull
    public T endpoint(@NotNull T state) {
        Intrinsics.checkNotNullParameter(state, (String)"state");
        Object object = this.delegate.endpoint(state);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"endpoint(...)");
        return (T)((Iterable)object);
    }

    @NotNull
    public SocketAddress addressOf(S server) {
        SocketAddress socketAddress = this.delegate.addressOf(server);
        Intrinsics.checkNotNullExpressionValue((Object)socketAddress, (String)"addressOf(...)");
        return socketAddress;
    }

    private static final Iterable resolve$lambda$0(Function1 $tmp0, Object p0) {
        return (Iterable)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ WebRequestScreener access$getWebRequestScreener$p(FilteringEndpointResolver $this) {
        return $this.webRequestScreener;
    }
}

