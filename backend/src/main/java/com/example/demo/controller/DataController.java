package com.example.demo.controller;

import com.example.demo.entity.SaleData;
import com.example.demo.repository.SaleDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow requests from frontend
public class DataController {

    @Autowired
    private SaleDataRepository repository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        if ("admin".equals(username) && "123456".equals(password)) {
            Map<String, String> response = new HashMap<>();
            response.put("token", "fake-jwt-token-for-demo");
            response.put("message", "登录成功");
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body("用户名或密码错误");
        }
    }

    @GetMapping("/analysis")
    public ResponseEntity<?> getAnalysisData() {
        List<SaleData> allData = repository.findAll();

        // 1. Bar Chart: Total sales by Category
        Map<String, Double> categorySales = allData.stream()
                .collect(Collectors.groupingBy(
                        SaleData::getCategory,
                        Collectors.summingDouble(data -> data.getAmount().doubleValue())
                ));

        // 2. Pie Chart: Sales distribution by Region
        Map<String, Double> regionSales = allData.stream()
                .collect(Collectors.groupingBy(
                        SaleData::getRegion,
                        Collectors.summingDouble(data -> data.getAmount().doubleValue())
                ));

        // 3. Line Chart: Sales trend by Date
        Map<String, Double> dateSales = allData.stream()
                .collect(Collectors.groupingBy(
                        data -> data.getSaleDate().toString(),
                        Collectors.summingDouble(data -> data.getAmount().doubleValue())
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("categorySales", categorySales);
        response.put("regionSales", regionSales);
        response.put("dateSales", dateSales);

        return ResponseEntity.ok(response);
    }
}
