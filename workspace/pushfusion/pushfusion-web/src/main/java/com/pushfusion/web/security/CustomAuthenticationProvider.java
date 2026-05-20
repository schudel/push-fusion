package com.pushfusion.web.security;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import com.pushfusion.core.domain.user.User;
import com.pushfusion.core.service.user.PermissionService;
import com.pushfusion.core.service.user.UserService;
import com.pushfusion.core.utilities.EncryptionHelper;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
    @Autowired
    private UserService userService;
    
    @Autowired
    private PermissionService permissionService;
    
	@Override
	public boolean supports(Class<?> authentication) {
		 return authentication.equals(UsernamePasswordAuthenticationToken.class);
	}
 
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
    	if(userService.count() == 0) {
    		userService.initializeAdministrator();
    	}
    	//permissionService.updatePermissionsInDatabase();
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();
        String encriptedPassword = EncryptionHelper.getEncryptedPassword(password);
        User user = userService.findUserByUsername(username);
        if (user == null) {
            throw new BadCredentialsException("Username not found.");
        }
        if (!encriptedPassword.equals(user.getPassword())) {
            throw new BadCredentialsException("Wrong password.");
        }
        Collection<? extends GrantedAuthority> authorities = user.getAuthorities();
        return new UsernamePasswordAuthenticationToken(username, encriptedPassword, authorities);
    }
}