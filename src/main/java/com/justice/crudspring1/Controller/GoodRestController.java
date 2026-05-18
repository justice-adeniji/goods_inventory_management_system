// package com.justice.crudspring1.Controller;

// import com.justice.crudspring1.Model.Good;
// import com.justice.crudspring1.Services.GoodServices;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/goods")
// public class GoodRestController {

//     @Autowired
//     private GoodServices goodServices;

//     @GetMapping
//     public List<Good> getAllGoods() {
//         return goodServices.viewAllGoods();
//     }

//     @PostMapping
//     public Good createGood(@RequestBody Good good) {
//         return goodServices.saveGood(good);
//     }

//     @PutMapping("/{id}")
//     public Good updateGood(@PathVariable Integer id, @RequestBody Good good) {
//         Good existing = goodServices.viewGoodById(id);
//         if (existing != null) {
//             existing.setName(good.getName());
//             existing.setCategory(good.getCategory());
//             existing.setPrice(good.getPrice());
//             existing.setStockQuantity(good.getStockQuantity());
//             return goodServices.saveGood(existing);
//         }
//         return null;
//     }

//     @DeleteMapping("/{id}")
//     public void deleteGood(@PathVariable Integer id) {
//         goodServices.delGood(id);
//     }
// }