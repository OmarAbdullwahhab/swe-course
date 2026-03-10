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

import com.swe.cos.domain.entities.User;
import com.swe.cos.domain.enums.UserType;
import com.swe.cos.domain.repository.UserRepository;
import com.swe.cos.domain.services.HashingService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;

@Configuration
public class UserSeeding {

    @Autowired
    private HashingService  hashingService;

    @Autowired
    private UserRepository userRepository;

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(UserSeeding.class);

    @EventListener
    public void onStartUp(ContextRefreshedEvent event) {
        var admin = this.userRepository.findOneByUserId("admin");
        if(admin == null){
            admin = new User();
            admin.setUserId("admin");
            admin.setName("System Administrator");
            admin.setEmail("admin@cos");
            var salt = this.hashingService.getEncodedSalt();
            var pass = this.hashingService.hash("admin", salt);
            admin.setPassword(pass);
            admin.setPasswordSalt(salt);
            admin.setUserType(UserType.SYSTEM);
            this.userRepository.save(admin);
            logger.info("Admin user created");
        }
        else{
            logger.info("Admin user already exists");
        }
    }
}
