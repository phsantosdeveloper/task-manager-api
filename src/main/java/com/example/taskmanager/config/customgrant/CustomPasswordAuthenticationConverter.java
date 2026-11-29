package com.example.taskmanager.config.customgrant;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2ErrorCodes;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CustomPasswordAuthenticationConverter implements AuthenticationConverter {

    private static final String ERROR_URI = "https://datatracker.ietf.org/doc/html/rfc6749#section-5.2";

    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";

    @Override
    public Authentication convert(HttpServletRequest request) {
        String grantType = request.getParameter(OAuth2ParameterNames.GRANT_TYPE);
        if (!CustomPasswordAuthenticationToken.PASSWORD.getValue().equals(grantType)) {
            return null;
        }

        String username = request.getParameter(USERNAME);
        if (!StringUtils.hasText(username)) {
            throwInvalidRequest(USERNAME);
        }

        String password = request.getParameter(PASSWORD);
        if (!StringUtils.hasText(password)) {
            throwInvalidRequest(PASSWORD);
        }

        Set<String> requestedScopes = null;
        String scope = request.getParameter(OAuth2ParameterNames.SCOPE);
        if (StringUtils.hasText(scope)) {
            requestedScopes = new HashSet<>(Arrays.asList(StringUtils.delimitedListToStringArray(scope, " ")));
        }

        Map<String, Object> additionalParameters = new HashMap<>();
        request.getParameterMap().forEach((key, value) -> {
            if (!key.equals(OAuth2ParameterNames.GRANT_TYPE)
                    && !key.equals(USERNAME)
                    && !key.equals(PASSWORD)
                    && !key.equals(OAuth2ParameterNames.SCOPE)) {
                additionalParameters.put(key, value.length == 1 ? value[0] : value);
            }
        });

        Authentication clientPrincipal = SecurityContextHolder.getContext().getAuthentication();

        return new CustomPasswordAuthenticationToken(clientPrincipal, username, password, requestedScopes, additionalParameters);
    }

    private static void throwInvalidRequest(String parameterName) {
        OAuth2Error error = new OAuth2Error(OAuth2ErrorCodes.INVALID_REQUEST,
                "OAuth 2.0 Parameter: " + parameterName, ERROR_URI);
        throw new OAuth2AuthenticationException(error);
    }
}
