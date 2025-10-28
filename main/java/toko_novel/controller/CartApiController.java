package toko_novel.controller;

import toko_novel.core.Main;
import toko_novel.models.Novel;
import toko_novel.services.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/keranjang")
public class CartApiController {

    @Autowired
    private CartService cartService;

    @PostMapping("/tambah/{novelId}")
    public ResponseEntity<Map<String, Object>> addToCart(@PathVariable("novelId") int novelId, HttpSession session) {
        List<Novel> allNovels = Main.getAllNovels();
        if (novelId >= 0 && novelId < allNovels.size()) {
            Novel novel = allNovels.get(novelId);
            cartService.addItem(session, novelId, novel);

            return ResponseEntity.ok(Map.of("success", true, "message", "Novel berhasil ditambahkan!"));
        }

        return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Novel tidak ditemukan."));
    }
}