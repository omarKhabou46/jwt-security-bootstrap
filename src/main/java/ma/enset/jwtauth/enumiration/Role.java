package ma.enset.jwtauth.enumiration;

import java.util.HashSet;
import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.READ, Permissions.WRITE, Permissions.DELETE)),
    USER(Set.of(Permissions.READ));

    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
