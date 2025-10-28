package toko_novel.controller;

import toko_novel.core.Main;
import toko_novel.models.Novel;
import toko_novel.services.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/keranjang")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String showCart(HttpSession session, Model model) {
        model.addAttribute("cartItems", cartService.getAllItems(session));

        double total = cartService.getTotal(session);
        Locale indonesianLocale = new Locale("in", "ID");
        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(indonesianLocale);

        rupiahFormat.setMaximumFractionDigits(0);

        model.addAttribute("totalFormatted", rupiahFormat.format(total));

        return "shop/keranjang";
    }

    @PostMapping("/tambah/{novelId}")
    public String addToCart(@PathVariable("novelId") int novelId, HttpSession session) {
        List<Novel> allNovels = Main.getAllNovels();
        if (novelId >= 0 && novelId < allNovels.size()) {
            Novel novel = allNovels.get(novelId);
            cartService.addItem(session, novelId, novel);
        }
        return "redirect:/keranjang";
    }

    @PostMapping("/tambahSatu/{novelId}")
    public String tambahSatu(@PathVariable("novelId") int novelId, HttpSession session) {
        cartService.tambahSatuItem(session, novelId);
        return "redirect:/keranjang";
    }

    @PostMapping("/kurangSatu/{novelId}")
    public String kurangSatu(@PathVariable("novelId") int novelId, HttpSession session) {
        cartService.kurangSatuItem(session, novelId);
        return "redirect:/keranjang";
    }

    @PostMapping("/hapus/{novelId}")
    public String removeFromCart(@PathVariable("novelId") int novelId, HttpSession session) {
        cartService.removeItem(session, novelId);
        return "redirect:/keranjang";
    }

}