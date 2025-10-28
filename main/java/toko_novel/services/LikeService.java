package toko_novel.services;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import toko_novel.core.Main;
import toko_novel.models.Novel;
import toko_novel.models.NovelView;

@Service
public class LikeService {
    private static final String LIKE_SESSION_KEY = "likedNovels";

    @SuppressWarnings("unchecked")
    private Set<Integer> getLikedIds(HttpSession session) {
        Set<Integer> likedIds = (Set<Integer>) session.getAttribute(LIKE_SESSION_KEY);
        if (likedIds == null) {
            likedIds = new HashSet<>();
            session.setAttribute(LIKE_SESSION_KEY, likedIds);
        }
        return likedIds;
    }
    public boolean toggleLike(HttpSession session, int novelId) {
        Set<Integer> likedIds = getLikedIds(session);
        if (likedIds.contains(novelId)) {
            likedIds.remove(novelId);
            return false;
        } else {
            likedIds.add(novelId);
            return true;
        }
    }
    public boolean isLiked(HttpSession session, int novelId) {
        return getLikedIds(session).contains(novelId);
    }
    public List<NovelView> getLikedNovelViews(HttpSession session) {
        Set<Integer> likedIds = getLikedIds(session);
        List<Novel> allNovels = Main.getAllNovels();
        List<NovelView> likedNovelViews = new ArrayList<>();
        for (int id : likedIds) {
            if (id >= 0 && id < allNovels.size()) {
                likedNovelViews.add(new NovelView(id, allNovels.get(id)));
            }
        }
        return likedNovelViews;
    }
}