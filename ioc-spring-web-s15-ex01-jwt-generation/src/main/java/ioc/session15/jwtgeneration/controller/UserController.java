package ioc.session15.jwtgeneration.controller;

import ioc.session15.jwtgeneration.dto.request.RoleUpdateRequest;
import ioc.session15.jwtgeneration.entity.User;
import ioc.session15.jwtgeneration.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PutMapping("/{id}/role")
    public ResponseEntity<String> updateRole(@PathVariable Long id, @RequestBody RoleUpdateRequest request) {
        userService.changeRole(id, request.getRole());
        return ResponseEntity.ok("Role updated successfully");
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser() {
        User user = userService.getCurrentUser();
        // Hide password for security reasons before returning
        user.setPassword(null); 
        return ResponseEntity.ok(user);
    }
}
