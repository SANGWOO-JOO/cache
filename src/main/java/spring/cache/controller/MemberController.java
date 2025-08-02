package spring.cache.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.cache.entity.Member;
import spring.cache.service.MemberService;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/{id}")
    public ResponseEntity<Member> getMember(@PathVariable Long id) {
        log.info("회원 조회 요청 - ID: {}", id);
        
        long startTime = System.currentTimeMillis();
        Member member = memberService.getMemberById(id);
        long endTime = System.currentTimeMillis();
        
        log.info("회원 조회 완료 - 소요시간: {}ms", endTime - startTime);

        return Optional.ofNullable(member)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/evict-all")
    public String evictAll() {
        memberService.evictAllMemberCache();
        return "All member caches evicted.";
    }
}