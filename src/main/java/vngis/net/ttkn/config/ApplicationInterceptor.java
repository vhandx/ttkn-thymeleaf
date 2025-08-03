package vngis.net.ttkn.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import vngis.net.ttkn.service.CarouselService;
import vngis.net.ttkn.service.MenusService;

@Component
@RequiredArgsConstructor
public class ApplicationInterceptor implements HandlerInterceptor {

    private final MenusService menusService;
    private final CarouselService carouselService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        request.setAttribute("currentUri", "/");
        request.setAttribute("menus", menusService.findAllByStatusIs());
        request.setAttribute("carousels", carouselService.findAllByStatusOrderBySeq());
        return true;
    }
}