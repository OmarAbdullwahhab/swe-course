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
package com.swe.cos.web.utils;

import com.swe.cos.domain.enums.UserType;
import com.swe.cos.web.config.CosSecurityUser;

public class ViewSecurityUtils {

    public static boolean isAdmin(CosSecurityUser user) {
        if(user == null) return false;
        return UserType.SYSTEM.name().equalsIgnoreCase(user.getRole());
    }
    public static boolean isInRole(CosSecurityUser user, String roles) {
        if(user == null) return false;
        if(roles == null || roles.isBlank()) return false;
        var rolesArray = roles.split(",");
        if(rolesArray.length > UserType.values().length) return false;

        for(var role : rolesArray) {
             if(role.equalsIgnoreCase(user.getRole()))
                 return true;
        }
        return false;
    }
}
