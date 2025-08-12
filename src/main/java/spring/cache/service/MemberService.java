package spring.cache.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import spring.cache.dto.MemberCreateDto;
import spring.cache.entity.Member;
import spring.cache.repository.MemberRepository;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {
    
    private final MemberRepository memberRepository;

    /**
     * 캐시 전략 분석
     *
     * 조회: @Cacheable (Look-aside 패턴)
     * 수정: @CachePut (Write-through 패턴)
     * 삭제: @CacheEvict (캐시 무효화)
     */


    /**
     * Look-aside 캐싱 전략 - @Cacheable 사용
     * 존재하는 Member만 캐시하고, 존재하지 않는 경우는 캐시하지 않음
     */
    @Cacheable(value = "members", key = "#id", unless = "#result == null")
//    @Cacheable(value = "members", key = "#id", unless = "#result.isEmpty()")
    public Member getMemberById(Long id) {
        log.info("DB에서 회원 정보를 조회합니다. ID: {}", id);
        
        // Simulate database query delay to demonstrate caching benefit
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        log.info("DB<UNK> <UNK> <UNK> <UNK>. ID: {}", id);

        return memberRepository.findById(id).orElse(null);
    }

    @Caching(
            evict = {
                    @CacheEvict(value = "members", key = "#id"),
                    @CacheEvict(value = "members", key = "'all'")
            }
    )
    public void evictMemberCache(Long id) {
        log.info("회원 캐시를 무효화합니다. ID: {}", id);
    }
    

    @Caching(
            put = @CachePut(value = "members", key = "#member.id", unless = "#result == null"),
            evict = @CacheEvict(value = "members", key = "'all'")
    )
    public Member updateMemberCache(Member member) {
        log.info("회원 캐시를 업데이트합니다. ID: {}", member.getId());
//        return member;
        return member;
    }


    @CacheEvict(value = "members", allEntries = true)
    public void evictAllMemberCache() {
        log.info("모든 member 캐시를 무효화합니다.");
    }

//    @CachePut(value = "members", key = "#result.id", unless = "#result == null")
    @Caching(
        put = @CachePut(value = "members", key = "#result.id"),
        evict = @CacheEvict(value = "members", key = "'all'")
    )
    public Member createMember(MemberCreateDto memberCreateDto) {
        Member member = Member.builder()
                .username(memberCreateDto.getUsername())
                .email(memberCreateDto.getEmail())
                .name(memberCreateDto.getName())
                .build();

        Member savedMember = memberRepository.save(member);
        log.info("member created done ID: {}", savedMember.getId());
        return savedMember;
    }
    
    @Cacheable(value = "members", key = "'all'")
    public List<Member> getAllMembers() {
        log.info("DB에서 전체 회원 정보를 조회합니다.");
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        List<Member> members = memberRepository.findAll();
        log.info("DB에서 전체 회원 조회 완료. 조회된 회원 수: {}", members.size());
        
        return members;
    }
}