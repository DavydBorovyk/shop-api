package com.example.shopapi;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OperationsController {

    private final JdbcTemplate jdbc;

    public OperationsController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public record SaleRequest(int goodId, int checkNo, int quantity) {}


    @PostMapping("/sales")
    public Map<String, String> addSale(@RequestBody SaleRequest r) {
        jdbc.update("EXEC dbo.usp_ins_sale ?, ?, ?", r.goodId(), r.checkNo(), r.quantity());
        return Map.of("status", "Продаж оброблено");
    }


    @PostMapping("/departments/{id}/reduce-prices")
    public Map<String, String> reducePrices(@PathVariable int id, @RequestParam double percent) {
        jdbc.update("EXEC dbo.usp_reduce_prices ?, ?", id, percent);
        return Map.of("status", "Ціни оновлено");
    }

    @GetMapping("/functions/count-goods")
    public Map<String, Object> countGoods(@RequestParam double price) {
        Integer count = jdbc.queryForObject("SELECT dbo.count_goods(?)", Integer.class, price);
        return Map.of("price", price, "count", count);
    }


    @GetMapping("/functions/max-check")
    public List<Map<String, Object>> maxCheck(@RequestParam String producer) {
        return jdbc.queryForList("SELECT RESULT FROM dbo.max_check_by_producer(?)", producer);
    }
}