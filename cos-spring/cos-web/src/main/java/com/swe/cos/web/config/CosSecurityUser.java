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
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CosSecurityUser {

    private String id;
    private String userId = "";
    private String userName = "";
    private String password = "";
    private String role = "";
    private boolean authenticated = false;

    public CosSecurityUser() {
    }
    public CosSecurityUser(String userId, String userName, String password, String role) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.role = role;
    }
    public CosSecurityUser(User cosUser) {
        if(cosUser != null) {
            id = cosUser.getId();
            userId = cosUser.getUserId();
            userName = cosUser.getName();
            password = cosUser.getPassword();
            role = cosUser.getUserType().name();
        }
    }

    public CosSecurityUser(User cosUser, boolean authenticated) {
        this(cosUser);
        this.authenticated = authenticated;
    }

}
