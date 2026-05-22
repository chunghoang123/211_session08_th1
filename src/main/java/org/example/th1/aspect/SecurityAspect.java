package org.example.th1.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* org.example.th1.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdminRole(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException(
                "Truy cập bị từ chối: User '" + username + "' với quyền '" + role + "' không được phép xóa sản phẩm. Yêu cầu quyền ADMIN."
            );
        }
    }
}
