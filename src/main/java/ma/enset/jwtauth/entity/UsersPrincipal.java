package ma.enset.jwtauth.entity;

import lombok.AllArgsConstructor;
import ma.enset.jwtauth.enumiration.Permissions;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor
public class UsersPrincipal implements UserDetails {

    private Users users;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_"+users.getRole().name()));
        authorities.addAll(users.getRole().getPermissions().stream().map(
                permissions -> new SimpleGrantedAuthority(permissions.name())
        ).collect(Collectors.toSet()));
        return authorities;
    }

    @Override
    public String getPassword() {
        return users.getPassword();
    }

    @Override
    public String getUsername() {
        return users.getUserName();
    }

    @Override
    public boolean isEnabled() {
        return users.isActive();
    }


}
