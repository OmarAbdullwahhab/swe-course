/*
MIT License

Copyright (c) 2026 Omar Abdullwahhab

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
 */
package com.swe.cos.web.config;

import com.swe.cos.domain.repository.UserRepository;
import com.swe.cos.domain.services.HashingService;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Service
public class CosAuthService implements AuthenticationProvider {

    private static final Logger logger = LoggerFactory.getLogger(CosAuthService.class);

    private final UserRepository userRepository;
    private final HashingService hashingService;

    public CosAuthService(UserRepository userRepository, HashingService hashingService) {
        this.userRepository = userRepository;
        this.hashingService = hashingService;
    }

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        if (!(authentication instanceof CosAuthentication authn)) {
            return null; // let other providers try --> Dangerous if we have only one provider (such as in our case).
        }

        final String userId = authn.getUserId();
        if (userId == null || userId.isBlank()) {
            throw new BadCredentialsException("Bad credentials");
        }

        try {
            var found = userRepository.findOneByUserId(userId);

            // Always fail with the same exception for "not found" and "wrong password"
            if (found == null) {
                throw new BadCredentialsException("Bad credentials");
            }

            String computed = hashingService.hash(authn.getPassword(), found.getPasswordSalt());
            if (computed == null) {
                throw new AuthenticationServiceException("Password hashing failed");
            }

            boolean matches = MessageDigest.isEqual(
                    computed.getBytes(StandardCharsets.UTF_8),
                    found.getPassword().getBytes(StandardCharsets.UTF_8)
            );

            if (!matches) {
                throw new BadCredentialsException("Bad credentials");
            }

            CosSecurityUser user = new CosSecurityUser(found, true);
            user.setPassword("");          // don’t keep credentials around
            user.setAuthenticated(true);

            logger.debug("Authentication succeeded for userId={}", userId);
            return new CosAuthentication(user);

        } catch (AuthenticationException ex) {
            logger.debug("Authentication failed for userId={}", userId);
            throw ex;
        } catch (Exception ex) {
            // Don’t leak details to the client; do log for troubleshooting
            logger.error("Authentication error for userId={}", userId, ex);
            throw new AuthenticationServiceException("Authentication error", ex);
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return CosAuthentication.class.isAssignableFrom(authentication);
    }


}