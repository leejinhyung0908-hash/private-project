package site.kroaddy.api.soccer.player;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import site.kroaddy.api.soccer.common.Messenger;

@RestController
@RequiredArgsConstructor
@RequestMapping("/soccer/players")
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping("")
    public Messenger save(PlayerModel player) {

        Messenger messenger = playerService.save(player);

        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();

    }

    @PutMapping("/{id}")
    public Messenger update(PlayerModel player) {

        Messenger messenger = playerService.update(player);

        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();

    }

    @DeleteMapping("/{id}")
    public Messenger delete(String id) {

        Messenger messenger = playerService.delete(id);

        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/id/{id}")
    public Messenger findById(String id) {
        Messenger messenger = playerService.findById(id);
        return Messenger.builder()
                .code(200)
                .message(messenger.getMessage())
                .build();
    }

    @GetMapping("/all")
    public Messenger findAll(@RequestParam(required = false) String keyword) {
        // 터미널에 명확하게 출력
        System.out.println("\n========================================");
        if (keyword != null && !keyword.trim().isEmpty()) {
            System.out.println("✅ 브라우저에서 입력한 검색어: " + keyword);
            Messenger messenger = playerService.findByKeyword(keyword);
            System.out.println("검색 결과:\n" + messenger.getMessage());
            System.out.println("========================================\n");
            return messenger;
        } else {
            System.out.println("⚠️ 검색어가 없습니다.");
            Messenger messenger = playerService.findAll();
            System.out.println("전체 선수 정보:\n" + messenger.getMessage());
            System.out.println("========================================\n");
            return messenger;
        }
    }

}
