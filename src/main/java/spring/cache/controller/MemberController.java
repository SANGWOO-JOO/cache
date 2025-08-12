package spring.cache.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.cache.dto.MemberCreateDto;
import spring.cache.entity.Member;
import spring.cache.service.MemberService;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        log.info("전체 회원 조회 요청");
        
        long startTime = System.currentTimeMillis();
        List<Member> members = memberService.getAllMembers();
        long endTime = System.currentTimeMillis();
        
        log.info("전체 회원 조회 완료 - 조회된 회원 수: {}, 소요시간: {}ms", 
                members.size(), endTime - startTime);
        
        return ResponseEntity.ok(members);
    }
    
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

    @PostMapping
    public ResponseEntity<Member> createMember(@RequestBody MemberCreateDto memberCreateDto) {
        log.info("회원 생성 요청 - 사용자명: {}", memberCreateDto.getUsername());
        long startTime = System.currentTimeMillis();
        Member createdMember = memberService.createMember(memberCreateDto);
        long endTime = System.currentTimeMillis();
        log.info("Member 생성 완료 - 소요시간: {}ms", (endTime - startTime));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMember);
    }

    @GetMapping("/evict-all")
    public String evictAll() {
        memberService.evictAllMemberCache();
        return "All member caches evicted.";
    }
}