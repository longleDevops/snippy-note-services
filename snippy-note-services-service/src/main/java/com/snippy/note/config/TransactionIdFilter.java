package com.snippy.note.config;

import org.slf4j.MDC;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

@Component
public class TransactionIdFilter extends OncePerRequestFilter {

    private static final String HEADER = "X-Transaction-Id";
    private static final String MDC_KEY = "txid";

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain chain) throws IOException, javax.servlet.ServletException {

        String txid = request.getHeader(HEADER);
        if (txid == null || txid.isBlank()) {
            txid = UUID.randomUUID().toString();
        }

        MDC.put(MDC_KEY, txid);
        response.addHeader(HEADER, txid);

        try {
            chain.doFilter(request, response);
        } finally {
            MDC.remove(MDC_KEY);
        }
    }
}
