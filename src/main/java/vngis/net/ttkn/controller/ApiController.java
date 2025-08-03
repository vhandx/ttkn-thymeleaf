package vngis.net.ttkn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    @GetMapping("/fetch-top10-area")
    public ResponseEntity<Map<String, String>> getUsers() {

        Map<String, String> response = new HashMap<>();

        String a = "{\"labels\":[\"Thái Bình\",\"TP. Hà Nội\",\"Kiên Giang\",\"Ninh Bình\",\"An Giang\",\"Long An\",\"Nam Định\",\"Đồng Tháp\",\"Cần Thơ\",\"Sóc Trăng\",\"Hậu Giang\",\"Hưng Yên\",\"Hải Phòng\",\"Tiền Giang\",\"Bạc Liêu\",\"Vĩnh Phúc\",\"Trà Vinh\",\"Hà Nam\",\"Bắc Ninh\",\"Vĩnh Long\",\"Quảng Ninh\"],\"datasets\":[{\"label\":\"Tỉnh\",\"data\":[71000.0,57479.0,54940.0,53500.0,45320.0,43810.0,42410.0,39140.0,38870.0,34830.0,32220.0,22316.0,21740.0,19670.0,14960.0,11190.4,10540.0,8606.4,5100.0,3380.0,675.0]}]}";
        String b = "{\"labels\":[\"TP. Hà Nội\",\"Vĩnh Phúc\",\"Vĩnh Long\",\"Quảng Ninh\",\"Bắc Ninh\",\"Hải Phòng\",\"Tiền Giang\",\"Trà Vinh\",\"Hưng Yên\",\"Cà Mau\",\"Hải Dương\",\"Hà Nam\",\"Ninh Bình\",\"Hậu Giang\",\"Bạc Liêu\",\"Tp. Hà Nội\",\"Cần Thơ\",\"Nam Định\",\"Thái Bình\",\"Sóc Trăng\",\"Long An\",\"An Giang\",\"Đồng Tháp\",\"Kiên Giang\"],\"datasets\":[{\"label\":\"Tỉnh\",\"data\":[8463.0,19011.4,20050.0,20450.0,26500.0,26592.0,29510.0,29610.0,31227.0,32390.0,35500.0,35734.0,36393.0,40010.0,46000.0,48338.8,50020.0,70409.0,73500.0,88030.0,125015.0,152200.0,162010.0,200120.0]}]}";

        response.put("province_area", a);
        response.put("potential_area", b);

        response.put("province_2","{\"labels\":[\"Bắc Ninh\",\"Hải Phòng\",\"Hà Nam\",\"Hưng Yên\",\"Nam Định\",\"Ninh Bình\",\"Quảng Ninh\",\"Thái Bình\",\"TP. Hà Nội\",\"Vĩnh Phúc\"],\"datasets\":[{\"label\":\"Vùng 2 - Diện tích tưới tiềm năng\",\"data\":[5100.0,21740.0,8606.4,22316.0,42410.0,53500.0,675.0,71000.0,57479.0,11190.4],\"borderColor\":\"\",\"backgroundColor\":\"\",\"order\":1},{\"label\":\"Vùng 2 - Năng suất\",\"data\":[50.40,56.00,40.32,63.00,62.42,75.60,10.28,52.16,111.60,56.70],\"borderColor\":\"\",\"backgroundColor\":\"\",\"order\":2},{\"label\":\"Vùng 2 - Sản lượng\",\"data\":[32130.000,152180.000,57835.008,140590.800,260103.780,288900.000,3469.500,462920.000,356369.800,70499.520],\"borderColor\":\"\",\"backgroundColor\":\"\",\"type\":\"line\",\"order\":0}]}");

        response.put("province_6","{\"labels\":[\"An Giang\",\"Bạc Liêu\",\"Cần Thơ\",\"Đồng Tháp\",\"Hậu Giang\",\"Kiên Giang\",\"Long An\",\"Sóc Trăng\",\"Tiền Giang\",\"Trà Vinh\",\"Vĩnh Long\"],\"datasets\":[{\"label\":\"Vùng 6 - Diện tích tưới tiềm năng\",\"data\":[45320.0,14960.0,38870.0,39140.0,32220.0,54940.0,43810.0,34830.0,19670.0,10540.0,3380.0],\"borderColor\":\"\",\"backgroundColor\":\"\",\"order\":1},{\"label\":\"Vùng 6 - Năng suất\",\"data\":[69.00,32.10,29.60,109.50,75.60,148.80,61.70,37.62,45.00,67.50,28.80],\"borderColor\":\"\",\"backgroundColor\":\"\",\"order\":2},{\"label\":\"Vùng 6 - Sản lượng\",\"data\":[312708.000,96043.200,287638.000,285722.000,202986.000,340628.000,270307.700,218384.100,147525.000,79050.000,24336.000],\"borderColor\":\"\",\"backgroundColor\":\"\",\"type\":\"line\",\"order\":0}]}");


        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
