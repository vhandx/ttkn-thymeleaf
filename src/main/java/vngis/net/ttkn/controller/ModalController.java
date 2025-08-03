package vngis.net.ttkn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import vngis.net.ttkn.entity.Articles;
import vngis.net.ttkn.service.ArticleService;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ModalController {

    @GetMapping("/modal")
    public String modal(String id) {
        return "modal/login";
    }
}