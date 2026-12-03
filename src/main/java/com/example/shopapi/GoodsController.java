package com.example.shopapi;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/goods")
public class GoodsController {

    private final JdbcTemplate jdbc;

    public GoodsController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Список усіх товарів
    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList(
                "SELECT GOOD_ID, NAME, PRICE, QUANTITY, PRODUCER, DEPT_ID, DESCRIPTION " +
                        "FROM Goods ORDER BY GOOD_ID");
    }

    // Один товар: дані товару, його відділ і всі його продажі
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getOne(@PathVariable int id) {
        List<Map<String, Object>> goods = jdbc.queryForList(
                "SELECT g.GOOD_ID, g.NAME, g.PRICE, g.QUANTITY, g.PRODUCER, g.DESCRIPTION, " +
                        "       d.DEPT_ID, d.NAME AS DEPT_NAME " +
                        "FROM Goods g LEFT JOIN Departments d ON d.DEPT_ID = g.DEPT_ID " +
                        "WHERE g.GOOD_ID = ?", id);

        if (goods.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<Map<String, Object>> sales = jdbc.queryForList(
                "SELECT SALE_ID, CHECK_NO, CONVERT(varchar(10), DATE_SALE, 23) AS DATE_SALE, QUANTITY " +
                        "FROM Sales WHERE GOOD_ID = ? ORDER BY SALE_ID", id);

        Map<String, Object> result = new LinkedHashMap<>(goods.get(0));
        result.put("sales", sales);
        return ResponseEntity.ok(result);
    }
}