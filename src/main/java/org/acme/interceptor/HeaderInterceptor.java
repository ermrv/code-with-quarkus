package org.acme.interceptor;

import jakarta.annotation.Priority;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.container.ResourceInfo;
import org.jboss.logging.Logger;

@Provider
@Priority(Priorities.USER) // choose a sensible order in the chain
public class HeaderInterceptor implements ContainerRequestFilter {

    private static final Logger LOG = Logger.getLogger(HeaderInterceptor.class);


    @Context
    ResourceInfo resourceInfo; // only populated after matching

    @Override
    public void filter(ContainerRequestContext requestContext) {
        final String method = requestContext.getMethod();
        final String path   = requestContext.getUriInfo().getPath();

        String targetClass  = (resourceInfo != null && resourceInfo.getResourceClass() != null)
                ? resourceInfo.getResourceClass().getName()
                : "<unknown>";

        String targetMethod = (resourceInfo != null && resourceInfo.getResourceMethod() != null)
                ? resourceInfo.getResourceMethod().getName()
                : "<unknown>";

        LOG.infof("Matched request: %s %s -> %s#%s", method, path, targetClass, targetMethod);
    }
}
